package p004i1;

import android.view.KeyEvent;
import androidx.compose.foundation.h2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.q0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.s;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import f0.l;
import h2.e;
import j1.o;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.C0305u0;
import p001d0.e2;
import p001d0.j1;
import p001d0.k1;
import p002g3.g0;
import p002g3.u;
import p008n1.b3;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import t2.j0;
import t2.t0;
import x2.c0;
import x2.d0;
import x2.e0;
import x2.z0;
import x3.r;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0014\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a«\u0001\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0003\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001ak\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00112\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aW\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001ag\u0010 \u001a\u00020\u0005*\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00072\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0002¢\u0006\u0004\b \u0010!\u001a/\u0010'\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0000H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010)\u001a\u00020#2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010*\u001a7\u00100\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u0000H\u0002¢\u0006\u0004\b0\u00101\u001a'\u00105\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u00020\u0000H\u0002¢\u0006\u0004\b5\u00106\u001a#\u00107\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u00108\u001a\u0013\u0010:\u001a\u000209*\u00020\u0000H\u0002¢\u0006\u0004\b:\u0010;\u001a+\u0010<\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b<\u0010=\"\u001a\u0010A\u001a\u00020>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010)\u001a\u0004\b?\u0010@\"\u001a\u0010C\u001a\u00020>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\bB\u0010@\"\u0014\u0010E\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010)\"\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H\"\u0014\u0010K\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010H\"\u0014\u0010M\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010)\"\u0014\u0010N\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010)\"\u001a\u0010S\u001a\u00020O8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010P\u001a\u0004\bQ\u0010R¨\u0006T"}, d2 = {"", "value", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/e;", "modifier", "", "enabled", "Lkotlin/Function0;", "onValueChangeFinished", "Li1/nd;", "colors", "Lf0/m;", "interactionSource", "", "steps", "Li1/he;", "thumb", "track", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "g", "(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function0;Li1/nd;Lf0/m;ILkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/ranges/ClosedFloatingPointRange;Ln1/m;III)V", "state", "h", "(Li1/he;Landroidx/compose/ui/e;ZLi1/nd;Lf0/m;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "k", "(Landroidx/compose/ui/e;Li1/he;ZLf0/m;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "reverseDirection", "onValueChangeState", "onValueChangeFinishedState", "z", "(Landroidx/compose/ui/e;ZILkotlin/ranges/ClosedFloatingPointRange;FZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "current", "", "tickFractions", "minPx", "maxPx", "E", "(F[FFF)F", "F", "(I)[F", "a1", "b1", "x1", "a2", "b2", "y", "(FFFFF)F", "a", "b", "pos", "u", "(FFF)F", "A", "(Landroidx/compose/ui/e;Li1/he;Z)Landroidx/compose/ui/e;", "", "v", "(F)Ljava/lang/String;", "D", "(Landroidx/compose/ui/e;Li1/he;Lf0/m;Z)Landroidx/compose/ui/e;", "Lx3/h;", "x", "()F", "TrackHeight", "getThumbWidth", "ThumbWidth", "c", "ThumbHeight", "Lx3/k;", "d", "J", "ThumbSize", "e", "VerticalThumbSize", "f", "ThumbTrackGapSize", "TrackInsideCornerSize", "Lx2/z0;", "Lx2/z0;", "w", "()Lx2/z0;", "CornerSizeAlignmentLine", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 10 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,3223:1\n1282#2,6:3224\n1282#2,6:3230\n1282#2,6:3236\n1282#2,6:3242\n1282#2,6:3249\n1282#2,6:3255\n1282#2,6:3261\n1282#2,6:3267\n1282#2,6:3273\n1282#2,6:3279\n1282#2,6:3285\n1282#2,6:3291\n1282#2,6:3297\n1282#2,6:3304\n1282#2,6:3310\n1282#2,6:3343\n1282#2,6:3437\n1282#2,6:3470\n1282#2,6:3476\n1282#2,6:3523\n1282#2,6:3529\n1282#2,6:3634\n1282#2,6:3640\n1#3:3248\n75#4:3303\n75#4:3434\n79#5,6:3316\n86#5,3:3331\n89#5,2:3340\n79#5,6:3359\n86#5,3:3374\n89#5,2:3383\n93#5:3388\n79#5,6:3400\n86#5,3:3415\n89#5,2:3424\n93#5:3429\n93#5:3433\n79#5,6:3443\n86#5,3:3458\n89#5,2:3467\n79#5,6:3492\n86#5,3:3507\n89#5,2:3516\n93#5:3521\n79#5,6:3545\n86#5,3:3560\n89#5,2:3569\n93#5:3574\n79#5,6:3586\n86#5,3:3601\n89#5,2:3610\n93#5:3615\n93#5:3619\n347#6,9:3322\n356#6:3342\n347#6,9:3365\n356#6,3:3385\n347#6,9:3406\n356#6,3:3426\n357#6,2:3431\n347#6,9:3449\n356#6:3469\n347#6,9:3498\n356#6,3:3518\n347#6,9:3551\n356#6,3:3571\n347#6,9:3592\n356#6,3:3612\n357#6,2:3617\n4206#7,6:3334\n4206#7,6:3377\n4206#7,6:3418\n4206#7,6:3461\n4206#7,6:3510\n4206#7,6:3563\n4206#7,6:3604\n70#8:3349\n67#8,9:3350\n77#8:3389\n70#8:3390\n67#8,9:3391\n77#8:3430\n70#8:3482\n67#8,9:3483\n77#8:3522\n70#8:3535\n67#8,9:3536\n77#8:3575\n70#8:3576\n67#8,9:3577\n77#8:3616\n57#9:3435\n60#9:3436\n16697#10,14:3620\n53#11,3:3646\n53#11,3:3649\n85#11:3653\n90#11:3655\n85#11:3657\n90#11:3659\n85#11:3661\n90#11:3663\n54#12:3652\n59#12:3654\n54#12:3656\n59#12:3658\n54#12:3660\n59#12:3662\n113#13:3664\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt\n*L\n191#1:3224,6\n280#1:3230,6\n295#1:3236,6\n361#1:3242,6\n421#1:3249,6\n500#1:3255,6\n501#1:3261,6\n601#1:3267,6\n602#1:3273,6\n627#1:3279,6\n638#1:3285,6\n704#1:3291,6\n705#1:3297,6\n763#1:3304,6\n807#1:3310,6\n778#1:3343,6\n1026#1:3437,6\n991#1:3470,6\n996#1:3476,6\n1007#1:3523,6\n1012#1:3529,6\n2913#1:3634,6\n3127#1:3640,6\n752#1:3303\n972#1:3434\n774#1:3316,6\n774#1:3331,3\n774#1:3340,2\n776#1:3359,6\n776#1:3374,3\n776#1:3383,2\n776#1:3388\n785#1:3400,6\n785#1:3415,3\n785#1:3424,2\n785#1:3429\n774#1:3433\n985#1:3443,6\n985#1:3458,3\n985#1:3467,2\n987#1:3492,6\n987#1:3507,3\n987#1:3516,2\n987#1:3521\n1003#1:3545,6\n1003#1:3560,3\n1003#1:3569,2\n1003#1:3574\n1019#1:3586,6\n1019#1:3601,3\n1019#1:3610,2\n1019#1:3615\n985#1:3619\n774#1:3322,9\n774#1:3342\n776#1:3365,9\n776#1:3385,3\n785#1:3406,9\n785#1:3426,3\n774#1:3431,2\n985#1:3449,9\n985#1:3469\n987#1:3498,9\n987#1:3518,3\n1003#1:3551,9\n1003#1:3571,3\n1019#1:3592,9\n1019#1:3612,3\n985#1:3617,2\n774#1:3334,6\n776#1:3377,6\n785#1:3418,6\n985#1:3461,6\n987#1:3510,6\n1003#1:3563,6\n1019#1:3604,6\n776#1:3349\n776#1:3350,9\n776#1:3389\n785#1:3390\n785#1:3391,9\n785#1:3430\n987#1:3482\n987#1:3483,9\n987#1:3522\n1003#1:3535\n1003#1:3536,9\n1003#1:3575\n1019#1:3576\n1019#1:3577,9\n1019#1:3616\n982#1:3435\n983#1:3436\n2175#1:3620,14\n3196#1:3646,3\n3214#1:3649,3\n779#1:3653\n780#1:3655\n992#1:3657\n993#1:3659\n1008#1:3661\n1009#1:3663\n779#1:3652\n780#1:3654\n992#1:3656\n993#1:3658\n1008#1:3660\n1009#1:3662\n2658#1:3664\n*E\n"})
public final class de {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f13062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f13063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f13064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f13065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f13066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f13067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final z0 f13068h;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f13069l = new a();

        a() {
            super(2, MathKt.class, "min", "min(II)I", 1);
        }

        public final Integer c(int i6, int i7) {
            return Integer.valueOf(Math.min(i6, i7));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return c(((Number) obj).intValue(), ((Number) obj2).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<he, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0.m f13070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nd f13071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f13072c;

        b(f0.m mVar, nd ndVar, boolean z5) {
            this.f13070a = mVar;
            this.f13071b = ndVar;
            this.f13072c = z5;
        }

        public final void a(he heVar, m mVar, int i6) {
            if (w.P()) {
                w.Y(-2100927368, i6, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:362)");
            }
            wd.f15589a.h(this.f13070a, null, this.f13071b, this.f13072c, 0L, mVar, 196608, 18);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((he) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<he, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f13073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nd f13074b;

        c(boolean z5, nd ndVar) {
            this.f13073a = z5;
            this.f13074b = ndVar;
        }

        public final void a(he heVar, m mVar, int i6) {
            if (w.P()) {
                w.Y(-81224541, i6, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:369)");
            }
            wd.f15589a.j(heVar, null, this.f13073a, this.f13074b, null, null, 0.0f, 0.0f, mVar, (i6 & 14) | 100663296, 242);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((he) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function3<he, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0.m f13075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nd f13076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f13077c;

        d(f0.m mVar, nd ndVar, boolean z5) {
            this.f13075a = mVar;
            this.f13076b = ndVar;
            this.f13077c = z5;
        }

        public final void a(he heVar, m mVar, int i6) {
            if (w.P()) {
                w.Y(-1689130945, i6, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:282)");
            }
            wd.f15589a.h(this.f13075a, null, this.f13076b, this.f13077c, 0L, mVar, 196608, 18);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((he) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function3<he, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f13078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nd f13079b;

        e(boolean z5, nd ndVar) {
            this.f13078a = z5;
            this.f13079b = ndVar;
        }

        public final void a(he heVar, m mVar, int i6) {
            if (w.P()) {
                w.Y(-294493388, i6, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:289)");
            }
            wd.f15589a.j(heVar, null, this.f13078a, this.f13079b, null, null, 0.0f, 0.0f, mVar, (i6 & 14) | 100663296, 242);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((he) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$SliderImpl$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,3223:1\n563#2,2:3224\n34#2,6:3226\n565#2:3232\n563#2,2:3233\n34#2,6:3235\n565#2:3241\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$SliderImpl$2$1\n*L\n809#1:3224,2\n809#1:3226,6\n809#1:3232\n811#1:3233,2\n811#1:3235,6\n811#1:3241\n*E\n"})
    static final class f implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ he f13080a;

        f(he heVar) {
            this.f13080a = heVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(v vVar, int i6, int i7, v vVar2, int i8, Ref.IntRef intRef, v.a aVar) {
            v.a.Q(aVar, vVar, i6, i7, 0.0f, 4, null);
            v.a.Q(aVar, vVar2, i8, intRef.element, 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // x2.d0
        public final e0 c(androidx.compose.ui.layout.m mVar, List<? extends c0> list, long j6) throws KotlinNothingValueException {
            int width;
            int iMax;
            int width2;
            int height;
            int iRoundToInt;
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                c0 c0Var = list.get(i6);
                if (androidx.compose.ui.layout.i.a(c0Var) == od.THUMB) {
                    long j7 = j6;
                    final v vVarU0 = c0Var.u0(j7);
                    int size2 = list.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        c0 c0Var2 = list.get(i7);
                        if (androidx.compose.ui.layout.i.a(c0Var2) == od.TRACK) {
                            j1 j1VarN = this.f13080a.n();
                            j1 j1Var = j1.Vertical;
                            final v vVarU1 = j1VarN == j1Var ? c0Var2.u0(x3.b.d(x3.c.j(j7, 0, -vVarU0.getHeight(), 1, null), 0, 0, 0, 0, 14, null)) : c0Var2.u0(x3.b.d(x3.c.j(j6, -vVarU0.getWidth(), 0, 2, null), 0, 0, 0, 0, 11, null));
                            final Ref.IntRef intRef = new Ref.IntRef();
                            float fJ = this.f13080a.j();
                            boolean z5 = Intrinsics.areEqual(fJ, ArraysKt.firstOrNull(this.f13080a.u())) || Intrinsics.areEqual(fJ, ArraysKt.lastOrNull(this.f13080a.u()));
                            int iH = vVarU1.H(de.w());
                            int i8 = iH != Integer.MIN_VALUE ? iH : 0;
                            if (this.f13080a.n() == j1Var) {
                                width = Math.max(vVarU1.getWidth(), vVarU0.getWidth());
                                iMax = vVarU0.getHeight() + vVarU1.getHeight();
                                width2 = (width - vVarU1.getWidth()) / 2;
                                height = vVarU0.getHeight() / 2;
                                iRoundToInt = (width - vVarU0.getWidth()) / 2;
                                intRef.element = (this.f13080a.r() <= 0 || z5) ? MathKt.roundToInt(vVarU1.getHeight() * fJ) : MathKt.roundToInt((vVarU1.getHeight() - (i8 * 2)) * fJ) + i8;
                                if (this.f13080a.q()) {
                                    intRef.element = vVarU1.getHeight() - intRef.element;
                                }
                            } else {
                                width = vVarU0.getWidth() + vVarU1.getWidth();
                                iMax = Math.max(vVarU1.getHeight(), vVarU0.getHeight());
                                width2 = vVarU0.getWidth() / 2;
                                height = (iMax - vVarU1.getHeight()) / 2;
                                iRoundToInt = (this.f13080a.r() <= 0 || z5) ? MathKt.roundToInt(vVarU1.getWidth() * fJ) : MathKt.roundToInt((vVarU1.getWidth() - (i8 * 2)) * fJ) + i8;
                                intRef.element = (iMax - vVarU0.getHeight()) / 2;
                            }
                            int i9 = width;
                            final int i10 = iRoundToInt;
                            final int i11 = height;
                            final int i12 = width2;
                            this.f13080a.R(i9, iMax);
                            return androidx.compose.ui.layout.m.s1(mVar, i9, iMax, null, new Function1() { // from class: i1.ee
                                public final Object invoke(Object obj) {
                                    return de.f.b(vVarU1, i12, i11, vVarU0, i10, intRef, (v.a) obj);
                                }
                            }, 4, null);
                        }
                        i7++;
                        j7 = j6;
                    }
                    z3.b.f("Collection contains no element matching the predicate.");
                    throw new KotlinNothingValueException();
                }
            }
            z3.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/p0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SliderKt$SliderImpl$drag$1$1", f = "Slider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f13081o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ he f13082p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(he heVar, Continuation<? super g> continuation) {
            super(3, continuation);
            this.f13082p = heVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((p0) obj, ((Number) obj2).floatValue(), (Continuation<? super Unit>) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f13081o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f13082p.k().invoke();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, float f6, Continuation<? super Unit> continuation) {
            return new g(this.f13082p, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h implements Function1<r2.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f13083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f13084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ClosedFloatingPointRange<Float> f13085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f13086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f13087e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f13088f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f13089g;

        /* JADX WARN: Multi-variable type inference failed */
        h(boolean z5, Function1<? super Float, Unit> function1, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i6, boolean z6, float f6, Function0<Unit> function0) {
            this.f13083a = z5;
            this.f13084b = function1;
            this.f13085c = closedFloatingPointRange;
            this.f13086d = i6;
            this.f13087e = z6;
            this.f13088f = f6;
            this.f13089g = function0;
        }

        public final Boolean a(KeyEvent keyEvent) {
            if (this.f13083a && this.f13084b != null) {
                int iB = r2.d.b(keyEvent);
                r2.c.Companion companion = r2.c.INSTANCE;
                boolean z5 = false;
                if (r2.c.e(iB, companion.a())) {
                    float fAbs = Math.abs(((Number) this.f13085c.getEndInclusive()).floatValue() - ((Number) this.f13085c.getStart()).floatValue());
                    int i6 = this.f13086d;
                    int i7 = i6 > 0 ? i6 + 1 : 100;
                    float f6 = fAbs / i7;
                    int i8 = this.f13087e ? -1 : 1;
                    long jA = r2.d.a(keyEvent);
                    r2.a.Companion companion2 = r2.a.INSTANCE;
                    if (r2.a.s(jA, companion2.f())) {
                        this.f13084b.invoke(RangesKt.coerceIn(Float.valueOf(this.f13088f + (i8 * f6)), this.f13085c));
                    } else if (r2.a.s(jA, companion2.c())) {
                        this.f13084b.invoke(RangesKt.coerceIn(Float.valueOf(this.f13088f - (i8 * f6)), this.f13085c));
                    } else if (r2.a.s(jA, companion2.e())) {
                        this.f13084b.invoke(RangesKt.coerceIn(Float.valueOf(this.f13088f + (i8 * f6)), this.f13085c));
                    } else if (r2.a.s(jA, companion2.d())) {
                        this.f13084b.invoke(RangesKt.coerceIn(Float.valueOf(this.f13088f - (i8 * f6)), this.f13085c));
                    } else if (r2.a.s(jA, companion2.j())) {
                        this.f13084b.invoke(this.f13085c.getStart());
                    } else if (r2.a.s(jA, companion2.i())) {
                        this.f13084b.invoke(this.f13085c.getEndInclusive());
                    } else if (r2.a.s(jA, companion2.o())) {
                        this.f13084b.invoke(RangesKt.coerceIn(Float.valueOf(this.f13088f - (RangesKt.coerceIn(i7 / 10, 1, 10) * f6)), this.f13085c));
                    } else if (r2.a.s(jA, companion2.n())) {
                        this.f13084b.invoke(RangesKt.coerceIn(Float.valueOf(this.f13088f + (RangesKt.coerceIn(i7 / 10, 1, 10) * f6)), this.f13085c));
                    }
                    z5 = true;
                } else if (r2.c.e(iB, companion.b())) {
                    long jA2 = r2.d.a(keyEvent);
                    r2.a.Companion companion3 = r2.a.INSTANCE;
                    if (r2.a.s(jA2, companion3.f()) || r2.a.s(jA2, companion3.c()) || r2.a.s(jA2, companion3.e()) || r2.a.s(jA2, companion3.d()) || r2.a.s(jA2, companion3.j()) || r2.a.s(jA2, companion3.i()) || r2.a.s(jA2, companion3.o()) || r2.a.s(jA2, companion3.n())) {
                        Function0<Unit> function0 = this.f13089g;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        z5 = true;
                    }
                }
                return Boolean.valueOf(z5);
            }
            return Boolean.FALSE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((r2.b) obj).getNativeKeyEvent());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ he f13090a;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld0/k1;", "Lh2/e;", "it", "", "<anonymous>", "(Ld0/k1;Lh2/e;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.SliderKt$sliderTapModifier$1$1", f = "Slider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function3<k1, h2.e, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f13091o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ long f13092p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ he f13093q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(he heVar, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f13093q = heVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m64invoked4ec7I((k1) obj, ((h2.e) obj2).getPackedValue(), (Continuation) obj3);
            }

            /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
            public final Object m64invoked4ec7I(k1 k1Var, long j6, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f13093q, continuation);
                aVar.f13092p = j6;
                return aVar.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f13091o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f13093q.C(this.f13092p);
                return Unit.INSTANCE;
            }
        }

        i(he heVar) {
            this.f13090a = heVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(he heVar, h2.e eVar) {
            heVar.h(0.0f);
            heVar.k().invoke();
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f13090a, null);
            final he heVar = this.f13090a;
            Object objK = e2.k(j0Var, null, null, aVar, new Function1() { // from class: i1.fe
                public final Object invoke(Object obj) {
                    return de.i.b(heVar, (e) obj);
                }
            }, continuation, 3, null);
            return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
        }
    }

    static {
        m1.p0 p0Var = m1.p0.f18633a;
        f13061a = p0Var.n();
        float fL = p0Var.l();
        f13062b = fL;
        float fJ = p0Var.j();
        f13063c = fJ;
        f13064d = x3.i.a(fL, fJ);
        f13065e = x3.i.a(fJ, fL);
        f13066f = p0Var.a();
        f13067g = x3.h.h(2);
        f13068h = new z0(a.f13069l);
    }

    private static final androidx.compose.ui.e A(androidx.compose.ui.e eVar, final he heVar, final boolean z5) {
        return h2.d(u.f(eVar, false, new Function1() { // from class: i1.be
            public final Object invoke(Object obj) {
                return de.B(z5, heVar, (g0) obj);
            }
        }, 1, null).then(heVar.n() == j1.Vertical ? o.n() : o.m()), heVar.x(), RangesKt.rangeTo(((Number) heVar.y().getStart()).floatValue(), ((Number) heVar.y().getEndInclusive()).floatValue()), heVar.r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(boolean z5, final he heVar, g0 g0Var) {
        if (!z5) {
            p002g3.d0.k(g0Var);
        }
        p002g3.d0.v0(g0Var, v(heVar.x()));
        p002g3.d0.o0(g0Var, null, new Function1() { // from class: i1.ce
            public final Object invoke(Object obj) {
                return Boolean.valueOf(de.C(heVar, ((Float) obj).floatValue()));
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(he heVar, float f6) {
        int iR;
        float fCoerceIn = RangesKt.coerceIn(f6, ((Number) heVar.y().getStart()).floatValue(), ((Number) heVar.y().getEndInclusive()).floatValue());
        if (heVar.r() > 0 && (iR = heVar.r() + 1) >= 0) {
            float fAbs = fCoerceIn;
            float f7 = fAbs;
            int i6 = 0;
            while (true) {
                float fB = z3.c.b(((Number) heVar.y().getStart()).floatValue(), ((Number) heVar.y().getEndInclusive()).floatValue(), i6 / (heVar.r() + 1));
                float f8 = fB - fCoerceIn;
                if (Math.abs(f8) <= fAbs) {
                    fAbs = Math.abs(f8);
                    f7 = fB;
                }
                if (i6 == iR) {
                    break;
                }
                i6++;
            }
            fCoerceIn = f7;
        }
        if (fCoerceIn == heVar.x()) {
            return false;
        }
        if (fCoerceIn != heVar.x()) {
            if (heVar.l() != null) {
                Function1<Float, Unit> function1L = heVar.l();
                if (function1L != null) {
                    function1L.invoke(Float.valueOf(fCoerceIn));
                }
            } else {
                heVar.P(fCoerceIn);
            }
        }
        Function0<Unit> function0M = heVar.m();
        if (function0M != null) {
            function0M.invoke();
        }
        return true;
    }

    private static final androidx.compose.ui.e D(androidx.compose.ui.e eVar, he heVar, f0.m mVar, boolean z5) {
        return z5 ? t0.d(eVar, heVar, mVar, new i(heVar)) : eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float E(float f6, float[] fArr, float f7, float f8) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f9 = fArr[0];
            int lastIndex = ArraysKt.getLastIndex(fArr);
            if (lastIndex == 0) {
                fValueOf = Float.valueOf(f9);
            } else {
                float fAbs = Math.abs(z3.c.b(f7, f8, f9) - f6);
                int i6 = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        float f10 = fArr[i6];
                        float fAbs2 = Math.abs(z3.c.b(f7, f8, f10) - f6);
                        if (Float.compare(fAbs, fAbs2) > 0) {
                            f9 = f10;
                            fAbs = fAbs2;
                        }
                        if (i6 == lastIndex) {
                            break;
                        }
                        i6++;
                    }
                }
                fValueOf = Float.valueOf(f9);
            }
        }
        return fValueOf != null ? z3.c.b(f7, f8, fValueOf.floatValue()) : f6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float[] F(int i6) {
        if (i6 == 0) {
            return new float[0];
        }
        int i7 = i6 + 2;
        float[] fArr = new float[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            fArr[i8] = i8 / (i6 + 1);
        }
        return fArr;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0113  */
    /* JADX WARN: Code duplicated, block: B:102:0x011a  */
    /* JADX WARN: Code duplicated, block: B:104:0x011e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0128  */
    /* JADX WARN: Code duplicated, block: B:107:0x012b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0133  */
    /* JADX WARN: Code duplicated, block: B:113:0x0137  */
    /* JADX WARN: Code duplicated, block: B:116:0x0142 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x0149  */
    /* JADX WARN: Code duplicated, block: B:122:0x015c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0165  */
    /* JADX WARN: Code duplicated, block: B:129:0x016e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0179  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:150:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:152:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:154:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:158:0x01da  */
    /* JADX WARN: Code duplicated, block: B:160:0x01de  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:164:0x0206  */
    /* JADX WARN: Code duplicated, block: B:167:0x020e  */
    /* JADX WARN: Code duplicated, block: B:169:0x021e  */
    /* JADX WARN: Code duplicated, block: B:172:0x022c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0237  */
    /* JADX WARN: Code duplicated, block: B:176:0x0240  */
    /* JADX WARN: Code duplicated, block: B:177:0x0242  */
    /* JADX WARN: Code duplicated, block: B:180:0x024d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0253  */
    /* JADX WARN: Code duplicated, block: B:187:0x0261  */
    /* JADX WARN: Code duplicated, block: B:189:0x0269  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:194:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0106  */
    /* JADX WARN: Code duplicated, block: B:96:0x0109  */
    public static final void g(final float f6, @NotNull final Function1<? super Float, Unit> function1, @Nullable androidx.compose.ui.e eVar, boolean z5, @Nullable Function0<Unit> function0, @Nullable nd ndVar, @Nullable f0.m mVar, int i6, @Nullable Function3<? super he, ? super m, ? super Integer, Unit> function3, @Nullable Function3<? super he, ? super m, ? super Integer, Unit> function4, @Nullable ClosedFloatingPointRange<Float> closedFloatingPointRange, @Nullable m mVar2, final int i7, final int i8, final int i9) {
        int i10;
        androidx.compose.ui.e eVar2;
        int i11;
        boolean z6;
        int i12;
        int i13;
        Function0<Unit> function2;
        int i14;
        nd ndVarR;
        int i15;
        f0.m mVar3;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z7;
        int i25;
        final Function3<? super he, ? super m, ? super Integer, Unit> function5;
        final ClosedFloatingPointRange<Float> closedFloatingPointRange2;
        final boolean z8;
        final Function3<? super he, ? super m, ? super Integer, Unit> function6;
        final f0.m mVar4;
        final Function0<Unit> function7;
        final nd ndVar2;
        w3 w3VarC;
        int i26;
        int i27;
        Function3<? super he, ? super m, ? super Integer, Unit> function3E;
        Function3<? super he, ? super m, ? super Integer, Unit> function3E2;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo;
        int i28;
        int i29;
        Function3<? super he, ? super m, ? super Integer, Unit> function8;
        Object objN;
        boolean z9;
        boolean z10;
        Object objN2;
        m mVarA = mVar2.A(985901935);
        if ((i9 & 1) != 0) {
            i10 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i10 = (mVarA.u(f6) ? 4 : 2) | i7;
        } else {
            i10 = i7;
        }
        if ((i9 & 2) != 0) {
            i10 |= 48;
        } else if ((i7 & 48) == 0) {
            i10 |= mVarA.P(function1) ? 32 : 16;
        }
        int i30 = i9 & 4;
        if (i30 == 0) {
            if ((i7 & 384) == 0) {
                eVar2 = eVar;
                i10 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            i11 = i9 & 8;
            if (i11 != 0) {
                if ((i7 & 3072) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i10 |= i12;
                }
                i13 = i9 & 16;
                if (i13 != 0) {
                    if ((i7 & 24576) == 0) {
                        function2 = function0;
                        if (mVarA.P(function2)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i10 |= i14;
                    }
                    if ((196608 & i7) == 0) {
                        if ((i9 & 32) == 0) {
                            ndVarR = ndVar;
                            int i31 = mVarA.changed(ndVarR) ? 131072 : 65536;
                            i10 |= i31;
                        } else {
                            ndVarR = ndVar;
                        }
                        i10 |= i31;
                    } else {
                        ndVarR = ndVar;
                    }
                    i15 = i9 & 64;
                    if (i15 != 0) {
                        i10 |= 1572864;
                        mVar3 = mVar;
                    } else {
                        mVar3 = mVar;
                        if ((i7 & 1572864) == 0) {
                            if (mVarA.changed(mVar3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i10 |= i16;
                        }
                    }
                    i17 = i9 & 128;
                    if (i17 != 0) {
                        i10 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (mVarA.w(i6)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i10 |= i18;
                    }
                    i19 = i9 & 256;
                    if (i19 != 0) {
                        if ((i7 & 100663296) == 0) {
                            if (mVarA.P(function3)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i10 |= i20;
                        }
                        i21 = i9 & 512;
                        if (i21 != 0) {
                            if ((i7 & 805306368) == 0) {
                                if (mVarA.P(function4)) {
                                    i22 = 536870912;
                                } else {
                                    i22 = 268435456;
                                }
                                i10 |= i22;
                            }
                            if ((i8 & 6) == 0) {
                                i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                            } else {
                                i23 = i8;
                            }
                            i24 = i10;
                            if ((i10 & 306783379) == 306783378 || (i23 & 3) != 2) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i24 & 1)) {
                                mVarA.Q();
                                if ((i7 & 1) != 0 || mVarA.p()) {
                                    if (i30 != 0) {
                                        eVar2 = androidx.compose.ui.e.INSTANCE;
                                    }
                                    if (i11 != 0) {
                                        z6 = true;
                                    }
                                    if (i13 != 0) {
                                        function2 = null;
                                    }
                                    if ((i9 & 32) != 0) {
                                        i26 = i24 & (-458753);
                                        ndVarR = wd.f15589a.r(mVarA, 6);
                                    } else {
                                        i26 = i24;
                                    }
                                    if (i15 != 0) {
                                        objN = mVarA.N();
                                        if (objN == m.INSTANCE.a()) {
                                            objN = l.a();
                                            mVarA.G(objN);
                                        }
                                        mVar3 = (f0.m) objN;
                                    }
                                    if (i17 != 0) {
                                        i27 = 0;
                                    } else {
                                        i27 = i6;
                                    }
                                    if (i19 != 0) {
                                        function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                                    } else {
                                        function3E = function3;
                                    }
                                    if (i21 != 0) {
                                        function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                                    } else {
                                        function3E2 = function4;
                                    }
                                    if ((i9 & 1024) != 0) {
                                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                        i23 &= -15;
                                    } else {
                                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                    }
                                    i28 = i26;
                                    i29 = i23;
                                    function8 = function3E2;
                                    i25 = i27;
                                } else {
                                    mVarA.n();
                                    if ((i9 & 32) != 0) {
                                        i24 &= -458753;
                                    }
                                    if ((i9 & 1024) != 0) {
                                        i23 &= -15;
                                    }
                                    i25 = i6;
                                    function8 = function4;
                                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                    i29 = i23;
                                    i28 = i24;
                                    function3E = function3;
                                }
                                mVarA.H();
                                Function3<? super he, ? super m, ? super Integer, Unit> function9 = function3E;
                                if (w.P()) {
                                    w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                                }
                                if ((29360128 & i28) == 8388608) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                                objN2 = mVarA.N();
                                if (z10 || objN2 == m.INSTANCE.a()) {
                                    objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                                    mVarA.G(objN2);
                                }
                                he heVar = (he) objN2;
                                heVar.H(function2);
                                heVar.G(function1);
                                heVar.P(f6);
                                int i32 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                                int i33 = i28 >> 9;
                                Function3<? super he, ? super m, ? super Integer, Unit> function10 = function8;
                                h(heVar, eVar2, z6, null, mVar3, function9, function10, mVarA, i32 | (458752 & i33) | (i33 & 3670016), 8);
                                f0.m mVar5 = mVar3;
                                if (w.P()) {
                                    w.X();
                                }
                                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                                function5 = function9;
                                z8 = z6;
                                function6 = function10;
                                mVar4 = mVar5;
                                ndVar2 = ndVarR;
                                function7 = function2;
                            } else {
                                mVarA.n();
                                i25 = i6;
                                function5 = function3;
                                closedFloatingPointRange2 = closedFloatingPointRange;
                                z8 = z6;
                                function6 = function4;
                                mVar4 = mVar3;
                                function7 = function2;
                                ndVar2 = ndVarR;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                final androidx.compose.ui.e eVar3 = eVar2;
                                final int i34 = i25;
                                w3VarC.a(new Function2() { // from class: i1.xd
                                    public final Object invoke(Object obj, Object obj2) {
                                        return de.i(f6, function1, eVar3, z8, function7, ndVar2, mVar4, i34, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i10 |= 805306368;
                        if ((i8 & 6) == 0) {
                            i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                        } else {
                            i23 = i8;
                        }
                        i24 = i10;
                        if ((i10 & 306783379) == 306783378) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (mVarA.e(z7, i24 & 1)) {
                            mVarA.Q();
                            if ((i7 & 1) != 0) {
                                if (i30 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z6 = true;
                                }
                                if (i13 != 0) {
                                    function2 = null;
                                }
                                if ((i9 & 32) != 0) {
                                    i26 = i24 & (-458753);
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                } else {
                                    i26 = i24;
                                }
                                if (i15 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i17 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i6;
                                }
                                if (i19 != 0) {
                                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                                } else {
                                    function3E = function3;
                                }
                                if (i21 != 0) {
                                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                                } else {
                                    function3E2 = function4;
                                }
                                if ((i9 & 1024) != 0) {
                                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                    i23 &= -15;
                                } else {
                                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                }
                                i28 = i26;
                                i29 = i23;
                                function8 = function3E2;
                                i25 = i27;
                            } else {
                                if (i30 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z6 = true;
                                }
                                if (i13 != 0) {
                                    function2 = null;
                                }
                                if ((i9 & 32) != 0) {
                                    i26 = i24 & (-458753);
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                } else {
                                    i26 = i24;
                                }
                                if (i15 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i17 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i6;
                                }
                                if (i19 != 0) {
                                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                                } else {
                                    function3E = function3;
                                }
                                if (i21 != 0) {
                                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                                } else {
                                    function3E2 = function4;
                                }
                                if ((i9 & 1024) != 0) {
                                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                    i23 &= -15;
                                } else {
                                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                }
                                i28 = i26;
                                i29 = i23;
                                function8 = function3E2;
                                i25 = i27;
                            }
                            mVarA.H();
                            Function3<? super he, ? super m, ? super Integer, Unit> function11 = function3E;
                            if (w.P()) {
                                w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                            }
                            if ((29360128 & i28) == 8388608) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                            objN2 = mVarA.N();
                            if (z10) {
                                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                                mVarA.G(objN2);
                            } else {
                                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                                mVarA.G(objN2);
                            }
                            he heVar2 = (he) objN2;
                            heVar2.H(function2);
                            heVar2.G(function1);
                            heVar2.P(f6);
                            int i35 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                            int i36 = i28 >> 9;
                            Function3<? super he, ? super m, ? super Integer, Unit> function12 = function8;
                            h(heVar2, eVar2, z6, null, mVar3, function11, function12, mVarA, i35 | (458752 & i36) | (i36 & 3670016), 8);
                            f0.m mVar6 = mVar3;
                            if (w.P()) {
                                w.X();
                            }
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            function5 = function11;
                            z8 = z6;
                            function6 = function12;
                            mVar4 = mVar6;
                            ndVar2 = ndVarR;
                            function7 = function2;
                        } else {
                            mVarA.n();
                            i25 = i6;
                            function5 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRange;
                            z8 = z6;
                            function6 = function4;
                            mVar4 = mVar3;
                            function7 = function2;
                            ndVar2 = ndVarR;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final androidx.compose.ui.e eVar4 = eVar2;
                            final int i37 = i25;
                            w3VarC.a(new Function2() { // from class: i1.xd
                                public final Object invoke(Object obj, Object obj2) {
                                    return de.i(f6, function1, eVar4, z8, function7, ndVar2, mVar4, i37, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 100663296;
                    i21 = i9 & 512;
                    if (i21 != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (mVarA.P(function4)) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i10 |= i22;
                        }
                        if ((i8 & 6) == 0) {
                            i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                        } else {
                            i23 = i8;
                        }
                        i24 = i10;
                        if ((i10 & 306783379) == 306783378) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (mVarA.e(z7, i24 & 1)) {
                            mVarA.Q();
                            if ((i7 & 1) != 0) {
                                if (i30 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z6 = true;
                                }
                                if (i13 != 0) {
                                    function2 = null;
                                }
                                if ((i9 & 32) != 0) {
                                    i26 = i24 & (-458753);
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                } else {
                                    i26 = i24;
                                }
                                if (i15 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i17 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i6;
                                }
                                if (i19 != 0) {
                                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                                } else {
                                    function3E = function3;
                                }
                                if (i21 != 0) {
                                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                                } else {
                                    function3E2 = function4;
                                }
                                if ((i9 & 1024) != 0) {
                                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                    i23 &= -15;
                                } else {
                                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                }
                                i28 = i26;
                                i29 = i23;
                                function8 = function3E2;
                                i25 = i27;
                            } else {
                                if (i30 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z6 = true;
                                }
                                if (i13 != 0) {
                                    function2 = null;
                                }
                                if ((i9 & 32) != 0) {
                                    i26 = i24 & (-458753);
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                } else {
                                    i26 = i24;
                                }
                                if (i15 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i17 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i6;
                                }
                                if (i19 != 0) {
                                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                                } else {
                                    function3E = function3;
                                }
                                if (i21 != 0) {
                                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                                } else {
                                    function3E2 = function4;
                                }
                                if ((i9 & 1024) != 0) {
                                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                    i23 &= -15;
                                } else {
                                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                }
                                i28 = i26;
                                i29 = i23;
                                function8 = function3E2;
                                i25 = i27;
                            }
                            mVarA.H();
                            Function3<? super he, ? super m, ? super Integer, Unit> function13 = function3E;
                            if (w.P()) {
                                w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                            }
                            if ((29360128 & i28) == 8388608) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                            objN2 = mVarA.N();
                            if (z10) {
                                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                                mVarA.G(objN2);
                            } else {
                                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                                mVarA.G(objN2);
                            }
                            he heVar3 = (he) objN2;
                            heVar3.H(function2);
                            heVar3.G(function1);
                            heVar3.P(f6);
                            int i38 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                            int i39 = i28 >> 9;
                            Function3<? super he, ? super m, ? super Integer, Unit> function14 = function8;
                            h(heVar3, eVar2, z6, null, mVar3, function13, function14, mVarA, i38 | (458752 & i39) | (i39 & 3670016), 8);
                            f0.m mVar7 = mVar3;
                            if (w.P()) {
                                w.X();
                            }
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            function5 = function13;
                            z8 = z6;
                            function6 = function14;
                            mVar4 = mVar7;
                            ndVar2 = ndVarR;
                            function7 = function2;
                        } else {
                            mVarA.n();
                            i25 = i6;
                            function5 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRange;
                            z8 = z6;
                            function6 = function4;
                            mVar4 = mVar3;
                            function7 = function2;
                            ndVar2 = ndVarR;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final androidx.compose.ui.e eVar5 = eVar2;
                            final int i310 = i25;
                            w3VarC.a(new Function2() { // from class: i1.xd
                                public final Object invoke(Object obj, Object obj2) {
                                    return de.i(f6, function1, eVar5, z8, function7, ndVar2, mVar4, i310, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 805306368;
                    if ((i8 & 6) == 0) {
                        i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                    } else {
                        i23 = i8;
                    }
                    i24 = i10;
                    if ((i10 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i24 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        }
                        mVarA.H();
                        Function3<? super he, ? super m, ? super Integer, Unit> function15 = function3E;
                        if (w.P()) {
                            w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                        }
                        if ((29360128 & i28) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                        objN2 = mVarA.N();
                        if (z10) {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        }
                        he heVar4 = (he) objN2;
                        heVar4.H(function2);
                        heVar4.G(function1);
                        heVar4.P(f6);
                        int i311 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                        int i312 = i28 >> 9;
                        Function3<? super he, ? super m, ? super Integer, Unit> function16 = function8;
                        h(heVar4, eVar2, z6, null, mVar3, function15, function16, mVarA, i311 | (458752 & i312) | (i312 & 3670016), 8);
                        f0.m mVar8 = mVar3;
                        if (w.P()) {
                            w.X();
                        }
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        function5 = function15;
                        z8 = z6;
                        function6 = function16;
                        mVar4 = mVar8;
                        ndVar2 = ndVarR;
                        function7 = function2;
                    } else {
                        mVarA.n();
                        i25 = i6;
                        function5 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        z8 = z6;
                        function6 = function4;
                        mVar4 = mVar3;
                        function7 = function2;
                        ndVar2 = ndVarR;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar6 = eVar2;
                        final int i313 = i25;
                        w3VarC.a(new Function2() { // from class: i1.xd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.i(f6, function1, eVar6, z8, function7, ndVar2, mVar4, i313, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 24576;
                function2 = function0;
                if ((196608 & i7) == 0) {
                    if ((i9 & 32) == 0) {
                        ndVarR = ndVar;
                        if (mVarA.changed(ndVarR)) {
                        }
                        i10 |= i31;
                    } else {
                        ndVarR = ndVar;
                    }
                    i10 |= i31;
                } else {
                    ndVarR = ndVar;
                }
                i15 = i9 & 64;
                if (i15 != 0) {
                    i10 |= 1572864;
                    mVar3 = mVar;
                } else {
                    mVar3 = mVar;
                    if ((i7 & 1572864) == 0) {
                        if (mVarA.changed(mVar3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i10 |= i16;
                    }
                }
                i17 = i9 & 128;
                if (i17 != 0) {
                    i10 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.w(i6)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i10 |= i18;
                }
                i19 = i9 & 256;
                if (i19 != 0) {
                    if ((i7 & 100663296) == 0) {
                        if (mVarA.P(function3)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i10 |= i20;
                    }
                    i21 = i9 & 512;
                    if (i21 != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (mVarA.P(function4)) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i10 |= i22;
                        }
                        if ((i8 & 6) == 0) {
                            i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                        } else {
                            i23 = i8;
                        }
                        i24 = i10;
                        if ((i10 & 306783379) == 306783378) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (mVarA.e(z7, i24 & 1)) {
                            mVarA.Q();
                            if ((i7 & 1) != 0) {
                                if (i30 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z6 = true;
                                }
                                if (i13 != 0) {
                                    function2 = null;
                                }
                                if ((i9 & 32) != 0) {
                                    i26 = i24 & (-458753);
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                } else {
                                    i26 = i24;
                                }
                                if (i15 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i17 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i6;
                                }
                                if (i19 != 0) {
                                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                                } else {
                                    function3E = function3;
                                }
                                if (i21 != 0) {
                                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                                } else {
                                    function3E2 = function4;
                                }
                                if ((i9 & 1024) != 0) {
                                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                    i23 &= -15;
                                } else {
                                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                }
                                i28 = i26;
                                i29 = i23;
                                function8 = function3E2;
                                i25 = i27;
                            } else {
                                if (i30 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z6 = true;
                                }
                                if (i13 != 0) {
                                    function2 = null;
                                }
                                if ((i9 & 32) != 0) {
                                    i26 = i24 & (-458753);
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                } else {
                                    i26 = i24;
                                }
                                if (i15 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i17 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i6;
                                }
                                if (i19 != 0) {
                                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                                } else {
                                    function3E = function3;
                                }
                                if (i21 != 0) {
                                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                                } else {
                                    function3E2 = function4;
                                }
                                if ((i9 & 1024) != 0) {
                                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                    i23 &= -15;
                                } else {
                                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                }
                                i28 = i26;
                                i29 = i23;
                                function8 = function3E2;
                                i25 = i27;
                            }
                            mVarA.H();
                            Function3<? super he, ? super m, ? super Integer, Unit> function17 = function3E;
                            if (w.P()) {
                                w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                            }
                            if ((29360128 & i28) == 8388608) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                            objN2 = mVarA.N();
                            if (z10) {
                                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                                mVarA.G(objN2);
                            } else {
                                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                                mVarA.G(objN2);
                            }
                            he heVar5 = (he) objN2;
                            heVar5.H(function2);
                            heVar5.G(function1);
                            heVar5.P(f6);
                            int i314 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                            int i315 = i28 >> 9;
                            Function3<? super he, ? super m, ? super Integer, Unit> function18 = function8;
                            h(heVar5, eVar2, z6, null, mVar3, function17, function18, mVarA, i314 | (458752 & i315) | (i315 & 3670016), 8);
                            f0.m mVar9 = mVar3;
                            if (w.P()) {
                                w.X();
                            }
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            function5 = function17;
                            z8 = z6;
                            function6 = function18;
                            mVar4 = mVar9;
                            ndVar2 = ndVarR;
                            function7 = function2;
                        } else {
                            mVarA.n();
                            i25 = i6;
                            function5 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRange;
                            z8 = z6;
                            function6 = function4;
                            mVar4 = mVar3;
                            function7 = function2;
                            ndVar2 = ndVarR;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final androidx.compose.ui.e eVar7 = eVar2;
                            final int i316 = i25;
                            w3VarC.a(new Function2() { // from class: i1.xd
                                public final Object invoke(Object obj, Object obj2) {
                                    return de.i(f6, function1, eVar7, z8, function7, ndVar2, mVar4, i316, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 805306368;
                    if ((i8 & 6) == 0) {
                        i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                    } else {
                        i23 = i8;
                    }
                    i24 = i10;
                    if ((i10 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i24 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        }
                        mVarA.H();
                        Function3<? super he, ? super m, ? super Integer, Unit> function19 = function3E;
                        if (w.P()) {
                            w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                        }
                        if ((29360128 & i28) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                        objN2 = mVarA.N();
                        if (z10) {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        }
                        he heVar6 = (he) objN2;
                        heVar6.H(function2);
                        heVar6.G(function1);
                        heVar6.P(f6);
                        int i317 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                        int i318 = i28 >> 9;
                        Function3<? super he, ? super m, ? super Integer, Unit> function110 = function8;
                        h(heVar6, eVar2, z6, null, mVar3, function19, function110, mVarA, i317 | (458752 & i318) | (i318 & 3670016), 8);
                        f0.m mVar10 = mVar3;
                        if (w.P()) {
                            w.X();
                        }
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        function5 = function19;
                        z8 = z6;
                        function6 = function110;
                        mVar4 = mVar10;
                        ndVar2 = ndVarR;
                        function7 = function2;
                    } else {
                        mVarA.n();
                        i25 = i6;
                        function5 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        z8 = z6;
                        function6 = function4;
                        mVar4 = mVar3;
                        function7 = function2;
                        ndVar2 = ndVarR;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar8 = eVar2;
                        final int i319 = i25;
                        w3VarC.a(new Function2() { // from class: i1.xd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.i(f6, function1, eVar8, z8, function7, ndVar2, mVar4, i319, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 100663296;
                i21 = i9 & 512;
                if (i21 != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function4)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i10 |= i22;
                    }
                    if ((i8 & 6) == 0) {
                        i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                    } else {
                        i23 = i8;
                    }
                    i24 = i10;
                    if ((i10 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i24 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        }
                        mVarA.H();
                        Function3<? super he, ? super m, ? super Integer, Unit> function111 = function3E;
                        if (w.P()) {
                            w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                        }
                        if ((29360128 & i28) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                        objN2 = mVarA.N();
                        if (z10) {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        }
                        he heVar7 = (he) objN2;
                        heVar7.H(function2);
                        heVar7.G(function1);
                        heVar7.P(f6);
                        int i3110 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                        int i3111 = i28 >> 9;
                        Function3<? super he, ? super m, ? super Integer, Unit> function112 = function8;
                        h(heVar7, eVar2, z6, null, mVar3, function111, function112, mVarA, i3110 | (458752 & i3111) | (i3111 & 3670016), 8);
                        f0.m mVar11 = mVar3;
                        if (w.P()) {
                            w.X();
                        }
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        function5 = function111;
                        z8 = z6;
                        function6 = function112;
                        mVar4 = mVar11;
                        ndVar2 = ndVarR;
                        function7 = function2;
                    } else {
                        mVarA.n();
                        i25 = i6;
                        function5 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        z8 = z6;
                        function6 = function4;
                        mVar4 = mVar3;
                        function7 = function2;
                        ndVar2 = ndVarR;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar9 = eVar2;
                        final int i3112 = i25;
                        w3VarC.a(new Function2() { // from class: i1.xd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.i(f6, function1, eVar9, z8, function7, ndVar2, mVar4, i3112, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 805306368;
                if ((i8 & 6) == 0) {
                    i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                } else {
                    i23 = i8;
                }
                i24 = i10;
                if ((i10 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i24 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    }
                    mVarA.H();
                    Function3<? super he, ? super m, ? super Integer, Unit> function113 = function3E;
                    if (w.P()) {
                        w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                    }
                    if ((29360128 & i28) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                    objN2 = mVarA.N();
                    if (z10) {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    }
                    he heVar8 = (he) objN2;
                    heVar8.H(function2);
                    heVar8.G(function1);
                    heVar8.P(f6);
                    int i3113 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                    int i3114 = i28 >> 9;
                    Function3<? super he, ? super m, ? super Integer, Unit> function114 = function8;
                    h(heVar8, eVar2, z6, null, mVar3, function113, function114, mVarA, i3113 | (458752 & i3114) | (i3114 & 3670016), 8);
                    f0.m mVar12 = mVar3;
                    if (w.P()) {
                        w.X();
                    }
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    function5 = function113;
                    z8 = z6;
                    function6 = function114;
                    mVar4 = mVar12;
                    ndVar2 = ndVarR;
                    function7 = function2;
                } else {
                    mVarA.n();
                    i25 = i6;
                    function5 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    z8 = z6;
                    function6 = function4;
                    mVar4 = mVar3;
                    function7 = function2;
                    ndVar2 = ndVarR;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar10 = eVar2;
                    final int i3115 = i25;
                    w3VarC.a(new Function2() { // from class: i1.xd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.i(f6, function1, eVar10, z8, function7, ndVar2, mVar4, i3115, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 3072;
            z6 = z5;
            i13 = i9 & 16;
            if (i13 != 0) {
                if ((i7 & 24576) == 0) {
                    function2 = function0;
                    if (mVarA.P(function2)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i10 |= i14;
                }
                if ((196608 & i7) == 0) {
                    if ((i9 & 32) == 0) {
                        ndVarR = ndVar;
                        if (mVarA.changed(ndVarR)) {
                        }
                        i10 |= i31;
                    } else {
                        ndVarR = ndVar;
                    }
                    i10 |= i31;
                } else {
                    ndVarR = ndVar;
                }
                i15 = i9 & 64;
                if (i15 != 0) {
                    i10 |= 1572864;
                    mVar3 = mVar;
                } else {
                    mVar3 = mVar;
                    if ((i7 & 1572864) == 0) {
                        if (mVarA.changed(mVar3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i10 |= i16;
                    }
                }
                i17 = i9 & 128;
                if (i17 != 0) {
                    i10 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.w(i6)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i10 |= i18;
                }
                i19 = i9 & 256;
                if (i19 != 0) {
                    if ((i7 & 100663296) == 0) {
                        if (mVarA.P(function3)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i10 |= i20;
                    }
                    i21 = i9 & 512;
                    if (i21 != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (mVarA.P(function4)) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i10 |= i22;
                        }
                        if ((i8 & 6) == 0) {
                            i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                        } else {
                            i23 = i8;
                        }
                        i24 = i10;
                        if ((i10 & 306783379) == 306783378) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (mVarA.e(z7, i24 & 1)) {
                            mVarA.Q();
                            if ((i7 & 1) != 0) {
                                if (i30 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z6 = true;
                                }
                                if (i13 != 0) {
                                    function2 = null;
                                }
                                if ((i9 & 32) != 0) {
                                    i26 = i24 & (-458753);
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                } else {
                                    i26 = i24;
                                }
                                if (i15 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i17 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i6;
                                }
                                if (i19 != 0) {
                                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                                } else {
                                    function3E = function3;
                                }
                                if (i21 != 0) {
                                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                                } else {
                                    function3E2 = function4;
                                }
                                if ((i9 & 1024) != 0) {
                                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                    i23 &= -15;
                                } else {
                                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                }
                                i28 = i26;
                                i29 = i23;
                                function8 = function3E2;
                                i25 = i27;
                            } else {
                                if (i30 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z6 = true;
                                }
                                if (i13 != 0) {
                                    function2 = null;
                                }
                                if ((i9 & 32) != 0) {
                                    i26 = i24 & (-458753);
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                } else {
                                    i26 = i24;
                                }
                                if (i15 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i17 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i6;
                                }
                                if (i19 != 0) {
                                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                                } else {
                                    function3E = function3;
                                }
                                if (i21 != 0) {
                                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                                } else {
                                    function3E2 = function4;
                                }
                                if ((i9 & 1024) != 0) {
                                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                    i23 &= -15;
                                } else {
                                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                }
                                i28 = i26;
                                i29 = i23;
                                function8 = function3E2;
                                i25 = i27;
                            }
                            mVarA.H();
                            Function3<? super he, ? super m, ? super Integer, Unit> function115 = function3E;
                            if (w.P()) {
                                w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                            }
                            if ((29360128 & i28) == 8388608) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                            objN2 = mVarA.N();
                            if (z10) {
                                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                                mVarA.G(objN2);
                            } else {
                                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                                mVarA.G(objN2);
                            }
                            he heVar9 = (he) objN2;
                            heVar9.H(function2);
                            heVar9.G(function1);
                            heVar9.P(f6);
                            int i3116 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                            int i3117 = i28 >> 9;
                            Function3<? super he, ? super m, ? super Integer, Unit> function116 = function8;
                            h(heVar9, eVar2, z6, null, mVar3, function115, function116, mVarA, i3116 | (458752 & i3117) | (i3117 & 3670016), 8);
                            f0.m mVar13 = mVar3;
                            if (w.P()) {
                                w.X();
                            }
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            function5 = function115;
                            z8 = z6;
                            function6 = function116;
                            mVar4 = mVar13;
                            ndVar2 = ndVarR;
                            function7 = function2;
                        } else {
                            mVarA.n();
                            i25 = i6;
                            function5 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRange;
                            z8 = z6;
                            function6 = function4;
                            mVar4 = mVar3;
                            function7 = function2;
                            ndVar2 = ndVarR;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final androidx.compose.ui.e eVar11 = eVar2;
                            final int i3118 = i25;
                            w3VarC.a(new Function2() { // from class: i1.xd
                                public final Object invoke(Object obj, Object obj2) {
                                    return de.i(f6, function1, eVar11, z8, function7, ndVar2, mVar4, i3118, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 805306368;
                    if ((i8 & 6) == 0) {
                        i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                    } else {
                        i23 = i8;
                    }
                    i24 = i10;
                    if ((i10 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i24 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        }
                        mVarA.H();
                        Function3<? super he, ? super m, ? super Integer, Unit> function117 = function3E;
                        if (w.P()) {
                            w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                        }
                        if ((29360128 & i28) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                        objN2 = mVarA.N();
                        if (z10) {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        }
                        he heVar10 = (he) objN2;
                        heVar10.H(function2);
                        heVar10.G(function1);
                        heVar10.P(f6);
                        int i3119 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                        int i31110 = i28 >> 9;
                        Function3<? super he, ? super m, ? super Integer, Unit> function118 = function8;
                        h(heVar10, eVar2, z6, null, mVar3, function117, function118, mVarA, i3119 | (458752 & i31110) | (i31110 & 3670016), 8);
                        f0.m mVar14 = mVar3;
                        if (w.P()) {
                            w.X();
                        }
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        function5 = function117;
                        z8 = z6;
                        function6 = function118;
                        mVar4 = mVar14;
                        ndVar2 = ndVarR;
                        function7 = function2;
                    } else {
                        mVarA.n();
                        i25 = i6;
                        function5 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        z8 = z6;
                        function6 = function4;
                        mVar4 = mVar3;
                        function7 = function2;
                        ndVar2 = ndVarR;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar12 = eVar2;
                        final int i31111 = i25;
                        w3VarC.a(new Function2() { // from class: i1.xd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.i(f6, function1, eVar12, z8, function7, ndVar2, mVar4, i31111, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 100663296;
                i21 = i9 & 512;
                if (i21 != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function4)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i10 |= i22;
                    }
                    if ((i8 & 6) == 0) {
                        i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                    } else {
                        i23 = i8;
                    }
                    i24 = i10;
                    if ((i10 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i24 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        }
                        mVarA.H();
                        Function3<? super he, ? super m, ? super Integer, Unit> function119 = function3E;
                        if (w.P()) {
                            w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                        }
                        if ((29360128 & i28) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                        objN2 = mVarA.N();
                        if (z10) {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        }
                        he heVar11 = (he) objN2;
                        heVar11.H(function2);
                        heVar11.G(function1);
                        heVar11.P(f6);
                        int i31112 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                        int i31113 = i28 >> 9;
                        Function3<? super he, ? super m, ? super Integer, Unit> function1110 = function8;
                        h(heVar11, eVar2, z6, null, mVar3, function119, function1110, mVarA, i31112 | (458752 & i31113) | (i31113 & 3670016), 8);
                        f0.m mVar15 = mVar3;
                        if (w.P()) {
                            w.X();
                        }
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        function5 = function119;
                        z8 = z6;
                        function6 = function1110;
                        mVar4 = mVar15;
                        ndVar2 = ndVarR;
                        function7 = function2;
                    } else {
                        mVarA.n();
                        i25 = i6;
                        function5 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        z8 = z6;
                        function6 = function4;
                        mVar4 = mVar3;
                        function7 = function2;
                        ndVar2 = ndVarR;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar13 = eVar2;
                        final int i31114 = i25;
                        w3VarC.a(new Function2() { // from class: i1.xd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.i(f6, function1, eVar13, z8, function7, ndVar2, mVar4, i31114, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 805306368;
                if ((i8 & 6) == 0) {
                    i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                } else {
                    i23 = i8;
                }
                i24 = i10;
                if ((i10 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i24 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    }
                    mVarA.H();
                    Function3<? super he, ? super m, ? super Integer, Unit> function1111 = function3E;
                    if (w.P()) {
                        w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                    }
                    if ((29360128 & i28) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                    objN2 = mVarA.N();
                    if (z10) {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    }
                    he heVar12 = (he) objN2;
                    heVar12.H(function2);
                    heVar12.G(function1);
                    heVar12.P(f6);
                    int i31115 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                    int i31116 = i28 >> 9;
                    Function3<? super he, ? super m, ? super Integer, Unit> function1112 = function8;
                    h(heVar12, eVar2, z6, null, mVar3, function1111, function1112, mVarA, i31115 | (458752 & i31116) | (i31116 & 3670016), 8);
                    f0.m mVar16 = mVar3;
                    if (w.P()) {
                        w.X();
                    }
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    function5 = function1111;
                    z8 = z6;
                    function6 = function1112;
                    mVar4 = mVar16;
                    ndVar2 = ndVarR;
                    function7 = function2;
                } else {
                    mVarA.n();
                    i25 = i6;
                    function5 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    z8 = z6;
                    function6 = function4;
                    mVar4 = mVar3;
                    function7 = function2;
                    ndVar2 = ndVarR;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar14 = eVar2;
                    final int i31117 = i25;
                    w3VarC.a(new Function2() { // from class: i1.xd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.i(f6, function1, eVar14, z8, function7, ndVar2, mVar4, i31117, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 24576;
            function2 = function0;
            if ((196608 & i7) == 0) {
                if ((i9 & 32) == 0) {
                    ndVarR = ndVar;
                    if (mVarA.changed(ndVarR)) {
                    }
                    i10 |= i31;
                } else {
                    ndVarR = ndVar;
                }
                i10 |= i31;
            } else {
                ndVarR = ndVar;
            }
            i15 = i9 & 64;
            if (i15 != 0) {
                i10 |= 1572864;
                mVar3 = mVar;
            } else {
                mVar3 = mVar;
                if ((i7 & 1572864) == 0) {
                    if (mVarA.changed(mVar3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i10 |= i16;
                }
            }
            i17 = i9 & 128;
            if (i17 != 0) {
                i10 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (mVarA.w(i6)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i10 |= i18;
            }
            i19 = i9 & 256;
            if (i19 != 0) {
                if ((i7 & 100663296) == 0) {
                    if (mVarA.P(function3)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i10 |= i20;
                }
                i21 = i9 & 512;
                if (i21 != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function4)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i10 |= i22;
                    }
                    if ((i8 & 6) == 0) {
                        i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                    } else {
                        i23 = i8;
                    }
                    i24 = i10;
                    if ((i10 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i24 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        }
                        mVarA.H();
                        Function3<? super he, ? super m, ? super Integer, Unit> function1113 = function3E;
                        if (w.P()) {
                            w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                        }
                        if ((29360128 & i28) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                        objN2 = mVarA.N();
                        if (z10) {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        }
                        he heVar13 = (he) objN2;
                        heVar13.H(function2);
                        heVar13.G(function1);
                        heVar13.P(f6);
                        int i31118 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                        int i31119 = i28 >> 9;
                        Function3<? super he, ? super m, ? super Integer, Unit> function1114 = function8;
                        h(heVar13, eVar2, z6, null, mVar3, function1113, function1114, mVarA, i31118 | (458752 & i31119) | (i31119 & 3670016), 8);
                        f0.m mVar17 = mVar3;
                        if (w.P()) {
                            w.X();
                        }
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        function5 = function1113;
                        z8 = z6;
                        function6 = function1114;
                        mVar4 = mVar17;
                        ndVar2 = ndVarR;
                        function7 = function2;
                    } else {
                        mVarA.n();
                        i25 = i6;
                        function5 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        z8 = z6;
                        function6 = function4;
                        mVar4 = mVar3;
                        function7 = function2;
                        ndVar2 = ndVarR;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar15 = eVar2;
                        final int i311110 = i25;
                        w3VarC.a(new Function2() { // from class: i1.xd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.i(f6, function1, eVar15, z8, function7, ndVar2, mVar4, i311110, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 805306368;
                if ((i8 & 6) == 0) {
                    i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                } else {
                    i23 = i8;
                }
                i24 = i10;
                if ((i10 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i24 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    }
                    mVarA.H();
                    Function3<? super he, ? super m, ? super Integer, Unit> function1115 = function3E;
                    if (w.P()) {
                        w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                    }
                    if ((29360128 & i28) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                    objN2 = mVarA.N();
                    if (z10) {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    }
                    he heVar14 = (he) objN2;
                    heVar14.H(function2);
                    heVar14.G(function1);
                    heVar14.P(f6);
                    int i311111 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                    int i311112 = i28 >> 9;
                    Function3<? super he, ? super m, ? super Integer, Unit> function1116 = function8;
                    h(heVar14, eVar2, z6, null, mVar3, function1115, function1116, mVarA, i311111 | (458752 & i311112) | (i311112 & 3670016), 8);
                    f0.m mVar18 = mVar3;
                    if (w.P()) {
                        w.X();
                    }
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    function5 = function1115;
                    z8 = z6;
                    function6 = function1116;
                    mVar4 = mVar18;
                    ndVar2 = ndVarR;
                    function7 = function2;
                } else {
                    mVarA.n();
                    i25 = i6;
                    function5 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    z8 = z6;
                    function6 = function4;
                    mVar4 = mVar3;
                    function7 = function2;
                    ndVar2 = ndVarR;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar16 = eVar2;
                    final int i311113 = i25;
                    w3VarC.a(new Function2() { // from class: i1.xd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.i(f6, function1, eVar16, z8, function7, ndVar2, mVar4, i311113, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 100663296;
            i21 = i9 & 512;
            if (i21 != 0) {
                if ((i7 & 805306368) == 0) {
                    if (mVarA.P(function4)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i10 |= i22;
                }
                if ((i8 & 6) == 0) {
                    i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                } else {
                    i23 = i8;
                }
                i24 = i10;
                if ((i10 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i24 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    }
                    mVarA.H();
                    Function3<? super he, ? super m, ? super Integer, Unit> function1117 = function3E;
                    if (w.P()) {
                        w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                    }
                    if ((29360128 & i28) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                    objN2 = mVarA.N();
                    if (z10) {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    }
                    he heVar15 = (he) objN2;
                    heVar15.H(function2);
                    heVar15.G(function1);
                    heVar15.P(f6);
                    int i311114 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                    int i311115 = i28 >> 9;
                    Function3<? super he, ? super m, ? super Integer, Unit> function1118 = function8;
                    h(heVar15, eVar2, z6, null, mVar3, function1117, function1118, mVarA, i311114 | (458752 & i311115) | (i311115 & 3670016), 8);
                    f0.m mVar19 = mVar3;
                    if (w.P()) {
                        w.X();
                    }
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    function5 = function1117;
                    z8 = z6;
                    function6 = function1118;
                    mVar4 = mVar19;
                    ndVar2 = ndVarR;
                    function7 = function2;
                } else {
                    mVarA.n();
                    i25 = i6;
                    function5 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    z8 = z6;
                    function6 = function4;
                    mVar4 = mVar3;
                    function7 = function2;
                    ndVar2 = ndVarR;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar17 = eVar2;
                    final int i311116 = i25;
                    w3VarC.a(new Function2() { // from class: i1.xd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.i(f6, function1, eVar17, z8, function7, ndVar2, mVar4, i311116, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 805306368;
            if ((i8 & 6) == 0) {
                i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
            } else {
                i23 = i8;
            }
            i24 = i10;
            if ((i10 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i24 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        function2 = null;
                    }
                    if ((i9 & 32) != 0) {
                        i26 = i24 & (-458753);
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    } else {
                        i26 = i24;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i17 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i6;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i21 != 0) {
                        function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                    } else {
                        function3E2 = function4;
                    }
                    if ((i9 & 1024) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i23 &= -15;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    }
                    i28 = i26;
                    i29 = i23;
                    function8 = function3E2;
                    i25 = i27;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        function2 = null;
                    }
                    if ((i9 & 32) != 0) {
                        i26 = i24 & (-458753);
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    } else {
                        i26 = i24;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i17 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i6;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i21 != 0) {
                        function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                    } else {
                        function3E2 = function4;
                    }
                    if ((i9 & 1024) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i23 &= -15;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    }
                    i28 = i26;
                    i29 = i23;
                    function8 = function3E2;
                    i25 = i27;
                }
                mVarA.H();
                Function3<? super he, ? super m, ? super Integer, Unit> function1119 = function3E;
                if (w.P()) {
                    w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                }
                if ((29360128 & i28) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                objN2 = mVarA.N();
                if (z10) {
                    objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                    mVarA.G(objN2);
                } else {
                    objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                    mVarA.G(objN2);
                }
                he heVar16 = (he) objN2;
                heVar16.H(function2);
                heVar16.G(function1);
                heVar16.P(f6);
                int i311117 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                int i311118 = i28 >> 9;
                Function3<? super he, ? super m, ? super Integer, Unit> function11110 = function8;
                h(heVar16, eVar2, z6, null, mVar3, function1119, function11110, mVarA, i311117 | (458752 & i311118) | (i311118 & 3670016), 8);
                f0.m mVar110 = mVar3;
                if (w.P()) {
                    w.X();
                }
                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                function5 = function1119;
                z8 = z6;
                function6 = function11110;
                mVar4 = mVar110;
                ndVar2 = ndVarR;
                function7 = function2;
            } else {
                mVarA.n();
                i25 = i6;
                function5 = function3;
                closedFloatingPointRange2 = closedFloatingPointRange;
                z8 = z6;
                function6 = function4;
                mVar4 = mVar3;
                function7 = function2;
                ndVar2 = ndVarR;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar18 = eVar2;
                final int i311119 = i25;
                w3VarC.a(new Function2() { // from class: i1.xd
                    public final Object invoke(Object obj, Object obj2) {
                        return de.i(f6, function1, eVar18, z8, function7, ndVar2, mVar4, i311119, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 384;
        eVar2 = eVar;
        i11 = i9 & 8;
        if (i11 != 0) {
            if ((i7 & 3072) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i10 |= i12;
            }
            i13 = i9 & 16;
            if (i13 != 0) {
                if ((i7 & 24576) == 0) {
                    function2 = function0;
                    if (mVarA.P(function2)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i10 |= i14;
                }
                if ((196608 & i7) == 0) {
                    if ((i9 & 32) == 0) {
                        ndVarR = ndVar;
                        if (mVarA.changed(ndVarR)) {
                        }
                        i10 |= i31;
                    } else {
                        ndVarR = ndVar;
                    }
                    i10 |= i31;
                } else {
                    ndVarR = ndVar;
                }
                i15 = i9 & 64;
                if (i15 != 0) {
                    i10 |= 1572864;
                    mVar3 = mVar;
                } else {
                    mVar3 = mVar;
                    if ((i7 & 1572864) == 0) {
                        if (mVarA.changed(mVar3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i10 |= i16;
                    }
                }
                i17 = i9 & 128;
                if (i17 != 0) {
                    i10 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.w(i6)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i10 |= i18;
                }
                i19 = i9 & 256;
                if (i19 != 0) {
                    if ((i7 & 100663296) == 0) {
                        if (mVarA.P(function3)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i10 |= i20;
                    }
                    i21 = i9 & 512;
                    if (i21 != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (mVarA.P(function4)) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i10 |= i22;
                        }
                        if ((i8 & 6) == 0) {
                            i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                        } else {
                            i23 = i8;
                        }
                        i24 = i10;
                        if ((i10 & 306783379) == 306783378) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (mVarA.e(z7, i24 & 1)) {
                            mVarA.Q();
                            if ((i7 & 1) != 0) {
                                if (i30 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z6 = true;
                                }
                                if (i13 != 0) {
                                    function2 = null;
                                }
                                if ((i9 & 32) != 0) {
                                    i26 = i24 & (-458753);
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                } else {
                                    i26 = i24;
                                }
                                if (i15 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i17 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i6;
                                }
                                if (i19 != 0) {
                                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                                } else {
                                    function3E = function3;
                                }
                                if (i21 != 0) {
                                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                                } else {
                                    function3E2 = function4;
                                }
                                if ((i9 & 1024) != 0) {
                                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                    i23 &= -15;
                                } else {
                                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                }
                                i28 = i26;
                                i29 = i23;
                                function8 = function3E2;
                                i25 = i27;
                            } else {
                                if (i30 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z6 = true;
                                }
                                if (i13 != 0) {
                                    function2 = null;
                                }
                                if ((i9 & 32) != 0) {
                                    i26 = i24 & (-458753);
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                } else {
                                    i26 = i24;
                                }
                                if (i15 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i17 != 0) {
                                    i27 = 0;
                                } else {
                                    i27 = i6;
                                }
                                if (i19 != 0) {
                                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                                } else {
                                    function3E = function3;
                                }
                                if (i21 != 0) {
                                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                                } else {
                                    function3E2 = function4;
                                }
                                if ((i9 & 1024) != 0) {
                                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                    i23 &= -15;
                                } else {
                                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                                }
                                i28 = i26;
                                i29 = i23;
                                function8 = function3E2;
                                i25 = i27;
                            }
                            mVarA.H();
                            Function3<? super he, ? super m, ? super Integer, Unit> function11111 = function3E;
                            if (w.P()) {
                                w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                            }
                            if ((29360128 & i28) == 8388608) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                            objN2 = mVarA.N();
                            if (z10) {
                                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                                mVarA.G(objN2);
                            } else {
                                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                                mVarA.G(objN2);
                            }
                            he heVar17 = (he) objN2;
                            heVar17.H(function2);
                            heVar17.G(function1);
                            heVar17.P(f6);
                            int i3111110 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                            int i3111111 = i28 >> 9;
                            Function3<? super he, ? super m, ? super Integer, Unit> function11112 = function8;
                            h(heVar17, eVar2, z6, null, mVar3, function11111, function11112, mVarA, i3111110 | (458752 & i3111111) | (i3111111 & 3670016), 8);
                            f0.m mVar111 = mVar3;
                            if (w.P()) {
                                w.X();
                            }
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            function5 = function11111;
                            z8 = z6;
                            function6 = function11112;
                            mVar4 = mVar111;
                            ndVar2 = ndVarR;
                            function7 = function2;
                        } else {
                            mVarA.n();
                            i25 = i6;
                            function5 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRange;
                            z8 = z6;
                            function6 = function4;
                            mVar4 = mVar3;
                            function7 = function2;
                            ndVar2 = ndVarR;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            final androidx.compose.ui.e eVar19 = eVar2;
                            final int i3111112 = i25;
                            w3VarC.a(new Function2() { // from class: i1.xd
                                public final Object invoke(Object obj, Object obj2) {
                                    return de.i(f6, function1, eVar19, z8, function7, ndVar2, mVar4, i3111112, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 805306368;
                    if ((i8 & 6) == 0) {
                        i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                    } else {
                        i23 = i8;
                    }
                    i24 = i10;
                    if ((i10 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i24 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        }
                        mVarA.H();
                        Function3<? super he, ? super m, ? super Integer, Unit> function11113 = function3E;
                        if (w.P()) {
                            w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                        }
                        if ((29360128 & i28) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                        objN2 = mVarA.N();
                        if (z10) {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        }
                        he heVar18 = (he) objN2;
                        heVar18.H(function2);
                        heVar18.G(function1);
                        heVar18.P(f6);
                        int i3111113 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                        int i3111114 = i28 >> 9;
                        Function3<? super he, ? super m, ? super Integer, Unit> function11114 = function8;
                        h(heVar18, eVar2, z6, null, mVar3, function11113, function11114, mVarA, i3111113 | (458752 & i3111114) | (i3111114 & 3670016), 8);
                        f0.m mVar112 = mVar3;
                        if (w.P()) {
                            w.X();
                        }
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        function5 = function11113;
                        z8 = z6;
                        function6 = function11114;
                        mVar4 = mVar112;
                        ndVar2 = ndVarR;
                        function7 = function2;
                    } else {
                        mVarA.n();
                        i25 = i6;
                        function5 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        z8 = z6;
                        function6 = function4;
                        mVar4 = mVar3;
                        function7 = function2;
                        ndVar2 = ndVarR;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar110 = eVar2;
                        final int i3111115 = i25;
                        w3VarC.a(new Function2() { // from class: i1.xd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.i(f6, function1, eVar110, z8, function7, ndVar2, mVar4, i3111115, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 100663296;
                i21 = i9 & 512;
                if (i21 != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function4)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i10 |= i22;
                    }
                    if ((i8 & 6) == 0) {
                        i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                    } else {
                        i23 = i8;
                    }
                    i24 = i10;
                    if ((i10 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i24 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        }
                        mVarA.H();
                        Function3<? super he, ? super m, ? super Integer, Unit> function11115 = function3E;
                        if (w.P()) {
                            w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                        }
                        if ((29360128 & i28) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                        objN2 = mVarA.N();
                        if (z10) {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        }
                        he heVar19 = (he) objN2;
                        heVar19.H(function2);
                        heVar19.G(function1);
                        heVar19.P(f6);
                        int i3111116 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                        int i3111117 = i28 >> 9;
                        Function3<? super he, ? super m, ? super Integer, Unit> function11116 = function8;
                        h(heVar19, eVar2, z6, null, mVar3, function11115, function11116, mVarA, i3111116 | (458752 & i3111117) | (i3111117 & 3670016), 8);
                        f0.m mVar113 = mVar3;
                        if (w.P()) {
                            w.X();
                        }
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        function5 = function11115;
                        z8 = z6;
                        function6 = function11116;
                        mVar4 = mVar113;
                        ndVar2 = ndVarR;
                        function7 = function2;
                    } else {
                        mVarA.n();
                        i25 = i6;
                        function5 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        z8 = z6;
                        function6 = function4;
                        mVar4 = mVar3;
                        function7 = function2;
                        ndVar2 = ndVarR;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar111 = eVar2;
                        final int i3111118 = i25;
                        w3VarC.a(new Function2() { // from class: i1.xd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.i(f6, function1, eVar111, z8, function7, ndVar2, mVar4, i3111118, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 805306368;
                if ((i8 & 6) == 0) {
                    i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                } else {
                    i23 = i8;
                }
                i24 = i10;
                if ((i10 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i24 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    }
                    mVarA.H();
                    Function3<? super he, ? super m, ? super Integer, Unit> function11117 = function3E;
                    if (w.P()) {
                        w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                    }
                    if ((29360128 & i28) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                    objN2 = mVarA.N();
                    if (z10) {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    }
                    he heVar110 = (he) objN2;
                    heVar110.H(function2);
                    heVar110.G(function1);
                    heVar110.P(f6);
                    int i3111119 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                    int i31111110 = i28 >> 9;
                    Function3<? super he, ? super m, ? super Integer, Unit> function11118 = function8;
                    h(heVar110, eVar2, z6, null, mVar3, function11117, function11118, mVarA, i3111119 | (458752 & i31111110) | (i31111110 & 3670016), 8);
                    f0.m mVar114 = mVar3;
                    if (w.P()) {
                        w.X();
                    }
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    function5 = function11117;
                    z8 = z6;
                    function6 = function11118;
                    mVar4 = mVar114;
                    ndVar2 = ndVarR;
                    function7 = function2;
                } else {
                    mVarA.n();
                    i25 = i6;
                    function5 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    z8 = z6;
                    function6 = function4;
                    mVar4 = mVar3;
                    function7 = function2;
                    ndVar2 = ndVarR;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar112 = eVar2;
                    final int i31111111 = i25;
                    w3VarC.a(new Function2() { // from class: i1.xd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.i(f6, function1, eVar112, z8, function7, ndVar2, mVar4, i31111111, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 24576;
            function2 = function0;
            if ((196608 & i7) == 0) {
                if ((i9 & 32) == 0) {
                    ndVarR = ndVar;
                    if (mVarA.changed(ndVarR)) {
                    }
                    i10 |= i31;
                } else {
                    ndVarR = ndVar;
                }
                i10 |= i31;
            } else {
                ndVarR = ndVar;
            }
            i15 = i9 & 64;
            if (i15 != 0) {
                i10 |= 1572864;
                mVar3 = mVar;
            } else {
                mVar3 = mVar;
                if ((i7 & 1572864) == 0) {
                    if (mVarA.changed(mVar3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i10 |= i16;
                }
            }
            i17 = i9 & 128;
            if (i17 != 0) {
                i10 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (mVarA.w(i6)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i10 |= i18;
            }
            i19 = i9 & 256;
            if (i19 != 0) {
                if ((i7 & 100663296) == 0) {
                    if (mVarA.P(function3)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i10 |= i20;
                }
                i21 = i9 & 512;
                if (i21 != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function4)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i10 |= i22;
                    }
                    if ((i8 & 6) == 0) {
                        i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                    } else {
                        i23 = i8;
                    }
                    i24 = i10;
                    if ((i10 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i24 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        }
                        mVarA.H();
                        Function3<? super he, ? super m, ? super Integer, Unit> function11119 = function3E;
                        if (w.P()) {
                            w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                        }
                        if ((29360128 & i28) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                        objN2 = mVarA.N();
                        if (z10) {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        }
                        he heVar111 = (he) objN2;
                        heVar111.H(function2);
                        heVar111.G(function1);
                        heVar111.P(f6);
                        int i31111112 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                        int i31111113 = i28 >> 9;
                        Function3<? super he, ? super m, ? super Integer, Unit> function111110 = function8;
                        h(heVar111, eVar2, z6, null, mVar3, function11119, function111110, mVarA, i31111112 | (458752 & i31111113) | (i31111113 & 3670016), 8);
                        f0.m mVar115 = mVar3;
                        if (w.P()) {
                            w.X();
                        }
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        function5 = function11119;
                        z8 = z6;
                        function6 = function111110;
                        mVar4 = mVar115;
                        ndVar2 = ndVarR;
                        function7 = function2;
                    } else {
                        mVarA.n();
                        i25 = i6;
                        function5 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        z8 = z6;
                        function6 = function4;
                        mVar4 = mVar3;
                        function7 = function2;
                        ndVar2 = ndVarR;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar113 = eVar2;
                        final int i31111114 = i25;
                        w3VarC.a(new Function2() { // from class: i1.xd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.i(f6, function1, eVar113, z8, function7, ndVar2, mVar4, i31111114, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 805306368;
                if ((i8 & 6) == 0) {
                    i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                } else {
                    i23 = i8;
                }
                i24 = i10;
                if ((i10 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i24 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    }
                    mVarA.H();
                    Function3<? super he, ? super m, ? super Integer, Unit> function111111 = function3E;
                    if (w.P()) {
                        w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                    }
                    if ((29360128 & i28) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                    objN2 = mVarA.N();
                    if (z10) {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    }
                    he heVar112 = (he) objN2;
                    heVar112.H(function2);
                    heVar112.G(function1);
                    heVar112.P(f6);
                    int i31111115 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                    int i31111116 = i28 >> 9;
                    Function3<? super he, ? super m, ? super Integer, Unit> function111112 = function8;
                    h(heVar112, eVar2, z6, null, mVar3, function111111, function111112, mVarA, i31111115 | (458752 & i31111116) | (i31111116 & 3670016), 8);
                    f0.m mVar116 = mVar3;
                    if (w.P()) {
                        w.X();
                    }
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    function5 = function111111;
                    z8 = z6;
                    function6 = function111112;
                    mVar4 = mVar116;
                    ndVar2 = ndVarR;
                    function7 = function2;
                } else {
                    mVarA.n();
                    i25 = i6;
                    function5 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    z8 = z6;
                    function6 = function4;
                    mVar4 = mVar3;
                    function7 = function2;
                    ndVar2 = ndVarR;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar114 = eVar2;
                    final int i31111117 = i25;
                    w3VarC.a(new Function2() { // from class: i1.xd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.i(f6, function1, eVar114, z8, function7, ndVar2, mVar4, i31111117, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 100663296;
            i21 = i9 & 512;
            if (i21 != 0) {
                if ((i7 & 805306368) == 0) {
                    if (mVarA.P(function4)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i10 |= i22;
                }
                if ((i8 & 6) == 0) {
                    i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                } else {
                    i23 = i8;
                }
                i24 = i10;
                if ((i10 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i24 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    }
                    mVarA.H();
                    Function3<? super he, ? super m, ? super Integer, Unit> function111113 = function3E;
                    if (w.P()) {
                        w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                    }
                    if ((29360128 & i28) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                    objN2 = mVarA.N();
                    if (z10) {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    }
                    he heVar113 = (he) objN2;
                    heVar113.H(function2);
                    heVar113.G(function1);
                    heVar113.P(f6);
                    int i31111118 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                    int i31111119 = i28 >> 9;
                    Function3<? super he, ? super m, ? super Integer, Unit> function111114 = function8;
                    h(heVar113, eVar2, z6, null, mVar3, function111113, function111114, mVarA, i31111118 | (458752 & i31111119) | (i31111119 & 3670016), 8);
                    f0.m mVar117 = mVar3;
                    if (w.P()) {
                        w.X();
                    }
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    function5 = function111113;
                    z8 = z6;
                    function6 = function111114;
                    mVar4 = mVar117;
                    ndVar2 = ndVarR;
                    function7 = function2;
                } else {
                    mVarA.n();
                    i25 = i6;
                    function5 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    z8 = z6;
                    function6 = function4;
                    mVar4 = mVar3;
                    function7 = function2;
                    ndVar2 = ndVarR;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar115 = eVar2;
                    final int i311111110 = i25;
                    w3VarC.a(new Function2() { // from class: i1.xd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.i(f6, function1, eVar115, z8, function7, ndVar2, mVar4, i311111110, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 805306368;
            if ((i8 & 6) == 0) {
                i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
            } else {
                i23 = i8;
            }
            i24 = i10;
            if ((i10 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i24 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        function2 = null;
                    }
                    if ((i9 & 32) != 0) {
                        i26 = i24 & (-458753);
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    } else {
                        i26 = i24;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i17 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i6;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i21 != 0) {
                        function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                    } else {
                        function3E2 = function4;
                    }
                    if ((i9 & 1024) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i23 &= -15;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    }
                    i28 = i26;
                    i29 = i23;
                    function8 = function3E2;
                    i25 = i27;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        function2 = null;
                    }
                    if ((i9 & 32) != 0) {
                        i26 = i24 & (-458753);
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    } else {
                        i26 = i24;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i17 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i6;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i21 != 0) {
                        function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                    } else {
                        function3E2 = function4;
                    }
                    if ((i9 & 1024) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i23 &= -15;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    }
                    i28 = i26;
                    i29 = i23;
                    function8 = function3E2;
                    i25 = i27;
                }
                mVarA.H();
                Function3<? super he, ? super m, ? super Integer, Unit> function111115 = function3E;
                if (w.P()) {
                    w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                }
                if ((29360128 & i28) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                objN2 = mVarA.N();
                if (z10) {
                    objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                    mVarA.G(objN2);
                } else {
                    objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                    mVarA.G(objN2);
                }
                he heVar114 = (he) objN2;
                heVar114.H(function2);
                heVar114.G(function1);
                heVar114.P(f6);
                int i311111111 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                int i311111112 = i28 >> 9;
                Function3<? super he, ? super m, ? super Integer, Unit> function111116 = function8;
                h(heVar114, eVar2, z6, null, mVar3, function111115, function111116, mVarA, i311111111 | (458752 & i311111112) | (i311111112 & 3670016), 8);
                f0.m mVar118 = mVar3;
                if (w.P()) {
                    w.X();
                }
                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                function5 = function111115;
                z8 = z6;
                function6 = function111116;
                mVar4 = mVar118;
                ndVar2 = ndVarR;
                function7 = function2;
            } else {
                mVarA.n();
                i25 = i6;
                function5 = function3;
                closedFloatingPointRange2 = closedFloatingPointRange;
                z8 = z6;
                function6 = function4;
                mVar4 = mVar3;
                function7 = function2;
                ndVar2 = ndVarR;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar116 = eVar2;
                final int i311111113 = i25;
                w3VarC.a(new Function2() { // from class: i1.xd
                    public final Object invoke(Object obj, Object obj2) {
                        return de.i(f6, function1, eVar116, z8, function7, ndVar2, mVar4, i311111113, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 3072;
        z6 = z5;
        i13 = i9 & 16;
        if (i13 != 0) {
            if ((i7 & 24576) == 0) {
                function2 = function0;
                if (mVarA.P(function2)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i10 |= i14;
            }
            if ((196608 & i7) == 0) {
                if ((i9 & 32) == 0) {
                    ndVarR = ndVar;
                    if (mVarA.changed(ndVarR)) {
                    }
                    i10 |= i31;
                } else {
                    ndVarR = ndVar;
                }
                i10 |= i31;
            } else {
                ndVarR = ndVar;
            }
            i15 = i9 & 64;
            if (i15 != 0) {
                i10 |= 1572864;
                mVar3 = mVar;
            } else {
                mVar3 = mVar;
                if ((i7 & 1572864) == 0) {
                    if (mVarA.changed(mVar3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i10 |= i16;
                }
            }
            i17 = i9 & 128;
            if (i17 != 0) {
                i10 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (mVarA.w(i6)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i10 |= i18;
            }
            i19 = i9 & 256;
            if (i19 != 0) {
                if ((i7 & 100663296) == 0) {
                    if (mVarA.P(function3)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i10 |= i20;
                }
                i21 = i9 & 512;
                if (i21 != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function4)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i10 |= i22;
                    }
                    if ((i8 & 6) == 0) {
                        i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                    } else {
                        i23 = i8;
                    }
                    i24 = i10;
                    if ((i10 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i24 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z6 = true;
                            }
                            if (i13 != 0) {
                                function2 = null;
                            }
                            if ((i9 & 32) != 0) {
                                i26 = i24 & (-458753);
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            } else {
                                i26 = i24;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i17 != 0) {
                                i27 = 0;
                            } else {
                                i27 = i6;
                            }
                            if (i19 != 0) {
                                function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                            } else {
                                function3E = function3;
                            }
                            if (i21 != 0) {
                                function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                            } else {
                                function3E2 = function4;
                            }
                            if ((i9 & 1024) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i23 &= -15;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            }
                            i28 = i26;
                            i29 = i23;
                            function8 = function3E2;
                            i25 = i27;
                        }
                        mVarA.H();
                        Function3<? super he, ? super m, ? super Integer, Unit> function111117 = function3E;
                        if (w.P()) {
                            w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                        }
                        if ((29360128 & i28) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                        objN2 = mVarA.N();
                        if (z10) {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                            mVarA.G(objN2);
                        }
                        he heVar115 = (he) objN2;
                        heVar115.H(function2);
                        heVar115.G(function1);
                        heVar115.P(f6);
                        int i311111114 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                        int i311111115 = i28 >> 9;
                        Function3<? super he, ? super m, ? super Integer, Unit> function111118 = function8;
                        h(heVar115, eVar2, z6, null, mVar3, function111117, function111118, mVarA, i311111114 | (458752 & i311111115) | (i311111115 & 3670016), 8);
                        f0.m mVar119 = mVar3;
                        if (w.P()) {
                            w.X();
                        }
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        function5 = function111117;
                        z8 = z6;
                        function6 = function111118;
                        mVar4 = mVar119;
                        ndVar2 = ndVarR;
                        function7 = function2;
                    } else {
                        mVarA.n();
                        i25 = i6;
                        function5 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        z8 = z6;
                        function6 = function4;
                        mVar4 = mVar3;
                        function7 = function2;
                        ndVar2 = ndVarR;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar117 = eVar2;
                        final int i311111116 = i25;
                        w3VarC.a(new Function2() { // from class: i1.xd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.i(f6, function1, eVar117, z8, function7, ndVar2, mVar4, i311111116, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 805306368;
                if ((i8 & 6) == 0) {
                    i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                } else {
                    i23 = i8;
                }
                i24 = i10;
                if ((i10 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i24 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    }
                    mVarA.H();
                    Function3<? super he, ? super m, ? super Integer, Unit> function111119 = function3E;
                    if (w.P()) {
                        w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                    }
                    if ((29360128 & i28) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                    objN2 = mVarA.N();
                    if (z10) {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    }
                    he heVar116 = (he) objN2;
                    heVar116.H(function2);
                    heVar116.G(function1);
                    heVar116.P(f6);
                    int i311111117 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                    int i311111118 = i28 >> 9;
                    Function3<? super he, ? super m, ? super Integer, Unit> function1111110 = function8;
                    h(heVar116, eVar2, z6, null, mVar3, function111119, function1111110, mVarA, i311111117 | (458752 & i311111118) | (i311111118 & 3670016), 8);
                    f0.m mVar1110 = mVar3;
                    if (w.P()) {
                        w.X();
                    }
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    function5 = function111119;
                    z8 = z6;
                    function6 = function1111110;
                    mVar4 = mVar1110;
                    ndVar2 = ndVarR;
                    function7 = function2;
                } else {
                    mVarA.n();
                    i25 = i6;
                    function5 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    z8 = z6;
                    function6 = function4;
                    mVar4 = mVar3;
                    function7 = function2;
                    ndVar2 = ndVarR;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar118 = eVar2;
                    final int i311111119 = i25;
                    w3VarC.a(new Function2() { // from class: i1.xd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.i(f6, function1, eVar118, z8, function7, ndVar2, mVar4, i311111119, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 100663296;
            i21 = i9 & 512;
            if (i21 != 0) {
                if ((i7 & 805306368) == 0) {
                    if (mVarA.P(function4)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i10 |= i22;
                }
                if ((i8 & 6) == 0) {
                    i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                } else {
                    i23 = i8;
                }
                i24 = i10;
                if ((i10 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i24 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    }
                    mVarA.H();
                    Function3<? super he, ? super m, ? super Integer, Unit> function1111111 = function3E;
                    if (w.P()) {
                        w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                    }
                    if ((29360128 & i28) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                    objN2 = mVarA.N();
                    if (z10) {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    }
                    he heVar117 = (he) objN2;
                    heVar117.H(function2);
                    heVar117.G(function1);
                    heVar117.P(f6);
                    int i3111111110 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                    int i3111111111 = i28 >> 9;
                    Function3<? super he, ? super m, ? super Integer, Unit> function1111112 = function8;
                    h(heVar117, eVar2, z6, null, mVar3, function1111111, function1111112, mVarA, i3111111110 | (458752 & i3111111111) | (i3111111111 & 3670016), 8);
                    f0.m mVar1111 = mVar3;
                    if (w.P()) {
                        w.X();
                    }
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    function5 = function1111111;
                    z8 = z6;
                    function6 = function1111112;
                    mVar4 = mVar1111;
                    ndVar2 = ndVarR;
                    function7 = function2;
                } else {
                    mVarA.n();
                    i25 = i6;
                    function5 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    z8 = z6;
                    function6 = function4;
                    mVar4 = mVar3;
                    function7 = function2;
                    ndVar2 = ndVarR;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar119 = eVar2;
                    final int i3111111112 = i25;
                    w3VarC.a(new Function2() { // from class: i1.xd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.i(f6, function1, eVar119, z8, function7, ndVar2, mVar4, i3111111112, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 805306368;
            if ((i8 & 6) == 0) {
                i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
            } else {
                i23 = i8;
            }
            i24 = i10;
            if ((i10 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i24 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        function2 = null;
                    }
                    if ((i9 & 32) != 0) {
                        i26 = i24 & (-458753);
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    } else {
                        i26 = i24;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i17 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i6;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i21 != 0) {
                        function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                    } else {
                        function3E2 = function4;
                    }
                    if ((i9 & 1024) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i23 &= -15;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    }
                    i28 = i26;
                    i29 = i23;
                    function8 = function3E2;
                    i25 = i27;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        function2 = null;
                    }
                    if ((i9 & 32) != 0) {
                        i26 = i24 & (-458753);
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    } else {
                        i26 = i24;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i17 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i6;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i21 != 0) {
                        function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                    } else {
                        function3E2 = function4;
                    }
                    if ((i9 & 1024) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i23 &= -15;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    }
                    i28 = i26;
                    i29 = i23;
                    function8 = function3E2;
                    i25 = i27;
                }
                mVarA.H();
                Function3<? super he, ? super m, ? super Integer, Unit> function1111113 = function3E;
                if (w.P()) {
                    w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                }
                if ((29360128 & i28) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                objN2 = mVarA.N();
                if (z10) {
                    objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                    mVarA.G(objN2);
                } else {
                    objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                    mVarA.G(objN2);
                }
                he heVar118 = (he) objN2;
                heVar118.H(function2);
                heVar118.G(function1);
                heVar118.P(f6);
                int i3111111113 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                int i3111111114 = i28 >> 9;
                Function3<? super he, ? super m, ? super Integer, Unit> function1111114 = function8;
                h(heVar118, eVar2, z6, null, mVar3, function1111113, function1111114, mVarA, i3111111113 | (458752 & i3111111114) | (i3111111114 & 3670016), 8);
                f0.m mVar1112 = mVar3;
                if (w.P()) {
                    w.X();
                }
                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                function5 = function1111113;
                z8 = z6;
                function6 = function1111114;
                mVar4 = mVar1112;
                ndVar2 = ndVarR;
                function7 = function2;
            } else {
                mVarA.n();
                i25 = i6;
                function5 = function3;
                closedFloatingPointRange2 = closedFloatingPointRange;
                z8 = z6;
                function6 = function4;
                mVar4 = mVar3;
                function7 = function2;
                ndVar2 = ndVarR;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar1110 = eVar2;
                final int i3111111115 = i25;
                w3VarC.a(new Function2() { // from class: i1.xd
                    public final Object invoke(Object obj, Object obj2) {
                        return de.i(f6, function1, eVar1110, z8, function7, ndVar2, mVar4, i3111111115, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 24576;
        function2 = function0;
        if ((196608 & i7) == 0) {
            if ((i9 & 32) == 0) {
                ndVarR = ndVar;
                if (mVarA.changed(ndVarR)) {
                }
                i10 |= i31;
            } else {
                ndVarR = ndVar;
            }
            i10 |= i31;
        } else {
            ndVarR = ndVar;
        }
        i15 = i9 & 64;
        if (i15 != 0) {
            i10 |= 1572864;
            mVar3 = mVar;
        } else {
            mVar3 = mVar;
            if ((i7 & 1572864) == 0) {
                if (mVarA.changed(mVar3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i10 |= i16;
            }
        }
        i17 = i9 & 128;
        if (i17 != 0) {
            i10 |= 12582912;
        } else if ((i7 & 12582912) == 0) {
            if (mVarA.w(i6)) {
                i18 = 8388608;
            } else {
                i18 = 4194304;
            }
            i10 |= i18;
        }
        i19 = i9 & 256;
        if (i19 != 0) {
            if ((i7 & 100663296) == 0) {
                if (mVarA.P(function3)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i10 |= i20;
            }
            i21 = i9 & 512;
            if (i21 != 0) {
                if ((i7 & 805306368) == 0) {
                    if (mVarA.P(function4)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i10 |= i22;
                }
                if ((i8 & 6) == 0) {
                    i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
                } else {
                    i23 = i8;
                }
                i24 = i10;
                if ((i10 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i24 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            function2 = null;
                        }
                        if ((i9 & 32) != 0) {
                            i26 = i24 & (-458753);
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        } else {
                            i26 = i24;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i17 != 0) {
                            i27 = 0;
                        } else {
                            i27 = i6;
                        }
                        if (i19 != 0) {
                            function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                        } else {
                            function3E = function3;
                        }
                        if (i21 != 0) {
                            function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                        } else {
                            function3E2 = function4;
                        }
                        if ((i9 & 1024) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i23 &= -15;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i28 = i26;
                        i29 = i23;
                        function8 = function3E2;
                        i25 = i27;
                    }
                    mVarA.H();
                    Function3<? super he, ? super m, ? super Integer, Unit> function1111115 = function3E;
                    if (w.P()) {
                        w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                    }
                    if ((29360128 & i28) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                    objN2 = mVarA.N();
                    if (z10) {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                        mVarA.G(objN2);
                    }
                    he heVar119 = (he) objN2;
                    heVar119.H(function2);
                    heVar119.G(function1);
                    heVar119.P(f6);
                    int i3111111116 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                    int i3111111117 = i28 >> 9;
                    Function3<? super he, ? super m, ? super Integer, Unit> function1111116 = function8;
                    h(heVar119, eVar2, z6, null, mVar3, function1111115, function1111116, mVarA, i3111111116 | (458752 & i3111111117) | (i3111111117 & 3670016), 8);
                    f0.m mVar1113 = mVar3;
                    if (w.P()) {
                        w.X();
                    }
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    function5 = function1111115;
                    z8 = z6;
                    function6 = function1111116;
                    mVar4 = mVar1113;
                    ndVar2 = ndVarR;
                    function7 = function2;
                } else {
                    mVarA.n();
                    i25 = i6;
                    function5 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    z8 = z6;
                    function6 = function4;
                    mVar4 = mVar3;
                    function7 = function2;
                    ndVar2 = ndVarR;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar1111 = eVar2;
                    final int i3111111118 = i25;
                    w3VarC.a(new Function2() { // from class: i1.xd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.i(f6, function1, eVar1111, z8, function7, ndVar2, mVar4, i3111111118, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 805306368;
            if ((i8 & 6) == 0) {
                i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
            } else {
                i23 = i8;
            }
            i24 = i10;
            if ((i10 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i24 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        function2 = null;
                    }
                    if ((i9 & 32) != 0) {
                        i26 = i24 & (-458753);
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    } else {
                        i26 = i24;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i17 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i6;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i21 != 0) {
                        function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                    } else {
                        function3E2 = function4;
                    }
                    if ((i9 & 1024) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i23 &= -15;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    }
                    i28 = i26;
                    i29 = i23;
                    function8 = function3E2;
                    i25 = i27;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        function2 = null;
                    }
                    if ((i9 & 32) != 0) {
                        i26 = i24 & (-458753);
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    } else {
                        i26 = i24;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i17 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i6;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i21 != 0) {
                        function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                    } else {
                        function3E2 = function4;
                    }
                    if ((i9 & 1024) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i23 &= -15;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    }
                    i28 = i26;
                    i29 = i23;
                    function8 = function3E2;
                    i25 = i27;
                }
                mVarA.H();
                Function3<? super he, ? super m, ? super Integer, Unit> function1111117 = function3E;
                if (w.P()) {
                    w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                }
                if ((29360128 & i28) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                objN2 = mVarA.N();
                if (z10) {
                    objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                    mVarA.G(objN2);
                } else {
                    objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                    mVarA.G(objN2);
                }
                he heVar1110 = (he) objN2;
                heVar1110.H(function2);
                heVar1110.G(function1);
                heVar1110.P(f6);
                int i3111111119 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                int i31111111110 = i28 >> 9;
                Function3<? super he, ? super m, ? super Integer, Unit> function1111118 = function8;
                h(heVar1110, eVar2, z6, null, mVar3, function1111117, function1111118, mVarA, i3111111119 | (458752 & i31111111110) | (i31111111110 & 3670016), 8);
                f0.m mVar1114 = mVar3;
                if (w.P()) {
                    w.X();
                }
                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                function5 = function1111117;
                z8 = z6;
                function6 = function1111118;
                mVar4 = mVar1114;
                ndVar2 = ndVarR;
                function7 = function2;
            } else {
                mVarA.n();
                i25 = i6;
                function5 = function3;
                closedFloatingPointRange2 = closedFloatingPointRange;
                z8 = z6;
                function6 = function4;
                mVar4 = mVar3;
                function7 = function2;
                ndVar2 = ndVarR;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar1112 = eVar2;
                final int i31111111111 = i25;
                w3VarC.a(new Function2() { // from class: i1.xd
                    public final Object invoke(Object obj, Object obj2) {
                        return de.i(f6, function1, eVar1112, z8, function7, ndVar2, mVar4, i31111111111, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 100663296;
        i21 = i9 & 512;
        if (i21 != 0) {
            if ((i7 & 805306368) == 0) {
                if (mVarA.P(function4)) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i10 |= i22;
            }
            if ((i8 & 6) == 0) {
                i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
            } else {
                i23 = i8;
            }
            i24 = i10;
            if ((i10 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i24 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        function2 = null;
                    }
                    if ((i9 & 32) != 0) {
                        i26 = i24 & (-458753);
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    } else {
                        i26 = i24;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i17 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i6;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i21 != 0) {
                        function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                    } else {
                        function3E2 = function4;
                    }
                    if ((i9 & 1024) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i23 &= -15;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    }
                    i28 = i26;
                    i29 = i23;
                    function8 = function3E2;
                    i25 = i27;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        function2 = null;
                    }
                    if ((i9 & 32) != 0) {
                        i26 = i24 & (-458753);
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    } else {
                        i26 = i24;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i17 != 0) {
                        i27 = 0;
                    } else {
                        i27 = i6;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i21 != 0) {
                        function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                    } else {
                        function3E2 = function4;
                    }
                    if ((i9 & 1024) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i23 &= -15;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    }
                    i28 = i26;
                    i29 = i23;
                    function8 = function3E2;
                    i25 = i27;
                }
                mVarA.H();
                Function3<? super he, ? super m, ? super Integer, Unit> function1111119 = function3E;
                if (w.P()) {
                    w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                }
                if ((29360128 & i28) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
                objN2 = mVarA.N();
                if (z10) {
                    objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                    mVarA.G(objN2);
                } else {
                    objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                    mVarA.G(objN2);
                }
                he heVar1111 = (he) objN2;
                heVar1111.H(function2);
                heVar1111.G(function1);
                heVar1111.P(f6);
                int i31111111112 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                int i31111111113 = i28 >> 9;
                Function3<? super he, ? super m, ? super Integer, Unit> function11111110 = function8;
                h(heVar1111, eVar2, z6, null, mVar3, function1111119, function11111110, mVarA, i31111111112 | (458752 & i31111111113) | (i31111111113 & 3670016), 8);
                f0.m mVar1115 = mVar3;
                if (w.P()) {
                    w.X();
                }
                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                function5 = function1111119;
                z8 = z6;
                function6 = function11111110;
                mVar4 = mVar1115;
                ndVar2 = ndVarR;
                function7 = function2;
            } else {
                mVarA.n();
                i25 = i6;
                function5 = function3;
                closedFloatingPointRange2 = closedFloatingPointRange;
                z8 = z6;
                function6 = function4;
                mVar4 = mVar3;
                function7 = function2;
                ndVar2 = ndVarR;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar1113 = eVar2;
                final int i31111111114 = i25;
                w3VarC.a(new Function2() { // from class: i1.xd
                    public final Object invoke(Object obj, Object obj2) {
                        return de.i(f6, function1, eVar1113, z8, function7, ndVar2, mVar4, i31111111114, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 805306368;
        if ((i8 & 6) == 0) {
            i23 = i8 | (((i9 & 1024) == 0 || !mVarA.changed(closedFloatingPointRange)) ? 2 : 4);
        } else {
            i23 = i8;
        }
        i24 = i10;
        if ((i10 & 306783379) == 306783378) {
            z7 = true;
        } else {
            z7 = true;
        }
        if (mVarA.e(z7, i24 & 1)) {
            mVarA.Q();
            if ((i7 & 1) != 0) {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i11 != 0) {
                    z6 = true;
                }
                if (i13 != 0) {
                    function2 = null;
                }
                if ((i9 & 32) != 0) {
                    i26 = i24 & (-458753);
                    ndVarR = wd.f15589a.r(mVarA, 6);
                } else {
                    i26 = i24;
                }
                if (i15 != 0) {
                    objN = mVarA.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = l.a();
                        mVarA.G(objN);
                    }
                    mVar3 = (f0.m) objN;
                }
                if (i17 != 0) {
                    i27 = 0;
                } else {
                    i27 = i6;
                }
                if (i19 != 0) {
                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                } else {
                    function3E = function3;
                }
                if (i21 != 0) {
                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                } else {
                    function3E2 = function4;
                }
                if ((i9 & 1024) != 0) {
                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                    i23 &= -15;
                } else {
                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                }
                i28 = i26;
                i29 = i23;
                function8 = function3E2;
                i25 = i27;
            } else {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i11 != 0) {
                    z6 = true;
                }
                if (i13 != 0) {
                    function2 = null;
                }
                if ((i9 & 32) != 0) {
                    i26 = i24 & (-458753);
                    ndVarR = wd.f15589a.r(mVarA, 6);
                } else {
                    i26 = i24;
                }
                if (i15 != 0) {
                    objN = mVarA.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = l.a();
                        mVarA.G(objN);
                    }
                    mVar3 = (f0.m) objN;
                }
                if (i17 != 0) {
                    i27 = 0;
                } else {
                    i27 = i6;
                }
                if (i19 != 0) {
                    function3E = v1.v.e(-1689130945, true, new d(mVar3, ndVarR, z6), mVarA, 54);
                } else {
                    function3E = function3;
                }
                if (i21 != 0) {
                    function3E2 = v1.v.e(-294493388, true, new e(z6, ndVarR), mVarA, 54);
                } else {
                    function3E2 = function4;
                }
                if ((i9 & 1024) != 0) {
                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                    i23 &= -15;
                } else {
                    closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                }
                i28 = i26;
                i29 = i23;
                function8 = function3E2;
                i25 = i27;
            }
            mVarA.H();
            Function3<? super he, ? super m, ? super Integer, Unit> function11111111 = function3E;
            if (w.P()) {
                w.Y(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
            }
            if ((29360128 & i28) == 8388608) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z9 | ((((i29 & 14) ^ 6) <= 4 && mVarA.changed(closedFloatingPointRangeRangeTo)) || (i29 & 6) == 4);
            objN2 = mVarA.N();
            if (z10) {
                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                mVarA.G(objN2);
            } else {
                objN2 = new he(f6, i25, function2, closedFloatingPointRangeRangeTo);
                mVarA.G(objN2);
            }
            he heVar1112 = (he) objN2;
            heVar1112.H(function2);
            heVar1112.G(function1);
            heVar1112.P(f6);
            int i31111111115 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
            int i31111111116 = i28 >> 9;
            Function3<? super he, ? super m, ? super Integer, Unit> function11111112 = function8;
            h(heVar1112, eVar2, z6, null, mVar3, function11111111, function11111112, mVarA, i31111111115 | (458752 & i31111111116) | (i31111111116 & 3670016), 8);
            f0.m mVar1116 = mVar3;
            if (w.P()) {
                w.X();
            }
            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
            function5 = function11111111;
            z8 = z6;
            function6 = function11111112;
            mVar4 = mVar1116;
            ndVar2 = ndVarR;
            function7 = function2;
        } else {
            mVarA.n();
            i25 = i6;
            function5 = function3;
            closedFloatingPointRange2 = closedFloatingPointRange;
            z8 = z6;
            function6 = function4;
            mVar4 = mVar3;
            function7 = function2;
            ndVar2 = ndVarR;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar1114 = eVar2;
            final int i31111111117 = i25;
            w3VarC.a(new Function2() { // from class: i1.xd
                public final Object invoke(Object obj, Object obj2) {
                    return de.i(f6, function1, eVar1114, z8, function7, ndVar2, mVar4, i31111111117, function5, function6, closedFloatingPointRange2, i7, i8, i9, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0118  */
    /* JADX WARN: Code duplicated, block: B:105:0x0124  */
    /* JADX WARN: Code duplicated, block: B:109:0x0132  */
    /* JADX WARN: Code duplicated, block: B:111:0x0141  */
    /* JADX WARN: Code duplicated, block: B:115:0x015b  */
    /* JADX WARN: Code duplicated, block: B:118:0x016a  */
    /* JADX WARN: Code duplicated, block: B:120:0x018c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0196  */
    /* JADX WARN: Code duplicated, block: B:125:0x019f  */
    /* JADX WARN: Code duplicated, block: B:128:0x01af  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x009f  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0100  */
    /* JADX WARN: Code duplicated, block: B:96:0x0103  */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    public static final void h(@NotNull final he heVar, @Nullable androidx.compose.ui.e eVar, boolean z5, @Nullable nd ndVar, @Nullable f0.m mVar, @Nullable Function3<? super he, ? super m, ? super Integer, Unit> function3, @Nullable Function3<? super he, ? super m, ? super Integer, Unit> function4, @Nullable m mVar2, final int i6, final int i7) {
        he heVar2;
        int i8;
        int i9;
        boolean z6;
        int i10;
        nd ndVarR;
        int i11;
        f0.m mVar3;
        int i12;
        int i13;
        Function3<? super he, ? super m, ? super Integer, Unit> function3E;
        int i14;
        int i15;
        Function3<? super he, ? super m, ? super Integer, Unit> function3E2;
        int i16;
        boolean z7;
        final androidx.compose.ui.e eVar2;
        final boolean z8;
        final nd ndVar2;
        final f0.m mVar4;
        final Function3<? super he, ? super m, ? super Integer, Unit> function5;
        final Function3<? super he, ? super m, ? super Integer, Unit> function6;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        boolean z9;
        Function3<? super he, ? super m, ? super Integer, Unit> function7;
        f0.m mVar5;
        androidx.compose.ui.e eVar4;
        Object objN;
        m mVarA = mVar2.A(409861960);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            heVar2 = heVar;
        } else {
            heVar2 = heVar;
            if ((i6 & 6) == 0) {
                i8 = (mVarA.P(heVar2) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        int i17 = i7 & 2;
        if (i17 == 0) {
            if ((i6 & 48) == 0) {
                i8 |= mVarA.changed(eVar) ? 32 : 16;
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
                        ndVarR = ndVar;
                        int i18 = mVarA.changed(ndVarR) ? 2048 : 1024;
                        i8 |= i18;
                    } else {
                        ndVarR = ndVar;
                    }
                    i8 |= i18;
                } else {
                    ndVarR = ndVar;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 32;
                    if (i13 != 0) {
                        if ((196608 & i6) == 0) {
                            function3E = function3;
                            if (mVarA.P(function3E)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i8 |= i14;
                        }
                        i15 = i7 & 64;
                        if (i15 != 0) {
                            if ((1572864 & i6) == 0) {
                                function3E2 = function4;
                                if (mVarA.P(function3E2)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i8 |= i16;
                            }
                            if ((i8 & 599187) != 599186) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (mVarA.e(z7, i8 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0 || mVarA.p()) {
                                    if (i17 != 0) {
                                        eVar3 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar3 = eVar;
                                    }
                                    if (i9 != 0) {
                                        z6 = true;
                                    }
                                    if ((i7 & 8) != 0) {
                                        i8 &= -7169;
                                        ndVarR = wd.f15589a.r(mVarA, 6);
                                    }
                                    if (i11 != 0) {
                                        objN = mVarA.N();
                                        if (objN == m.INSTANCE.a()) {
                                            objN = l.a();
                                            mVarA.G(objN);
                                        }
                                        mVar3 = (f0.m) objN;
                                    }
                                    if (i13 != 0) {
                                        function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                                    }
                                    if (i15 != 0) {
                                        function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                                    }
                                    z9 = z6;
                                    function7 = function3E;
                                    mVar5 = mVar3;
                                    eVar4 = eVar3;
                                } else {
                                    mVarA.n();
                                    if ((i7 & 8) != 0) {
                                        i8 &= -7169;
                                    }
                                    z9 = z6;
                                    function7 = function3E;
                                    mVar5 = mVar3;
                                    eVar4 = eVar;
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                                }
                                if (heVar2.r() >= 0) {
                                    throw new IllegalArgumentException("steps should be >= 0");
                                }
                                int i19 = i8 >> 3;
                                k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i19 & 14) | ((i8 << 3) & 112) | (i19 & 7168) | (57344 & i19) | (i19 & 458752));
                                if (w.P()) {
                                    w.X();
                                }
                                ndVar2 = ndVarR;
                                eVar2 = eVar4;
                                z8 = z9;
                                mVar4 = mVar5;
                                function5 = function7;
                            } else {
                                mVarA.n();
                                eVar2 = eVar;
                                z8 = z6;
                                ndVar2 = ndVarR;
                                mVar4 = mVar3;
                                function5 = function3E;
                            }
                            function6 = function3E2;
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.yd
                                    public final Object invoke(Object obj, Object obj2) {
                                        return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 1572864;
                        function3E2 = function4;
                        if ((i8 & 599187) != 599186) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i8 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i17 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                }
                                if (i11 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i13 != 0) {
                                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                                }
                                if (i15 != 0) {
                                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                                }
                                z9 = z6;
                                function7 = function3E;
                                mVar5 = mVar3;
                                eVar4 = eVar3;
                            } else {
                                if (i17 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                }
                                if (i11 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i13 != 0) {
                                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                                }
                                if (i15 != 0) {
                                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                                }
                                z9 = z6;
                                function7 = function3E;
                                mVar5 = mVar3;
                                eVar4 = eVar3;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                            }
                            if (heVar2.r() >= 0) {
                                throw new IllegalArgumentException("steps should be >= 0");
                            }
                            int i110 = i8 >> 3;
                            k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i110 & 14) | ((i8 << 3) & 112) | (i110 & 7168) | (57344 & i110) | (i110 & 458752));
                            if (w.P()) {
                                w.X();
                            }
                            ndVar2 = ndVarR;
                            eVar2 = eVar4;
                            z8 = z9;
                            mVar4 = mVar5;
                            function5 = function7;
                        } else {
                            mVarA.n();
                            eVar2 = eVar;
                            z8 = z6;
                            ndVar2 = ndVarR;
                            mVar4 = mVar3;
                            function5 = function3E;
                        }
                        function6 = function3E2;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.yd
                                public final Object invoke(Object obj, Object obj2) {
                                    return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    function3E = function3;
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i6) == 0) {
                            function3E2 = function4;
                            if (mVarA.P(function3E2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i8 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i17 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                }
                                if (i11 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i13 != 0) {
                                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                                }
                                if (i15 != 0) {
                                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                                }
                                z9 = z6;
                                function7 = function3E;
                                mVar5 = mVar3;
                                eVar4 = eVar3;
                            } else {
                                if (i17 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                }
                                if (i11 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i13 != 0) {
                                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                                }
                                if (i15 != 0) {
                                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                                }
                                z9 = z6;
                                function7 = function3E;
                                mVar5 = mVar3;
                                eVar4 = eVar3;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                            }
                            if (heVar2.r() >= 0) {
                                throw new IllegalArgumentException("steps should be >= 0");
                            }
                            int i111 = i8 >> 3;
                            k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i111 & 14) | ((i8 << 3) & 112) | (i111 & 7168) | (57344 & i111) | (i111 & 458752));
                            if (w.P()) {
                                w.X();
                            }
                            ndVar2 = ndVarR;
                            eVar2 = eVar4;
                            z8 = z9;
                            mVar4 = mVar5;
                            function5 = function7;
                        } else {
                            mVarA.n();
                            eVar2 = eVar;
                            z8 = z6;
                            ndVar2 = ndVarR;
                            mVar4 = mVar3;
                            function5 = function3E;
                        }
                        function6 = function3E2;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.yd
                                public final Object invoke(Object obj, Object obj2) {
                                    return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 1572864;
                    function3E2 = function4;
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                        }
                        if (heVar2.r() >= 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        int i112 = i8 >> 3;
                        k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i112 & 14) | ((i8 << 3) & 112) | (i112 & 7168) | (57344 & i112) | (i112 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        ndVar2 = ndVarR;
                        eVar2 = eVar4;
                        z8 = z9;
                        mVar4 = mVar5;
                        function5 = function7;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        z8 = z6;
                        ndVar2 = ndVarR;
                        mVar4 = mVar3;
                        function5 = function3E;
                    }
                    function6 = function3E2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.yd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar3 = mVar;
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        function3E = function3;
                        if (mVarA.P(function3E)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i6) == 0) {
                            function3E2 = function4;
                            if (mVarA.P(function3E2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i8 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i17 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                }
                                if (i11 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i13 != 0) {
                                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                                }
                                if (i15 != 0) {
                                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                                }
                                z9 = z6;
                                function7 = function3E;
                                mVar5 = mVar3;
                                eVar4 = eVar3;
                            } else {
                                if (i17 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                }
                                if (i11 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i13 != 0) {
                                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                                }
                                if (i15 != 0) {
                                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                                }
                                z9 = z6;
                                function7 = function3E;
                                mVar5 = mVar3;
                                eVar4 = eVar3;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                            }
                            if (heVar2.r() >= 0) {
                                throw new IllegalArgumentException("steps should be >= 0");
                            }
                            int i113 = i8 >> 3;
                            k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i113 & 14) | ((i8 << 3) & 112) | (i113 & 7168) | (57344 & i113) | (i113 & 458752));
                            if (w.P()) {
                                w.X();
                            }
                            ndVar2 = ndVarR;
                            eVar2 = eVar4;
                            z8 = z9;
                            mVar4 = mVar5;
                            function5 = function7;
                        } else {
                            mVarA.n();
                            eVar2 = eVar;
                            z8 = z6;
                            ndVar2 = ndVarR;
                            mVar4 = mVar3;
                            function5 = function3E;
                        }
                        function6 = function3E2;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.yd
                                public final Object invoke(Object obj, Object obj2) {
                                    return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 1572864;
                    function3E2 = function4;
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                        }
                        if (heVar2.r() >= 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        int i114 = i8 >> 3;
                        k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i114 & 14) | ((i8 << 3) & 112) | (i114 & 7168) | (57344 & i114) | (i114 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        ndVar2 = ndVarR;
                        eVar2 = eVar4;
                        z8 = z9;
                        mVar4 = mVar5;
                        function5 = function7;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        z8 = z6;
                        ndVar2 = ndVarR;
                        mVar4 = mVar3;
                        function5 = function3E;
                    }
                    function6 = function3E2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.yd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function3E = function3;
                i15 = i7 & 64;
                if (i15 != 0) {
                    if ((1572864 & i6) == 0) {
                        function3E2 = function4;
                        if (mVarA.P(function3E2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                        }
                        if (heVar2.r() >= 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        int i115 = i8 >> 3;
                        k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i115 & 14) | ((i8 << 3) & 112) | (i115 & 7168) | (57344 & i115) | (i115 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        ndVar2 = ndVarR;
                        eVar2 = eVar4;
                        z8 = z9;
                        mVar4 = mVar5;
                        function5 = function7;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        z8 = z6;
                        ndVar2 = ndVarR;
                        mVar4 = mVar3;
                        function5 = function3E;
                    }
                    function6 = function3E2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.yd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                function3E2 = function4;
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                    }
                    if (heVar2.r() >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    int i116 = i8 >> 3;
                    k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i116 & 14) | ((i8 << 3) & 112) | (i116 & 7168) | (57344 & i116) | (i116 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    ndVar2 = ndVarR;
                    eVar2 = eVar4;
                    z8 = z9;
                    mVar4 = mVar5;
                    function5 = function7;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    z8 = z6;
                    ndVar2 = ndVarR;
                    mVar4 = mVar3;
                    function5 = function3E;
                }
                function6 = function3E2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.yd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z6 = z5;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    ndVarR = ndVar;
                    if (mVarA.changed(ndVarR)) {
                    }
                    i8 |= i18;
                } else {
                    ndVarR = ndVar;
                }
                i8 |= i18;
            } else {
                ndVarR = ndVar;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        function3E = function3;
                        if (mVarA.P(function3E)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i6) == 0) {
                            function3E2 = function4;
                            if (mVarA.P(function3E2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i8 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i17 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                }
                                if (i11 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i13 != 0) {
                                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                                }
                                if (i15 != 0) {
                                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                                }
                                z9 = z6;
                                function7 = function3E;
                                mVar5 = mVar3;
                                eVar4 = eVar3;
                            } else {
                                if (i17 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                }
                                if (i11 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i13 != 0) {
                                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                                }
                                if (i15 != 0) {
                                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                                }
                                z9 = z6;
                                function7 = function3E;
                                mVar5 = mVar3;
                                eVar4 = eVar3;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                            }
                            if (heVar2.r() >= 0) {
                                throw new IllegalArgumentException("steps should be >= 0");
                            }
                            int i117 = i8 >> 3;
                            k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i117 & 14) | ((i8 << 3) & 112) | (i117 & 7168) | (57344 & i117) | (i117 & 458752));
                            if (w.P()) {
                                w.X();
                            }
                            ndVar2 = ndVarR;
                            eVar2 = eVar4;
                            z8 = z9;
                            mVar4 = mVar5;
                            function5 = function7;
                        } else {
                            mVarA.n();
                            eVar2 = eVar;
                            z8 = z6;
                            ndVar2 = ndVarR;
                            mVar4 = mVar3;
                            function5 = function3E;
                        }
                        function6 = function3E2;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.yd
                                public final Object invoke(Object obj, Object obj2) {
                                    return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 1572864;
                    function3E2 = function4;
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                        }
                        if (heVar2.r() >= 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        int i118 = i8 >> 3;
                        k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i118 & 14) | ((i8 << 3) & 112) | (i118 & 7168) | (57344 & i118) | (i118 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        ndVar2 = ndVarR;
                        eVar2 = eVar4;
                        z8 = z9;
                        mVar4 = mVar5;
                        function5 = function7;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        z8 = z6;
                        ndVar2 = ndVarR;
                        mVar4 = mVar3;
                        function5 = function3E;
                    }
                    function6 = function3E2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.yd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function3E = function3;
                i15 = i7 & 64;
                if (i15 != 0) {
                    if ((1572864 & i6) == 0) {
                        function3E2 = function4;
                        if (mVarA.P(function3E2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                        }
                        if (heVar2.r() >= 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        int i119 = i8 >> 3;
                        k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i119 & 14) | ((i8 << 3) & 112) | (i119 & 7168) | (57344 & i119) | (i119 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        ndVar2 = ndVarR;
                        eVar2 = eVar4;
                        z8 = z9;
                        mVar4 = mVar5;
                        function5 = function7;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        z8 = z6;
                        ndVar2 = ndVarR;
                        mVar4 = mVar3;
                        function5 = function3E;
                    }
                    function6 = function3E2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.yd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                function3E2 = function4;
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                    }
                    if (heVar2.r() >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    int i1110 = i8 >> 3;
                    k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i1110 & 14) | ((i8 << 3) & 112) | (i1110 & 7168) | (57344 & i1110) | (i1110 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    ndVar2 = ndVarR;
                    eVar2 = eVar4;
                    z8 = z9;
                    mVar4 = mVar5;
                    function5 = function7;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    z8 = z6;
                    ndVar2 = ndVarR;
                    mVar4 = mVar3;
                    function5 = function3E;
                }
                function6 = function3E2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.yd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar3 = mVar;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    function3E = function3;
                    if (mVarA.P(function3E)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 64;
                if (i15 != 0) {
                    if ((1572864 & i6) == 0) {
                        function3E2 = function4;
                        if (mVarA.P(function3E2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                        }
                        if (heVar2.r() >= 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        int i1111 = i8 >> 3;
                        k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i1111 & 14) | ((i8 << 3) & 112) | (i1111 & 7168) | (57344 & i1111) | (i1111 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        ndVar2 = ndVarR;
                        eVar2 = eVar4;
                        z8 = z9;
                        mVar4 = mVar5;
                        function5 = function7;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        z8 = z6;
                        ndVar2 = ndVarR;
                        mVar4 = mVar3;
                        function5 = function3E;
                    }
                    function6 = function3E2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.yd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                function3E2 = function4;
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                    }
                    if (heVar2.r() >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    int i1112 = i8 >> 3;
                    k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i1112 & 14) | ((i8 << 3) & 112) | (i1112 & 7168) | (57344 & i1112) | (i1112 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    ndVar2 = ndVarR;
                    eVar2 = eVar4;
                    z8 = z9;
                    mVar4 = mVar5;
                    function5 = function7;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    z8 = z6;
                    ndVar2 = ndVarR;
                    mVar4 = mVar3;
                    function5 = function3E;
                }
                function6 = function3E2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.yd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function3E = function3;
            i15 = i7 & 64;
            if (i15 != 0) {
                if ((1572864 & i6) == 0) {
                    function3E2 = function4;
                    if (mVarA.P(function3E2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                    }
                    if (heVar2.r() >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    int i1113 = i8 >> 3;
                    k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i1113 & 14) | ((i8 << 3) & 112) | (i1113 & 7168) | (57344 & i1113) | (i1113 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    ndVar2 = ndVarR;
                    eVar2 = eVar4;
                    z8 = z9;
                    mVar4 = mVar5;
                    function5 = function7;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    z8 = z6;
                    ndVar2 = ndVarR;
                    mVar4 = mVar3;
                    function5 = function3E;
                }
                function6 = function3E2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.yd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            function3E2 = function4;
            if ((i8 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i13 != 0) {
                        function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                    }
                    if (i15 != 0) {
                        function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                    }
                    z9 = z6;
                    function7 = function3E;
                    mVar5 = mVar3;
                    eVar4 = eVar3;
                } else {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i13 != 0) {
                        function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                    }
                    if (i15 != 0) {
                        function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                    }
                    z9 = z6;
                    function7 = function3E;
                    mVar5 = mVar3;
                    eVar4 = eVar3;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                }
                if (heVar2.r() >= 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                int i1114 = i8 >> 3;
                k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i1114 & 14) | ((i8 << 3) & 112) | (i1114 & 7168) | (57344 & i1114) | (i1114 & 458752));
                if (w.P()) {
                    w.X();
                }
                ndVar2 = ndVarR;
                eVar2 = eVar4;
                z8 = z9;
                mVar4 = mVar5;
                function5 = function7;
            } else {
                mVarA.n();
                eVar2 = eVar;
                z8 = z6;
                ndVar2 = ndVarR;
                mVar4 = mVar3;
                function5 = function3E;
            }
            function6 = function3E2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.yd
                    public final Object invoke(Object obj, Object obj2) {
                        return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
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
                    ndVarR = ndVar;
                    if (mVarA.changed(ndVarR)) {
                    }
                    i8 |= i18;
                } else {
                    ndVarR = ndVar;
                }
                i8 |= i18;
            } else {
                ndVarR = ndVar;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        function3E = function3;
                        if (mVarA.P(function3E)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i6) == 0) {
                            function3E2 = function4;
                            if (mVarA.P(function3E2)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 599187) != 599186) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i8 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i17 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                }
                                if (i11 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i13 != 0) {
                                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                                }
                                if (i15 != 0) {
                                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                                }
                                z9 = z6;
                                function7 = function3E;
                                mVar5 = mVar3;
                                eVar4 = eVar3;
                            } else {
                                if (i17 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i9 != 0) {
                                    z6 = true;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                    ndVarR = wd.f15589a.r(mVarA, 6);
                                }
                                if (i11 != 0) {
                                    objN = mVarA.N();
                                    if (objN == m.INSTANCE.a()) {
                                        objN = l.a();
                                        mVarA.G(objN);
                                    }
                                    mVar3 = (f0.m) objN;
                                }
                                if (i13 != 0) {
                                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                                }
                                if (i15 != 0) {
                                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                                }
                                z9 = z6;
                                function7 = function3E;
                                mVar5 = mVar3;
                                eVar4 = eVar3;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                            }
                            if (heVar2.r() >= 0) {
                                throw new IllegalArgumentException("steps should be >= 0");
                            }
                            int i1115 = i8 >> 3;
                            k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i1115 & 14) | ((i8 << 3) & 112) | (i1115 & 7168) | (57344 & i1115) | (i1115 & 458752));
                            if (w.P()) {
                                w.X();
                            }
                            ndVar2 = ndVarR;
                            eVar2 = eVar4;
                            z8 = z9;
                            mVar4 = mVar5;
                            function5 = function7;
                        } else {
                            mVarA.n();
                            eVar2 = eVar;
                            z8 = z6;
                            ndVar2 = ndVarR;
                            mVar4 = mVar3;
                            function5 = function3E;
                        }
                        function6 = function3E2;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.yd
                                public final Object invoke(Object obj, Object obj2) {
                                    return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 1572864;
                    function3E2 = function4;
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                        }
                        if (heVar2.r() >= 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        int i1116 = i8 >> 3;
                        k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i1116 & 14) | ((i8 << 3) & 112) | (i1116 & 7168) | (57344 & i1116) | (i1116 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        ndVar2 = ndVarR;
                        eVar2 = eVar4;
                        z8 = z9;
                        mVar4 = mVar5;
                        function5 = function7;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        z8 = z6;
                        ndVar2 = ndVarR;
                        mVar4 = mVar3;
                        function5 = function3E;
                    }
                    function6 = function3E2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.yd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function3E = function3;
                i15 = i7 & 64;
                if (i15 != 0) {
                    if ((1572864 & i6) == 0) {
                        function3E2 = function4;
                        if (mVarA.P(function3E2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                        }
                        if (heVar2.r() >= 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        int i1117 = i8 >> 3;
                        k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i1117 & 14) | ((i8 << 3) & 112) | (i1117 & 7168) | (57344 & i1117) | (i1117 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        ndVar2 = ndVarR;
                        eVar2 = eVar4;
                        z8 = z9;
                        mVar4 = mVar5;
                        function5 = function7;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        z8 = z6;
                        ndVar2 = ndVarR;
                        mVar4 = mVar3;
                        function5 = function3E;
                    }
                    function6 = function3E2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.yd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                function3E2 = function4;
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                    }
                    if (heVar2.r() >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    int i1118 = i8 >> 3;
                    k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i1118 & 14) | ((i8 << 3) & 112) | (i1118 & 7168) | (57344 & i1118) | (i1118 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    ndVar2 = ndVarR;
                    eVar2 = eVar4;
                    z8 = z9;
                    mVar4 = mVar5;
                    function5 = function7;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    z8 = z6;
                    ndVar2 = ndVarR;
                    mVar4 = mVar3;
                    function5 = function3E;
                }
                function6 = function3E2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.yd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar3 = mVar;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    function3E = function3;
                    if (mVarA.P(function3E)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 64;
                if (i15 != 0) {
                    if ((1572864 & i6) == 0) {
                        function3E2 = function4;
                        if (mVarA.P(function3E2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                        }
                        if (heVar2.r() >= 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        int i1119 = i8 >> 3;
                        k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i1119 & 14) | ((i8 << 3) & 112) | (i1119 & 7168) | (57344 & i1119) | (i1119 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        ndVar2 = ndVarR;
                        eVar2 = eVar4;
                        z8 = z9;
                        mVar4 = mVar5;
                        function5 = function7;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        z8 = z6;
                        ndVar2 = ndVarR;
                        mVar4 = mVar3;
                        function5 = function3E;
                    }
                    function6 = function3E2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.yd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                function3E2 = function4;
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                    }
                    if (heVar2.r() >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    int i11110 = i8 >> 3;
                    k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i11110 & 14) | ((i8 << 3) & 112) | (i11110 & 7168) | (57344 & i11110) | (i11110 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    ndVar2 = ndVarR;
                    eVar2 = eVar4;
                    z8 = z9;
                    mVar4 = mVar5;
                    function5 = function7;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    z8 = z6;
                    ndVar2 = ndVarR;
                    mVar4 = mVar3;
                    function5 = function3E;
                }
                function6 = function3E2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.yd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function3E = function3;
            i15 = i7 & 64;
            if (i15 != 0) {
                if ((1572864 & i6) == 0) {
                    function3E2 = function4;
                    if (mVarA.P(function3E2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                    }
                    if (heVar2.r() >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    int i11111 = i8 >> 3;
                    k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i11111 & 14) | ((i8 << 3) & 112) | (i11111 & 7168) | (57344 & i11111) | (i11111 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    ndVar2 = ndVarR;
                    eVar2 = eVar4;
                    z8 = z9;
                    mVar4 = mVar5;
                    function5 = function7;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    z8 = z6;
                    ndVar2 = ndVarR;
                    mVar4 = mVar3;
                    function5 = function3E;
                }
                function6 = function3E2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.yd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            function3E2 = function4;
            if ((i8 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i13 != 0) {
                        function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                    }
                    if (i15 != 0) {
                        function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                    }
                    z9 = z6;
                    function7 = function3E;
                    mVar5 = mVar3;
                    eVar4 = eVar3;
                } else {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i13 != 0) {
                        function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                    }
                    if (i15 != 0) {
                        function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                    }
                    z9 = z6;
                    function7 = function3E;
                    mVar5 = mVar3;
                    eVar4 = eVar3;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                }
                if (heVar2.r() >= 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                int i11112 = i8 >> 3;
                k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i11112 & 14) | ((i8 << 3) & 112) | (i11112 & 7168) | (57344 & i11112) | (i11112 & 458752));
                if (w.P()) {
                    w.X();
                }
                ndVar2 = ndVarR;
                eVar2 = eVar4;
                z8 = z9;
                mVar4 = mVar5;
                function5 = function7;
            } else {
                mVarA.n();
                eVar2 = eVar;
                z8 = z6;
                ndVar2 = ndVarR;
                mVar4 = mVar3;
                function5 = function3E;
            }
            function6 = function3E2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.yd
                    public final Object invoke(Object obj, Object obj2) {
                        return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z6 = z5;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                ndVarR = ndVar;
                if (mVarA.changed(ndVarR)) {
                }
                i8 |= i18;
            } else {
                ndVarR = ndVar;
            }
            i8 |= i18;
        } else {
            ndVarR = ndVar;
        }
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                mVar3 = mVar;
                if (mVarA.changed(mVar3)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    function3E = function3;
                    if (mVarA.P(function3E)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 64;
                if (i15 != 0) {
                    if ((1572864 & i6) == 0) {
                        function3E2 = function4;
                        if (mVarA.P(function3E2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 599187) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                ndVarR = wd.f15589a.r(mVarA, 6);
                            }
                            if (i11 != 0) {
                                objN = mVarA.N();
                                if (objN == m.INSTANCE.a()) {
                                    objN = l.a();
                                    mVarA.G(objN);
                                }
                                mVar3 = (f0.m) objN;
                            }
                            if (i13 != 0) {
                                function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                            }
                            if (i15 != 0) {
                                function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                            }
                            z9 = z6;
                            function7 = function3E;
                            mVar5 = mVar3;
                            eVar4 = eVar3;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                        }
                        if (heVar2.r() >= 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        int i11113 = i8 >> 3;
                        k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i11113 & 14) | ((i8 << 3) & 112) | (i11113 & 7168) | (57344 & i11113) | (i11113 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        ndVar2 = ndVarR;
                        eVar2 = eVar4;
                        z8 = z9;
                        mVar4 = mVar5;
                        function5 = function7;
                    } else {
                        mVarA.n();
                        eVar2 = eVar;
                        z8 = z6;
                        ndVar2 = ndVarR;
                        mVar4 = mVar3;
                        function5 = function3E;
                    }
                    function6 = function3E2;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.yd
                            public final Object invoke(Object obj, Object obj2) {
                                return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                function3E2 = function4;
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                    }
                    if (heVar2.r() >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    int i11114 = i8 >> 3;
                    k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i11114 & 14) | ((i8 << 3) & 112) | (i11114 & 7168) | (57344 & i11114) | (i11114 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    ndVar2 = ndVarR;
                    eVar2 = eVar4;
                    z8 = z9;
                    mVar4 = mVar5;
                    function5 = function7;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    z8 = z6;
                    ndVar2 = ndVarR;
                    mVar4 = mVar3;
                    function5 = function3E;
                }
                function6 = function3E2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.yd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function3E = function3;
            i15 = i7 & 64;
            if (i15 != 0) {
                if ((1572864 & i6) == 0) {
                    function3E2 = function4;
                    if (mVarA.P(function3E2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                    }
                    if (heVar2.r() >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    int i11115 = i8 >> 3;
                    k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i11115 & 14) | ((i8 << 3) & 112) | (i11115 & 7168) | (57344 & i11115) | (i11115 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    ndVar2 = ndVarR;
                    eVar2 = eVar4;
                    z8 = z9;
                    mVar4 = mVar5;
                    function5 = function7;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    z8 = z6;
                    ndVar2 = ndVarR;
                    mVar4 = mVar3;
                    function5 = function3E;
                }
                function6 = function3E2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.yd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            function3E2 = function4;
            if ((i8 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i13 != 0) {
                        function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                    }
                    if (i15 != 0) {
                        function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                    }
                    z9 = z6;
                    function7 = function3E;
                    mVar5 = mVar3;
                    eVar4 = eVar3;
                } else {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i13 != 0) {
                        function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                    }
                    if (i15 != 0) {
                        function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                    }
                    z9 = z6;
                    function7 = function3E;
                    mVar5 = mVar3;
                    eVar4 = eVar3;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                }
                if (heVar2.r() >= 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                int i11116 = i8 >> 3;
                k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i11116 & 14) | ((i8 << 3) & 112) | (i11116 & 7168) | (57344 & i11116) | (i11116 & 458752));
                if (w.P()) {
                    w.X();
                }
                ndVar2 = ndVarR;
                eVar2 = eVar4;
                z8 = z9;
                mVar4 = mVar5;
                function5 = function7;
            } else {
                mVarA.n();
                eVar2 = eVar;
                z8 = z6;
                ndVar2 = ndVarR;
                mVar4 = mVar3;
                function5 = function3E;
            }
            function6 = function3E2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.yd
                    public final Object invoke(Object obj, Object obj2) {
                        return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        mVar3 = mVar;
        i13 = i7 & 32;
        if (i13 != 0) {
            if ((196608 & i6) == 0) {
                function3E = function3;
                if (mVarA.P(function3E)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i8 |= i14;
            }
            i15 = i7 & 64;
            if (i15 != 0) {
                if ((1572864 & i6) == 0) {
                    function3E2 = function4;
                    if (mVarA.P(function3E2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i8 & 599187) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            ndVarR = wd.f15589a.r(mVarA, 6);
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = l.a();
                                mVarA.G(objN);
                            }
                            mVar3 = (f0.m) objN;
                        }
                        if (i13 != 0) {
                            function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                        }
                        if (i15 != 0) {
                            function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                        }
                        z9 = z6;
                        function7 = function3E;
                        mVar5 = mVar3;
                        eVar4 = eVar3;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                    }
                    if (heVar2.r() >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    int i11117 = i8 >> 3;
                    k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i11117 & 14) | ((i8 << 3) & 112) | (i11117 & 7168) | (57344 & i11117) | (i11117 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    ndVar2 = ndVarR;
                    eVar2 = eVar4;
                    z8 = z9;
                    mVar4 = mVar5;
                    function5 = function7;
                } else {
                    mVarA.n();
                    eVar2 = eVar;
                    z8 = z6;
                    ndVar2 = ndVarR;
                    mVar4 = mVar3;
                    function5 = function3E;
                }
                function6 = function3E2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.yd
                        public final Object invoke(Object obj, Object obj2) {
                            return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            function3E2 = function4;
            if ((i8 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i13 != 0) {
                        function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                    }
                    if (i15 != 0) {
                        function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                    }
                    z9 = z6;
                    function7 = function3E;
                    mVar5 = mVar3;
                    eVar4 = eVar3;
                } else {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i13 != 0) {
                        function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                    }
                    if (i15 != 0) {
                        function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                    }
                    z9 = z6;
                    function7 = function3E;
                    mVar5 = mVar3;
                    eVar4 = eVar3;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                }
                if (heVar2.r() >= 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                int i11118 = i8 >> 3;
                k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i11118 & 14) | ((i8 << 3) & 112) | (i11118 & 7168) | (57344 & i11118) | (i11118 & 458752));
                if (w.P()) {
                    w.X();
                }
                ndVar2 = ndVarR;
                eVar2 = eVar4;
                z8 = z9;
                mVar4 = mVar5;
                function5 = function7;
            } else {
                mVarA.n();
                eVar2 = eVar;
                z8 = z6;
                ndVar2 = ndVarR;
                mVar4 = mVar3;
                function5 = function3E;
            }
            function6 = function3E2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.yd
                    public final Object invoke(Object obj, Object obj2) {
                        return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        function3E = function3;
        i15 = i7 & 64;
        if (i15 != 0) {
            if ((1572864 & i6) == 0) {
                function3E2 = function4;
                if (mVarA.P(function3E2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i8 & 599187) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i13 != 0) {
                        function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                    }
                    if (i15 != 0) {
                        function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                    }
                    z9 = z6;
                    function7 = function3E;
                    mVar5 = mVar3;
                    eVar4 = eVar3;
                } else {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        ndVarR = wd.f15589a.r(mVarA, 6);
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = l.a();
                            mVarA.G(objN);
                        }
                        mVar3 = (f0.m) objN;
                    }
                    if (i13 != 0) {
                        function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                    }
                    if (i15 != 0) {
                        function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                    }
                    z9 = z6;
                    function7 = function3E;
                    mVar5 = mVar3;
                    eVar4 = eVar3;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                }
                if (heVar2.r() >= 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                int i11119 = i8 >> 3;
                k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i11119 & 14) | ((i8 << 3) & 112) | (i11119 & 7168) | (57344 & i11119) | (i11119 & 458752));
                if (w.P()) {
                    w.X();
                }
                ndVar2 = ndVarR;
                eVar2 = eVar4;
                z8 = z9;
                mVar4 = mVar5;
                function5 = function7;
            } else {
                mVarA.n();
                eVar2 = eVar;
                z8 = z6;
                ndVar2 = ndVarR;
                mVar4 = mVar3;
                function5 = function3E;
            }
            function6 = function3E2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.yd
                    public final Object invoke(Object obj, Object obj2) {
                        return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 1572864;
        function3E2 = function4;
        if ((i8 & 599187) != 599186) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i17 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    ndVarR = wd.f15589a.r(mVarA, 6);
                }
                if (i11 != 0) {
                    objN = mVarA.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = l.a();
                        mVarA.G(objN);
                    }
                    mVar3 = (f0.m) objN;
                }
                if (i13 != 0) {
                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                }
                if (i15 != 0) {
                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                }
                z9 = z6;
                function7 = function3E;
                mVar5 = mVar3;
                eVar4 = eVar3;
            } else {
                if (i17 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    ndVarR = wd.f15589a.r(mVarA, 6);
                }
                if (i11 != 0) {
                    objN = mVarA.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = l.a();
                        mVarA.G(objN);
                    }
                    mVar3 = (f0.m) objN;
                }
                if (i13 != 0) {
                    function3E = v1.v.e(-2100927368, true, new b(mVar3, ndVarR, z6), mVarA, 54);
                }
                if (i15 != 0) {
                    function3E2 = v1.v.e(-81224541, true, new c(z6, ndVarR), mVarA, 54);
                }
                z9 = z6;
                function7 = function3E;
                mVar5 = mVar3;
                eVar4 = eVar3;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(409861960, i8, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
            }
            if (heVar2.r() >= 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            int i111110 = i8 >> 3;
            k(eVar4, heVar2, z9, mVar5, function7, function3E2, mVarA, (i8 & 896) | (i111110 & 14) | ((i8 << 3) & 112) | (i111110 & 7168) | (57344 & i111110) | (i111110 & 458752));
            if (w.P()) {
                w.X();
            }
            ndVar2 = ndVarR;
            eVar2 = eVar4;
            z8 = z9;
            mVar4 = mVar5;
            function5 = function7;
        } else {
            mVarA.n();
            eVar2 = eVar;
            z8 = z6;
            ndVar2 = ndVarR;
            mVar4 = mVar3;
            function5 = function3E;
        }
        function6 = function3E2;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.yd
                public final Object invoke(Object obj, Object obj2) {
                    return de.j(heVar, eVar2, z8, ndVar2, mVar4, function5, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(float f6, Function1 function1, androidx.compose.ui.e eVar, boolean z5, Function0 function0, nd ndVar, f0.m mVar, int i6, Function3 function3, Function3 function4, ClosedFloatingPointRange closedFloatingPointRange, int i7, int i8, int i9, m mVar2, int i10) {
        g(f6, function1, eVar, z5, function0, ndVar, mVar, i6, function3, function4, closedFloatingPointRange, mVar2, b3.a(i7 | 1), b3.a(i8), i9);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(he heVar, androidx.compose.ui.e eVar, boolean z5, nd ndVar, f0.m mVar, Function3 function3, Function3 function4, int i6, int i7, m mVar2, int i8) {
        h(heVar, eVar, z5, ndVar, mVar, function3, function4, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void k(final androidx.compose.ui.e eVar, he heVar, final boolean z5, f0.m mVar, final Function3<? super he, ? super m, ? super Integer, Unit> function3, Function3<? super he, ? super m, ? super Integer, Unit> function4, m mVar2, final int i6) {
        int i7;
        final he heVar2;
        f0.m mVar3;
        Function3<? super he, ? super m, ? super Integer, Unit> function5 = function4;
        m mVarA = mVar2.A(898172835);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(heVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.t(z5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(mVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.P(function3) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.P(function5) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i7) != 74898, i7 & 1)) {
            if (w.P()) {
                w.Y(898172835, i7, -1, "androidx.compose.material3.SliderImpl (Slider.kt:750)");
            }
            heVar.K(mVarA.l(g1.l()) == t.Rtl);
            boolean z6 = (heVar.n() == j1.Horizontal && heVar.B()) || (heVar.n() == j1.Vertical && heVar.q());
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            androidx.compose.ui.e eVarD = D(companion, heVar, mVar, z5);
            int i8 = i7;
            j1 j1VarN = heVar.n();
            boolean z7 = z6;
            boolean zA = heVar.A();
            boolean zP = mVarA.P(heVar);
            Object objN = mVarA.N();
            if (zP || objN == m.INSTANCE.a()) {
                objN = new g(heVar, null);
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarI = C0305u0.i(companion, heVar, j1VarN, z5, mVar, zA, null, (Function3) objN, z7, 32, null);
            mVar3 = mVar;
            heVar2 = heVar;
            j1 j1VarN2 = heVar2.n();
            j1 j1Var = j1.Vertical;
            androidx.compose.ui.e eVarA = j1VarN2 == j1Var ? i3.A(androidx.compose.ui.layout.i.b(companion, od.THUMB), null, false, 3, null) : i3.E(androidx.compose.ui.layout.i.b(companion, od.THUMB), null, false, 3, null);
            androidx.compose.ui.e eVarThen = z(q0.a(A(i3.p(w7.h(eVar), heVar2.n() == j1Var ? f13061a : f13062b, heVar2.n() == j1Var ? f13062b : f13061a, 0.0f, 0.0f, 12, null), heVar2, z5), z5, mVar3), z5, heVar2.r(), heVar2.y(), heVar2.x(), z7, heVar2.l(), heVar2.m()).then(eVarD).then(eVarI);
            boolean zP2 = mVarA.P(heVar2);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == m.INSTANCE.a()) {
                objN2 = new f(heVar2);
                mVarA.G(objN2);
            }
            d0 d0Var = (d0) objN2;
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarThen);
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0Var, companion2.e());
            z4.b(mVarA2, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion2.f());
            boolean zP3 = mVarA.P(heVar2);
            Object objN3 = mVarA.N();
            if (zP3 || objN3 == m.INSTANCE.a()) {
                objN3 = new Function1() { // from class: i1.zd
                    public final Object invoke(Object obj) {
                        return de.l(heVar2, (r) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarA2 = s.a(eVarA, (Function1) objN3);
            b2.e.Companion companion3 = b2.e.INSTANCE;
            d0 d0VarI = q.i(companion3.o(), false);
            int iA2 = p008n1.h.a(mVarA, 0);
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarA2);
            Function0<z2.g> function0A2 = companion2.a();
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
            Function2<z2.g, Integer, Unit> function2B2 = companion2.b();
            if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                mVarA3.G(Integer.valueOf(iA2));
                mVarA3.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA3, eVarE2, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            int i9 = (i8 >> 3) & 14;
            function3.invoke(heVar2, mVarA, Integer.valueOf(((i8 >> 9) & 112) | i9));
            mVarA.i();
            androidx.compose.ui.e eVarB = androidx.compose.ui.layout.i.b(companion, od.TRACK);
            d0 d0VarI2 = q.i(companion3.o(), false);
            int iA3 = p008n1.h.a(mVarA, 0);
            i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarB);
            Function0<z2.g> function0A3 = companion2.a();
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
            Function2<z2.g, Integer, Unit> function2B3 = companion2.b();
            if (mVarA4.getInserting() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iA3))) {
                mVarA4.G(Integer.valueOf(iA3));
                mVarA4.c(Integer.valueOf(iA3), function2B3);
            }
            z4.b(mVarA4, eVarE3, companion2.f());
            function5 = function4;
            function5.invoke(heVar2, mVarA, Integer.valueOf(i9 | ((i8 >> 12) & 112)));
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            heVar2 = heVar;
            mVar3 = mVar;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final he heVar3 = heVar2;
            final f0.m mVar4 = mVar3;
            final Function3<? super he, ? super m, ? super Integer, Unit> function6 = function5;
            w3VarC.a(new Function2() { // from class: i1.ae
                public final Object invoke(Object obj, Object obj2) {
                    return de.m(eVar, heVar3, z5, mVar4, function3, function6, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(he heVar, r rVar) {
        heVar.M((int) (rVar.getPackedValue() >> 32));
        heVar.L((int) (rVar.getPackedValue() & 4294967295L));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.e eVar, he heVar, boolean z5, f0.m mVar, Function3 function3, Function3 function4, int i6, m mVar2, int i7) {
        k(eVar, heVar, z5, mVar, function3, function4, mVar2, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float u(float f6, float f7, float f8) {
        float f9 = f7 - f6;
        return RangesKt.coerceIn(f9 == 0.0f ? 0.0f : (f8 - f6) / f9, 0.0f, 1.0f);
    }

    private static final String v(float f6) {
        return String.valueOf(MathKt.roundToInt(f6 * 100) / 100.0f);
    }

    @NotNull
    public static final z0 w() {
        return f13068h;
    }

    public static final float x() {
        return f13061a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float y(float f6, float f7, float f8, float f9, float f10) {
        return z3.c.b(f9, f10, u(f6, f7, f8));
    }

    private static final androidx.compose.ui.e z(androidx.compose.ui.e eVar, boolean z5, int i6, ClosedFloatingPointRange<Float> closedFloatingPointRange, float f6, boolean z6, Function1<? super Float, Unit> function1, Function0<Unit> function0) {
        if (i6 >= 0) {
            return androidx.compose.ui.input.key.a.a(eVar, new h(z5, function1, closedFloatingPointRange, i6, z6, f6, function0));
        }
        throw new IllegalArgumentException("steps should be >= 0");
    }
}
