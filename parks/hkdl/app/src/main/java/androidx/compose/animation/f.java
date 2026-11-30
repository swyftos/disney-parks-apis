package androidx.compose.animation;

import androidx.compose.animation.f;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.n3;
import p008k1.o1;
import p010y.ChangeSize;
import p010y.Fade;
import p010y.Scale;
import p010y.Slide;
import p010y.TransitionData;
import z.d4;
import z.h0;
import z.h2;
import z.n1;
import z.p3;
import z.s2;
import z.v2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001a)\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001aB\u0010\u0012\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000b0\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aB\u0010\u0015\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000b0\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u001a\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aX\u0010!\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b!\u0010\"\u001aX\u0010%\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b%\u0010&\u001aX\u0010+\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020'2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010*\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b()\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b+\u0010,\u001aX\u00100\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020-2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010/\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b0\u00101\u001aX\u00103\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020'2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u00102\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b()\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b3\u00104\u001aX\u00106\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020-2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u00105\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b6\u00107\u001aD\u00109\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u00108\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b()\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b9\u0010\u0013\u001aD\u0010;\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u0010:\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b;\u0010\u0013\u001aD\u0010=\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u0010<\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b()\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b=\u0010\u0016\u001aD\u0010?\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u0010>\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b?\u0010\u0016\u001a\u0013\u0010@\u001a\u00020\u001c*\u00020'H\u0002¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010B\u001a\u00020\u001c*\u00020-H\u0002¢\u0006\u0004\bB\u0010C\u001aA\u0010M\u001a\u00020L*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\b2\u000e\b\u0002\u0010I\u001a\b\u0012\u0004\u0012\u00020\u001e0H2\u0006\u0010K\u001a\u00020JH\u0001¢\u0006\u0004\bM\u0010N\u001a!\u0010O\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020\u0004H\u0001¢\u0006\u0004\bO\u0010P\u001a!\u0010Q\u001a\u00020\b*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010G\u001a\u00020\bH\u0001¢\u0006\u0004\bQ\u0010R\u001a1\u0010T\u001a\u00020S*\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\b2\u0006\u0010K\u001a\u00020JH\u0003¢\u0006\u0004\bT\u0010U\" \u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020W0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y\"\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00010[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]\"\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u000b0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010]\"\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\r0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010]¨\u0006e²\u0006\u000e\u0010c\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010d\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lz/h0;", "", "animationSpec", "initialAlpha", "Landroidx/compose/animation/h;", "n", "(Lz/h0;F)Landroidx/compose/animation/h;", "targetAlpha", "Landroidx/compose/animation/j;", "p", "(Lz/h0;F)Landroidx/compose/animation/j;", "Lu3/n;", "Lkotlin/Function1;", "Lu3/r;", "Lkotlin/ParameterName;", "name", "fullSize", "initialOffset", "z", "(Lz/h0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/h;", "targetOffset", "E", "(Lz/h0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/j;", "initialScale", "Landroidx/compose/ui/graphics/f2;", "transformOrigin", "r", "(Lz/h0;FJ)Landroidx/compose/animation/h;", "Ly1/e;", "expandFrom", "", "clip", "initialSize", "j", "(Lz/h0;Ly1/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/h;", "shrinkTowards", "targetSize", "v", "(Lz/h0;Ly1/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/j;", "Ly1/e$b;", "", "fullWidth", "initialWidth", "h", "(Lz/h0;Ly1/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/h;", "Ly1/e$c;", "fullHeight", "initialHeight", "l", "(Lz/h0;Ly1/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/h;", "targetWidth", "t", "(Lz/h0;Ly1/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/j;", "targetHeight", "x", "(Lz/h0;Ly1/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/j;", "initialOffsetX", "A", "initialOffsetY", "C", "targetOffsetX", "F", "targetOffsetY", "H", "J", "(Ly1/e$b;)Ly1/e;", "K", "(Ly1/e$c;)Ly1/e;", "Lz/h2;", "Ly/k;", "enter", "exit", "Lkotlin/Function0;", "isEnabled", "", "label", "Landroidx/compose/ui/Modifier;", "g", "(Lz/h2;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "L", "(Lz/h2;Landroidx/compose/animation/h;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/h;", "O", "(Lz/h2;Landroidx/compose/animation/j;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/j;", "Ly/p;", "e", "(Lz/h2;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ly/p;", "Lz/v2;", "Lz/p;", "a", "Lz/v2;", "TransformOriginVectorConverter", "Lz/n1;", "b", "Lz/n1;", "DefaultAlphaAndScaleSpring", "c", "DefaultOffsetAnimationSpec", "d", "DefaultSizeAnimationSpec", "activeEnter", "activeExit", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1274:1\n1282#2,6:1275\n1282#2,6:1281\n1282#2,6:1287\n1282#2,6:1293\n1282#2,6:1299\n1282#2,6:1305\n1282#2,6:1311\n1282#2,6:1317\n1282#2,6:1323\n1282#2,6:1329\n85#3:1335\n117#3,2:1336\n85#3:1338\n117#3,2:1339\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n*L\n859#1:1275,6\n871#1:1281,6\n877#1:1287,6\n884#1:1293,6\n893#1:1299,6\n914#1:1305,6\n934#1:1311,6\n969#1:1317,6\n977#1:1323,6\n989#1:1329,6\n914#1:1335\n914#1:1336,2\n934#1:1338\n934#1:1339,2\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v2<f2, z.p> f2649a = p3.K(a.f2653a, b.f2655a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n1<Float> f2650b = z.l.j(0.0f, 400.0f, null, 5, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n1<u3.n> f2651c = z.l.j(0.0f, 400.0f, u3.n.c(d4.e(u3.n.INSTANCE)), 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final n1<u3.r> f2652d = z.l.j(0.0f, 400.0f, u3.r.b(d4.f(u3.r.INSTANCE)), 1, null);

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/f2;", "it", "Lz/p;", "a", "(J)Lz/p;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<f2, z.p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f2653a = new a();

        a() {
            super(1);
        }

        public final z.p a(long j6) {
            return new z.p(f2.f(j6), f2.g(j6));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((f2) obj).getPackedValue());
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu3/r;", "it", "Lu3/n;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1274:1\n54#2:1275\n85#3:1276\n80#3:1278\n32#4:1277\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutHorizontally$2\n*L\n760#1:1275\n760#1:1276\n760#1:1278\n760#1:1277\n*E\n"})
    static final class a0 extends Lambda implements Function1<u3.r, u3.n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2654a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a0(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2654a = function1;
        }

        public final long a(long j6) {
            return u3.n.d((((long) ((Number) this.f2654a.invoke(Integer.valueOf((int) (j6 >> 32)))).intValue()) << 32) | (((long) 0) & 4294967295L));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return u3.n.c(a(((u3.r) obj).getPackedValue()));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz/p;", "it", "Landroidx/compose/ui/graphics/f2;", "a", "(Lz/p;)J"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<z.p, f2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f2655a = new b();

        b() {
            super(1);
        }

        public final long a(z.p pVar) {
            return g2.a(pVar.getV1(), pVar.getV2());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return f2.b(a((z.p) obj));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class b0 extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b0 f2656a = new b0();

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

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz/h2$b;", "Ly/k;", "Lz/h0;", "", "a", "(Lz/h2$b;)Lz/h0;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<h2.b<p010y.k>, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f2657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f2658b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.animation.h hVar, androidx.compose.animation.j jVar) {
            super(1);
            this.f2657a = hVar;
            this.f2658b = jVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<Float> invoke(h2.b<p010y.k> bVar) {
            h0<Float> h0VarB;
            h0<Float> h0VarB2;
            p010y.k kVar = p010y.k.PreEnter;
            p010y.k kVar2 = p010y.k.Visible;
            if (bVar.b(kVar, kVar2)) {
                Fade fade = this.f2657a.getData().getFade();
                return (fade == null || (h0VarB2 = fade.b()) == null) ? f.f2650b : h0VarB2;
            }
            if (!bVar.b(kVar2, p010y.k.PostExit)) {
                return f.f2650b;
            }
            Fade fade2 = this.f2658b.getData().getFade();
            return (fade2 == null || (h0VarB = fade2.b()) == null) ? f.f2650b : h0VarB;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu3/r;", "it", "Lu3/n;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1274:1\n59#2:1275\n90#3:1276\n80#3:1278\n32#4:1277\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutVertically$2\n*L\n788#1:1275\n788#1:1276\n788#1:1278\n788#1:1277\n*E\n"})
    static final class c0 extends Lambda implements Function1<u3.r, u3.n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2659a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c0(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2659a = function1;
        }

        public final long a(long j6) {
            return u3.n.d((((long) 0) << 32) | (4294967295L & ((long) ((Number) this.f2659a.invoke(Integer.valueOf((int) (j6 & 4294967295L)))).intValue())));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return u3.n.c(a(((u3.r) obj).getPackedValue()));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ly/k;", "it", "", "a", "(Ly/k;)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function1<p010y.k, Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f2660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f2661b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2662a;

            static {
                int[] iArr = new int[p010y.k.values().length];
                try {
                    iArr[p010y.k.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p010y.k.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p010y.k.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f2662a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.animation.h hVar, androidx.compose.animation.j jVar) {
            super(1);
            this.f2660a = hVar;
            this.f2661b = jVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(p010y.k kVar) throws NoWhenBranchMatchedException {
            int i6 = a.f2662a[kVar.ordinal()];
            float alpha = 1.0f;
            if (i6 != 1) {
                if (i6 == 2) {
                    Fade fade = this.f2660a.getData().getFade();
                    if (fade != null) {
                        alpha = fade.getAlpha();
                    }
                } else {
                    if (i6 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Fade fade2 = this.f2661b.getData().getFade();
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3<Float> f2663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<Float> f2664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n3<f2> f2665c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(n3<Float> n3Var, n3<Float> n3Var2, n3<f2> n3Var3) {
            super(1);
            this.f2663a = n3Var;
            this.f2664b = n3Var2;
            this.f2665c = n3Var3;
        }

        public final void a(x0 x0Var) {
            n3<Float> n3Var = this.f2663a;
            x0Var.c(n3Var != null ? n3Var.getValue().floatValue() : 1.0f);
            n3<Float> n3Var2 = this.f2664b;
            x0Var.z(n3Var2 != null ? n3Var2.getValue().floatValue() : 1.0f);
            n3<Float> n3Var3 = this.f2664b;
            x0Var.E(n3Var3 != null ? n3Var3.getValue().floatValue() : 1.0f);
            n3<f2> n3Var4 = this.f2665c;
            x0Var.c0(n3Var4 != null ? n3Var4.getValue().getPackedValue() : f2.INSTANCE.a());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((x0) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.f$f, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz/h2$b;", "Ly/k;", "Lz/h0;", "", "a", "(Lz/h2$b;)Lz/h0;"}, k = 3, mv = {2, 0, 0})
    static final class C0029f extends Lambda implements Function1<h2.b<p010y.k>, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f2666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f2667b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0029f(androidx.compose.animation.h hVar, androidx.compose.animation.j jVar) {
            super(1);
            this.f2666a = hVar;
            this.f2667b = jVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<Float> invoke(h2.b<p010y.k> bVar) {
            h0<Float> h0VarA;
            h0<Float> h0VarA2;
            p010y.k kVar = p010y.k.PreEnter;
            p010y.k kVar2 = p010y.k.Visible;
            if (bVar.b(kVar, kVar2)) {
                Scale scale = this.f2666a.getData().getScale();
                return (scale == null || (h0VarA2 = scale.a()) == null) ? f.f2650b : h0VarA2;
            }
            if (!bVar.b(kVar2, p010y.k.PostExit)) {
                return f.f2650b;
            }
            Scale scale2 = this.f2667b.getData().getScale();
            return (scale2 == null || (h0VarA = scale2.a()) == null) ? f.f2650b : h0VarA;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ly/k;", "it", "", "a", "(Ly/k;)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
    static final class g extends Lambda implements Function1<p010y.k, Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f2668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f2669b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2670a;

            static {
                int[] iArr = new int[p010y.k.values().length];
                try {
                    iArr[p010y.k.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p010y.k.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p010y.k.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f2670a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(androidx.compose.animation.h hVar, androidx.compose.animation.j jVar) {
            super(1);
            this.f2668a = hVar;
            this.f2669b = jVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(p010y.k kVar) throws NoWhenBranchMatchedException {
            int i6 = a.f2670a[kVar.ordinal()];
            float scale = 1.0f;
            if (i6 != 1) {
                if (i6 == 2) {
                    Scale scale2 = this.f2668a.getData().getScale();
                    if (scale2 != null) {
                        scale = scale2.getScale();
                    }
                } else {
                    if (i6 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Scale scale3 = this.f2669b.getData().getScale();
                    if (scale3 != null) {
                        scale = scale3.getScale();
                    }
                }
            }
            return Float.valueOf(scale);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz/h2$b;", "Ly/k;", "Lz/h0;", "Landroidx/compose/ui/graphics/f2;", "a", "(Lz/h2$b;)Lz/h0;"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function1<h2.b<p010y.k>, h0<f2>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f2671a = new h();

        h() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<f2> invoke(h2.b<p010y.k> bVar) {
            return z.l.j(0.0f, 0.0f, null, 7, null);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ly/k;", "it", "Landroidx/compose/ui/graphics/f2;", "a", "(Ly/k;)J"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function1<p010y.k, f2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f2 f2672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f2673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f2674c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2675a;

            static {
                int[] iArr = new int[p010y.k.values().length];
                try {
                    iArr[p010y.k.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p010y.k.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p010y.k.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f2675a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(f2 f2Var, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar) {
            super(1);
            this.f2672a = f2Var;
            this.f2673b = hVar;
            this.f2674c = jVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final long a(p010y.k kVar) throws NoWhenBranchMatchedException {
            f2 f2VarB;
            long transformOrigin;
            long transformOrigin2;
            int i6 = a.f2675a[kVar.ordinal()];
            if (i6 != 1) {
                f2VarB = null;
                if (i6 == 2) {
                    Scale scale = this.f2673b.getData().getScale();
                    if (scale != null) {
                        transformOrigin = scale.getTransformOrigin();
                    } else {
                        Scale scale2 = this.f2674c.getData().getScale();
                        if (scale2 != null) {
                            transformOrigin = scale2.getTransformOrigin();
                        }
                    }
                    f2VarB = f2.b(transformOrigin);
                } else {
                    if (i6 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Scale scale3 = this.f2674c.getData().getScale();
                    if (scale3 != null) {
                        transformOrigin2 = scale3.getTransformOrigin();
                    } else {
                        Scale scale4 = this.f2673b.getData().getScale();
                        if (scale4 != null) {
                            transformOrigin2 = scale4.getTransformOrigin();
                        }
                    }
                    f2VarB = f2.b(transformOrigin2);
                }
            } else {
                f2VarB = this.f2672a;
            }
            return f2VarB != null ? f2VarB.getPackedValue() : f2.INSTANCE.a();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return f2.b(a((p010y.k) obj));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f2676a = new j();

        j() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m4invoke() {
            return Boolean.TRUE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "", "a", "(Landroidx/compose/ui/graphics/x0;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends Lambda implements Function1<x0, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f2677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f2678b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(boolean z6, Function0<Boolean> function0) {
            super(1);
            this.f2677a = z6;
            this.f2678b = function0;
        }

        public final void a(x0 x0Var) {
            x0Var.i(!this.f2677a && ((Boolean) this.f2678b.invoke()).booleanValue());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((x0) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class l extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f2679a = new l();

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

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1274:1\n54#2:1275\n59#2:1277\n85#3:1276\n90#3:1278\n80#3:1280\n30#4:1279\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandHorizontally$2\n*L\n554#1:1275\n554#1:1277\n554#1:1276\n554#1:1278\n554#1:1280\n554#1:1279\n*E\n"})
    static final class m extends Lambda implements Function1<u3.r, u3.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2680a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        m(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2680a = function1;
        }

        public final long a(long j6) {
            return u3.r.c((((long) ((int) (j6 & 4294967295L))) & 4294967295L) | (((long) ((Number) this.f2680a.invoke(Integer.valueOf((int) (j6 >> 32)))).intValue()) << 32));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return u3.r.b(a(((u3.r) obj).getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandIn$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1274:1\n30#2:1275\n80#3:1276\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandIn$1\n*L\n473#1:1275\n473#1:1276\n*E\n"})
    public static final class n extends Lambda implements Function1<u3.r, u3.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f2681a = new n();

        n() {
            super(1);
        }

        public final long a(long j6) {
            long j7 = 0;
            return u3.r.c((j7 & 4294967295L) | (j7 << 32));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return u3.r.b(a(((u3.r) obj).getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class o extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f2682a = new o();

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

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1274:1\n54#2:1275\n59#2:1277\n85#3:1276\n90#3:1278\n80#3:1280\n30#4:1279\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandVertically$2\n*L\n592#1:1275\n592#1:1277\n592#1:1276\n592#1:1278\n592#1:1280\n592#1:1279\n*E\n"})
    static final class p extends Lambda implements Function1<u3.r, u3.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2683a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        p(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2683a = function1;
        }

        public final long a(long j6) {
            return u3.r.c((((long) ((int) (j6 >> 32))) << 32) | (((long) ((Number) this.f2683a.invoke(Integer.valueOf((int) (j6 & 4294967295L)))).intValue()) & 4294967295L));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return u3.r.b(a(((u3.r) obj).getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class q extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f2684a = new q();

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

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1274:1\n54#2:1275\n59#2:1277\n85#3:1276\n90#3:1278\n80#3:1280\n30#4:1279\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkHorizontally$2\n*L\n631#1:1275\n631#1:1277\n631#1:1276\n631#1:1278\n631#1:1280\n631#1:1279\n*E\n"})
    static final class r extends Lambda implements Function1<u3.r, u3.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2685a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        r(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2685a = function1;
        }

        public final long a(long j6) {
            return u3.r.c((((long) ((int) (j6 & 4294967295L))) & 4294967295L) | (((long) ((Number) this.f2685a.invoke(Integer.valueOf((int) (j6 >> 32)))).intValue()) << 32));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return u3.r.b(a(((u3.r) obj).getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkOut$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1274:1\n30#2:1275\n80#3:1276\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkOut$1\n*L\n513#1:1275\n513#1:1276\n*E\n"})
    public static final class s extends Lambda implements Function1<u3.r, u3.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final s f2686a = new s();

        s() {
            super(1);
        }

        public final long a(long j6) {
            long j7 = 0;
            return u3.r.c((j7 & 4294967295L) | (j7 << 32));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return u3.r.b(a(((u3.r) obj).getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class t extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final t f2687a = new t();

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

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu3/r;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1274:1\n54#2:1275\n59#2:1277\n85#3:1276\n90#3:1278\n80#3:1280\n30#4:1279\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkVertically$2\n*L\n670#1:1275\n670#1:1277\n670#1:1276\n670#1:1278\n670#1:1280\n670#1:1279\n*E\n"})
    static final class u extends Lambda implements Function1<u3.r, u3.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2688a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        u(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2688a = function1;
        }

        public final long a(long j6) {
            return u3.r.c((((long) ((int) (j6 >> 32))) << 32) | (((long) ((Number) this.f2688a.invoke(Integer.valueOf((int) (j6 & 4294967295L)))).intValue()) & 4294967295L));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return u3.r.b(a(((u3.r) obj).getPackedValue()));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class v extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final v f2689a = new v();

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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu3/r;", "it", "Lu3/n;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1274:1\n54#2:1275\n85#3:1276\n80#3:1278\n32#4:1277\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInHorizontally$2\n*L\n700#1:1275\n700#1:1276\n700#1:1278\n700#1:1277\n*E\n"})
    static final class w extends Lambda implements Function1<u3.r, u3.n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2690a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        w(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2690a = function1;
        }

        public final long a(long j6) {
            return u3.n.d((((long) ((Number) this.f2690a.invoke(Integer.valueOf((int) (j6 >> 32)))).intValue()) << 32) | (((long) 0) & 4294967295L));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return u3.n.c(a(((u3.r) obj).getPackedValue()));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class x extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final x f2691a = new x();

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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu3/r;", "it", "Lu3/n;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1274:1\n59#2:1275\n90#3:1276\n80#3:1278\n32#4:1277\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInVertically$2\n*L\n730#1:1275\n730#1:1276\n730#1:1278\n730#1:1277\n*E\n"})
    static final class y extends Lambda implements Function1<u3.r, u3.n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f2692a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        y(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f2692a = function1;
        }

        public final long a(long j6) {
            return u3.n.d((((long) 0) << 32) | (4294967295L & ((long) ((Number) this.f2692a.invoke(Integer.valueOf((int) (j6 & 4294967295L)))).intValue())));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return u3.n.c(a(((u3.r) obj).getPackedValue()));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class z extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final z f2693a = new z();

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

    public static final androidx.compose.animation.h A(h0<u3.n> h0Var, Function1<? super Integer, Integer> function1) {
        return z(h0Var, new w(function1));
    }

    public static /* synthetic */ androidx.compose.animation.h B(h0 h0Var, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, u3.n.c(d4.e(u3.n.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            function1 = v.f2689a;
        }
        return A(h0Var, function1);
    }

    public static final androidx.compose.animation.h C(h0<u3.n> h0Var, Function1<? super Integer, Integer> function1) {
        return z(h0Var, new y(function1));
    }

    public static /* synthetic */ androidx.compose.animation.h D(h0 h0Var, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, u3.n.c(d4.e(u3.n.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            function1 = x.f2691a;
        }
        return C(h0Var, function1);
    }

    public static final androidx.compose.animation.j E(h0<u3.n> h0Var, Function1<? super u3.r, u3.n> function1) {
        return new androidx.compose.animation.k(new TransitionData(null, new Slide(function1, h0Var), null, null, false, null, 61, null));
    }

    public static final androidx.compose.animation.j F(h0<u3.n> h0Var, Function1<? super Integer, Integer> function1) {
        return E(h0Var, new a0(function1));
    }

    public static /* synthetic */ androidx.compose.animation.j G(h0 h0Var, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, u3.n.c(d4.e(u3.n.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            function1 = z.f2693a;
        }
        return F(h0Var, function1);
    }

    public static final androidx.compose.animation.j H(h0<u3.n> h0Var, Function1<? super Integer, Integer> function1) {
        return E(h0Var, new c0(function1));
    }

    public static /* synthetic */ androidx.compose.animation.j I(h0 h0Var, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, u3.n.c(d4.e(u3.n.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            function1 = b0.f2656a;
        }
        return H(h0Var, function1);
    }

    private static final y1.e J(y1.e.b bVar) {
        y1.e.Companion companion = y1.e.INSTANCE;
        if (Intrinsics.areEqual(bVar, companion.k())) {
            return companion.h();
        }
        return Intrinsics.areEqual(bVar, companion.j()) ? companion.f() : companion.e();
    }

    private static final y1.e K(y1.e.c cVar) {
        y1.e.Companion companion = y1.e.INSTANCE;
        if (Intrinsics.areEqual(cVar, companion.l())) {
            return companion.m();
        }
        return Intrinsics.areEqual(cVar, companion.a()) ? companion.b() : companion.e();
    }

    public static final androidx.compose.animation.h L(h2<p010y.k> h2Var, androidx.compose.animation.h hVar, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(21614502, i6, -1, "androidx.compose.animation.trackActiveEnter (EnterExitTransition.kt:908)");
        }
        boolean z6 = (((i6 & 14) ^ 6) > 4 && composer.changed(h2Var)) || (i6 & 6) == 4;
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            objO = k0.d(hVar, null, 2, null);
            composer.I(objO);
        }
        o1 o1Var = (o1) objO;
        if (h2Var.p() == h2Var.w() && h2Var.p() == p010y.k.Visible) {
            if (h2Var.B()) {
                N(o1Var, hVar);
            } else {
                N(o1Var, androidx.compose.animation.h.INSTANCE.a());
            }
        } else if (h2Var.w() == p010y.k.Visible) {
            N(o1Var, M(o1Var).c(hVar));
        }
        androidx.compose.animation.h hVarM = M(o1Var);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return hVarM;
    }

    private static final androidx.compose.animation.h M(o1<androidx.compose.animation.h> o1Var) {
        return o1Var.getValue();
    }

    private static final void N(o1<androidx.compose.animation.h> o1Var, androidx.compose.animation.h hVar) {
        o1Var.setValue(hVar);
    }

    public static final androidx.compose.animation.j O(h2<p010y.k> h2Var, androidx.compose.animation.j jVar, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1363864804, i6, -1, "androidx.compose.animation.trackActiveExit (EnterExitTransition.kt:928)");
        }
        boolean z6 = (((i6 & 14) ^ 6) > 4 && composer.changed(h2Var)) || (i6 & 6) == 4;
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            objO = k0.d(jVar, null, 2, null);
            composer.I(objO);
        }
        o1 o1Var = (o1) objO;
        if (h2Var.p() == h2Var.w() && h2Var.p() == p010y.k.Visible) {
            if (h2Var.B()) {
                P(o1Var, jVar);
            } else {
                P(o1Var, androidx.compose.animation.j.INSTANCE.a());
            }
        } else if (h2Var.w() != p010y.k.Visible) {
            P(o1Var, Q(o1Var).c(jVar));
        }
        androidx.compose.animation.j jVarQ = Q(o1Var);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return jVarQ;
    }

    private static final void P(o1<androidx.compose.animation.j> o1Var, androidx.compose.animation.j jVar) {
        o1Var.setValue(jVar);
    }

    private static final androidx.compose.animation.j Q(o1<androidx.compose.animation.j> o1Var) {
        return o1Var.getValue();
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
    private static final p010y.p e(final h2<p010y.k> h2Var, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Composer composer, int i6) {
        final h2.a aVar;
        final h2.a aVar2;
        androidx.compose.animation.h hVar2;
        boolean z6;
        androidx.compose.animation.j jVar2;
        boolean z7;
        boolean zR;
        Object objO;
        Composer composer2 = composer;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(642253525, i6, -1, "androidx.compose.animation.createGraphicsLayerBlock (EnterExitTransition.kt:956)");
        }
        boolean z8 = true;
        boolean z9 = (hVar.getData().getFade() == null && jVar.getData().getFade() == null) ? false : true;
        boolean z10 = (hVar.getData().getScale() == null && jVar.getData().getScale() == null) ? false : true;
        h2.a aVarR = null;
        if (z9) {
            composer2.v(-703859581);
            v2<Float, z.o> v2VarO = p3.O(FloatCompanionObject.INSTANCE);
            Object objO2 = composer2.O();
            if (objO2 == Composer.INSTANCE.a()) {
                objO2 = str + " alpha";
                composer2.I(objO2);
            }
            h2.a aVarR2 = s2.r(h2Var, v2VarO, (String) objO2, composer2, (i6 & 14) | 384, 0);
            composer2 = composer2;
            composer2.t();
            aVar = aVarR2;
        } else {
            composer2.v(-703690136);
            composer2.t();
            aVar = null;
        }
        if (z10) {
            composer2.v(-703622493);
            v2<Float, z.o> v2VarO2 = p3.O(FloatCompanionObject.INSTANCE);
            Object objO3 = composer2.O();
            if (objO3 == Composer.INSTANCE.a()) {
                objO3 = str + " scale";
                composer2.I(objO3);
            }
            h2.a aVarR3 = s2.r(h2Var, v2VarO2, (String) objO3, composer2, (i6 & 14) | 384, 0);
            composer2.t();
            aVar2 = aVarR3;
        } else {
            composer2.v(-703453048);
            composer2.t();
            aVar2 = null;
        }
        if (z10) {
            composer2.v(-703375392);
            aVarR = s2.r(h2Var, f2649a, "TransformOriginInterruptionHandling", composer2, (i6 & 14) | 384, 0);
            composer2.t();
        } else {
            composer2.v(-703203064);
            composer2.t();
        }
        boolean zR2 = composer2.R(aVar);
        if (((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32) {
            hVar2 = hVar;
            if (composer2.changed(hVar2)) {
                z6 = true;
            }
            boolean z11 = zR2 | z6;
            if (((i6 & 896) ^ 384) > 256) {
                jVar2 = jVar;
                if (!composer2.changed(jVar2)) {
                    z7 = true;
                }
                boolean zR3 = z11 | z7 | composer2.R(aVar2);
                if ((((i6 & 14) ^ 6) > 4 || !composer2.changed(h2Var)) && (i6 & 6) != 4) {
                }
                zR = zR3 | z8 | composer2.R(aVarR);
                objO = composer2.O();
                if (zR || objO == Composer.INSTANCE.a()) {
                    final androidx.compose.animation.h hVar3 = hVar2;
                    final androidx.compose.animation.j jVar3 = jVar2;
                    final h2.a aVar3 = aVarR;
                    p010y.p pVar = new p010y.p() { // from class: y.l
                        @Override // p010y.p
                        public final Function1 init() {
                            return f.f(aVar, aVar2, h2Var, hVar3, jVar3, aVar3);
                        }
                    };
                    composer2.I(pVar);
                    objO = pVar;
                }
                p010y.p pVar2 = (p010y.p) objO;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                return pVar2;
            }
            jVar2 = jVar;
            if ((i6 & 384) == 256) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean zR4 = z11 | z7 | composer2.R(aVar2);
            z8 = ((i6 & 14) ^ 6) > 4 ? false : false;
            zR = zR4 | z8 | composer2.R(aVarR);
            objO = composer2.O();
            if (zR) {
                final androidx.compose.animation.h hVar4 = hVar2;
                final androidx.compose.animation.j jVar4 = jVar2;
                final h2.a aVar4 = aVarR;
                p010y.p pVar3 = new p010y.p() { // from class: y.l
                    @Override // p010y.p
                    public final Function1 init() {
                        return f.f(aVar, aVar2, h2Var, hVar4, jVar4, aVar4);
                    }
                };
                composer2.I(pVar3);
                objO = pVar3;
            } else {
                final androidx.compose.animation.h hVar5 = hVar2;
                final androidx.compose.animation.j jVar5 = jVar2;
                final h2.a aVar5 = aVarR;
                p010y.p pVar4 = new p010y.p() { // from class: y.l
                    @Override // p010y.p
                    public final Function1 init() {
                        return f.f(aVar, aVar2, h2Var, hVar5, jVar5, aVar5);
                    }
                };
                composer2.I(pVar4);
                objO = pVar4;
            }
            p010y.p pVar5 = (p010y.p) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return pVar5;
        }
        hVar2 = hVar;
        if ((i6 & 48) == 32) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z12 = zR2 | z6;
        if (((i6 & 896) ^ 384) > 256) {
            jVar2 = jVar;
            if (!composer2.changed(jVar2)) {
                z7 = true;
            }
            boolean zR5 = z12 | z7 | composer2.R(aVar2);
            if (((i6 & 14) ^ 6) > 4) {
            }
            zR = zR5 | z8 | composer2.R(aVarR);
            objO = composer2.O();
            if (zR) {
                final androidx.compose.animation.h hVar6 = hVar2;
                final androidx.compose.animation.j jVar6 = jVar2;
                final h2.a aVar6 = aVarR;
                p010y.p pVar6 = new p010y.p() { // from class: y.l
                    @Override // p010y.p
                    public final Function1 init() {
                        return f.f(aVar, aVar2, h2Var, hVar6, jVar6, aVar6);
                    }
                };
                composer2.I(pVar6);
                objO = pVar6;
            } else {
                final androidx.compose.animation.h hVar7 = hVar2;
                final androidx.compose.animation.j jVar7 = jVar2;
                final h2.a aVar7 = aVarR;
                p010y.p pVar7 = new p010y.p() { // from class: y.l
                    @Override // p010y.p
                    public final Function1 init() {
                        return f.f(aVar, aVar2, h2Var, hVar7, jVar7, aVar7);
                    }
                };
                composer2.I(pVar7);
                objO = pVar7;
            }
            p010y.p pVar8 = (p010y.p) objO;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            return pVar8;
        }
        jVar2 = jVar;
        if ((i6 & 384) == 256) {
            z7 = true;
        } else {
            z7 = false;
        }
        boolean zR6 = z12 | z7 | composer2.R(aVar2);
        if (((i6 & 14) ^ 6) > 4) {
        }
        zR = zR6 | z8 | composer2.R(aVarR);
        objO = composer2.O();
        if (zR) {
            final androidx.compose.animation.h hVar8 = hVar2;
            final androidx.compose.animation.j jVar8 = jVar2;
            final h2.a aVar8 = aVarR;
            p010y.p pVar9 = new p010y.p() { // from class: y.l
                @Override // p010y.p
                public final Function1 init() {
                    return f.f(aVar, aVar2, h2Var, hVar8, jVar8, aVar8);
                }
            };
            composer2.I(pVar9);
            objO = pVar9;
        } else {
            final androidx.compose.animation.h hVar9 = hVar2;
            final androidx.compose.animation.j jVar9 = jVar2;
            final h2.a aVar9 = aVarR;
            p010y.p pVar10 = new p010y.p() { // from class: y.l
                @Override // p010y.p
                public final Function1 init() {
                    return f.f(aVar, aVar2, h2Var, hVar9, jVar9, aVar9);
                }
            };
            composer2.I(pVar10);
            objO = pVar10;
        }
        p010y.p pVar11 = (p010y.p) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return pVar11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    public static final Function1 f(h2.a aVar, h2.a aVar2, h2 h2Var, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, h2.a aVar3) {
        f2 f2VarB;
        n3 n3VarA = aVar != null ? aVar.a(new c(hVar, jVar), new d(hVar, jVar)) : null;
        n3 n3VarA2 = aVar2 != null ? aVar2.a(new C0029f(hVar, jVar), new g(hVar, jVar)) : null;
        if (h2Var.p() == p010y.k.PreEnter) {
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
        return new e(n3VarA, n3VarA2, aVar3 != null ? aVar3.a(h.f2671a, new i(f2VarB, hVar, jVar)) : null);
    }

    public static final Modifier g(h2<p010y.k> h2Var, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, Function0<Boolean> function0, String str, Composer composer, int i6, int i7) {
        Function0<Boolean> function1;
        h2.a aVar;
        h2.a aVar2;
        ChangeSize changeSize;
        if ((i7 & 4) != 0) {
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = j.f2676a;
                composer.I(objO);
            }
            function1 = (Function0) objO;
        } else {
            function1 = function0;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(28261782, i6, -1, "androidx.compose.animation.createModifier (EnterExitTransition.kt:860)");
        }
        int i8 = i6 & 14;
        androidx.compose.animation.h hVarL = L(h2Var, hVar, composer, i6 & 126);
        int i9 = i6 >> 3;
        androidx.compose.animation.j jVarO = O(h2Var, jVar, composer, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i8);
        boolean z6 = true;
        boolean z7 = (hVarL.getData().getSlide() == null && jVarO.getData().getSlide() == null) ? false : true;
        boolean z8 = (hVarL.getData().getChangeSize() == null && jVarO.getData().getChangeSize() == null) ? false : true;
        h2.a aVarR = null;
        if (z7) {
            composer.v(133838277);
            v2<u3.n, z.p> v2VarS = p3.S(u3.n.INSTANCE);
            Object objO2 = composer.O();
            if (objO2 == Composer.INSTANCE.a()) {
                objO2 = str + " slide";
                composer.I(objO2);
            }
            h2.a aVarR2 = s2.r(h2Var, v2VarS, (String) objO2, composer, i8 | 384, 0);
            composer.t();
            aVar = aVarR2;
        } else {
            composer.v(133944080);
            composer.t();
            aVar = null;
        }
        if (z8) {
            composer.v(134035871);
            v2<u3.r, z.p> v2VarT = p3.T(u3.r.INSTANCE);
            Object objO3 = composer.O();
            if (objO3 == Composer.INSTANCE.a()) {
                objO3 = str + " shrink/expand";
                composer.I(objO3);
            }
            h2.a aVarR3 = s2.r(h2Var, v2VarT, (String) objO3, composer, i8 | 384, 0);
            composer.t();
            aVar2 = aVarR3;
        } else {
            composer.v(134146695);
            composer.t();
            aVar2 = null;
        }
        if (z8) {
            composer.v(134220321);
            v2<u3.n, z.p> v2VarS2 = p3.S(u3.n.INSTANCE);
            Object objO4 = composer.O();
            if (objO4 == Composer.INSTANCE.a()) {
                objO4 = str + " InterruptionHandlingOffset";
                composer.I(objO4);
            }
            aVarR = s2.r(h2Var, v2VarS2, (String) objO4, composer, i8 | 384, 0);
            composer.t();
        } else {
            composer.v(134390727);
            composer.t();
        }
        ChangeSize changeSize2 = hVarL.getData().getChangeSize();
        boolean z9 = ((changeSize2 == null || changeSize2.getClip()) && ((changeSize = jVarO.getData().getChangeSize()) == null || changeSize.getClip()) && z8) ? false : true;
        p010y.p pVarE = e(h2Var, hVarL, jVarO, str, composer, i8 | (i9 & 7168));
        Modifier.Companion companion = Modifier.INSTANCE;
        boolean zW = composer.w(z9);
        if ((((i6 & 7168) ^ 3072) <= 2048 || !composer.changed(function1)) && (i6 & 3072) != 2048) {
            z6 = false;
        }
        boolean z10 = zW | z6;
        Object objO5 = composer.O();
        if (z10 || objO5 == Composer.INSTANCE.a()) {
            objO5 = new k(z9, function1);
            composer.I(objO5);
        }
        Modifier modifierThen = w0.a(companion, (Function1) objO5).then(new EnterExitTransitionElement(h2Var, aVar2, aVarR, aVar, hVarL, jVarO, function1, pVarE));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return modifierThen;
    }

    public static final androidx.compose.animation.h h(h0<u3.r> h0Var, y1.e.b bVar, boolean z6, Function1<? super Integer, Integer> function1) {
        return j(h0Var, J(bVar), z6, new m(function1));
    }

    public static /* synthetic */ androidx.compose.animation.h i(h0 h0Var, y1.e.b bVar, boolean z6, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, u3.r.b(d4.f(u3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            bVar = y1.e.INSTANCE.j();
        }
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = l.f2679a;
        }
        return h(h0Var, bVar, z6, function1);
    }

    public static final androidx.compose.animation.h j(h0<u3.r> h0Var, y1.e eVar, boolean z6, Function1<? super u3.r, u3.r> function1) {
        return new androidx.compose.animation.i(new TransitionData(null, null, new ChangeSize(eVar, function1, h0Var, z6), null, false, null, 59, null));
    }

    public static /* synthetic */ androidx.compose.animation.h k(h0 h0Var, y1.e eVar, boolean z6, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, u3.r.b(d4.f(u3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            eVar = y1.e.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = n.f2681a;
        }
        return j(h0Var, eVar, z6, function1);
    }

    public static final androidx.compose.animation.h l(h0<u3.r> h0Var, y1.e.c cVar, boolean z6, Function1<? super Integer, Integer> function1) {
        return j(h0Var, K(cVar), z6, new p(function1));
    }

    public static /* synthetic */ androidx.compose.animation.h m(h0 h0Var, y1.e.c cVar, boolean z6, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, u3.r.b(d4.f(u3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            cVar = y1.e.INSTANCE.a();
        }
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = o.f2682a;
        }
        return l(h0Var, cVar, z6, function1);
    }

    public static final androidx.compose.animation.h n(h0<Float> h0Var, float f6) {
        return new androidx.compose.animation.i(new TransitionData(new Fade(f6, h0Var), null, null, null, false, null, 62, null));
    }

    public static /* synthetic */ androidx.compose.animation.h o(h0 h0Var, float f6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, null, 5, null);
        }
        if ((i6 & 2) != 0) {
            f6 = 0.0f;
        }
        return n(h0Var, f6);
    }

    public static final androidx.compose.animation.j p(h0<Float> h0Var, float f6) {
        return new androidx.compose.animation.k(new TransitionData(new Fade(f6, h0Var), null, null, null, false, null, 62, null));
    }

    public static /* synthetic */ androidx.compose.animation.j q(h0 h0Var, float f6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, null, 5, null);
        }
        if ((i6 & 2) != 0) {
            f6 = 0.0f;
        }
        return p(h0Var, f6);
    }

    public static final androidx.compose.animation.h r(h0<Float> h0Var, float f6, long j6) {
        return new androidx.compose.animation.i(new TransitionData(null, null, null, new Scale(f6, j6, h0Var, null), false, null, 55, null));
    }

    public static /* synthetic */ androidx.compose.animation.h s(h0 h0Var, float f6, long j6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, null, 5, null);
        }
        if ((i6 & 2) != 0) {
            f6 = 0.0f;
        }
        if ((i6 & 4) != 0) {
            j6 = f2.INSTANCE.a();
        }
        return r(h0Var, f6, j6);
    }

    public static final androidx.compose.animation.j t(h0<u3.r> h0Var, y1.e.b bVar, boolean z6, Function1<? super Integer, Integer> function1) {
        return v(h0Var, J(bVar), z6, new r(function1));
    }

    public static /* synthetic */ androidx.compose.animation.j u(h0 h0Var, y1.e.b bVar, boolean z6, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, u3.r.b(d4.f(u3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            bVar = y1.e.INSTANCE.j();
        }
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = q.f2684a;
        }
        return t(h0Var, bVar, z6, function1);
    }

    public static final androidx.compose.animation.j v(h0<u3.r> h0Var, y1.e eVar, boolean z6, Function1<? super u3.r, u3.r> function1) {
        return new androidx.compose.animation.k(new TransitionData(null, null, new ChangeSize(eVar, function1, h0Var, z6), null, false, null, 59, null));
    }

    public static /* synthetic */ androidx.compose.animation.j w(h0 h0Var, y1.e eVar, boolean z6, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, u3.r.b(d4.f(u3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            eVar = y1.e.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = s.f2686a;
        }
        return v(h0Var, eVar, z6, function1);
    }

    public static final androidx.compose.animation.j x(h0<u3.r> h0Var, y1.e.c cVar, boolean z6, Function1<? super Integer, Integer> function1) {
        return v(h0Var, K(cVar), z6, new u(function1));
    }

    public static /* synthetic */ androidx.compose.animation.j y(h0 h0Var, y1.e.c cVar, boolean z6, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            h0Var = z.l.j(0.0f, 400.0f, u3.r.b(d4.f(u3.r.INSTANCE)), 1, null);
        }
        if ((i6 & 2) != 0) {
            cVar = y1.e.INSTANCE.a();
        }
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        if ((i6 & 8) != 0) {
            function1 = t.f2687a;
        }
        return x(h0Var, cVar, z6, function1);
    }

    public static final androidx.compose.animation.h z(h0<u3.n> h0Var, Function1<? super u3.r, u3.n> function1) {
        return new androidx.compose.animation.i(new TransitionData(null, new Slide(function1, h0Var), null, null, false, null, 61, null));
    }
}
