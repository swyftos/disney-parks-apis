package p010z;

import a0.a1;
import a0.i2;
import a0.t2;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.ui.layout.v;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.b3;
import p008n1.i0;
import p008n1.j4;
import p008n1.q4;
import p008n1.u2;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import x2.c0;
import x2.e0;
import x3.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001aX\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\\\u0010\u0012\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\\\u0010\u0015\u001a\u00020\f*\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a^\u0010\u0019\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001ah\u0010\u001e\u001a\u00020\f\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u008e\u0001\u0010%\u001a\u00020\f\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00000 2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0001¢\u0006\u0004\b%\u0010&\u001a;\u0010(\u001a\u00020!\"\u0004\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010'\u001a\u00028\u0000H\u0003¢\u0006\u0004\b(\u0010)\"\u001e\u0010,\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020!0\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006/²\u0006\u001e\u0010-\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00000 8\nX\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "visible", "Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/animation/h;", "enter", "Landroidx/compose/animation/j;", "exit", "", "label", "Lkotlin/Function1;", "Lz/e;", "", "Lkotlin/ExtensionFunctionType;", "content", "g", "(ZLandroidx/compose/ui/e;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "Landroidx/compose/foundation/layout/f3;", "f", "(Landroidx/compose/foundation/layout/f3;ZLandroidx/compose/ui/e;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "Landroidx/compose/foundation/layout/f0;", "e", "(Landroidx/compose/foundation/layout/f0;ZLandroidx/compose/ui/e;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "La0/a1;", "visibleState", "d", "(La0/a1;Landroidx/compose/ui/e;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "T", "La0/i2;", "transition", "h", "(La0/i2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "Lkotlin/Function2;", "Lz/k;", "shouldDisposeBlock", "Lz/r;", "onLookaheadMeasured", "a", "(La0/i2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Lkotlin/jvm/functions/Function2;Lz/r;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "targetState", "l", "(La0/i2;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ln1/m;I)Lz/k;", "k", "(La0/i2;)Z", "exitFinished", "shouldDisposeBlockUpdated", "shouldDisposeAfterExit", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,862:1\n1282#2,6:863\n1282#2,6:869\n1282#2,6:875\n1282#2,6:881\n1282#2,6:887\n1282#2,6:893\n1282#2,6:899\n1282#2,6:905\n1282#2,6:913\n1282#2,6:922\n1282#2,6:928\n1282#2,6:934\n1282#2,6:940\n1282#2,6:976\n1768#3,2:911\n1770#3,3:919\n80#4,6:946\n87#4,3:961\n90#4,2:970\n94#4:975\n391#5,9:952\n400#5,3:972\n4360#6,6:964\n85#7:982\n85#7:983\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n*L\n133#1:863,6\n207#1:869,6\n280#1:875,6\n379#1:881,6\n451#1:887,6\n525#1:893,6\n683#1:899,6\n695#1:905,6\n724#1:913,6\n734#1:922,6\n750#1:928,6\n759#1:934,6\n770#1:940,6\n846#1:976,6\n724#1:911,2\n724#1:919,3\n751#1:946,6\n751#1:961,3\n751#1:970,2\n751#1:975\n751#1:952,9\n751#1:972,3\n751#1:964,6\n728#1:982\n731#1:983\n*E\n"})
public final class d {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "a", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,862:1\n30#2:863\n80#3:864\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1\n*L\n762#1:863\n762#1:864\n*E\n"})
    static final class a extends Lambda implements Function3<androidx.compose.ui.layout.m, c0, x3.b, e0> {

        /* JADX INFO: renamed from: z.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0283a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ v f22964l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0283a(v vVar) {
                super(1);
                this.f22964l = vVar;
            }

            public final void a(v.a aVar) {
                v.a.K(aVar, this.f22964l, 0, 0, 0.0f, 4, null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        a(r rVar) {
            super(3);
        }

        public final e0 a(androidx.compose.ui.layout.m mVar, c0 c0Var, long j6) {
            v vVarU0 = c0Var.u0(j6);
            if (!mVar.m1()) {
                return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new C0283a(vVarU0), 4, null);
            }
            r.c((((long) vVarU0.getWidth()) << 32) | (((long) vVarU0.getHeight()) & 4294967295L));
            throw null;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.layout.m) obj, (c0) obj2, ((x3.b) obj3).getValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ i2<T> f22965l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f22966p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f22967q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f22968r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f22969s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function2<p010z.k, p010z.k, Boolean> f22970t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function3<p010z.e, p008n1.m, Integer, Unit> f22971u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f22972v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f22973w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(i2<T> i2Var, Function1<? super T, Boolean> function1, androidx.compose.ui.e eVar, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, Function2<? super p010z.k, ? super p010z.k, Boolean> function2, r rVar, Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f22965l = i2Var;
            this.f22966p = function1;
            this.f22967q = eVar;
            this.f22968r = hVar;
            this.f22969s = jVar;
            this.f22970t = function2;
            this.f22971u = function3;
            this.f22972v = i6;
            this.f22973w = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            d.a(this.f22965l, this.f22966p, this.f22967q, this.f22968r, this.f22969s, this.f22970t, null, this.f22971u, mVar, b3.a(this.f22972v | 1), this.f22973w);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln1/u2;", "", "", "<anonymous>", "(Ln1/u2;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1", f = "AnimatedVisibility.kt", i = {}, l = {736}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<u2<Boolean>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f22974o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f22975p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ i2<p010z.k> f22976q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ v4<Function2<p010z.k, p010z.k, Boolean>> f22977r;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a extends Lambda implements Function0<Boolean> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ i2<p010z.k> f22978l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i2<p010z.k> i2Var) {
                super(0);
                this.f22978l = i2Var;
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m74invoke() {
                return Boolean.valueOf(d.k(this.f22978l));
            }
        }

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0})
        static final class b<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ u2<Boolean> f22979a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i2<p010z.k> f22980b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ v4<Function2<p010z.k, p010z.k, Boolean>> f22981c;

            b(u2<Boolean> u2Var, i2<p010z.k> i2Var, v4<? extends Function2<? super p010z.k, ? super p010z.k, Boolean>> v4Var) {
                this.f22979a = u2Var;
                this.f22980b = i2Var;
                this.f22981c = v4Var;
            }

            public final Object a(boolean z5, Continuation<? super Unit> continuation) {
                this.f22979a.setValue(Boxing.boxBoolean(z5 ? ((Boolean) d.c(this.f22981c).invoke(this.f22980b.p(), this.f22980b.w())).booleanValue() : false));
                return Unit.INSTANCE;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i2<p010z.k> i2Var, v4<? extends Function2<? super p010z.k, ? super p010z.k, Boolean>> v4Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f22976q = i2Var;
            this.f22977r = v4Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(u2<Boolean> u2Var, Continuation<? super Unit> continuation) {
            return create(u2Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f22976q, this.f22977r, continuation);
            cVar.f22975p = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f22974o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                u2 u2Var = (u2) this.f22975p;
                zm0.i iVarP = j4.p(new a(this.f22976q));
                b bVar = new b(u2Var, this.f22976q, this.f22977r);
                this.f22974o = 1;
                if (iVarP.collect(bVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: z.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class C0284d extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final C0284d f22982l = new C0284d();

        C0284d() {
            super(1);
        }

        public final Boolean a(boolean z5) {
            return Boolean.valueOf(z5);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f22983l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f22984p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f22985q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f22986r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ String f22987s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function3<p010z.e, p008n1.m, Integer, Unit> f22988t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f22989u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f22990v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(boolean z5, androidx.compose.ui.e eVar, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f22983l = z5;
            this.f22984p = eVar;
            this.f22985q = hVar;
            this.f22986r = jVar;
            this.f22987s = str;
            this.f22988t = function3;
            this.f22989u = i6;
            this.f22990v = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            d.g(this.f22983l, this.f22984p, this.f22985q, this.f22986r, this.f22987s, this.f22988t, mVar, b3.a(this.f22989u | 1), this.f22990v);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final f f22991l = new f();

        f() {
            super(1);
        }

        public final Boolean a(boolean z5) {
            return Boolean.valueOf(z5);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ f3 f22992l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f22993p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f22994q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f22995r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f22996s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ String f22997t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function3<p010z.e, p008n1.m, Integer, Unit> f22998u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f22999v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f23000w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(f3 f3Var, boolean z5, androidx.compose.ui.e eVar, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f22992l = f3Var;
            this.f22993p = z5;
            this.f22994q = eVar;
            this.f22995r = hVar;
            this.f22996s = jVar;
            this.f22997t = str;
            this.f22998u = function3;
            this.f22999v = i6;
            this.f23000w = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            d.f(this.f22992l, this.f22993p, this.f22994q, this.f22995r, this.f22996s, this.f22997t, this.f22998u, mVar, b3.a(this.f22999v | 1), this.f23000w);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final h f23001l = new h();

        h() {
            super(1);
        }

        public final Boolean a(boolean z5) {
            return Boolean.valueOf(z5);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ f0 f23002l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f23003p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f23004q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f23005r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f23006s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ String f23007t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function3<p010z.e, p008n1.m, Integer, Unit> f23008u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f23009v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f23010w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(f0 f0Var, boolean z5, androidx.compose.ui.e eVar, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f23002l = f0Var;
            this.f23003p = z5;
            this.f23004q = eVar;
            this.f23005r = hVar;
            this.f23006s = jVar;
            this.f23007t = str;
            this.f23008u = function3;
            this.f23009v = i6;
            this.f23010w = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            d.e(this.f23002l, this.f23003p, this.f23004q, this.f23005r, this.f23006s, this.f23007t, this.f23008u, mVar, b3.a(this.f23009v | 1), this.f23010w);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class j extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final j f23011l = new j();

        j() {
            super(1);
        }

        public final Boolean a(boolean z5) {
            return Boolean.valueOf(z5);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class k extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ a1<Boolean> f23012l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f23013p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f23014q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f23015r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ String f23016s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function3<p010z.e, p008n1.m, Integer, Unit> f23017t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f23018u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f23019v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(a1<Boolean> a1Var, androidx.compose.ui.e eVar, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f23012l = a1Var;
            this.f23013p = eVar;
            this.f23014q = hVar;
            this.f23015r = jVar;
            this.f23016s = str;
            this.f23017t = function3;
            this.f23018u = i6;
            this.f23019v = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            d.d(this.f23012l, this.f23013p, this.f23014q, this.f23015r, this.f23016s, this.f23017t, mVar, b3.a(this.f23018u | 1), this.f23019v);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "a", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,862:1\n30#2:863\n80#3:864\n85#3:867\n90#3:870\n61#4:865\n54#4:866\n63#4:868\n59#4:869\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1\n*L\n689#1:863\n689#1:864\n685#1:867\n685#1:870\n685#1:865\n685#1:866\n685#1:868\n685#1:869\n*E\n"})
    static final class l extends Lambda implements Function3<androidx.compose.ui.layout.m, c0, x3.b, e0> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f23020l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ i2<T> f23021p;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ v f23022l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(v vVar) {
                super(1);
                this.f23022l = vVar;
            }

            public final void a(v.a aVar) {
                v.a.K(aVar, this.f23022l, 0, 0, 0.0f, 4, null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        l(Function1<? super T, Boolean> function1, i2<T> i2Var) {
            super(3);
            this.f23020l = function1;
            this.f23021p = i2Var;
        }

        public final e0 a(androidx.compose.ui.layout.m mVar, c0 c0Var, long j6) {
            long jC;
            v vVarU0 = c0Var.u0(j6);
            if (!mVar.m1() || ((Boolean) this.f23020l.invoke(this.f23021p.w())).booleanValue()) {
                jC = r.c((((long) vVarU0.getWidth()) << 32) | (((long) vVarU0.getHeight()) & 4294967295L));
            } else {
                jC = r.INSTANCE.a();
            }
            return androidx.compose.ui.layout.m.s1(mVar, (int) (jC >> 32), (int) (jC & 4294967295L), null, new a(vVarU0), 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.layout.m) obj, (c0) obj2, ((x3.b) obj3).getValue());
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz/k;", "current", "target", "", "a", "(Lz/k;Lz/k;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class m extends Lambda implements Function2<p010z.k, p010z.k, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final m f23023l = new m();

        m() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(p010z.k kVar, p010z.k kVar2) {
            return Boolean.valueOf(kVar == kVar2 && kVar2 == p010z.k.PostExit);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class n extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ i2<T> f23024l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f23025p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f23026q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f23027r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f23028s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function3<p010z.e, p008n1.m, Integer, Unit> f23029t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f23030u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        n(i2<T> i2Var, Function1<? super T, Boolean> function1, androidx.compose.ui.e eVar, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, int i6) {
            super(2);
            this.f23024l = i2Var;
            this.f23025p = function1;
            this.f23026q = eVar;
            this.f23027r = hVar;
            this.f23028s = jVar;
            this.f23029t = function3;
            this.f23030u = i6;
        }

        public final void a(p008n1.m mVar, int i6) {
            d.h(this.f23024l, this.f23025p, this.f23026q, this.f23027r, this.f23028s, this.f23029t, mVar, b3.a(this.f23030u | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final <T> void a(@NotNull i2<T> i2Var, @NotNull Function1<? super T, Boolean> function1, @NotNull androidx.compose.ui.e eVar, @NotNull androidx.compose.animation.h hVar, @NotNull androidx.compose.animation.j jVar, @NotNull Function2<? super p010z.k, ? super p010z.k, Boolean> function2, @Nullable r rVar, @NotNull Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, int i6, int i7) {
        int i8;
        androidx.compose.animation.j jVar2;
        r rVar2;
        int i9;
        androidx.compose.ui.e eVarA;
        r rVar3 = rVar;
        p008n1.m mVarA = mVar.A(1912839215);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(i2Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.changed(eVar) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            i8 |= mVarA.changed(hVar) ? 2048 : 1024;
        }
        if ((i7 & 16) != 0) {
            i8 |= 24576;
            jVar2 = jVar;
        } else {
            jVar2 = jVar;
            if ((i6 & 24576) == 0) {
                i8 |= mVarA.changed(jVar2) ? 16384 : 8192;
            }
        }
        if ((i7 & 32) != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            i8 |= mVarA.P(function2) ? 131072 : 65536;
        }
        int i10 = i7 & 64;
        int i11 = 1572864;
        if (i10 != 0) {
            i8 |= i11;
        } else if ((i6 & 1572864) == 0) {
            i11 = (i6 & 2097152) == 0 ? mVarA.changed(rVar3) : mVarA.P(rVar3) ? 1048576 : 524288;
            i8 |= i11;
        }
        if ((i7 & 128) != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            i8 |= mVarA.P(function3) ? 8388608 : 4194304;
        }
        int i12 = i8;
        int i13 = 1;
        if (mVarA.e((4793491 & i12) != 4793490, i12 & 1)) {
            if (i10 != 0) {
                rVar3 = null;
            }
            if (w.P()) {
                w.Y(1912839215, i12, -1, "androidx.compose.animation.AnimatedEnterExitImpl (AnimatedVisibility.kt:715)");
            }
            if (((Boolean) function1.invoke(i2Var.w())).booleanValue() || ((Boolean) function1.invoke(i2Var.p())).booleanValue() || i2Var.B() || i2Var.q()) {
                mVarA.s(-232323267);
                int i14 = i12 & 14;
                int i15 = i14 | 48;
                int i16 = i15 & 14;
                r rVar4 = rVar3;
                boolean z5 = ((i16 ^ 6) > 4 && mVarA.changed(i2Var)) || (i15 & 6) == 4;
                Object objN = mVarA.N();
                if (z5 || objN == p008n1.m.INSTANCE.a()) {
                    objN = i2Var.p();
                    mVarA.G(objN);
                }
                if (i2Var.B()) {
                    objN = i2Var.p();
                }
                mVarA.s(1844425648);
                if (w.P()) {
                    w.Y(1844425648, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:724)");
                }
                int i17 = i12 & 126;
                p010z.k kVarL = l(i2Var, function1, objN, mVarA, i17);
                if (w.P()) {
                    w.X();
                }
                mVarA.q();
                T tW = i2Var.w();
                mVarA.s(1844425648);
                if (w.P()) {
                    i9 = 0;
                    w.Y(1844425648, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:724)");
                } else {
                    i9 = 0;
                }
                p010z.k kVarL2 = l(i2Var, function1, tW, mVarA, i17);
                if (w.P()) {
                    w.X();
                }
                mVarA.q();
                int i18 = i9;
                rVar2 = rVar4;
                i2 i2VarP = t2.p(i2Var, kVarL, kVarL2, "EnterExitTransition", mVarA, i16 | 3072);
                v4 v4VarO = j4.o(function2, mVarA, (i12 >> 15) & 14);
                Object objInvoke = function2.invoke(i2VarP.p(), i2VarP.w());
                boolean zChanged = mVarA.changed(i2VarP) | mVarA.changed(v4VarO);
                Object objN2 = mVarA.N();
                if (zChanged || objN2 == p008n1.m.INSTANCE.a()) {
                    objN2 = new c(i2VarP, v4VarO, null);
                    mVarA.G(objN2);
                }
                v4 v4VarL = j4.l(objInvoke, (Function2) objN2, mVarA, i18);
                if (k(i2VarP) && b(v4VarL)) {
                    mVarA.s(-230155437);
                    mVarA.q();
                } else {
                    mVarA.s(-231293261);
                    int i19 = i14 == 4 ? 1 : i18;
                    Object objN3 = mVarA.N();
                    if (i19 != 0 || objN3 == p008n1.m.INSTANCE.a()) {
                        objN3 = new p010z.f(i2VarP);
                        mVarA.G(objN3);
                    }
                    p010z.f fVar = (p010z.f) objN3;
                    int i20 = i12 >> 6;
                    androidx.compose.ui.e eVarG = androidx.compose.animation.f.g(i2VarP, hVar, jVar2, null, "Built-in", mVarA, (i20 & 112) | 24576 | (i20 & 896), 4);
                    if (rVar2 != null) {
                        mVarA.s(-230873924);
                        androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
                        if ((3670016 & i12) != 1048576 && ((i12 & 2097152) == 0 || !mVarA.P(rVar2))) {
                            i13 = i18;
                        }
                        Object objN4 = mVarA.N();
                        if (i13 != 0 || objN4 == p008n1.m.INSTANCE.a()) {
                            objN4 = new a(rVar2);
                            mVarA.G(objN4);
                        }
                        eVarA = androidx.compose.ui.layout.j.a(companion, (Function3) objN4);
                        mVarA.q();
                    } else {
                        mVarA.s(-7429769);
                        mVarA.q();
                        eVarA = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarThen = eVar.then(eVarG.then(eVarA));
                    Object objN5 = mVarA.N();
                    if (objN5 == p008n1.m.INSTANCE.a()) {
                        objN5 = new p010z.c(fVar);
                        mVarA.G(objN5);
                    }
                    p010z.c cVar = (p010z.c) objN5;
                    int iHashCode = Long.hashCode(p008n1.h.b(mVarA, i18));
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
                    p008n1.m mVarA2 = z4.a(mVarA);
                    z4.b(mVarA2, cVar, companion2.e());
                    z4.b(mVarA2, i0VarF, companion2.g());
                    Function2<z2.g, Integer, Unit> function2B = companion2.b();
                    if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                        mVarA2.G(Integer.valueOf(iHashCode));
                        mVarA2.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA2, eVarE, companion2.f());
                    function3.invoke(fVar, mVarA, Integer.valueOf((i12 >> 18) & 112));
                    mVarA.i();
                    mVarA.q();
                }
                mVarA.q();
            } else {
                mVarA.s(-230149485);
                mVarA.q();
                rVar2 = rVar3;
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            rVar2 = rVar3;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new b(i2Var, function1, eVar, hVar, jVar, function2, rVar2, function3, i6, i7));
        }
    }

    private static final boolean b(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Function2<p010z.k, p010z.k, Boolean> c(v4<? extends Function2<? super p010z.k, ? super p010z.k, Boolean>> v4Var) {
        return v4Var.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017d  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0070  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:62:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX WARN: Code duplicated, block: B:87:0x0115  */
    /* JADX WARN: Code duplicated, block: B:88:0x0118  */
    /* JADX WARN: Code duplicated, block: B:91:0x0120  */
    /* JADX WARN: Code duplicated, block: B:94:0x0143  */
    /* JADX WARN: Code duplicated, block: B:97:0x0167  */
    /* JADX WARN: Code duplicated, block: B:99:0x016f  */
    public static final void d(@NotNull a1<Boolean> a1Var, @Nullable androidx.compose.ui.e eVar, @Nullable androidx.compose.animation.h hVar, @Nullable androidx.compose.animation.j jVar, @Nullable String str, @NotNull Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, int i6, int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        androidx.compose.animation.h hVar2;
        int i10;
        int i11;
        androidx.compose.animation.j jVar2;
        int i12;
        int i13;
        int i14;
        Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function4;
        int i15;
        boolean z5;
        String str2;
        androidx.compose.ui.e eVar3;
        androidx.compose.animation.h hVar3;
        androidx.compose.animation.j jVar3;
        w3 w3VarC;
        int i16;
        androidx.compose.ui.e eVar4;
        androidx.compose.animation.h hVarC;
        androidx.compose.animation.j jVarC;
        String str3;
        Object objN;
        p008n1.m mVarA = mVar.A(657024243);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? mVarA.changed(a1Var) : mVarA.P(a1Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i17 = i7 & 2;
        if (i17 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    hVar2 = hVar;
                    if (mVarA.changed(hVar2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        jVar2 = jVar;
                        if (mVarA.changed(jVar2)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            if (mVarA.changed(str)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i8 |= i14;
                        }
                        if ((i7 & 32) != 0) {
                            i8 |= 196608;
                            function4 = function3;
                        } else {
                            function4 = function3;
                            if ((i6 & 196608) == 0) {
                                if (mVarA.P(function4)) {
                                    i15 = 131072;
                                } else {
                                    i15 = 65536;
                                }
                                i8 |= i15;
                            }
                        }
                        if ((74899 & i8) != 74898) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i17 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                                i16 = i13;
                            } else {
                                i16 = i13;
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                            } else {
                                hVarC = hVar2;
                            }
                            if (i11 != 0) {
                                jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                            } else {
                                jVarC = jVar2;
                            }
                            if (i16 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str;
                            }
                            if (w.P()) {
                                w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                            }
                            i2 i2VarW = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = j.f23011l;
                                mVarA.G(objN);
                            }
                            Function1 function1 = (Function1) objN;
                            int i18 = i8 << 3;
                            h(i2VarW, function1, eVar4, hVarC, jVarC, function4, mVarA, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i8 & 458752));
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar3 = eVar4;
                            hVar3 = hVarC;
                            jVar3 = jVarC;
                        } else {
                            mVarA.n();
                            str2 = str;
                            eVar3 = eVar2;
                            hVar3 = hVar2;
                            jVar3 = jVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                        }
                    }
                    i8 |= 24576;
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 196608) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                        } else {
                            hVarC = hVar2;
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i16 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                        }
                        i2 i2VarW2 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = j.f23011l;
                            mVarA.G(objN);
                        }
                        Function1 function2 = (Function1) objN;
                        int i19 = i8 << 3;
                        h(i2VarW2, function2, eVar4, hVarC, jVarC, function4, mVarA, (i19 & 57344) | (i19 & 896) | 48 | (i19 & 7168) | (i8 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        str2 = str;
                        eVar3 = eVar2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 3072;
                jVar2 = jVar;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 196608) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                        } else {
                            hVarC = hVar2;
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i16 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                        }
                        i2 i2VarW3 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = j.f23011l;
                            mVarA.G(objN);
                        }
                        Function1 function5 = (Function1) objN;
                        int i110 = i8 << 3;
                        h(i2VarW3, function5, eVar4, hVarC, jVarC, function4, mVarA, (i110 & 57344) | (i110 & 896) | 48 | (i110 & 7168) | (i8 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        str2 = str;
                        eVar3 = eVar2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    i2 i2VarW4 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = j.f23011l;
                        mVarA.G(objN);
                    }
                    Function1 function6 = (Function1) objN;
                    int i111 = i8 << 3;
                    h(i2VarW4, function6, eVar4, hVarC, jVarC, function4, mVarA, (i111 & 57344) | (i111 & 896) | 48 | (i111 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 384;
            hVar2 = hVar;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    jVar2 = jVar;
                    if (mVarA.changed(jVar2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 196608) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                        } else {
                            hVarC = hVar2;
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i16 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                        }
                        i2 i2VarW5 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = j.f23011l;
                            mVarA.G(objN);
                        }
                        Function1 function7 = (Function1) objN;
                        int i112 = i8 << 3;
                        h(i2VarW5, function7, eVar4, hVarC, jVarC, function4, mVarA, (i112 & 57344) | (i112 & 896) | 48 | (i112 & 7168) | (i8 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        str2 = str;
                        eVar3 = eVar2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    i2 i2VarW6 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = j.f23011l;
                        mVarA.G(objN);
                    }
                    Function1 function8 = (Function1) objN;
                    int i113 = i8 << 3;
                    h(i2VarW6, function8, eVar4, hVarC, jVarC, function4, mVarA, (i113 & 57344) | (i113 & 896) | 48 | (i113 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    i2 i2VarW7 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = j.f23011l;
                        mVarA.G(objN);
                    }
                    Function1 function9 = (Function1) objN;
                    int i114 = i8 << 3;
                    h(i2VarW7, function9, eVar4, hVarC, jVarC, function4, mVarA, (i114 & 57344) | (i114 & 896) | 48 | (i114 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i17 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                } else {
                    hVarC = hVar2;
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i16 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                }
                i2 i2VarW8 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = j.f23011l;
                    mVarA.G(objN);
                }
                Function1 function10 = (Function1) objN;
                int i115 = i8 << 3;
                h(i2VarW8, function10, eVar4, hVarC, jVarC, function4, mVarA, (i115 & 57344) | (i115 & 896) | 48 | (i115 & 7168) | (i8 & 458752));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                str2 = str;
                eVar3 = eVar2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                hVar2 = hVar;
                if (mVarA.changed(hVar2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    jVar2 = jVar;
                    if (mVarA.changed(jVar2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 196608) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                        } else {
                            hVarC = hVar2;
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i16 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                        }
                        i2 i2VarW9 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = j.f23011l;
                            mVarA.G(objN);
                        }
                        Function1 function11 = (Function1) objN;
                        int i116 = i8 << 3;
                        h(i2VarW9, function11, eVar4, hVarC, jVarC, function4, mVarA, (i116 & 57344) | (i116 & 896) | 48 | (i116 & 7168) | (i8 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        str2 = str;
                        eVar3 = eVar2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    i2 i2VarW10 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = j.f23011l;
                        mVarA.G(objN);
                    }
                    Function1 function12 = (Function1) objN;
                    int i117 = i8 << 3;
                    h(i2VarW10, function12, eVar4, hVarC, jVarC, function4, mVarA, (i117 & 57344) | (i117 & 896) | 48 | (i117 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    i2 i2VarW11 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = j.f23011l;
                        mVarA.G(objN);
                    }
                    Function1 function13 = (Function1) objN;
                    int i118 = i8 << 3;
                    h(i2VarW11, function13, eVar4, hVarC, jVarC, function4, mVarA, (i118 & 57344) | (i118 & 896) | 48 | (i118 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i17 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                } else {
                    hVarC = hVar2;
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i16 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                }
                i2 i2VarW12 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = j.f23011l;
                    mVarA.G(objN);
                }
                Function1 function14 = (Function1) objN;
                int i119 = i8 << 3;
                h(i2VarW12, function14, eVar4, hVarC, jVarC, function4, mVarA, (i119 & 57344) | (i119 & 896) | 48 | (i119 & 7168) | (i8 & 458752));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                str2 = str;
                eVar3 = eVar2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 384;
        hVar2 = hVar;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                jVar2 = jVar;
                if (mVarA.changed(jVar2)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    i2 i2VarW13 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = j.f23011l;
                        mVarA.G(objN);
                    }
                    Function1 function15 = (Function1) objN;
                    int i1110 = i8 << 3;
                    h(i2VarW13, function15, eVar4, hVarC, jVarC, function4, mVarA, (i1110 & 57344) | (i1110 & 896) | 48 | (i1110 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i17 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                } else {
                    hVarC = hVar2;
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i16 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                }
                i2 i2VarW14 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = j.f23011l;
                    mVarA.G(objN);
                }
                Function1 function16 = (Function1) objN;
                int i1111 = i8 << 3;
                h(i2VarW14, function16, eVar4, hVarC, jVarC, function4, mVarA, (i1111 & 57344) | (i1111 & 896) | 48 | (i1111 & 7168) | (i8 & 458752));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                str2 = str;
                eVar3 = eVar2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 3072;
        jVar2 = jVar;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                if (mVarA.changed(str)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i8 |= i14;
            }
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i17 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                } else {
                    hVarC = hVar2;
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i16 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                }
                i2 i2VarW15 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = j.f23011l;
                    mVarA.G(objN);
                }
                Function1 function17 = (Function1) objN;
                int i1112 = i8 << 3;
                h(i2VarW15, function17, eVar4, hVarC, jVarC, function4, mVarA, (i1112 & 57344) | (i1112 & 896) | 48 | (i1112 & 7168) | (i8 & 458752));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                str2 = str;
                eVar3 = eVar2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 24576;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i6 & 196608) == 0) {
                if (mVarA.P(function4)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
        }
        if ((74899 & i8) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            if (i17 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
                i16 = i13;
            } else {
                i16 = i13;
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
            } else {
                hVarC = hVar2;
            }
            if (i11 != 0) {
                jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.w(null, null, false, null, 15, null));
            } else {
                jVarC = jVar2;
            }
            if (i16 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str;
            }
            if (w.P()) {
                w.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
            }
            i2 i2VarW16 = t2.w(a1Var, str3, mVarA, a1.f10d | (i8 & 14) | ((i8 >> 9) & 112), 0);
            objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = j.f23011l;
                mVarA.G(objN);
            }
            Function1 function18 = (Function1) objN;
            int i1113 = i8 << 3;
            h(i2VarW16, function18, eVar4, hVarC, jVarC, function4, mVarA, (i1113 & 57344) | (i1113 & 896) | 48 | (i1113 & 7168) | (i8 & 458752));
            if (w.P()) {
                w.X();
            }
            str2 = str3;
            eVar3 = eVar4;
            hVar3 = hVarC;
            jVar3 = jVarC;
        } else {
            mVarA.n();
            str2 = str;
            eVar3 = eVar2;
            hVar3 = hVar2;
            jVar3 = jVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new k(a1Var, eVar3, hVar3, jVar3, str2, function3, i6, i7));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x0106  */
    /* JADX WARN: Code duplicated, block: B:83:0x0109  */
    /* JADX WARN: Code duplicated, block: B:84:0x010c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Code duplicated, block: B:90:0x013a  */
    /* JADX WARN: Code duplicated, block: B:93:0x015d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0165  */
    /* JADX WARN: Code duplicated, block: B:98:0x0173  */
    public static final void e(@NotNull f0 f0Var, boolean z5, @Nullable androidx.compose.ui.e eVar, @Nullable androidx.compose.animation.h hVar, @Nullable androidx.compose.animation.j jVar, @Nullable String str, @NotNull Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, int i6, int i7) {
        boolean z6;
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        androidx.compose.animation.h hVarC;
        int i10;
        int i11;
        androidx.compose.animation.j jVar2;
        int i12;
        int i13;
        int i14;
        Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function4;
        int i15;
        boolean z7;
        androidx.compose.ui.e eVar3;
        androidx.compose.animation.h hVar2;
        androidx.compose.animation.j jVar3;
        String str2;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        androidx.compose.animation.j jVarC;
        String str3;
        Object objN;
        p008n1.m mVarA = mVar.A(1799879339);
        if ((i7 & 1) != 0) {
            i8 = i6 | 48;
            z6 = z5;
        } else {
            z6 = z5;
            if ((i6 & 48) == 0) {
                i8 = (mVarA.t(z6) ? 32 : 16) | i6;
            } else {
                i8 = i6;
            }
        }
        int i16 = i7 & 2;
        if (i16 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    hVarC = hVar;
                    if (mVarA.changed(hVarC)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        jVar2 = jVar;
                        if (mVarA.changed(jVar2)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((196608 & i6) == 0) {
                            if (mVarA.changed(str)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i8 |= i14;
                        }
                        if ((i7 & 32) != 0) {
                            i8 |= 1572864;
                            function4 = function3;
                        } else {
                            function4 = function3;
                            if ((i6 & 1572864) == 0) {
                                if (mVarA.P(function4)) {
                                    i15 = 1048576;
                                } else {
                                    i15 = 524288;
                                }
                                i8 |= i15;
                            }
                        }
                        if ((599185 & i8) != 599184) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i8 & 1)) {
                            if (i16 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                            }
                            if (i11 != 0) {
                                jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                            } else {
                                jVarC = jVar2;
                            }
                            if (i13 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str;
                            }
                            if (w.P()) {
                                w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                            }
                            int i17 = i8 >> 3;
                            i2 i2VarZ = t2.z(Boolean.valueOf(z6), str3, mVarA, (i17 & 14) | ((i8 >> 12) & 112), 0);
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = h.f23001l;
                                mVarA.G(objN);
                            }
                            androidx.compose.animation.h hVar3 = hVarC;
                            h(i2VarZ, (Function1) objN, eVar4, hVar3, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i17));
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar3 = eVar4;
                            hVar2 = hVar3;
                            jVar3 = jVarC;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            hVar2 = hVarC;
                            jVar3 = jVar2;
                            str2 = str;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    if ((i7 & 32) != 0) {
                        i8 |= 1572864;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i13 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                        }
                        int i18 = i8 >> 3;
                        i2 i2VarZ2 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i18 & 14) | ((i8 >> 12) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = h.f23001l;
                            mVarA.G(objN);
                        }
                        androidx.compose.animation.h hVar4 = hVarC;
                        h(i2VarZ2, (Function1) objN, eVar4, hVar4, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i18));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar2 = hVar4;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                jVar2 = jVar;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 1572864;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i13 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                        }
                        int i19 = i8 >> 3;
                        i2 i2VarZ3 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i19 & 14) | ((i8 >> 12) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = h.f23001l;
                            mVarA.G(objN);
                        }
                        androidx.compose.animation.h hVar5 = hVarC;
                        h(i2VarZ3, (Function1) objN, eVar4, hVar5, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i19));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar2 = hVar5;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i110 = i8 >> 3;
                    i2 i2VarZ4 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i110 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = h.f23001l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar6 = hVarC;
                    h(i2VarZ4, (Function1) objN, eVar4, hVar6, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i110));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar6;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            hVarC = hVar;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    jVar2 = jVar;
                    if (mVarA.changed(jVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 1572864;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i13 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                        }
                        int i111 = i8 >> 3;
                        i2 i2VarZ5 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i111 & 14) | ((i8 >> 12) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = h.f23001l;
                            mVarA.G(objN);
                        }
                        androidx.compose.animation.h hVar7 = hVarC;
                        h(i2VarZ5, (Function1) objN, eVar4, hVar7, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i111));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar2 = hVar7;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i112 = i8 >> 3;
                    i2 i2VarZ6 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i112 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = h.f23001l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar8 = hVarC;
                    h(i2VarZ6, (Function1) objN, eVar4, hVar8, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i112));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar8;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i113 = i8 >> 3;
                    i2 i2VarZ7 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i113 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = h.f23001l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar9 = hVarC;
                    h(i2VarZ7, (Function1) objN, eVar4, hVar9, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i113));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar9;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i13 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                }
                int i114 = i8 >> 3;
                i2 i2VarZ8 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i114 & 14) | ((i8 >> 12) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = h.f23001l;
                    mVarA.G(objN);
                }
                androidx.compose.animation.h hVar10 = hVarC;
                h(i2VarZ8, (Function1) objN, eVar4, hVar10, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i114));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar2 = hVar10;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                hVarC = hVar;
                if (mVarA.changed(hVarC)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    jVar2 = jVar;
                    if (mVarA.changed(jVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 1572864;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i13 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                        }
                        int i115 = i8 >> 3;
                        i2 i2VarZ9 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i115 & 14) | ((i8 >> 12) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = h.f23001l;
                            mVarA.G(objN);
                        }
                        androidx.compose.animation.h hVar11 = hVarC;
                        h(i2VarZ9, (Function1) objN, eVar4, hVar11, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i115));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar2 = hVar11;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i116 = i8 >> 3;
                    i2 i2VarZ10 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i116 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = h.f23001l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar12 = hVarC;
                    h(i2VarZ10, (Function1) objN, eVar4, hVar12, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i116));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar12;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i117 = i8 >> 3;
                    i2 i2VarZ11 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i117 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = h.f23001l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar13 = hVarC;
                    h(i2VarZ11, (Function1) objN, eVar4, hVar13, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i117));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar13;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i13 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                }
                int i118 = i8 >> 3;
                i2 i2VarZ12 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i118 & 14) | ((i8 >> 12) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = h.f23001l;
                    mVarA.G(objN);
                }
                androidx.compose.animation.h hVar14 = hVarC;
                h(i2VarZ12, (Function1) objN, eVar4, hVar14, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i118));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar2 = hVar14;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 3072;
        hVarC = hVar;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                jVar2 = jVar;
                if (mVarA.changed(jVar2)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i119 = i8 >> 3;
                    i2 i2VarZ13 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i119 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = h.f23001l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar15 = hVarC;
                    h(i2VarZ13, (Function1) objN, eVar4, hVar15, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i119));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar15;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i13 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                }
                int i1110 = i8 >> 3;
                i2 i2VarZ14 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i1110 & 14) | ((i8 >> 12) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = h.f23001l;
                    mVarA.G(objN);
                }
                androidx.compose.animation.h hVar16 = hVarC;
                h(i2VarZ14, (Function1) objN, eVar4, hVar16, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1110));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar2 = hVar16;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 24576;
        jVar2 = jVar;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((196608 & i6) == 0) {
                if (mVarA.changed(str)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i8 |= i14;
            }
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i13 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                }
                int i1111 = i8 >> 3;
                i2 i2VarZ15 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i1111 & 14) | ((i8 >> 12) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = h.f23001l;
                    mVarA.G(objN);
                }
                androidx.compose.animation.h hVar17 = hVarC;
                h(i2VarZ15, (Function1) objN, eVar4, hVar17, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1111));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar2 = hVar17;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 196608;
        if ((i7 & 32) != 0) {
            i8 |= 1572864;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i6 & 1572864) == 0) {
                if (mVarA.P(function4)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i8 |= i15;
            }
        }
        if ((599185 & i8) != 599184) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            if (i16 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.m(null, null, false, null, 15, null));
            }
            if (i11 != 0) {
                jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.y(null, null, false, null, 15, null));
            } else {
                jVarC = jVar2;
            }
            if (i13 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str;
            }
            if (w.P()) {
                w.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
            }
            int i1112 = i8 >> 3;
            i2 i2VarZ16 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i1112 & 14) | ((i8 >> 12) & 112), 0);
            objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = h.f23001l;
                mVarA.G(objN);
            }
            androidx.compose.animation.h hVar18 = hVarC;
            h(i2VarZ16, (Function1) objN, eVar4, hVar18, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1112));
            if (w.P()) {
                w.X();
            }
            str2 = str3;
            eVar3 = eVar4;
            hVar2 = hVar18;
            jVar3 = jVarC;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            hVar2 = hVarC;
            jVar3 = jVar2;
            str2 = str;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new i(f0Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x0106  */
    /* JADX WARN: Code duplicated, block: B:83:0x0109  */
    /* JADX WARN: Code duplicated, block: B:84:0x010c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Code duplicated, block: B:90:0x013a  */
    /* JADX WARN: Code duplicated, block: B:93:0x015d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0165  */
    /* JADX WARN: Code duplicated, block: B:98:0x0173  */
    public static final void f(@NotNull f3 f3Var, boolean z5, @Nullable androidx.compose.ui.e eVar, @Nullable androidx.compose.animation.h hVar, @Nullable androidx.compose.animation.j jVar, @Nullable String str, @NotNull Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, int i6, int i7) {
        boolean z6;
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        androidx.compose.animation.h hVarC;
        int i10;
        int i11;
        androidx.compose.animation.j jVar2;
        int i12;
        int i13;
        int i14;
        Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function4;
        int i15;
        boolean z7;
        androidx.compose.ui.e eVar3;
        androidx.compose.animation.h hVar2;
        androidx.compose.animation.j jVar3;
        String str2;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        androidx.compose.animation.j jVarC;
        String str3;
        Object objN;
        p008n1.m mVarA = mVar.A(234057107);
        if ((i7 & 1) != 0) {
            i8 = i6 | 48;
            z6 = z5;
        } else {
            z6 = z5;
            if ((i6 & 48) == 0) {
                i8 = (mVarA.t(z6) ? 32 : 16) | i6;
            } else {
                i8 = i6;
            }
        }
        int i16 = i7 & 2;
        if (i16 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    hVarC = hVar;
                    if (mVarA.changed(hVarC)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        jVar2 = jVar;
                        if (mVarA.changed(jVar2)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((196608 & i6) == 0) {
                            if (mVarA.changed(str)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i8 |= i14;
                        }
                        if ((i7 & 32) != 0) {
                            i8 |= 1572864;
                            function4 = function3;
                        } else {
                            function4 = function3;
                            if ((i6 & 1572864) == 0) {
                                if (mVarA.P(function4)) {
                                    i15 = 1048576;
                                } else {
                                    i15 = 524288;
                                }
                                i8 |= i15;
                            }
                        }
                        if ((599185 & i8) != 599184) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i8 & 1)) {
                            if (i16 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                            }
                            if (i11 != 0) {
                                jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                            } else {
                                jVarC = jVar2;
                            }
                            if (i13 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str;
                            }
                            if (w.P()) {
                                w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                            }
                            int i17 = i8 >> 3;
                            i2 i2VarZ = t2.z(Boolean.valueOf(z6), str3, mVarA, (i17 & 14) | ((i8 >> 12) & 112), 0);
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = f.f22991l;
                                mVarA.G(objN);
                            }
                            androidx.compose.animation.h hVar3 = hVarC;
                            h(i2VarZ, (Function1) objN, eVar4, hVar3, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i17));
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar3 = eVar4;
                            hVar2 = hVar3;
                            jVar3 = jVarC;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            hVar2 = hVarC;
                            jVar3 = jVar2;
                            str2 = str;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    if ((i7 & 32) != 0) {
                        i8 |= 1572864;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i13 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                        }
                        int i18 = i8 >> 3;
                        i2 i2VarZ2 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i18 & 14) | ((i8 >> 12) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = f.f22991l;
                            mVarA.G(objN);
                        }
                        androidx.compose.animation.h hVar4 = hVarC;
                        h(i2VarZ2, (Function1) objN, eVar4, hVar4, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i18));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar2 = hVar4;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                jVar2 = jVar;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 1572864;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i13 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                        }
                        int i19 = i8 >> 3;
                        i2 i2VarZ3 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i19 & 14) | ((i8 >> 12) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = f.f22991l;
                            mVarA.G(objN);
                        }
                        androidx.compose.animation.h hVar5 = hVarC;
                        h(i2VarZ3, (Function1) objN, eVar4, hVar5, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i19));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar2 = hVar5;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i110 = i8 >> 3;
                    i2 i2VarZ4 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i110 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = f.f22991l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar6 = hVarC;
                    h(i2VarZ4, (Function1) objN, eVar4, hVar6, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i110));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar6;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            hVarC = hVar;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    jVar2 = jVar;
                    if (mVarA.changed(jVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 1572864;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i13 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                        }
                        int i111 = i8 >> 3;
                        i2 i2VarZ5 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i111 & 14) | ((i8 >> 12) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = f.f22991l;
                            mVarA.G(objN);
                        }
                        androidx.compose.animation.h hVar7 = hVarC;
                        h(i2VarZ5, (Function1) objN, eVar4, hVar7, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i111));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar2 = hVar7;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i112 = i8 >> 3;
                    i2 i2VarZ6 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i112 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = f.f22991l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar8 = hVarC;
                    h(i2VarZ6, (Function1) objN, eVar4, hVar8, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i112));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar8;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i113 = i8 >> 3;
                    i2 i2VarZ7 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i113 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = f.f22991l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar9 = hVarC;
                    h(i2VarZ7, (Function1) objN, eVar4, hVar9, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i113));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar9;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i13 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                }
                int i114 = i8 >> 3;
                i2 i2VarZ8 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i114 & 14) | ((i8 >> 12) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = f.f22991l;
                    mVarA.G(objN);
                }
                androidx.compose.animation.h hVar10 = hVarC;
                h(i2VarZ8, (Function1) objN, eVar4, hVar10, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i114));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar2 = hVar10;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                hVarC = hVar;
                if (mVarA.changed(hVarC)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    jVar2 = jVar;
                    if (mVarA.changed(jVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 1572864;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i13 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                        }
                        int i115 = i8 >> 3;
                        i2 i2VarZ9 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i115 & 14) | ((i8 >> 12) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = f.f22991l;
                            mVarA.G(objN);
                        }
                        androidx.compose.animation.h hVar11 = hVarC;
                        h(i2VarZ9, (Function1) objN, eVar4, hVar11, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i115));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar2 = hVar11;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i116 = i8 >> 3;
                    i2 i2VarZ10 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i116 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = f.f22991l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar12 = hVarC;
                    h(i2VarZ10, (Function1) objN, eVar4, hVar12, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i116));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar12;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i117 = i8 >> 3;
                    i2 i2VarZ11 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i117 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = f.f22991l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar13 = hVarC;
                    h(i2VarZ11, (Function1) objN, eVar4, hVar13, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i117));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar13;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i13 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                }
                int i118 = i8 >> 3;
                i2 i2VarZ12 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i118 & 14) | ((i8 >> 12) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = f.f22991l;
                    mVarA.G(objN);
                }
                androidx.compose.animation.h hVar14 = hVarC;
                h(i2VarZ12, (Function1) objN, eVar4, hVar14, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i118));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar2 = hVar14;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 3072;
        hVarC = hVar;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                jVar2 = jVar;
                if (mVarA.changed(jVar2)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i13 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i119 = i8 >> 3;
                    i2 i2VarZ13 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i119 & 14) | ((i8 >> 12) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = f.f22991l;
                        mVarA.G(objN);
                    }
                    androidx.compose.animation.h hVar15 = hVarC;
                    h(i2VarZ13, (Function1) objN, eVar4, hVar15, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i119));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar2 = hVar15;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i13 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                }
                int i1110 = i8 >> 3;
                i2 i2VarZ14 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i1110 & 14) | ((i8 >> 12) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = f.f22991l;
                    mVarA.G(objN);
                }
                androidx.compose.animation.h hVar16 = hVarC;
                h(i2VarZ14, (Function1) objN, eVar4, hVar16, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1110));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar2 = hVar16;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 24576;
        jVar2 = jVar;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((196608 & i6) == 0) {
                if (mVarA.changed(str)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i8 |= i14;
            }
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
                } else {
                    jVarC = jVar2;
                }
                if (i13 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                }
                int i1111 = i8 >> 3;
                i2 i2VarZ15 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i1111 & 14) | ((i8 >> 12) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = f.f22991l;
                    mVarA.G(objN);
                }
                androidx.compose.animation.h hVar17 = hVarC;
                h(i2VarZ15, (Function1) objN, eVar4, hVar17, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1111));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar2 = hVar17;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 196608;
        if ((i7 & 32) != 0) {
            i8 |= 1572864;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i6 & 1572864) == 0) {
                if (mVarA.P(function4)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i8 |= i15;
            }
        }
        if ((599185 & i8) != 599184) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            if (i16 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.i(null, null, false, null, 15, null));
            }
            if (i11 != 0) {
                jVarC = androidx.compose.animation.f.q(null, 0.0f, 3, null).c(androidx.compose.animation.f.u(null, null, false, null, 15, null));
            } else {
                jVarC = jVar2;
            }
            if (i13 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str;
            }
            if (w.P()) {
                w.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
            }
            int i1112 = i8 >> 3;
            i2 i2VarZ16 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i1112 & 14) | ((i8 >> 12) & 112), 0);
            objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = f.f22991l;
                mVarA.G(objN);
            }
            androidx.compose.animation.h hVar18 = hVarC;
            h(i2VarZ16, (Function1) objN, eVar4, hVar18, jVarC, function4, mVarA, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1112));
            if (w.P()) {
                w.X();
            }
            str2 = str3;
            eVar3 = eVar4;
            hVar2 = hVar18;
            jVar3 = jVarC;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            hVar2 = hVarC;
            jVar3 = jVar2;
            str2 = str;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new g(f3Var, z6, eVar3, hVar2, jVar3, str2, function3, i6, i7));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x010e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0111  */
    /* JADX WARN: Code duplicated, block: B:85:0x0114  */
    /* JADX WARN: Code duplicated, block: B:88:0x011c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0140  */
    /* JADX WARN: Code duplicated, block: B:94:0x0164  */
    /* JADX WARN: Code duplicated, block: B:96:0x016c  */
    /* JADX WARN: Code duplicated, block: B:99:0x017a  */
    public static final void g(boolean z5, @Nullable androidx.compose.ui.e eVar, @Nullable androidx.compose.animation.h hVar, @Nullable androidx.compose.animation.j jVar, @Nullable String str, @NotNull Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, int i6, int i7) {
        boolean z6;
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        androidx.compose.animation.h hVar2;
        int i10;
        int i11;
        androidx.compose.animation.j jVar2;
        int i12;
        int i13;
        int i14;
        Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function4;
        int i15;
        boolean z7;
        String str2;
        androidx.compose.ui.e eVar3;
        androidx.compose.animation.h hVar3;
        androidx.compose.animation.j jVar3;
        w3 w3VarC;
        int i16;
        androidx.compose.ui.e eVar4;
        androidx.compose.animation.h hVarC;
        androidx.compose.animation.j jVarC;
        String str3;
        Object objN;
        p008n1.m mVarA = mVar.A(-1448730565);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            z6 = z5;
        } else if ((i6 & 6) == 0) {
            z6 = z5;
            i8 = (mVarA.t(z6) ? 4 : 2) | i6;
        } else {
            z6 = z5;
            i8 = i6;
        }
        int i17 = i7 & 2;
        if (i17 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    hVar2 = hVar;
                    if (mVarA.changed(hVar2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        jVar2 = jVar;
                        if (mVarA.changed(jVar2)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            if (mVarA.changed(str)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i8 |= i14;
                        }
                        if ((i7 & 32) != 0) {
                            i8 |= 196608;
                            function4 = function3;
                        } else {
                            function4 = function3;
                            if ((i6 & 196608) == 0) {
                                if (mVarA.P(function4)) {
                                    i15 = 131072;
                                } else {
                                    i15 = 65536;
                                }
                                i8 |= i15;
                            }
                        }
                        if ((74899 & i8) != 74898) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i8 & 1)) {
                            if (i17 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                                i16 = i13;
                            } else {
                                i16 = i13;
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                            } else {
                                hVarC = hVar2;
                            }
                            if (i11 != 0) {
                                jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                            } else {
                                jVarC = jVar2;
                            }
                            if (i16 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str;
                            }
                            if (w.P()) {
                                w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                            }
                            i2 i2VarZ = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = C0284d.f22982l;
                                mVarA.G(objN);
                            }
                            Function1 function1 = (Function1) objN;
                            int i18 = i8 << 3;
                            h(i2VarZ, function1, eVar4, hVarC, jVarC, function4, mVarA, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i8 & 458752));
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar3 = eVar4;
                            hVar3 = hVarC;
                            jVar3 = jVarC;
                        } else {
                            mVarA.n();
                            str2 = str;
                            eVar3 = eVar2;
                            hVar3 = hVar2;
                            jVar3 = jVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                        }
                    }
                    i8 |= 24576;
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 196608) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                        } else {
                            hVarC = hVar2;
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i16 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                        }
                        i2 i2VarZ2 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = C0284d.f22982l;
                            mVarA.G(objN);
                        }
                        Function1 function2 = (Function1) objN;
                        int i19 = i8 << 3;
                        h(i2VarZ2, function2, eVar4, hVarC, jVarC, function4, mVarA, (i19 & 57344) | (i19 & 896) | 48 | (i19 & 7168) | (i8 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        str2 = str;
                        eVar3 = eVar2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 3072;
                jVar2 = jVar;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 196608) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                        } else {
                            hVarC = hVar2;
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i16 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                        }
                        i2 i2VarZ3 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = C0284d.f22982l;
                            mVarA.G(objN);
                        }
                        Function1 function5 = (Function1) objN;
                        int i110 = i8 << 3;
                        h(i2VarZ3, function5, eVar4, hVarC, jVarC, function4, mVarA, (i110 & 57344) | (i110 & 896) | 48 | (i110 & 7168) | (i8 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        str2 = str;
                        eVar3 = eVar2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    i2 i2VarZ4 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = C0284d.f22982l;
                        mVarA.G(objN);
                    }
                    Function1 function6 = (Function1) objN;
                    int i111 = i8 << 3;
                    h(i2VarZ4, function6, eVar4, hVarC, jVarC, function4, mVarA, (i111 & 57344) | (i111 & 896) | 48 | (i111 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 384;
            hVar2 = hVar;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    jVar2 = jVar;
                    if (mVarA.changed(jVar2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 196608) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                        } else {
                            hVarC = hVar2;
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i16 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                        }
                        i2 i2VarZ5 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = C0284d.f22982l;
                            mVarA.G(objN);
                        }
                        Function1 function7 = (Function1) objN;
                        int i112 = i8 << 3;
                        h(i2VarZ5, function7, eVar4, hVarC, jVarC, function4, mVarA, (i112 & 57344) | (i112 & 896) | 48 | (i112 & 7168) | (i8 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        str2 = str;
                        eVar3 = eVar2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    i2 i2VarZ6 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = C0284d.f22982l;
                        mVarA.G(objN);
                    }
                    Function1 function8 = (Function1) objN;
                    int i113 = i8 << 3;
                    h(i2VarZ6, function8, eVar4, hVarC, jVarC, function4, mVarA, (i113 & 57344) | (i113 & 896) | 48 | (i113 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    i2 i2VarZ7 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = C0284d.f22982l;
                        mVarA.G(objN);
                    }
                    Function1 function9 = (Function1) objN;
                    int i114 = i8 << 3;
                    h(i2VarZ7, function9, eVar4, hVarC, jVarC, function4, mVarA, (i114 & 57344) | (i114 & 896) | 48 | (i114 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i17 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                } else {
                    hVarC = hVar2;
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                } else {
                    jVarC = jVar2;
                }
                if (i16 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                }
                i2 i2VarZ8 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = C0284d.f22982l;
                    mVarA.G(objN);
                }
                Function1 function10 = (Function1) objN;
                int i115 = i8 << 3;
                h(i2VarZ8, function10, eVar4, hVarC, jVarC, function4, mVarA, (i115 & 57344) | (i115 & 896) | 48 | (i115 & 7168) | (i8 & 458752));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                str2 = str;
                eVar3 = eVar2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                hVar2 = hVar;
                if (mVarA.changed(hVar2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    jVar2 = jVar;
                    if (mVarA.changed(jVar2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (mVarA.changed(str)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 196608) == 0) {
                            if (mVarA.P(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                        } else {
                            hVarC = hVar2;
                        }
                        if (i11 != 0) {
                            jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                        } else {
                            jVarC = jVar2;
                        }
                        if (i16 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str;
                        }
                        if (w.P()) {
                            w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                        }
                        i2 i2VarZ9 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = C0284d.f22982l;
                            mVarA.G(objN);
                        }
                        Function1 function11 = (Function1) objN;
                        int i116 = i8 << 3;
                        h(i2VarZ9, function11, eVar4, hVarC, jVarC, function4, mVarA, (i116 & 57344) | (i116 & 896) | 48 | (i116 & 7168) | (i8 & 458752));
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        mVarA.n();
                        str2 = str;
                        eVar3 = eVar2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    i2 i2VarZ10 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = C0284d.f22982l;
                        mVarA.G(objN);
                    }
                    Function1 function12 = (Function1) objN;
                    int i117 = i8 << 3;
                    h(i2VarZ10, function12, eVar4, hVarC, jVarC, function4, mVarA, (i117 & 57344) | (i117 & 896) | 48 | (i117 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    i2 i2VarZ11 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = C0284d.f22982l;
                        mVarA.G(objN);
                    }
                    Function1 function13 = (Function1) objN;
                    int i118 = i8 << 3;
                    h(i2VarZ11, function13, eVar4, hVarC, jVarC, function4, mVarA, (i118 & 57344) | (i118 & 896) | 48 | (i118 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i17 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                } else {
                    hVarC = hVar2;
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                } else {
                    jVarC = jVar2;
                }
                if (i16 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                }
                i2 i2VarZ12 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = C0284d.f22982l;
                    mVarA.G(objN);
                }
                Function1 function14 = (Function1) objN;
                int i119 = i8 << 3;
                h(i2VarZ12, function14, eVar4, hVarC, jVarC, function4, mVarA, (i119 & 57344) | (i119 & 896) | 48 | (i119 & 7168) | (i8 & 458752));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                str2 = str;
                eVar3 = eVar2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 384;
        hVar2 = hVar;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                jVar2 = jVar;
                if (mVarA.changed(jVar2)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (mVarA.changed(str)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.P(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                    } else {
                        hVarC = hVar2;
                    }
                    if (i11 != 0) {
                        jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                    } else {
                        jVarC = jVar2;
                    }
                    if (i16 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str;
                    }
                    if (w.P()) {
                        w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    i2 i2VarZ13 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = C0284d.f22982l;
                        mVarA.G(objN);
                    }
                    Function1 function15 = (Function1) objN;
                    int i1110 = i8 << 3;
                    h(i2VarZ13, function15, eVar4, hVarC, jVarC, function4, mVarA, (i1110 & 57344) | (i1110 & 896) | 48 | (i1110 & 7168) | (i8 & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    mVarA.n();
                    str2 = str;
                    eVar3 = eVar2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i17 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                } else {
                    hVarC = hVar2;
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                } else {
                    jVarC = jVar2;
                }
                if (i16 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                }
                i2 i2VarZ14 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = C0284d.f22982l;
                    mVarA.G(objN);
                }
                Function1 function16 = (Function1) objN;
                int i1111 = i8 << 3;
                h(i2VarZ14, function16, eVar4, hVarC, jVarC, function4, mVarA, (i1111 & 57344) | (i1111 & 896) | 48 | (i1111 & 7168) | (i8 & 458752));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                str2 = str;
                eVar3 = eVar2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 3072;
        jVar2 = jVar;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                if (mVarA.changed(str)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i8 |= i14;
            }
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (mVarA.P(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i17 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
                } else {
                    hVarC = hVar2;
                }
                if (i11 != 0) {
                    jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
                } else {
                    jVarC = jVar2;
                }
                if (i16 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str;
                }
                if (w.P()) {
                    w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                }
                i2 i2VarZ15 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = C0284d.f22982l;
                    mVarA.G(objN);
                }
                Function1 function17 = (Function1) objN;
                int i1112 = i8 << 3;
                h(i2VarZ15, function17, eVar4, hVarC, jVarC, function4, mVarA, (i1112 & 57344) | (i1112 & 896) | 48 | (i1112 & 7168) | (i8 & 458752));
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                mVarA.n();
                str2 = str;
                eVar3 = eVar2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 24576;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i6 & 196608) == 0) {
                if (mVarA.P(function4)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
        }
        if ((74899 & i8) != 74898) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            if (i17 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
                i16 = i13;
            } else {
                i16 = i13;
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                hVarC = androidx.compose.animation.f.o(null, 0.0f, 3, null).c(androidx.compose.animation.f.k(null, null, false, null, 15, null));
            } else {
                hVarC = hVar2;
            }
            if (i11 != 0) {
                jVarC = androidx.compose.animation.f.w(null, null, false, null, 15, null).c(androidx.compose.animation.f.q(null, 0.0f, 3, null));
            } else {
                jVarC = jVar2;
            }
            if (i16 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str;
            }
            if (w.P()) {
                w.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
            }
            i2 i2VarZ16 = t2.z(Boolean.valueOf(z6), str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
            objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = C0284d.f22982l;
                mVarA.G(objN);
            }
            Function1 function18 = (Function1) objN;
            int i1113 = i8 << 3;
            h(i2VarZ16, function18, eVar4, hVarC, jVarC, function4, mVarA, (i1113 & 57344) | (i1113 & 896) | 48 | (i1113 & 7168) | (i8 & 458752));
            if (w.P()) {
                w.X();
            }
            str2 = str3;
            eVar3 = eVar4;
            hVar3 = hVarC;
            jVar3 = jVarC;
        } else {
            mVarA.n();
            str2 = str;
            eVar3 = eVar2;
            hVar3 = hVar2;
            jVar3 = jVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new e(z6, eVar3, hVar3, jVar3, str2, function3, i6, i7));
        }
    }

    public static final <T> void h(@NotNull i2<T> i2Var, @NotNull Function1<? super T, Boolean> function1, @NotNull androidx.compose.ui.e eVar, @NotNull androidx.compose.animation.h hVar, @NotNull androidx.compose.animation.j jVar, @NotNull Function3<? super p010z.e, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, int i6) {
        int i7;
        androidx.compose.animation.j jVar2;
        p008n1.m mVarA = mVar.A(1706321816);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(i2Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.changed(eVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(hVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            jVar2 = jVar;
            i7 |= mVarA.changed(jVar2) ? 16384 : 8192;
        } else {
            jVar2 = jVar;
        }
        if ((i6 & 196608) == 0) {
            i7 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i7) != 74898, i7 & 1)) {
            if (w.P()) {
                w.Y(1706321816, i7, -1, "androidx.compose.animation.AnimatedVisibilityImpl (AnimatedVisibility.kt:677)");
            }
            int i8 = i7 & 112;
            int i9 = i7 & 14;
            boolean z5 = (i8 == 32) | (i9 == 4);
            Object objN = mVarA.N();
            if (z5 || objN == p008n1.m.INSTANCE.a()) {
                objN = new l(function1, i2Var);
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarA = androidx.compose.ui.layout.j.a(eVar, (Function3) objN);
            Object objN2 = mVarA.N();
            if (objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = m.f23023l;
                mVarA.G(objN2);
            }
            a(i2Var, function1, eVarA, hVar, jVar2, (Function2) objN2, null, function3, mVarA, i8 | 196608 | i9 | (i7 & 7168) | (57344 & i7) | ((i7 << 6) & 29360128), 64);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new n(i2Var, function1, eVar, hVar, jVar, function3, i6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(i2<p010z.k> i2Var) {
        p010z.k kVarP = i2Var.p();
        p010z.k kVar = p010z.k.PostExit;
        return kVarP == kVar && i2Var.w() == kVar;
    }

    private static final <T> p010z.k l(i2<T> i2Var, Function1<? super T, Boolean> function1, T t5, p008n1.m mVar, int i6) {
        p010z.k kVar;
        if (w.P()) {
            w.Y(361571134, i6, -1, "androidx.compose.animation.targetEnterExit (AnimatedVisibility.kt:833)");
        }
        mVar.R(-422486105, i2Var);
        if (i2Var.B()) {
            mVar.s(-212146657);
            mVar.q();
            if (((Boolean) function1.invoke(t5)).booleanValue()) {
                kVar = p010z.k.Visible;
            } else {
                kVar = ((Boolean) function1.invoke(i2Var.p())).booleanValue() ? p010z.k.PostExit : p010z.k.PreEnter;
            }
        } else {
            mVar.s(-211872524);
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = q4.d(Boolean.FALSE, null, 2, null);
                mVar.G(objN);
            }
            b2 b2Var = (b2) objN;
            if (((Boolean) function1.invoke(i2Var.p())).booleanValue()) {
                b2Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) function1.invoke(t5)).booleanValue()) {
                kVar = p010z.k.Visible;
            } else {
                kVar = ((Boolean) b2Var.getValue()).booleanValue() ? p010z.k.PostExit : p010z.k.PreEnter;
            }
            mVar.q();
        }
        mVar.W();
        if (w.P()) {
            w.X();
        }
        return kVar;
    }
}
