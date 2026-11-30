package androidx.compose.animation;

import a0.e4;
import a0.h0;
import a0.i2;
import a0.o1;
import a0.q3;
import a0.t2;
import a0.w2;
import androidx.compose.animation.f;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;
import p008n1.v4;
import p010z.ChangeSize;
import p010z.Fade;
import p010z.Scale;
import p010z.Slide;
import p010z.TransitionData;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001a)\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001aB\u0010\u0012\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000b0\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aB\u0010\u0015\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000b0\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u001a\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aX\u0010!\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b!\u0010\"\u001aX\u0010%\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b%\u0010&\u001aX\u0010+\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020'2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010*\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b()\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b+\u0010,\u001aX\u00100\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020-2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010/\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b0\u00101\u001aX\u00103\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020'2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u00102\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b()\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b3\u00104\u001aX\u00106\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020-2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u00105\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b6\u00107\u001aD\u00109\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u00108\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b()\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b9\u0010\u0013\u001aD\u0010;\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u0010:\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b;\u0010\u0013\u001aD\u0010=\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u0010<\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b()\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b=\u0010\u0016\u001aD\u0010?\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u0010>\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b?\u0010\u0016\u001a\u0013\u0010@\u001a\u00020\u001c*\u00020'H\u0002¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010B\u001a\u00020\u001c*\u00020-H\u0002¢\u0006\u0004\bB\u0010C\u001aA\u0010M\u001a\u00020L*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\b2\u000e\b\u0002\u0010I\u001a\b\u0012\u0004\u0012\u00020\u001e0H2\u0006\u0010K\u001a\u00020JH\u0001¢\u0006\u0004\bM\u0010N\u001a!\u0010O\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020\u0004H\u0001¢\u0006\u0004\bO\u0010P\u001a!\u0010Q\u001a\u00020\b*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010G\u001a\u00020\bH\u0001¢\u0006\u0004\bQ\u0010R\u001a1\u0010T\u001a\u00020S*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\b2\u0006\u0010K\u001a\u00020JH\u0003¢\u0006\u0004\bT\u0010U\" \u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020W0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y\"\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00010[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]\"\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u000b0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010]\"\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\r0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010]¨\u0006e²\u0006\u000e\u0010c\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010d\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"La0/h0;", "", "animationSpec", "initialAlpha", "Landroidx/compose/animation/h;", "n", "(La0/h0;F)Landroidx/compose/animation/h;", "targetAlpha", "Landroidx/compose/animation/j;", "p", "(La0/h0;F)Landroidx/compose/animation/j;", "Lx3/n;", "Lkotlin/Function1;", "Lx3/r;", "Lkotlin/ParameterName;", "name", "fullSize", "initialOffset", "z", "(La0/h0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/h;", "targetOffset", "E", "(La0/h0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/j;", "initialScale", "Landroidx/compose/ui/graphics/f2;", "transformOrigin", "r", "(La0/h0;FJ)Landroidx/compose/animation/h;", "Lb2/e;", "expandFrom", "", "clip", "initialSize", "j", "(La0/h0;Lb2/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/h;", "shrinkTowards", "targetSize", "v", "(La0/h0;Lb2/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/j;", "Lb2/e$b;", "", "fullWidth", "initialWidth", "h", "(La0/h0;Lb2/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/h;", "Lb2/e$c;", "fullHeight", "initialHeight", "l", "(La0/h0;Lb2/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/h;", "targetWidth", "t", "(La0/h0;Lb2/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/j;", "targetHeight", "x", "(La0/h0;Lb2/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/j;", "initialOffsetX", "A", "initialOffsetY", "C", "targetOffsetX", "F", "targetOffsetY", "H", "J", "(Lb2/e$b;)Lb2/e;", "K", "(Lb2/e$c;)Lb2/e;", "La0/i2;", "Lz/k;", "enter", "exit", "Lkotlin/Function0;", "isEnabled", "", "label", "Landroidx/compose/ui/e;", "g", "(La0/i2;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ln1/m;II)Landroidx/compose/ui/e;", "L", "(La0/i2;Landroidx/compose/animation/h;Ln1/m;I)Landroidx/compose/animation/h;", "O", "(La0/i2;Landroidx/compose/animation/j;Ln1/m;I)Landroidx/compose/animation/j;", "Lz/p;", "e", "(La0/i2;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Ljava/lang/String;Ln1/m;I)Lz/p;", "La0/w2;", "La0/p;", "a", "La0/w2;", "TransformOriginVectorConverter", "La0/o1;", "b", "La0/o1;", "DefaultAlphaAndScaleSpring", "c", "DefaultOffsetAnimationSpec", "d", "DefaultSizeAnimationSpec", "activeEnter", "activeExit", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1274:1\n1282#2,6:1275\n1282#2,6:1281\n1282#2,6:1287\n1282#2,6:1293\n1282#2,6:1299\n1282#2,6:1305\n1282#2,6:1311\n1282#2,6:1317\n1282#2,6:1323\n1282#2,6:1329\n85#3:1335\n117#3,2:1336\n85#3:1338\n117#3,2:1339\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n*L\n859#1:1275,6\n871#1:1281,6\n877#1:1287,6\n884#1:1293,6\n893#1:1299,6\n914#1:1305,6\n934#1:1311,6\n969#1:1317,6\n977#1:1323,6\n989#1:1329,6\n914#1:1335\n914#1:1336,2\n934#1:1338\n934#1:1339,2\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<f2, a0.p> f2825a = q3.K(a.f2829l, b.f2831l);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final o1<Float> f2826b = a0.l.j(0.0f, 400.0f, null, 5, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final o1<x3.n> f2827c = a0.l.j(0.0f, 400.0f, x3.n.c(e4.e(x3.n.INSTANCE)), 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final o1<x3.r> f2828d = a0.l.j(0.0f, 400.0f, x3.r.b(e4.f(x3.r.INSTANCE)), 1, null);

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/f2;", "it", "La0/p;", "a", "(J)La0/p;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<f2, a0.p> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f2829l = new a();

        a() {
            super(1);
        }

        public final a0.p a(long j6) {
            return new a0.p(f2.f(j6), f2.g(j6));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((f2) obj).getPackedValue());
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx3/r;", "it", "Lx3/n;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1274:1\n54#2:1275\n85#3:1276\n80#3:1278\n32#4:1277\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutHorizontally$2\n*L\n760#1:1275\n760#1:1276\n760#1:1278\n760#1:1277\n*E\n"})
    static final class a0 extends Lambda implements Function1<x3.r, x3.n> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2830l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a0(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2830l = function1;
        }

        public final long a(long j6) {
            return x3.n.d((((long) ((Number) this.f2830l.invoke(Integer.valueOf((int) (j6 >> 32)))).intValue()) << 32) | (((long) 0) & 4294967295L));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return x3.n.c(a(((x3.r) obj).getPackedValue()));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"La0/p;", "it", "Landroidx/compose/ui/graphics/f2;", "a", "(La0/p;)J"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<a0.p, f2> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f2831l = new b();

        b() {
            super(1);
        }

        public final long a(a0.p pVar) {
            return g2.a(pVar.getV1(), pVar.getV2());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return f2.b(a((a0.p) obj));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class b0 extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b0 f2832l = new b0();

        b0() {
            super(1);
        }

        public final Integer a(int i6) {
            return Integer.valueOf((-i6) / 2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"La0/i2$b;", "Lz/k;", "La0/h0;", "", "a", "(La0/i2$b;)La0/h0;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<i2.b<p010z.k>, h0<Float>> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f2833l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f2834p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.animation.h hVar, androidx.compose.animation.j jVar) {
            super(1);
            this.f2833l = hVar;
            this.f2834p = jVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<Float> invoke(i2.b<p010z.k> bVar) {
            h0<Float> h0VarB;
            h0<Float> h0VarB2;
            p010z.k kVar = p010z.k.PreEnter;
            p010z.k kVar2 = p010z.k.Visible;
            if (bVar.b(kVar, kVar2)) {
                Fade fade = this.f2833l.getData().getFade();
                return (fade == null || (h0VarB2 = fade.b()) == null) ? f.f2826b : h0VarB2;
            }
            if (!bVar.b(kVar2, p010z.k.PostExit)) {
                return f.f2826b;
            }
            Fade fade2 = this.f2834p.getData().getFade();
            return (fade2 == null || (h0VarB = fade2.b()) == null) ? f.f2826b : h0VarB;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx3/r;", "it", "Lx3/n;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1274:1\n59#2:1275\n90#3:1276\n80#3:1278\n32#4:1277\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutVertically$2\n*L\n788#1:1275\n788#1:1276\n788#1:1278\n788#1:1277\n*E\n"})
    static final class c0 extends Lambda implements Function1<x3.r, x3.n> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2835l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c0(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2835l = function1;
        }

        public final long a(long j6) {
            return x3.n.d((((long) 0) << 32) | (4294967295L & ((long) ((Number) this.f2835l.invoke(Integer.valueOf((int) (j6 & 4294967295L)))).intValue())));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return x3.n.c(a(((x3.r) obj).getPackedValue()));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz/k;", "it", "", "a", "(Lz/k;)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function1<p010z.k, Float> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f2836l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f2837p;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2838a;

            static {
                int[] iArr = new int[p010z.k.values().length];
                try {
                    iArr[p010z.k.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p010z.k.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p010z.k.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f2838a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.animation.h hVar, androidx.compose.animation.j jVar) {
            super(1);
            this.f2836l = hVar;
            this.f2837p = jVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(p010z.k kVar) throws NoWhenBranchMatchedException {
            int i6 = a.f2838a[kVar.ordinal()];
            float alpha = 1.0f;
            if (i6 != 1) {
                if (i6 == 2) {
                    Fade fade = this.f2836l.getData().getFade();
                    if (fade != null) {
                        alpha = fade.getAlpha();
                    }
                } else {
                    if (i6 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Fade fade2 = this.f2837p.getData().getFade();
                    if (fade2 != null) {
                        alpha = fade2.getAlpha();
                    }
                }
            }
            return Float.valueOf(alpha);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "", "a", "(Landroidx/compose/ui/graphics/x0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function1<x0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v4<Float> f2839l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ v4<Float> f2840p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ v4<f2> f2841q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(v4<Float> v4Var, v4<Float> v4Var2, v4<f2> v4Var3) {
            super(1);
            this.f2839l = v4Var;
            this.f2840p = v4Var2;
            this.f2841q = v4Var3;
        }

        public final void a(x0 x0Var) {
            v4<Float> v4Var = this.f2839l;
            x0Var.c(v4Var != null ? v4Var.getValue().floatValue() : 1.0f);
            v4<Float> v4Var2 = this.f2840p;
            x0Var.z(v4Var2 != null ? v4Var2.getValue().floatValue() : 1.0f);
            v4<Float> v4Var3 = this.f2840p;
            x0Var.D(v4Var3 != null ? v4Var3.getValue().floatValue() : 1.0f);
            v4<f2> v4Var4 = this.f2841q;
            x0Var.e0(v4Var4 != null ? v4Var4.getValue().getPackedValue() : f2.INSTANCE.a());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((x0) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.f$f, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"La0/i2$b;", "Lz/k;", "La0/h0;", "", "a", "(La0/i2$b;)La0/h0;"}, k = 3, mv = {2, 0, 0})
    static final class C0026f extends Lambda implements Function1<i2.b<p010z.k>, h0<Float>> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f2842l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f2843p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0026f(androidx.compose.animation.h hVar, androidx.compose.animation.j jVar) {
            super(1);
            this.f2842l = hVar;
            this.f2843p = jVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<Float> invoke(i2.b<p010z.k> bVar) {
            h0<Float> h0VarA;
            h0<Float> h0VarA2;
            p010z.k kVar = p010z.k.PreEnter;
            p010z.k kVar2 = p010z.k.Visible;
            if (bVar.b(kVar, kVar2)) {
                Scale scale = this.f2842l.getData().getScale();
                return (scale == null || (h0VarA2 = scale.a()) == null) ? f.f2826b : h0VarA2;
            }
            if (!bVar.b(kVar2, p010z.k.PostExit)) {
                return f.f2826b;
            }
            Scale scale2 = this.f2843p.getData().getScale();
            return (scale2 == null || (h0VarA = scale2.a()) == null) ? f.f2826b : h0VarA;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz/k;", "it", "", "a", "(Lz/k;)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
    static final class g extends Lambda implements Function1<p010z.k, Float> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f2844l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f2845p;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2846a;

            static {
                int[] iArr = new int[p010z.k.values().length];
                try {
                    iArr[p010z.k.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p010z.k.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p010z.k.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f2846a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(androidx.compose.animation.h hVar, androidx.compose.animation.j jVar) {
            super(1);
            this.f2844l = hVar;
            this.f2845p = jVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(p010z.k kVar) throws NoWhenBranchMatchedException {
            int i6 = a.f2846a[kVar.ordinal()];
            float scale = 1.0f;
            if (i6 != 1) {
                if (i6 == 2) {
                    Scale scale2 = this.f2844l.getData().getScale();
                    if (scale2 != null) {
                        scale = scale2.getScale();
                    }
                } else {
                    if (i6 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Scale scale3 = this.f2845p.getData().getScale();
                    if (scale3 != null) {
                        scale = scale3.getScale();
                    }
                }
            }
            return Float.valueOf(scale);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"La0/i2$b;", "Lz/k;", "La0/h0;", "Landroidx/compose/ui/graphics/f2;", "a", "(La0/i2$b;)La0/h0;"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function1<i2.b<p010z.k>, h0<f2>> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final h f2847l = new h();

        h() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<f2> invoke(i2.b<p010z.k> bVar) {
            return a0.l.j(0.0f, 0.0f, null, 7, null);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz/k;", "it", "Landroidx/compose/ui/graphics/f2;", "a", "(Lz/k;)J"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function1<p010z.k, f2> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ f2 f2848l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f2849p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f2850q;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2851a;

            static {
                int[] iArr = new int[p010z.k.values().length];
                try {
                    iArr[p010z.k.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p010z.k.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p010z.k.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f2851a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(f2 f2Var, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar) {
            super(1);
            this.f2848l = f2Var;
            this.f2849p = hVar;
            this.f2850q = jVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final long a(p010z.k kVar) throws NoWhenBranchMatchedException {
            f2 f2VarB;
            long transformOrigin;
            long transformOrigin2;
            int i6 = a.f2851a[kVar.ordinal()];
            if (i6 != 1) {
                f2VarB = null;
                if (i6 == 2) {
                    Scale scale = this.f2849p.getData().getScale();
                    if (scale != null) {
                        transformOrigin = scale.getTransformOrigin();
                    } else {
                        Scale scale2 = this.f2850q.getData().getScale();
                        if (scale2 != null) {
                            transformOrigin = scale2.getTransformOrigin();
                        }
                    }
                    f2VarB = f2.b(transformOrigin);
                } else {
                    if (i6 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Scale scale3 = this.f2850q.getData().getScale();
                    if (scale3 != null) {
                        transformOrigin2 = scale3.getTransformOrigin();
                    } else {
                        Scale scale4 = this.f2849p.getData().getScale();
                        if (scale4 != null) {
                            transformOrigin2 = scale4.getTransformOrigin();
                        }
                    }
                    f2VarB = f2.b(transformOrigin2);
                }
            } else {
                f2VarB = this.f2848l;
            }
            return f2VarB != null ? f2VarB.getPackedValue() : f2.INSTANCE.a();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return f2.b(a((p010z.k) obj));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final j f2852l = new j();

        j() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m6invoke() {
            return Boolean.TRUE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "", "a", "(Landroidx/compose/ui/graphics/x0;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends Lambda implements Function1<x0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f2853l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f2854p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(boolean z5, Function0<Boolean> function0) {
            super(1);
            this.f2853l = z5;
            this.f2854p = function0;
        }

        public final void a(x0 x0Var) {
            x0Var.i(!this.f2853l && ((Boolean) this.f2854p.invoke()).booleanValue());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((x0) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class l extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final l f2855l = new l();

        l() {
            super(1);
        }

        public final Integer a(int i6) {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1274:1\n54#2:1275\n59#2:1277\n85#3:1276\n90#3:1278\n80#3:1280\n30#4:1279\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandHorizontally$2\n*L\n554#1:1275\n554#1:1277\n554#1:1276\n554#1:1278\n554#1:1280\n554#1:1279\n*E\n"})
    static final class m extends Lambda implements Function1<x3.r, x3.r> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2856l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        m(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2856l = function1;
        }

        public final long a(long j6) {
            return x3.r.c((((long) ((int) (j6 & 4294967295L))) & 4294967295L) | (((long) ((Number) this.f2856l.invoke(Integer.valueOf((int) (j6 >> 32)))).intValue()) << 32));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return x3.r.b(a(((x3.r) obj).getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandIn$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1274:1\n30#2:1275\n80#3:1276\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandIn$1\n*L\n473#1:1275\n473#1:1276\n*E\n"})
    public static final class n extends Lambda implements Function1<x3.r, x3.r> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final n f2857l = new n();

        n() {
            super(1);
        }

        public final long a(long j6) {
            long j7 = 0;
            return x3.r.c((j7 & 4294967295L) | (j7 << 32));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return x3.r.b(a(((x3.r) obj).getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class o extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final o f2858l = new o();

        o() {
            super(1);
        }

        public final Integer a(int i6) {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1274:1\n54#2:1275\n59#2:1277\n85#3:1276\n90#3:1278\n80#3:1280\n30#4:1279\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandVertically$2\n*L\n592#1:1275\n592#1:1277\n592#1:1276\n592#1:1278\n592#1:1280\n592#1:1279\n*E\n"})
    static final class p extends Lambda implements Function1<x3.r, x3.r> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2859l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        p(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2859l = function1;
        }

        public final long a(long j6) {
            return x3.r.c((((long) ((int) (j6 >> 32))) << 32) | (((long) ((Number) this.f2859l.invoke(Integer.valueOf((int) (j6 & 4294967295L)))).intValue()) & 4294967295L));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return x3.r.b(a(((x3.r) obj).getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class q extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final q f2860l = new q();

        q() {
            super(1);
        }

        public final Integer a(int i6) {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1274:1\n54#2:1275\n59#2:1277\n85#3:1276\n90#3:1278\n80#3:1280\n30#4:1279\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkHorizontally$2\n*L\n631#1:1275\n631#1:1277\n631#1:1276\n631#1:1278\n631#1:1280\n631#1:1279\n*E\n"})
    static final class r extends Lambda implements Function1<x3.r, x3.r> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2861l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        r(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2861l = function1;
        }

        public final long a(long j6) {
            return x3.r.c((((long) ((int) (j6 & 4294967295L))) & 4294967295L) | (((long) ((Number) this.f2861l.invoke(Integer.valueOf((int) (j6 >> 32)))).intValue()) << 32));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return x3.r.b(a(((x3.r) obj).getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkOut$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1274:1\n30#2:1275\n80#3:1276\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkOut$1\n*L\n513#1:1275\n513#1:1276\n*E\n"})
    public static final class s extends Lambda implements Function1<x3.r, x3.r> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final s f2862l = new s();

        s() {
            super(1);
        }

        public final long a(long j6) {
            long j7 = 0;
            return x3.r.c((j7 & 4294967295L) | (j7 << 32));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return x3.r.b(a(((x3.r) obj).getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class t extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final t f2863l = new t();

        t() {
            super(1);
        }

        public final Integer a(int i6) {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1274:1\n54#2:1275\n59#2:1277\n85#3:1276\n90#3:1278\n80#3:1280\n30#4:1279\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkVertically$2\n*L\n670#1:1275\n670#1:1277\n670#1:1276\n670#1:1278\n670#1:1280\n670#1:1279\n*E\n"})
    static final class u extends Lambda implements Function1<x3.r, x3.r> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2864l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        u(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2864l = function1;
        }

        public final long a(long j6) {
            return x3.r.c((((long) ((int) (j6 >> 32))) << 32) | (((long) ((Number) this.f2864l.invoke(Integer.valueOf((int) (j6 & 4294967295L)))).intValue()) & 4294967295L));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return x3.r.b(a(((x3.r) obj).getPackedValue()));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class v extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final v f2865l = new v();

        v() {
            super(1);
        }

        public final Integer a(int i6) {
            return Integer.valueOf((-i6) / 2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx3/r;", "it", "Lx3/n;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1274:1\n54#2:1275\n85#3:1276\n80#3:1278\n32#4:1277\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInHorizontally$2\n*L\n700#1:1275\n700#1:1276\n700#1:1278\n700#1:1277\n*E\n"})
    static final class w extends Lambda implements Function1<x3.r, x3.n> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2866l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        w(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2866l = function1;
        }

        public final long a(long j6) {
            return x3.n.d((((long) ((Number) this.f2866l.invoke(Integer.valueOf((int) (j6 >> 32)))).intValue()) << 32) | (((long) 0) & 4294967295L));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return x3.n.c(a(((x3.r) obj).getPackedValue()));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class x extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final x f2867l = new x();

        x() {
            super(1);
        }

        public final Integer a(int i6) {
            return Integer.valueOf((-i6) / 2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx3/r;", "it", "Lx3/n;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1274:1\n59#2:1275\n90#3:1276\n80#3:1278\n32#4:1277\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInVertically$2\n*L\n730#1:1275\n730#1:1276\n730#1:1278\n730#1:1277\n*E\n"})
    static final class y extends Lambda implements Function1<x3.r, x3.n> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2868l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        y(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2868l = function1;
        }

        public final long a(long j6) {
            return x3.n.d((((long) 0) << 32) | (4294967295L & ((long) ((Number) this.f2868l.invoke(Integer.valueOf((int) (j6 & 4294967295L)))).intValue())));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return x3.n.c(a(((x3.r) obj).getPackedValue()));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class z extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final z f2869l = new z();

        z() {
            super(1);
        }

        public final Integer a(int i6) {
            return Integer.valueOf((-i6) / 2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @NotNull
    public static final androidx.compose.animation.h A(@NotNull h0<x3.n> h0Var, @NotNull Function1<? super Integer, Integer> function1) {
        return z(h0Var, new w(function1));
    }

    public static /* synthetic */ androidx.compose.animation.h B(h0 h0Var, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, x3.n.c(e4.e(x3.n.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            function1 = v.f2865l;
        }
        return A(h0Var, function1);
    }

    @NotNull
    public static final androidx.compose.animation.h C(@NotNull h0<x3.n> h0Var, @NotNull Function1<? super Integer, Integer> function1) {
        return z(h0Var, new y(function1));
    }

    public static /* synthetic */ androidx.compose.animation.h D(h0 h0Var, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, x3.n.c(e4.e(x3.n.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            function1 = x.f2867l;
        }
        return C(h0Var, function1);
    }

    @NotNull
    public static final androidx.compose.animation.j E(@NotNull h0<x3.n> h0Var, @NotNull Function1<? super x3.r, x3.n> function1) {
        return new androidx.compose.animation.k(new TransitionData(null, new Slide(function1, h0Var), null, null, false, null, 61, null));
    }

    @NotNull
    public static final androidx.compose.animation.j F(@NotNull h0<x3.n> h0Var, @NotNull Function1<? super Integer, Integer> function1) {
        return E(h0Var, new a0(function1));
    }

    public static /* synthetic */ androidx.compose.animation.j G(h0 h0Var, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, x3.n.c(e4.e(x3.n.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            function1 = z.f2869l;
        }
        return F(h0Var, function1);
    }

    @NotNull
    public static final androidx.compose.animation.j H(@NotNull h0<x3.n> h0Var, @NotNull Function1<? super Integer, Integer> function1) {
        return E(h0Var, new c0(function1));
    }

    public static /* synthetic */ androidx.compose.animation.j I(h0 h0Var, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, x3.n.c(e4.e(x3.n.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            function1 = b0.f2832l;
        }
        return H(h0Var, function1);
    }

    private static final b2.e J(b2.e.b bVar) {
        b2.e.Companion companion = b2.e.INSTANCE;
        if (Intrinsics.areEqual(bVar, companion.k())) {
            return companion.h();
        }
        return Intrinsics.areEqual(bVar, companion.j()) ? companion.f() : companion.e();
    }

    private static final b2.e K(b2.e.c cVar) {
        b2.e.Companion companion = b2.e.INSTANCE;
        if (Intrinsics.areEqual(cVar, companion.l())) {
            return companion.m();
        }
        return Intrinsics.areEqual(cVar, companion.a()) ? companion.b() : companion.e();
    }

    @NotNull
    public static final androidx.compose.animation.h L(@NotNull i2<p010z.k> i2Var, @NotNull androidx.compose.animation.h hVar, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(21614502, i6, -1, "androidx.compose.animation.trackActiveEnter (EnterExitTransition.kt:908)");
        }
        boolean z5 = (((i6 & 14) ^ 6) > 4 && mVar.changed(i2Var)) || (i6 & 6) == 4;
        Object objN = mVar.N();
        if (z5 || objN == p008n1.m.INSTANCE.a()) {
            objN = q4.d(hVar, null, 2, null);
            mVar.G(objN);
        }
        b2 b2Var = (b2) objN;
        if (i2Var.p() == i2Var.w() && i2Var.p() == p010z.k.Visible) {
            if (i2Var.B()) {
                N(b2Var, hVar);
            } else {
                N(b2Var, androidx.compose.animation.h.INSTANCE.a());
            }
        } else if (i2Var.w() == p010z.k.Visible) {
            N(b2Var, M(b2Var).c(hVar));
        }
        androidx.compose.animation.h hVarM = M(b2Var);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return hVarM;
    }

    private static final androidx.compose.animation.h M(b2<androidx.compose.animation.h> b2Var) {
        return b2Var.getValue();
    }

    private static final void N(b2<androidx.compose.animation.h> b2Var, androidx.compose.animation.h hVar) {
        b2Var.setValue(hVar);
    }

    @NotNull
    public static final androidx.compose.animation.j O(@NotNull i2<p010z.k> i2Var, @NotNull androidx.compose.animation.j jVar, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-1363864804, i6, -1, "androidx.compose.animation.trackActiveExit (EnterExitTransition.kt:928)");
        }
        boolean z5 = (((i6 & 14) ^ 6) > 4 && mVar.changed(i2Var)) || (i6 & 6) == 4;
        Object objN = mVar.N();
        if (z5 || objN == p008n1.m.INSTANCE.a()) {
            objN = q4.d(jVar, null, 2, null);
            mVar.G(objN);
        }
        b2 b2Var = (b2) objN;
        if (i2Var.p() == i2Var.w() && i2Var.p() == p010z.k.Visible) {
            if (i2Var.B()) {
                P(b2Var, jVar);
            } else {
                P(b2Var, androidx.compose.animation.j.INSTANCE.a());
            }
        } else if (i2Var.w() != p010z.k.Visible) {
            P(b2Var, Q(b2Var).c(jVar));
        }
        androidx.compose.animation.j jVarQ = Q(b2Var);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return jVarQ;
    }

    private static final void P(b2<androidx.compose.animation.j> b2Var, androidx.compose.animation.j jVar) {
        b2Var.setValue(jVar);
    }

    private static final androidx.compose.animation.j Q(b2<androidx.compose.animation.j> b2Var) {
        return b2Var.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x011e A[PHI: r1
  0x011e: PHI (r1v11 androidx.compose.animation.h) = (r1v9 androidx.compose.animation.h), (r1v12 androidx.compose.animation.h) binds: [B:42:0x011c, B:38:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x012a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0133  */
    /* JADX WARN: Code duplicated, block: B:53:0x0139 A[PHI: r2
  0x0139: PHI (r2v10 androidx.compose.animation.j) = (r2v8 androidx.compose.animation.j), (r2v11 androidx.compose.animation.j) binds: [B:52:0x0137, B:48:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x013b  */
    /* JADX WARN: Code duplicated, block: B:57:0x014b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0151  */
    /* JADX WARN: Code duplicated, block: B:65:0x0163  */
    /* JADX WARN: Code duplicated, block: B:67:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0182  */
    private static final p010z.p e(final i2<p010z.k> i2Var, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, p008n1.m mVar, int i6) {
        final i2.a aVar;
        final i2.a aVar2;
        androidx.compose.animation.h hVar2;
        boolean z5;
        androidx.compose.animation.j jVar2;
        boolean z6;
        boolean zP;
        Object objN;
        p008n1.m mVar2 = mVar;
        if (p008n1.w.P()) {
            p008n1.w.Y(642253525, i6, -1, "androidx.compose.animation.createGraphicsLayerBlock (EnterExitTransition.kt:956)");
        }
        boolean z7 = true;
        boolean z8 = (hVar.getData().getFade() == null && jVar.getData().getFade() == null) ? false : true;
        boolean z9 = (hVar.getData().getScale() == null && jVar.getData().getScale() == null) ? false : true;
        i2.a aVarR = null;
        if (z8) {
            mVar2.s(-703859581);
            w2<Float, a0.o> w2VarO = q3.O(FloatCompanionObject.INSTANCE);
            Object objN2 = mVar2.N();
            if (objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = str + " alpha";
                mVar2.G(objN2);
            }
            i2.a aVarR2 = t2.r(i2Var, w2VarO, (String) objN2, mVar2, (i6 & 14) | 384, 0);
            mVar2 = mVar2;
            mVar2.q();
            aVar = aVarR2;
        } else {
            mVar2.s(-703690136);
            mVar2.q();
            aVar = null;
        }
        if (z9) {
            mVar2.s(-703622493);
            w2<Float, a0.o> w2VarO2 = q3.O(FloatCompanionObject.INSTANCE);
            Object objN3 = mVar2.N();
            if (objN3 == p008n1.m.INSTANCE.a()) {
                objN3 = str + " scale";
                mVar2.G(objN3);
            }
            i2.a aVarR3 = t2.r(i2Var, w2VarO2, (String) objN3, mVar2, (i6 & 14) | 384, 0);
            mVar2.q();
            aVar2 = aVarR3;
        } else {
            mVar2.s(-703453048);
            mVar2.q();
            aVar2 = null;
        }
        if (z9) {
            mVar2.s(-703375392);
            aVarR = t2.r(i2Var, f2825a, "TransformOriginInterruptionHandling", mVar2, (i6 & 14) | 384, 0);
            mVar2.q();
        } else {
            mVar2.s(-703203064);
            mVar2.q();
        }
        boolean zP2 = mVar2.P(aVar);
        if (((i6 & 112) ^ 48) > 32) {
            hVar2 = hVar;
            if (mVar2.changed(hVar2)) {
                z5 = true;
            }
            boolean z10 = zP2 | z5;
            if (((i6 & 896) ^ 384) > 256) {
                jVar2 = jVar;
                if (!mVar2.changed(jVar2)) {
                    z6 = true;
                }
                boolean zP3 = z10 | z6 | mVar2.P(aVar2);
                if ((((i6 & 14) ^ 6) > 4 || !mVar2.changed(i2Var)) && (i6 & 6) != 4) {
                }
                zP = zP3 | z7 | mVar2.P(aVarR);
                objN = mVar2.N();
                if (zP || objN == p008n1.m.INSTANCE.a()) {
                    final androidx.compose.animation.h hVar3 = hVar2;
                    final androidx.compose.animation.j jVar3 = jVar2;
                    final i2.a aVar3 = aVarR;
                    p010z.p pVar = new p010z.p() { // from class: z.l
                        @Override // p010z.p
                        public final Function1 init() {
                            return f.f(aVar, aVar2, i2Var, hVar3, jVar3, aVar3);
                        }
                    };
                    mVar2.G(pVar);
                    objN = pVar;
                }
                p010z.p pVar2 = (p010z.p) objN;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                return pVar2;
            }
            jVar2 = jVar;
            if ((i6 & 384) == 256) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean zP4 = z10 | z6 | mVar2.P(aVar2);
            z7 = ((i6 & 14) ^ 6) > 4 ? false : false;
            zP = zP4 | z7 | mVar2.P(aVarR);
            objN = mVar2.N();
            if (zP) {
                final androidx.compose.animation.h hVar4 = hVar2;
                final androidx.compose.animation.j jVar4 = jVar2;
                final i2.a aVar4 = aVarR;
                p010z.p pVar3 = new p010z.p() { // from class: z.l
                    @Override // p010z.p
                    public final Function1 init() {
                        return f.f(aVar, aVar2, i2Var, hVar4, jVar4, aVar4);
                    }
                };
                mVar2.G(pVar3);
                objN = pVar3;
            } else {
                final androidx.compose.animation.h hVar5 = hVar2;
                final androidx.compose.animation.j jVar5 = jVar2;
                final i2.a aVar5 = aVarR;
                p010z.p pVar4 = new p010z.p() { // from class: z.l
                    @Override // p010z.p
                    public final Function1 init() {
                        return f.f(aVar, aVar2, i2Var, hVar5, jVar5, aVar5);
                    }
                };
                mVar2.G(pVar4);
                objN = pVar4;
            }
            p010z.p pVar5 = (p010z.p) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            return pVar5;
        }
        hVar2 = hVar;
        if ((i6 & 48) == 32) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z11 = zP2 | z5;
        if (((i6 & 896) ^ 384) > 256) {
            jVar2 = jVar;
            if (!mVar2.changed(jVar2)) {
                z6 = true;
            }
            boolean zP5 = z11 | z6 | mVar2.P(aVar2);
            if (((i6 & 14) ^ 6) > 4) {
            }
            zP = zP5 | z7 | mVar2.P(aVarR);
            objN = mVar2.N();
            if (zP) {
                final androidx.compose.animation.h hVar6 = hVar2;
                final androidx.compose.animation.j jVar6 = jVar2;
                final i2.a aVar6 = aVarR;
                p010z.p pVar6 = new p010z.p() { // from class: z.l
                    @Override // p010z.p
                    public final Function1 init() {
                        return f.f(aVar, aVar2, i2Var, hVar6, jVar6, aVar6);
                    }
                };
                mVar2.G(pVar6);
                objN = pVar6;
            } else {
                final androidx.compose.animation.h hVar7 = hVar2;
                final androidx.compose.animation.j jVar7 = jVar2;
                final i2.a aVar7 = aVarR;
                p010z.p pVar7 = new p010z.p() { // from class: z.l
                    @Override // p010z.p
                    public final Function1 init() {
                        return f.f(aVar, aVar2, i2Var, hVar7, jVar7, aVar7);
                    }
                };
                mVar2.G(pVar7);
                objN = pVar7;
            }
            p010z.p pVar8 = (p010z.p) objN;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            return pVar8;
        }
        jVar2 = jVar;
        if ((i6 & 384) == 256) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean zP6 = z11 | z6 | mVar2.P(aVar2);
        if (((i6 & 14) ^ 6) > 4) {
        }
        zP = zP6 | z7 | mVar2.P(aVarR);
        objN = mVar2.N();
        if (zP) {
            final androidx.compose.animation.h hVar8 = hVar2;
            final androidx.compose.animation.j jVar8 = jVar2;
            final i2.a aVar8 = aVarR;
            p010z.p pVar9 = new p010z.p() { // from class: z.l
                @Override // p010z.p
                public final Function1 init() {
                    return f.f(aVar, aVar2, i2Var, hVar8, jVar8, aVar8);
                }
            };
            mVar2.G(pVar9);
            objN = pVar9;
        } else {
            final androidx.compose.animation.h hVar9 = hVar2;
            final androidx.compose.animation.j jVar9 = jVar2;
            final i2.a aVar9 = aVarR;
            p010z.p pVar10 = new p010z.p() { // from class: z.l
                @Override // p010z.p
                public final Function1 init() {
                    return f.f(aVar, aVar2, i2Var, hVar9, jVar9, aVar9);
                }
            };
            mVar2.G(pVar10);
            objN = pVar10;
        }
        p010z.p pVar11 = (p010z.p) objN;
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return pVar11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    public static final Function1 f(i2.a aVar, i2.a aVar2, i2 i2Var, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, i2.a aVar3) {
        f2 f2VarB;
        v4 v4VarA = aVar != null ? aVar.a(new c(hVar, jVar), new d(hVar, jVar)) : null;
        v4 v4VarA2 = aVar2 != null ? aVar2.a(new C0026f(hVar, jVar), new g(hVar, jVar)) : null;
        if (i2Var.p() == p010z.k.PreEnter) {
            Scale scale = hVar.getData().getScale();
            if (scale == null && (scale = jVar.getData().getScale()) == null) {
                f2VarB = null;
            } else {
                f2VarB = f2.b(scale.getTransformOrigin());
            }
        } else {
            Scale scale2 = jVar.getData().getScale();
            if (scale2 == null && (scale2 = hVar.getData().getScale()) == null) {
                f2VarB = null;
            } else {
                f2VarB = f2.b(scale2.getTransformOrigin());
            }
        }
        return new e(v4VarA, v4VarA2, aVar3 != null ? aVar3.a(h.f2847l, new i(f2VarB, hVar, jVar)) : null);
    }

    @NotNull
    public static final androidx.compose.ui.e g(@NotNull i2<p010z.k> i2Var, @NotNull androidx.compose.animation.h hVar, @NotNull androidx.compose.animation.j jVar, @Nullable Function0<Boolean> function0, @NotNull String str, @Nullable p008n1.m mVar, int i6, int i7) {
        Function0<Boolean> function1;
        i2.a aVar;
        i2.a aVar2;
        ChangeSize changeSize;
        if ((i7 & 4) != 0) {
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = j.f2852l;
                mVar.G(objN);
            }
            function1 = (Function0) objN;
        } else {
            function1 = function0;
        }
        if (p008n1.w.P()) {
            p008n1.w.Y(28261782, i6, -1, "androidx.compose.animation.createModifier (EnterExitTransition.kt:860)");
        }
        int i8 = i6 & 14;
        androidx.compose.animation.h hVarL = L(i2Var, hVar, mVar, i6 & 126);
        int i9 = i6 >> 3;
        androidx.compose.animation.j jVarO = O(i2Var, jVar, mVar, (i9 & 112) | i8);
        boolean z5 = true;
        boolean z6 = (hVarL.getData().getSlide() == null && jVarO.getData().getSlide() == null) ? false : true;
        boolean z7 = (hVarL.getData().getChangeSize() == null && jVarO.getData().getChangeSize() == null) ? false : true;
        i2.a aVarR = null;
        if (z6) {
            mVar.s(133838277);
            w2<x3.n, a0.p> w2VarS = q3.S(x3.n.INSTANCE);
            Object objN2 = mVar.N();
            if (objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = str + " slide";
                mVar.G(objN2);
            }
            i2.a aVarR2 = t2.r(i2Var, w2VarS, (String) objN2, mVar, i8 | 384, 0);
            mVar.q();
            aVar = aVarR2;
        } else {
            mVar.s(133944080);
            mVar.q();
            aVar = null;
        }
        if (z7) {
            mVar.s(134035871);
            w2<x3.r, a0.p> w2VarT = q3.T(x3.r.INSTANCE);
            Object objN3 = mVar.N();
            if (objN3 == p008n1.m.INSTANCE.a()) {
                objN3 = str + " shrink/expand";
                mVar.G(objN3);
            }
            i2.a aVarR3 = t2.r(i2Var, w2VarT, (String) objN3, mVar, i8 | 384, 0);
            mVar.q();
            aVar2 = aVarR3;
        } else {
            mVar.s(134146695);
            mVar.q();
            aVar2 = null;
        }
        if (z7) {
            mVar.s(134220321);
            w2<x3.n, a0.p> w2VarS2 = q3.S(x3.n.INSTANCE);
            Object objN4 = mVar.N();
            if (objN4 == p008n1.m.INSTANCE.a()) {
                objN4 = str + " InterruptionHandlingOffset";
                mVar.G(objN4);
            }
            aVarR = t2.r(i2Var, w2VarS2, (String) objN4, mVar, i8 | 384, 0);
            mVar.q();
        } else {
            mVar.s(134390727);
            mVar.q();
        }
        ChangeSize changeSize2 = hVarL.getData().getChangeSize();
        boolean z8 = ((changeSize2 == null || changeSize2.getClip()) && ((changeSize = jVarO.getData().getChangeSize()) == null || changeSize.getClip()) && z7) ? false : true;
        p010z.p pVarE = e(i2Var, hVarL, jVarO, str, mVar, i8 | (i9 & 7168));
        androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
        boolean zT = mVar.t(z8);
        if ((((i6 & 7168) ^ 3072) <= 2048 || !mVar.changed(function1)) && (i6 & 3072) != 2048) {
            z5 = false;
        }
        boolean z9 = zT | z5;
        Object objN5 = mVar.N();
        if (z9 || objN5 == p008n1.m.INSTANCE.a()) {
            objN5 = new k(z8, function1);
            mVar.G(objN5);
        }
        androidx.compose.ui.e eVarThen = w0.a(companion, (Function1) objN5).then(new EnterExitTransitionElement(i2Var, aVar2, aVarR, aVar, hVarL, jVarO, function1, pVarE));
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return eVarThen;
    }

    @NotNull
    public static final androidx.compose.animation.h h(@NotNull h0<x3.r> h0Var, @NotNull b2.e.b bVar, boolean z5, @NotNull Function1<? super Integer, Integer> function1) {
        return j(h0Var, J(bVar), z5, new m(function1));
    }

    public static /* synthetic */ androidx.compose.animation.h i(h0 h0Var, b2.e.b bVar, boolean z5, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, x3.r.b(e4.f(x3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            bVar = b2.e.INSTANCE.j();
        }
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = l.f2855l;
        }
        return h(h0Var, bVar, z5, function1);
    }

    @NotNull
    public static final androidx.compose.animation.h j(@NotNull h0<x3.r> h0Var, @NotNull b2.e eVar, boolean z5, @NotNull Function1<? super x3.r, x3.r> function1) {
        return new androidx.compose.animation.i(new TransitionData(null, null, new ChangeSize(eVar, function1, h0Var, z5), null, false, null, 59, null));
    }

    public static /* synthetic */ androidx.compose.animation.h k(h0 h0Var, b2.e eVar, boolean z5, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, x3.r.b(e4.f(x3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            eVar = b2.e.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = n.f2857l;
        }
        return j(h0Var, eVar, z5, function1);
    }

    @NotNull
    public static final androidx.compose.animation.h l(@NotNull h0<x3.r> h0Var, @NotNull b2.e.c cVar, boolean z5, @NotNull Function1<? super Integer, Integer> function1) {
        return j(h0Var, K(cVar), z5, new p(function1));
    }

    public static /* synthetic */ androidx.compose.animation.h m(h0 h0Var, b2.e.c cVar, boolean z5, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, x3.r.b(e4.f(x3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            cVar = b2.e.INSTANCE.a();
        }
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = o.f2858l;
        }
        return l(h0Var, cVar, z5, function1);
    }

    @NotNull
    public static final androidx.compose.animation.h n(@NotNull h0<Float> h0Var, float f6) {
        return new androidx.compose.animation.i(new TransitionData(new Fade(f6, h0Var), null, null, null, false, null, 62, null));
    }

    public static /* synthetic */ androidx.compose.animation.h o(h0 h0Var, float f6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, null, 5, null);
        }
        if ((i6 & 2) != 0) {
            f6 = 0.0f;
        }
        return n(h0Var, f6);
    }

    @NotNull
    public static final androidx.compose.animation.j p(@NotNull h0<Float> h0Var, float f6) {
        return new androidx.compose.animation.k(new TransitionData(new Fade(f6, h0Var), null, null, null, false, null, 62, null));
    }

    public static /* synthetic */ androidx.compose.animation.j q(h0 h0Var, float f6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, null, 5, null);
        }
        if ((i6 & 2) != 0) {
            f6 = 0.0f;
        }
        return p(h0Var, f6);
    }

    @NotNull
    public static final androidx.compose.animation.h r(@NotNull h0<Float> h0Var, float f6, long j6) {
        return new androidx.compose.animation.i(new TransitionData(null, null, null, new Scale(f6, j6, h0Var, null), false, null, 55, null));
    }

    public static /* synthetic */ androidx.compose.animation.h s(h0 h0Var, float f6, long j6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, null, 5, null);
        }
        if ((i6 & 2) != 0) {
            f6 = 0.0f;
        }
        if ((i6 & 4) != 0) {
            j6 = f2.INSTANCE.a();
        }
        return r(h0Var, f6, j6);
    }

    @NotNull
    public static final androidx.compose.animation.j t(@NotNull h0<x3.r> h0Var, @NotNull b2.e.b bVar, boolean z5, @NotNull Function1<? super Integer, Integer> function1) {
        return v(h0Var, J(bVar), z5, new r(function1));
    }

    public static /* synthetic */ androidx.compose.animation.j u(h0 h0Var, b2.e.b bVar, boolean z5, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, x3.r.b(e4.f(x3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            bVar = b2.e.INSTANCE.j();
        }
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = q.f2860l;
        }
        return t(h0Var, bVar, z5, function1);
    }

    @NotNull
    public static final androidx.compose.animation.j v(@NotNull h0<x3.r> h0Var, @NotNull b2.e eVar, boolean z5, @NotNull Function1<? super x3.r, x3.r> function1) {
        return new androidx.compose.animation.k(new TransitionData(null, null, new ChangeSize(eVar, function1, h0Var, z5), null, false, null, 59, null));
    }

    public static /* synthetic */ androidx.compose.animation.j w(h0 h0Var, b2.e eVar, boolean z5, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, x3.r.b(e4.f(x3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            eVar = b2.e.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = s.f2862l;
        }
        return v(h0Var, eVar, z5, function1);
    }

    @NotNull
    public static final androidx.compose.animation.j x(@NotNull h0<x3.r> h0Var, @NotNull b2.e.c cVar, boolean z5, @NotNull Function1<? super Integer, Integer> function1) {
        return v(h0Var, K(cVar), z5, new u(function1));
    }

    public static /* synthetic */ androidx.compose.animation.j y(h0 h0Var, b2.e.c cVar, boolean z5, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = a0.l.j(0.0f, 400.0f, x3.r.b(e4.f(x3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            cVar = b2.e.INSTANCE.a();
        }
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = t.f2863l;
        }
        return x(h0Var, cVar, z5, function1);
    }

    @NotNull
    public static final androidx.compose.animation.h z(@NotNull h0<x3.n> h0Var, @NotNull Function1<? super x3.r, x3.n> function1) {
        return new androidx.compose.animation.i(new TransitionData(null, new Slide(function1, h0Var), null, null, false, null, 61, null));
    }
}
