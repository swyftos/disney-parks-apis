package p010y;

import androidx.compose.foundation.layout.e3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.v;
import com.baidu.location.LocationConst;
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
import p008k1.d3;
import p008k1.f2;
import p008k1.k2;
import p008k1.n3;
import p008k1.o1;
import p008k1.q3;
import u2.c0;
import u2.e0;
import u3.r;
import z.a1;
import z.h2;
import z.s2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001aX\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\\\u0010\u0012\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\\\u0010\u0015\u001a\u00020\f*\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a^\u0010\u0019\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001ah\u0010\u001e\u001a\u00020\f\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u008e\u0001\u0010%\u001a\u00020\f\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00000 2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0001¢\u0006\u0004\b%\u0010&\u001a;\u0010(\u001a\u00020!\"\u0004\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010'\u001a\u00028\u0000H\u0003¢\u0006\u0004\b(\u0010)\"\u001e\u0010,\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020!0\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006/²\u0006\u001e\u0010-\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00000 8\nX\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "visible", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/animation/h;", "enter", "Landroidx/compose/animation/j;", "exit", "", "label", "Lkotlin/Function1;", "Ly/e;", "", "Lkotlin/ExtensionFunctionType;", "content", "g", "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/e3;", "e", "(Landroidx/compose/foundation/layout/e3;ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/e0;", "d", "(Landroidx/compose/foundation/layout/e0;ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lz/a1;", "visibleState", "f", "(Lz/a1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "T", "Lz/h2;", "transition", "h", "(Lz/h2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function2;", "Ly/k;", "shouldDisposeBlock", "Ly/r;", "onLookaheadMeasured", "a", "(Lz/h2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Lkotlin/jvm/functions/Function2;Ly/r;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "targetState", "l", "(Lz/h2;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ly/k;", "k", "(Lz/h2;)Z", "exitFinished", "shouldDisposeBlockUpdated", "shouldDisposeAfterExit", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,862:1\n1282#2,6:863\n1282#2,6:869\n1282#2,6:875\n1282#2,6:881\n1282#2,6:887\n1282#2,6:893\n1282#2,6:899\n1282#2,6:905\n1282#2,6:913\n1282#2,6:922\n1282#2,6:928\n1282#2,6:934\n1282#2,6:940\n1282#2,6:976\n1768#3,2:911\n1770#3,3:919\n80#4,6:946\n87#4,3:961\n90#4,2:970\n94#4:975\n391#5,9:952\n400#5,3:972\n4360#6,6:964\n85#7:982\n85#7:983\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n*L\n133#1:863,6\n207#1:869,6\n280#1:875,6\n379#1:881,6\n451#1:887,6\n525#1:893,6\n683#1:899,6\n695#1:905,6\n724#1:913,6\n734#1:922,6\n750#1:928,6\n759#1:934,6\n770#1:940,6\n846#1:976,6\n724#1:911,2\n724#1:919,3\n751#1:946,6\n751#1:961,3\n751#1:970,2\n751#1:975\n751#1:952,9\n751#1:972,3\n751#1:964,6\n728#1:982\n731#1:983\n*E\n"})
public final class d {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "a", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,862:1\n30#2:863\n80#3:864\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1\n*L\n762#1:863\n762#1:864\n*E\n"})
    static final class a extends Lambda implements Function3<androidx.compose.ui.layout.m, c0, u3.b, e0> {

        /* JADX INFO: renamed from: y.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0303a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ v f23455a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0303a(v vVar) {
                super(1);
                this.f23455a = vVar;
            }

            public final void a(v.a aVar) {
                v.a.J(aVar, this.f23455a, 0, 0, 0.0f, 4, null);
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
            v vVarN0 = c0Var.n0(j6);
            if (!mVar.i1()) {
                return androidx.compose.ui.layout.m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new C0303a(vVarN0), 4, null);
            }
            r.c((((long) vVarN0.getWidth()) << 32) | (((long) vVarN0.getHeight()) & 4294967295L));
            throw null;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.layout.m) obj, (c0) obj2, ((u3.b) obj3).getValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2<T> f23456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f23457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Modifier f23458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f23459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f23460e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<p010y.k, p010y.k, Boolean> f23461f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<p010y.e, Composer, Integer, Unit> f23462g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f23463h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f23464i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(h2<T> h2Var, Function1<? super T, Boolean> function1, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, Function2<? super p010y.k, ? super p010y.k, Boolean> function2, r rVar, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f23456a = h2Var;
            this.f23457b = function1;
            this.f23458c = modifier;
            this.f23459d = hVar;
            this.f23460e = jVar;
            this.f23461f = function2;
            this.f23462g = function3;
            this.f23463h = i6;
            this.f23464i = i7;
        }

        public final void a(Composer composer, int i6) {
            d.a(this.f23456a, this.f23457b, this.f23458c, this.f23459d, this.f23460e, this.f23461f, null, this.f23462g, composer, k2.a(this.f23463h | 1), this.f23464i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lk1/f2;", "", "", "<anonymous>", "(Lk1/f2;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1", f = "AnimatedVisibility.kt", i = {}, l = {736}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<f2<Boolean>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f23465j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f23466k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ h2<p010y.k> f23467l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ n3<Function2<p010y.k, p010y.k, Boolean>> f23468m;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a extends Lambda implements Function0<Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h2<p010y.k> f23469a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h2<p010y.k> h2Var) {
                super(0);
                this.f23469a = h2Var;
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m86invoke() {
                return Boolean.valueOf(d.k(this.f23469a));
            }
        }

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0})
        static final class b<T> implements ln0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f2<Boolean> f23470a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h2<p010y.k> f23471b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ n3<Function2<p010y.k, p010y.k, Boolean>> f23472c;

            b(f2<Boolean> f2Var, h2<p010y.k> h2Var, n3<? extends Function2<? super p010y.k, ? super p010y.k, Boolean>> n3Var) {
                this.f23470a = f2Var;
                this.f23471b = h2Var;
                this.f23472c = n3Var;
            }

            public final Object a(boolean z6, Continuation<? super Unit> continuation) {
                this.f23470a.setValue(Boxing.boxBoolean(z6 ? ((Boolean) d.c(this.f23472c).invoke(this.f23471b.p(), this.f23471b.w())).booleanValue() : false));
                return Unit.INSTANCE;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(h2<p010y.k> h2Var, n3<? extends Function2<? super p010y.k, ? super p010y.k, Boolean>> n3Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f23467l = h2Var;
            this.f23468m = n3Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f2<Boolean> f2Var, Continuation<? super Unit> continuation) {
            return create(f2Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f23467l, this.f23468m, continuation);
            cVar.f23466k = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f23465j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f2 f2Var = (f2) this.f23466k;
                ln0.i iVarP = d0.p(new a(this.f23467l));
                b bVar = new b(f2Var, this.f23467l, this.f23468m);
                this.f23465j = 1;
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

    /* JADX INFO: renamed from: y.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class C0304d extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0304d f23473a = new C0304d();

        C0304d() {
            super(1);
        }

        public final Boolean a(boolean z6) {
            return Boolean.valueOf(z6);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f23474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f23475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f23476c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f23477d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f23478e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function3<p010y.e, Composer, Integer, Unit> f23479f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f23480g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f23481h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(boolean z6, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f23474a = z6;
            this.f23475b = modifier;
            this.f23476c = hVar;
            this.f23477d = jVar;
            this.f23478e = str;
            this.f23479f = function3;
            this.f23480g = i6;
            this.f23481h = i7;
        }

        public final void a(Composer composer, int i6) {
            d.g(this.f23474a, this.f23475b, this.f23476c, this.f23477d, this.f23478e, this.f23479f, composer, k2.a(this.f23480g | 1), this.f23481h);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f23482a = new f();

        f() {
            super(1);
        }

        public final Boolean a(boolean z6) {
            return Boolean.valueOf(z6);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e3 f23483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f23484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Modifier f23485c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f23486d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f23487e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f23488f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<p010y.e, Composer, Integer, Unit> f23489g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f23490h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f23491i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(e3 e3Var, boolean z6, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f23483a = e3Var;
            this.f23484b = z6;
            this.f23485c = modifier;
            this.f23486d = hVar;
            this.f23487e = jVar;
            this.f23488f = str;
            this.f23489g = function3;
            this.f23490h = i6;
            this.f23491i = i7;
        }

        public final void a(Composer composer, int i6) {
            d.e(this.f23483a, this.f23484b, this.f23485c, this.f23486d, this.f23487e, this.f23488f, this.f23489g, composer, k2.a(this.f23490h | 1), this.f23491i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f23492a = new h();

        h() {
            super(1);
        }

        public final Boolean a(boolean z6) {
            return Boolean.valueOf(z6);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.e0 f23493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f23494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Modifier f23495c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f23496d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f23497e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f23498f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<p010y.e, Composer, Integer, Unit> f23499g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f23500h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f23501i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(androidx.compose.foundation.layout.e0 e0Var, boolean z6, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f23493a = e0Var;
            this.f23494b = z6;
            this.f23495c = modifier;
            this.f23496d = hVar;
            this.f23497e = jVar;
            this.f23498f = str;
            this.f23499g = function3;
            this.f23500h = i6;
            this.f23501i = i7;
        }

        public final void a(Composer composer, int i6) {
            d.d(this.f23493a, this.f23494b, this.f23495c, this.f23496d, this.f23497e, this.f23498f, this.f23499g, composer, k2.a(this.f23500h | 1), this.f23501i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class j extends Lambda implements Function1<Boolean, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f23502a = new j();

        j() {
            super(1);
        }

        public final Boolean a(boolean z6) {
            return Boolean.valueOf(z6);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class k extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a1<Boolean> f23503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f23504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f23505c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f23506d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f23507e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function3<p010y.e, Composer, Integer, Unit> f23508f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f23509g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f23510h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(a1<Boolean> a1Var, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f23503a = a1Var;
            this.f23504b = modifier;
            this.f23505c = hVar;
            this.f23506d = jVar;
            this.f23507e = str;
            this.f23508f = function3;
            this.f23509g = i6;
            this.f23510h = i7;
        }

        public final void a(Composer composer, int i6) {
            d.f(this.f23503a, this.f23504b, this.f23505c, this.f23506d, this.f23507e, this.f23508f, composer, k2.a(this.f23509g | 1), this.f23510h);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "a", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,862:1\n30#2:863\n80#3:864\n85#3:867\n90#3:870\n61#4:865\n54#4:866\n63#4:868\n59#4:869\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1\n*L\n689#1:863\n689#1:864\n685#1:867\n685#1:870\n685#1:865\n685#1:866\n685#1:868\n685#1:869\n*E\n"})
    static final class l extends Lambda implements Function3<androidx.compose.ui.layout.m, c0, u3.b, e0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f23511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h2<T> f23512b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ v f23513a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(v vVar) {
                super(1);
                this.f23513a = vVar;
            }

            public final void a(v.a aVar) {
                v.a.J(aVar, this.f23513a, 0, 0, 0.0f, 4, null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        l(Function1<? super T, Boolean> function1, h2<T> h2Var) {
            super(3);
            this.f23511a = function1;
            this.f23512b = h2Var;
        }

        public final e0 a(androidx.compose.ui.layout.m mVar, c0 c0Var, long j6) {
            long jC;
            v vVarN0 = c0Var.n0(j6);
            if (!mVar.i1() || ((Boolean) this.f23511a.invoke(this.f23512b.w())).booleanValue()) {
                jC = r.c((((long) vVarN0.getWidth()) << 32) | (((long) vVarN0.getHeight()) & 4294967295L));
            } else {
                jC = r.INSTANCE.a();
            }
            return androidx.compose.ui.layout.m.q1(mVar, (int) (jC >> 32), (int) (jC & 4294967295L), null, new a(vVarN0), 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.layout.m) obj, (c0) obj2, ((u3.b) obj3).getValue());
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ly/k;", "current", "target", "", "a", "(Ly/k;Ly/k;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class m extends Lambda implements Function2<p010y.k, p010y.k, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f23514a = new m();

        m() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(p010y.k kVar, p010y.k kVar2) {
            return Boolean.valueOf(kVar == kVar2 && kVar2 == p010y.k.PostExit);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class n extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2<T> f23515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f23516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Modifier f23517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.h f23518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.j f23519e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function3<p010y.e, Composer, Integer, Unit> f23520f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f23521g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        n(h2<T> h2Var, Function1<? super T, Boolean> function1, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, int i6) {
            super(2);
            this.f23515a = h2Var;
            this.f23516b = function1;
            this.f23517c = modifier;
            this.f23518d = hVar;
            this.f23519e = jVar;
            this.f23520f = function3;
            this.f23521g = i6;
        }

        public final void a(Composer composer, int i6) {
            d.h(this.f23515a, this.f23516b, this.f23517c, this.f23518d, this.f23519e, this.f23520f, composer, k2.a(this.f23521g | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final <T> void a(h2<T> h2Var, Function1<? super T, Boolean> function1, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, Function2<? super p010y.k, ? super p010y.k, Boolean> function2, r rVar, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i6, int i7) {
        int i8;
        androidx.compose.animation.j jVar2;
        r rVar2;
        int i9;
        Modifier modifierA;
        r rVar3 = rVar;
        Composer composerD = composer.D(1912839215);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(h2Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.changed(modifier) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            i8 |= composerD.changed(hVar) ? 2048 : 1024;
        }
        if ((i7 & 16) != 0) {
            i8 |= 24576;
            jVar2 = jVar;
        } else {
            jVar2 = jVar;
            if ((i6 & 24576) == 0) {
                i8 |= composerD.changed(jVar2) ? 16384 : 8192;
            }
        }
        if ((i7 & 32) != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            i8 |= composerD.R(function2) ? 131072 : 65536;
        }
        int i10 = i7 & 64;
        int i11 = 1572864;
        if (i10 != 0) {
            i8 |= i11;
        } else if ((i6 & 1572864) == 0) {
            i11 = (i6 & 2097152) == 0 ? composerD.changed(rVar3) : composerD.R(rVar3) ? 1048576 : 524288;
            i8 |= i11;
        }
        if ((i7 & 128) != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            i8 |= composerD.R(function3) ? 8388608 : 4194304;
        }
        int i12 = i8;
        int i13 = 1;
        if (composerD.g((4793491 & i12) != 4793490, i12 & 1)) {
            if (i10 != 0) {
                rVar3 = null;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1912839215, i12, -1, "androidx.compose.animation.AnimatedEnterExitImpl (AnimatedVisibility.kt:715)");
            }
            if (((Boolean) function1.invoke(h2Var.w())).booleanValue() || ((Boolean) function1.invoke(h2Var.p())).booleanValue() || h2Var.B() || h2Var.q()) {
                composerD.v(-232323267);
                int i14 = i12 & 14;
                int i15 = i14 | 48;
                int i16 = i15 & 14;
                r rVar4 = rVar3;
                boolean z6 = ((i16 ^ 6) > 4 && composerD.changed(h2Var)) || (i15 & 6) == 4;
                Object objO = composerD.O();
                if (z6 || objO == Composer.INSTANCE.a()) {
                    objO = h2Var.p();
                    composerD.I(objO);
                }
                if (h2Var.B()) {
                    objO = h2Var.p();
                }
                composerD.v(1844425648);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1844425648, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:724)");
                }
                int i17 = i12 & 126;
                p010y.k kVarL = l(h2Var, function1, objO, composerD, i17);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composerD.t();
                T tW = h2Var.w();
                composerD.v(1844425648);
                if (androidx.compose.runtime.d.P()) {
                    i9 = 0;
                    androidx.compose.runtime.d.Y(1844425648, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:724)");
                } else {
                    i9 = 0;
                }
                p010y.k kVarL2 = l(h2Var, function1, tW, composerD, i17);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composerD.t();
                int i18 = i9;
                rVar2 = rVar4;
                h2 h2VarP = s2.p(h2Var, kVarL, kVarL2, "EnterExitTransition", composerD, i16 | 3072);
                n3 n3VarO = d0.o(function2, composerD, (i12 >> 15) & 14);
                Object objInvoke = function2.invoke(h2VarP.p(), h2VarP.w());
                boolean zChanged = composerD.changed(h2VarP) | composerD.changed(n3VarO);
                Object objO2 = composerD.O();
                if (zChanged || objO2 == Composer.INSTANCE.a()) {
                    objO2 = new c(h2VarP, n3VarO, null);
                    composerD.I(objO2);
                }
                n3 n3VarL = d0.l(objInvoke, (Function2) objO2, composerD, i18);
                if (k(h2VarP) && b(n3VarL)) {
                    composerD.v(-230155437);
                    composerD.t();
                } else {
                    composerD.v(-231293261);
                    int i19 = i14 == 4 ? 1 : i18;
                    Object objO3 = composerD.O();
                    if (i19 != 0 || objO3 == Composer.INSTANCE.a()) {
                        objO3 = new p010y.f(h2VarP);
                        composerD.I(objO3);
                    }
                    p010y.f fVar = (p010y.f) objO3;
                    int i20 = i12 >> 6;
                    Modifier modifierG = androidx.compose.animation.f.g(h2VarP, hVar, jVar2, null, "Built-in", composerD, (i20 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | (i20 & 896), 4);
                    if (rVar2 != null) {
                        composerD.v(-230873924);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        if ((3670016 & i12) != 1048576 && ((i12 & 2097152) == 0 || !composerD.R(rVar2))) {
                            i13 = i18;
                        }
                        Object objO4 = composerD.O();
                        if (i13 != 0 || objO4 == Composer.INSTANCE.a()) {
                            objO4 = new a(rVar2);
                            composerD.I(objO4);
                        }
                        modifierA = androidx.compose.ui.layout.j.a(companion, (Function3) objO4);
                        composerD.t();
                    } else {
                        composerD.v(-7429769);
                        composerD.t();
                        modifierA = Modifier.INSTANCE;
                    }
                    Modifier modifierThen = modifier.then(modifierG.then(modifierA));
                    Object objO5 = composerD.O();
                    if (objO5 == Composer.INSTANCE.a()) {
                        objO5 = new p010y.c(fVar);
                        composerD.I(objO5);
                    }
                    p010y.c cVar = (p010y.c) objO5;
                    int iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    p008k1.c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierThen);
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
                    q3.b(composerA, cVar, companion2.e());
                    q3.b(composerA, c0VarI, companion2.g());
                    Function2<w2.g, Integer, Unit> function2B = companion2.b();
                    if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, companion2.f());
                    function3.invoke(fVar, composerD, Integer.valueOf((i12 >> 18) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                    composerD.l();
                    composerD.t();
                }
                composerD.t();
            } else {
                composerD.v(-230149485);
                composerD.t();
                rVar2 = rVar3;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            rVar2 = rVar3;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new b(h2Var, function1, modifier, hVar, jVar, function2, rVar2, function3, i6, i7));
        }
    }

    private static final boolean b(n3<Boolean> n3Var) {
        return n3Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Function2<p010y.k, p010y.k, Boolean> c(n3<? extends Function2<? super p010y.k, ? super p010y.k, Boolean>> n3Var) {
        return n3Var.getValue();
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
    public static final void d(androidx.compose.foundation.layout.e0 e0Var, boolean z6, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i6, int i7) {
        boolean z7;
        int i8;
        Modifier modifier2;
        int i9;
        androidx.compose.animation.h hVarC;
        int i10;
        int i11;
        androidx.compose.animation.j jVar2;
        int i12;
        int i13;
        int i14;
        Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function4;
        int i15;
        boolean z8;
        Modifier modifier3;
        androidx.compose.animation.h hVar2;
        androidx.compose.animation.j jVar3;
        String str2;
        d3 d3VarF;
        Modifier modifier4;
        androidx.compose.animation.j jVarC;
        String str3;
        Object objO;
        Composer composerD = composer.D(1799879339);
        if ((i7 & 1) != 0) {
            i8 = i6 | 48;
            z7 = z6;
        } else {
            z7 = z6;
            if ((i6 & 48) == 0) {
                i8 = (composerD.w(z7) ? 32 : 16) | i6;
            } else {
                i8 = i6;
            }
        }
        int i16 = i7 & 2;
        if (i16 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    hVarC = hVar;
                    if (composerD.changed(hVarC)) {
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
                        if (composerD.changed(jVar2)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((196608 & i6) == 0) {
                            if (composerD.changed(str)) {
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
                                if (composerD.R(function4)) {
                                    i15 = 1048576;
                                } else {
                                    i15 = 524288;
                                }
                                i8 |= i15;
                            }
                        }
                        if ((599185 & i8) != 599184) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i8 & 1)) {
                            if (i16 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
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
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                            }
                            int i17 = i8 >> 3;
                            h2 h2VarY = s2.y(Boolean.valueOf(z7), str3, composerD, (i17 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = h.f23492a;
                                composerD.I(objO);
                            }
                            androidx.compose.animation.h hVar3 = hVarC;
                            h(h2VarY, (Function1) objO, modifier4, hVar3, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i17));
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier3 = modifier4;
                            hVar2 = hVar3;
                            jVar3 = jVarC;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            hVar2 = hVarC;
                            jVar3 = jVar2;
                            str2 = str;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    if ((i7 & 32) != 0) {
                        i8 |= 1572864;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.R(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i16 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                        }
                        int i18 = i8 >> 3;
                        h2 h2VarY2 = s2.y(Boolean.valueOf(z7), str3, composerD, (i18 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = h.f23492a;
                            composerD.I(objO);
                        }
                        androidx.compose.animation.h hVar4 = hVarC;
                        h(h2VarY2, (Function1) objO, modifier4, hVar4, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i18));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar2 = hVar4;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                jVar2 = jVar;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i16 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                        }
                        int i19 = i8 >> 3;
                        h2 h2VarY3 = s2.y(Boolean.valueOf(z7), str3, composerD, (i19 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = h.f23492a;
                            composerD.I(objO);
                        }
                        androidx.compose.animation.h hVar5 = hVarC;
                        h(h2VarY3, (Function1) objO, modifier4, hVar5, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i19));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar2 = hVar5;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i110 = i8 >> 3;
                    h2 h2VarY4 = s2.y(Boolean.valueOf(z7), str3, composerD, (i110 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = h.f23492a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar6 = hVarC;
                    h(h2VarY4, (Function1) objO, modifier4, hVar6, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i110));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar6;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            hVarC = hVar;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    jVar2 = jVar;
                    if (composerD.changed(jVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i16 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                        }
                        int i111 = i8 >> 3;
                        h2 h2VarY5 = s2.y(Boolean.valueOf(z7), str3, composerD, (i111 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = h.f23492a;
                            composerD.I(objO);
                        }
                        androidx.compose.animation.h hVar7 = hVarC;
                        h(h2VarY5, (Function1) objO, modifier4, hVar7, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i111));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar2 = hVar7;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i112 = i8 >> 3;
                    h2 h2VarY6 = s2.y(Boolean.valueOf(z7), str3, composerD, (i112 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = h.f23492a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar8 = hVarC;
                    h(h2VarY6, (Function1) objO, modifier4, hVar8, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i112));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar8;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i113 = i8 >> 3;
                    h2 h2VarY7 = s2.y(Boolean.valueOf(z7), str3, composerD, (i113 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = h.f23492a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar9 = hVarC;
                    h(h2VarY7, (Function1) objO, modifier4, hVar9, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i113));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar9;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i16 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                }
                int i114 = i8 >> 3;
                h2 h2VarY8 = s2.y(Boolean.valueOf(z7), str3, composerD, (i114 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = h.f23492a;
                    composerD.I(objO);
                }
                androidx.compose.animation.h hVar10 = hVarC;
                h(h2VarY8, (Function1) objO, modifier4, hVar10, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i114));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar2 = hVar10;
                jVar3 = jVarC;
            } else {
                composerD.r();
                modifier3 = modifier2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                hVarC = hVar;
                if (composerD.changed(hVarC)) {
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
                    if (composerD.changed(jVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i16 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                        }
                        int i115 = i8 >> 3;
                        h2 h2VarY9 = s2.y(Boolean.valueOf(z7), str3, composerD, (i115 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = h.f23492a;
                            composerD.I(objO);
                        }
                        androidx.compose.animation.h hVar11 = hVarC;
                        h(h2VarY9, (Function1) objO, modifier4, hVar11, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i115));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar2 = hVar11;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i116 = i8 >> 3;
                    h2 h2VarY10 = s2.y(Boolean.valueOf(z7), str3, composerD, (i116 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = h.f23492a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar12 = hVarC;
                    h(h2VarY10, (Function1) objO, modifier4, hVar12, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i116));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar12;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i117 = i8 >> 3;
                    h2 h2VarY11 = s2.y(Boolean.valueOf(z7), str3, composerD, (i117 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = h.f23492a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar13 = hVarC;
                    h(h2VarY11, (Function1) objO, modifier4, hVar13, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i117));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar13;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i16 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                }
                int i118 = i8 >> 3;
                h2 h2VarY12 = s2.y(Boolean.valueOf(z7), str3, composerD, (i118 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = h.f23492a;
                    composerD.I(objO);
                }
                androidx.compose.animation.h hVar14 = hVarC;
                h(h2VarY12, (Function1) objO, modifier4, hVar14, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i118));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar2 = hVar14;
                jVar3 = jVarC;
            } else {
                composerD.r();
                modifier3 = modifier2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 3072;
        hVarC = hVar;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                jVar2 = jVar;
                if (composerD.changed(jVar2)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                    }
                    int i119 = i8 >> 3;
                    h2 h2VarY13 = s2.y(Boolean.valueOf(z7), str3, composerD, (i119 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = h.f23492a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar15 = hVarC;
                    h(h2VarY13, (Function1) objO, modifier4, hVar15, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i119));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar15;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i16 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                }
                int i1110 = i8 >> 3;
                h2 h2VarY14 = s2.y(Boolean.valueOf(z7), str3, composerD, (i1110 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = h.f23492a;
                    composerD.I(objO);
                }
                androidx.compose.animation.h hVar16 = hVarC;
                h(h2VarY14, (Function1) objO, modifier4, hVar16, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1110));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar2 = hVar16;
                jVar3 = jVarC;
            } else {
                composerD.r();
                modifier3 = modifier2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 24576;
        jVar2 = jVar;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((196608 & i6) == 0) {
                if (composerD.changed(str)) {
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
                    if (composerD.R(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i16 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
                }
                int i1111 = i8 >> 3;
                h2 h2VarY15 = s2.y(Boolean.valueOf(z7), str3, composerD, (i1111 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = h.f23492a;
                    composerD.I(objO);
                }
                androidx.compose.animation.h hVar17 = hVarC;
                h(h2VarY15, (Function1) objO, modifier4, hVar17, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1111));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar2 = hVar17;
                jVar3 = jVarC;
            } else {
                composerD.r();
                modifier3 = modifier2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 196608;
        if ((i7 & 32) != 0) {
            i8 |= 1572864;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i6 & 1572864) == 0) {
                if (composerD.R(function4)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i8 |= i15;
            }
        }
        if ((599185 & i8) != 599184) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            if (i16 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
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
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1799879339, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
            }
            int i1112 = i8 >> 3;
            h2 h2VarY16 = s2.y(Boolean.valueOf(z7), str3, composerD, (i1112 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = h.f23492a;
                composerD.I(objO);
            }
            androidx.compose.animation.h hVar18 = hVarC;
            h(h2VarY16, (Function1) objO, modifier4, hVar18, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1112));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str2 = str3;
            modifier3 = modifier4;
            hVar2 = hVar18;
            jVar3 = jVarC;
        } else {
            composerD.r();
            modifier3 = modifier2;
            hVar2 = hVarC;
            jVar3 = jVar2;
            str2 = str;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new i(e0Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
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
    public static final void e(e3 e3Var, boolean z6, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i6, int i7) {
        boolean z7;
        int i8;
        Modifier modifier2;
        int i9;
        androidx.compose.animation.h hVarC;
        int i10;
        int i11;
        androidx.compose.animation.j jVar2;
        int i12;
        int i13;
        int i14;
        Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function4;
        int i15;
        boolean z8;
        Modifier modifier3;
        androidx.compose.animation.h hVar2;
        androidx.compose.animation.j jVar3;
        String str2;
        d3 d3VarF;
        Modifier modifier4;
        androidx.compose.animation.j jVarC;
        String str3;
        Object objO;
        Composer composerD = composer.D(234057107);
        if ((i7 & 1) != 0) {
            i8 = i6 | 48;
            z7 = z6;
        } else {
            z7 = z6;
            if ((i6 & 48) == 0) {
                i8 = (composerD.w(z7) ? 32 : 16) | i6;
            } else {
                i8 = i6;
            }
        }
        int i16 = i7 & 2;
        if (i16 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    hVarC = hVar;
                    if (composerD.changed(hVarC)) {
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
                        if (composerD.changed(jVar2)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((196608 & i6) == 0) {
                            if (composerD.changed(str)) {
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
                                if (composerD.R(function4)) {
                                    i15 = 1048576;
                                } else {
                                    i15 = 524288;
                                }
                                i8 |= i15;
                            }
                        }
                        if ((599185 & i8) != 599184) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i8 & 1)) {
                            if (i16 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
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
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                            }
                            int i17 = i8 >> 3;
                            h2 h2VarY = s2.y(Boolean.valueOf(z7), str3, composerD, (i17 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = f.f23482a;
                                composerD.I(objO);
                            }
                            androidx.compose.animation.h hVar3 = hVarC;
                            h(h2VarY, (Function1) objO, modifier4, hVar3, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i17));
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier3 = modifier4;
                            hVar2 = hVar3;
                            jVar3 = jVarC;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            hVar2 = hVarC;
                            jVar3 = jVar2;
                            str2 = str;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    if ((i7 & 32) != 0) {
                        i8 |= 1572864;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.R(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i16 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                        }
                        int i18 = i8 >> 3;
                        h2 h2VarY2 = s2.y(Boolean.valueOf(z7), str3, composerD, (i18 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = f.f23482a;
                            composerD.I(objO);
                        }
                        androidx.compose.animation.h hVar4 = hVarC;
                        h(h2VarY2, (Function1) objO, modifier4, hVar4, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i18));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar2 = hVar4;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                jVar2 = jVar;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i16 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                        }
                        int i19 = i8 >> 3;
                        h2 h2VarY3 = s2.y(Boolean.valueOf(z7), str3, composerD, (i19 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = f.f23482a;
                            composerD.I(objO);
                        }
                        androidx.compose.animation.h hVar5 = hVarC;
                        h(h2VarY3, (Function1) objO, modifier4, hVar5, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i19));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar2 = hVar5;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i110 = i8 >> 3;
                    h2 h2VarY4 = s2.y(Boolean.valueOf(z7), str3, composerD, (i110 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = f.f23482a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar6 = hVarC;
                    h(h2VarY4, (Function1) objO, modifier4, hVar6, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i110));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar6;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            hVarC = hVar;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    jVar2 = jVar;
                    if (composerD.changed(jVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i16 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                        }
                        int i111 = i8 >> 3;
                        h2 h2VarY5 = s2.y(Boolean.valueOf(z7), str3, composerD, (i111 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = f.f23482a;
                            composerD.I(objO);
                        }
                        androidx.compose.animation.h hVar7 = hVarC;
                        h(h2VarY5, (Function1) objO, modifier4, hVar7, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i111));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar2 = hVar7;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i112 = i8 >> 3;
                    h2 h2VarY6 = s2.y(Boolean.valueOf(z7), str3, composerD, (i112 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = f.f23482a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar8 = hVarC;
                    h(h2VarY6, (Function1) objO, modifier4, hVar8, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i112));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar8;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i113 = i8 >> 3;
                    h2 h2VarY7 = s2.y(Boolean.valueOf(z7), str3, composerD, (i113 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = f.f23482a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar9 = hVarC;
                    h(h2VarY7, (Function1) objO, modifier4, hVar9, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i113));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar9;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i16 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                }
                int i114 = i8 >> 3;
                h2 h2VarY8 = s2.y(Boolean.valueOf(z7), str3, composerD, (i114 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = f.f23482a;
                    composerD.I(objO);
                }
                androidx.compose.animation.h hVar10 = hVarC;
                h(h2VarY8, (Function1) objO, modifier4, hVar10, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i114));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar2 = hVar10;
                jVar3 = jVarC;
            } else {
                composerD.r();
                modifier3 = modifier2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                hVarC = hVar;
                if (composerD.changed(hVarC)) {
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
                    if (composerD.changed(jVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((599185 & i8) != 599184) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i16 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                        }
                        int i115 = i8 >> 3;
                        h2 h2VarY9 = s2.y(Boolean.valueOf(z7), str3, composerD, (i115 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = f.f23482a;
                            composerD.I(objO);
                        }
                        androidx.compose.animation.h hVar11 = hVarC;
                        h(h2VarY9, (Function1) objO, modifier4, hVar11, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i115));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar2 = hVar11;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        hVar2 = hVarC;
                        jVar3 = jVar2;
                        str2 = str;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 196608;
                if ((i7 & 32) != 0) {
                    i8 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i116 = i8 >> 3;
                    h2 h2VarY10 = s2.y(Boolean.valueOf(z7), str3, composerD, (i116 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = f.f23482a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar12 = hVarC;
                    h(h2VarY10, (Function1) objO, modifier4, hVar12, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i116));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar12;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i117 = i8 >> 3;
                    h2 h2VarY11 = s2.y(Boolean.valueOf(z7), str3, composerD, (i117 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = f.f23482a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar13 = hVarC;
                    h(h2VarY11, (Function1) objO, modifier4, hVar13, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i117));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar13;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i16 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                }
                int i118 = i8 >> 3;
                h2 h2VarY12 = s2.y(Boolean.valueOf(z7), str3, composerD, (i118 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = f.f23482a;
                    composerD.I(objO);
                }
                androidx.compose.animation.h hVar14 = hVarC;
                h(h2VarY12, (Function1) objO, modifier4, hVar14, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i118));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar2 = hVar14;
                jVar3 = jVarC;
            } else {
                composerD.r();
                modifier3 = modifier2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 3072;
        hVarC = hVar;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                jVar2 = jVar;
                if (composerD.changed(jVar2)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i8 |= i15;
                    }
                }
                if ((599185 & i8) != 599184) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i16 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                    }
                    int i119 = i8 >> 3;
                    h2 h2VarY13 = s2.y(Boolean.valueOf(z7), str3, composerD, (i119 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = f.f23482a;
                        composerD.I(objO);
                    }
                    androidx.compose.animation.h hVar15 = hVarC;
                    h(h2VarY13, (Function1) objO, modifier4, hVar15, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i119));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar2 = hVar15;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    hVar2 = hVarC;
                    jVar3 = jVar2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 196608;
            if ((i7 & 32) != 0) {
                i8 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i16 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                }
                int i1110 = i8 >> 3;
                h2 h2VarY14 = s2.y(Boolean.valueOf(z7), str3, composerD, (i1110 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = f.f23482a;
                    composerD.I(objO);
                }
                androidx.compose.animation.h hVar16 = hVarC;
                h(h2VarY14, (Function1) objO, modifier4, hVar16, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1110));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar2 = hVar16;
                jVar3 = jVarC;
            } else {
                composerD.r();
                modifier3 = modifier2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 24576;
        jVar2 = jVar;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((196608 & i6) == 0) {
                if (composerD.changed(str)) {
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
                    if (composerD.R(function4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i8 |= i15;
                }
            }
            if ((599185 & i8) != 599184) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i16 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
                }
                int i1111 = i8 >> 3;
                h2 h2VarY15 = s2.y(Boolean.valueOf(z7), str3, composerD, (i1111 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = f.f23482a;
                    composerD.I(objO);
                }
                androidx.compose.animation.h hVar17 = hVarC;
                h(h2VarY15, (Function1) objO, modifier4, hVar17, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1111));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar2 = hVar17;
                jVar3 = jVarC;
            } else {
                composerD.r();
                modifier3 = modifier2;
                hVar2 = hVarC;
                jVar3 = jVar2;
                str2 = str;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 196608;
        if ((i7 & 32) != 0) {
            i8 |= 1572864;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i6 & 1572864) == 0) {
                if (composerD.R(function4)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i8 |= i15;
            }
        }
        if ((599185 & i8) != 599184) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            if (i16 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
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
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(234057107, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
            }
            int i1112 = i8 >> 3;
            h2 h2VarY16 = s2.y(Boolean.valueOf(z7), str3, composerD, (i1112 & 14) | ((i8 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = f.f23482a;
                composerD.I(objO);
            }
            androidx.compose.animation.h hVar18 = hVarC;
            h(h2VarY16, (Function1) objO, modifier4, hVar18, jVarC, function4, composerD, (i8 & 896) | 48 | (i8 & 7168) | (i8 & 57344) | (458752 & i1112));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str2 = str3;
            modifier3 = modifier4;
            hVar2 = hVar18;
            jVar3 = jVarC;
        } else {
            composerD.r();
            modifier3 = modifier2;
            hVar2 = hVarC;
            jVar3 = jVar2;
            str2 = str;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new g(e3Var, z7, modifier3, hVar2, jVar3, str2, function3, i6, i7));
        }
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
    public static final void f(a1<Boolean> a1Var, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i6, int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        androidx.compose.animation.h hVar2;
        int i10;
        int i11;
        androidx.compose.animation.j jVar2;
        int i12;
        int i13;
        int i14;
        Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function4;
        int i15;
        boolean z6;
        String str2;
        Modifier modifier3;
        androidx.compose.animation.h hVar3;
        androidx.compose.animation.j jVar3;
        d3 d3VarF;
        int i16;
        Modifier modifier4;
        androidx.compose.animation.h hVarC;
        androidx.compose.animation.j jVarC;
        String str3;
        Object objO;
        Composer composerD = composer.D(657024243);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? composerD.changed(a1Var) : composerD.R(a1Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i17 = i7 & 2;
        if (i17 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    hVar2 = hVar;
                    if (composerD.changed(hVar2)) {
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
                        if (composerD.changed(jVar2)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            if (composerD.changed(str)) {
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
                                if (composerD.R(function4)) {
                                    i15 = 131072;
                                } else {
                                    i15 = 65536;
                                }
                                i8 |= i15;
                            }
                        }
                        if ((74899 & i8) != 74898) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i17 != 0) {
                                modifier4 = Modifier.INSTANCE;
                                i16 = i13;
                            } else {
                                i16 = i13;
                                modifier4 = modifier2;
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
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                            }
                            h2 h2VarW = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = j.f23502a;
                                composerD.I(objO);
                            }
                            Function1 function1 = (Function1) objO;
                            int i18 = i8 << 3;
                            h(h2VarW, function1, modifier4, hVarC, jVarC, function4, composerD, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i8 & 458752));
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier3 = modifier4;
                            hVar3 = hVarC;
                            jVar3 = jVarC;
                        } else {
                            composerD.r();
                            str2 = str;
                            modifier3 = modifier2;
                            hVar3 = hVar2;
                            jVar3 = jVar2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                        }
                    }
                    i8 |= 24576;
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 196608) == 0) {
                            if (composerD.R(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                        }
                        h2 h2VarW2 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = j.f23502a;
                            composerD.I(objO);
                        }
                        Function1 function2 = (Function1) objO;
                        int i19 = i8 << 3;
                        h(h2VarW2, function2, modifier4, hVarC, jVarC, function4, composerD, (i19 & 57344) | (i19 & 896) | 48 | (i19 & 7168) | (i8 & 458752));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        str2 = str;
                        modifier3 = modifier2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 3072;
                jVar2 = jVar;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                        }
                        h2 h2VarW3 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = j.f23502a;
                            composerD.I(objO);
                        }
                        Function1 function5 = (Function1) objO;
                        int i110 = i8 << 3;
                        h(h2VarW3, function5, modifier4, hVarC, jVarC, function4, composerD, (i110 & 57344) | (i110 & 896) | 48 | (i110 & 7168) | (i8 & 458752));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        str2 = str;
                        modifier3 = modifier2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    h2 h2VarW4 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = j.f23502a;
                        composerD.I(objO);
                    }
                    Function1 function6 = (Function1) objO;
                    int i111 = i8 << 3;
                    h(h2VarW4, function6, modifier4, hVarC, jVarC, function4, composerD, (i111 & 57344) | (i111 & 896) | 48 | (i111 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 384;
            hVar2 = hVar;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    jVar2 = jVar;
                    if (composerD.changed(jVar2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                        }
                        h2 h2VarW5 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = j.f23502a;
                            composerD.I(objO);
                        }
                        Function1 function7 = (Function1) objO;
                        int i112 = i8 << 3;
                        h(h2VarW5, function7, modifier4, hVarC, jVarC, function4, composerD, (i112 & 57344) | (i112 & 896) | 48 | (i112 & 7168) | (i8 & 458752));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        str2 = str;
                        modifier3 = modifier2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    h2 h2VarW6 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = j.f23502a;
                        composerD.I(objO);
                    }
                    Function1 function8 = (Function1) objO;
                    int i113 = i8 << 3;
                    h(h2VarW6, function8, modifier4, hVarC, jVarC, function4, composerD, (i113 & 57344) | (i113 & 896) | 48 | (i113 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    h2 h2VarW7 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = j.f23502a;
                        composerD.I(objO);
                    }
                    Function1 function9 = (Function1) objO;
                    int i114 = i8 << 3;
                    h(h2VarW7, function9, modifier4, hVarC, jVarC, function4, composerD, (i114 & 57344) | (i114 & 896) | 48 | (i114 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                }
                h2 h2VarW8 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = j.f23502a;
                    composerD.I(objO);
                }
                Function1 function10 = (Function1) objO;
                int i115 = i8 << 3;
                h(h2VarW8, function10, modifier4, hVarC, jVarC, function4, composerD, (i115 & 57344) | (i115 & 896) | 48 | (i115 & 7168) | (i8 & 458752));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                composerD.r();
                str2 = str;
                modifier3 = modifier2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                hVar2 = hVar;
                if (composerD.changed(hVar2)) {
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
                    if (composerD.changed(jVar2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                        }
                        h2 h2VarW9 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = j.f23502a;
                            composerD.I(objO);
                        }
                        Function1 function11 = (Function1) objO;
                        int i116 = i8 << 3;
                        h(h2VarW9, function11, modifier4, hVarC, jVarC, function4, composerD, (i116 & 57344) | (i116 & 896) | 48 | (i116 & 7168) | (i8 & 458752));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        str2 = str;
                        modifier3 = modifier2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    h2 h2VarW10 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = j.f23502a;
                        composerD.I(objO);
                    }
                    Function1 function12 = (Function1) objO;
                    int i117 = i8 << 3;
                    h(h2VarW10, function12, modifier4, hVarC, jVarC, function4, composerD, (i117 & 57344) | (i117 & 896) | 48 | (i117 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    h2 h2VarW11 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = j.f23502a;
                        composerD.I(objO);
                    }
                    Function1 function13 = (Function1) objO;
                    int i118 = i8 << 3;
                    h(h2VarW11, function13, modifier4, hVarC, jVarC, function4, composerD, (i118 & 57344) | (i118 & 896) | 48 | (i118 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                }
                h2 h2VarW12 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = j.f23502a;
                    composerD.I(objO);
                }
                Function1 function14 = (Function1) objO;
                int i119 = i8 << 3;
                h(h2VarW12, function14, modifier4, hVarC, jVarC, function4, composerD, (i119 & 57344) | (i119 & 896) | 48 | (i119 & 7168) | (i8 & 458752));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                composerD.r();
                str2 = str;
                modifier3 = modifier2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 384;
        hVar2 = hVar;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                jVar2 = jVar;
                if (composerD.changed(jVar2)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                    }
                    h2 h2VarW13 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = j.f23502a;
                        composerD.I(objO);
                    }
                    Function1 function15 = (Function1) objO;
                    int i1110 = i8 << 3;
                    h(h2VarW13, function15, modifier4, hVarC, jVarC, function4, composerD, (i1110 & 57344) | (i1110 & 896) | 48 | (i1110 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                }
                h2 h2VarW14 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = j.f23502a;
                    composerD.I(objO);
                }
                Function1 function16 = (Function1) objO;
                int i1111 = i8 << 3;
                h(h2VarW14, function16, modifier4, hVarC, jVarC, function4, composerD, (i1111 & 57344) | (i1111 & 896) | 48 | (i1111 & 7168) | (i8 & 458752));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                composerD.r();
                str2 = str;
                modifier3 = modifier2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 3072;
        jVar2 = jVar;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                if (composerD.changed(str)) {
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
                    if (composerD.R(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
                }
                h2 h2VarW15 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = j.f23502a;
                    composerD.I(objO);
                }
                Function1 function17 = (Function1) objO;
                int i1112 = i8 << 3;
                h(h2VarW15, function17, modifier4, hVarC, jVarC, function4, composerD, (i1112 & 57344) | (i1112 & 896) | 48 | (i1112 & 7168) | (i8 & 458752));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                composerD.r();
                str2 = str;
                modifier3 = modifier2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 24576;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i6 & 196608) == 0) {
                if (composerD.R(function4)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
        }
        if ((74899 & i8) != 74898) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i17 != 0) {
                modifier4 = Modifier.INSTANCE;
                i16 = i13;
            } else {
                i16 = i13;
                modifier4 = modifier2;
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
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(657024243, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
            }
            h2 h2VarW16 = s2.w(a1Var, str3, composerD, a1.f24045d | (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = j.f23502a;
                composerD.I(objO);
            }
            Function1 function18 = (Function1) objO;
            int i1113 = i8 << 3;
            h(h2VarW16, function18, modifier4, hVarC, jVarC, function4, composerD, (i1113 & 57344) | (i1113 & 896) | 48 | (i1113 & 7168) | (i8 & 458752));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str2 = str3;
            modifier3 = modifier4;
            hVar3 = hVarC;
            jVar3 = jVarC;
        } else {
            composerD.r();
            str2 = str;
            modifier3 = modifier2;
            hVar3 = hVar2;
            jVar3 = jVar2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new k(a1Var, modifier3, hVar3, jVar3, str2, function3, i6, i7));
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
    public static final void g(boolean z6, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, String str, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i6, int i7) {
        boolean z7;
        int i8;
        Modifier modifier2;
        int i9;
        androidx.compose.animation.h hVar2;
        int i10;
        int i11;
        androidx.compose.animation.j jVar2;
        int i12;
        int i13;
        int i14;
        Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function4;
        int i15;
        boolean z8;
        String str2;
        Modifier modifier3;
        androidx.compose.animation.h hVar3;
        androidx.compose.animation.j jVar3;
        d3 d3VarF;
        int i16;
        Modifier modifier4;
        androidx.compose.animation.h hVarC;
        androidx.compose.animation.j jVarC;
        String str3;
        Object objO;
        Composer composerD = composer.D(-1448730565);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            z7 = z6;
        } else if ((i6 & 6) == 0) {
            z7 = z6;
            i8 = (composerD.w(z7) ? 4 : 2) | i6;
        } else {
            z7 = z6;
            i8 = i6;
        }
        int i17 = i7 & 2;
        if (i17 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    hVar2 = hVar;
                    if (composerD.changed(hVar2)) {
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
                        if (composerD.changed(jVar2)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            if (composerD.changed(str)) {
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
                                if (composerD.R(function4)) {
                                    i15 = 131072;
                                } else {
                                    i15 = 65536;
                                }
                                i8 |= i15;
                            }
                        }
                        if ((74899 & i8) != 74898) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i8 & 1)) {
                            if (i17 != 0) {
                                modifier4 = Modifier.INSTANCE;
                                i16 = i13;
                            } else {
                                i16 = i13;
                                modifier4 = modifier2;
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
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                            }
                            h2 h2VarY = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = C0304d.f23473a;
                                composerD.I(objO);
                            }
                            Function1 function1 = (Function1) objO;
                            int i18 = i8 << 3;
                            h(h2VarY, function1, modifier4, hVarC, jVarC, function4, composerD, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i8 & 458752));
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier3 = modifier4;
                            hVar3 = hVarC;
                            jVar3 = jVarC;
                        } else {
                            composerD.r();
                            str2 = str;
                            modifier3 = modifier2;
                            hVar3 = hVar2;
                            jVar3 = jVar2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                        }
                    }
                    i8 |= 24576;
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 196608) == 0) {
                            if (composerD.R(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                        }
                        h2 h2VarY2 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = C0304d.f23473a;
                            composerD.I(objO);
                        }
                        Function1 function2 = (Function1) objO;
                        int i19 = i8 << 3;
                        h(h2VarY2, function2, modifier4, hVarC, jVarC, function4, composerD, (i19 & 57344) | (i19 & 896) | 48 | (i19 & 7168) | (i8 & 458752));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        str2 = str;
                        modifier3 = modifier2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 3072;
                jVar2 = jVar;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                        }
                        h2 h2VarY3 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = C0304d.f23473a;
                            composerD.I(objO);
                        }
                        Function1 function5 = (Function1) objO;
                        int i110 = i8 << 3;
                        h(h2VarY3, function5, modifier4, hVarC, jVarC, function4, composerD, (i110 & 57344) | (i110 & 896) | 48 | (i110 & 7168) | (i8 & 458752));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        str2 = str;
                        modifier3 = modifier2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    h2 h2VarY4 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = C0304d.f23473a;
                        composerD.I(objO);
                    }
                    Function1 function6 = (Function1) objO;
                    int i111 = i8 << 3;
                    h(h2VarY4, function6, modifier4, hVarC, jVarC, function4, composerD, (i111 & 57344) | (i111 & 896) | 48 | (i111 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 384;
            hVar2 = hVar;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    jVar2 = jVar;
                    if (composerD.changed(jVar2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                        }
                        h2 h2VarY5 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = C0304d.f23473a;
                            composerD.I(objO);
                        }
                        Function1 function7 = (Function1) objO;
                        int i112 = i8 << 3;
                        h(h2VarY5, function7, modifier4, hVarC, jVarC, function4, composerD, (i112 & 57344) | (i112 & 896) | 48 | (i112 & 7168) | (i8 & 458752));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        str2 = str;
                        modifier3 = modifier2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    h2 h2VarY6 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = C0304d.f23473a;
                        composerD.I(objO);
                    }
                    Function1 function8 = (Function1) objO;
                    int i113 = i8 << 3;
                    h(h2VarY6, function8, modifier4, hVarC, jVarC, function4, composerD, (i113 & 57344) | (i113 & 896) | 48 | (i113 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    h2 h2VarY7 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = C0304d.f23473a;
                        composerD.I(objO);
                    }
                    Function1 function9 = (Function1) objO;
                    int i114 = i8 << 3;
                    h(h2VarY7, function9, modifier4, hVarC, jVarC, function4, composerD, (i114 & 57344) | (i114 & 896) | 48 | (i114 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                }
                h2 h2VarY8 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = C0304d.f23473a;
                    composerD.I(objO);
                }
                Function1 function10 = (Function1) objO;
                int i115 = i8 << 3;
                h(h2VarY8, function10, modifier4, hVarC, jVarC, function4, composerD, (i115 & 57344) | (i115 & 896) | 48 | (i115 & 7168) | (i8 & 458752));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                composerD.r();
                str2 = str;
                modifier3 = modifier2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                hVar2 = hVar;
                if (composerD.changed(hVar2)) {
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
                    if (composerD.changed(jVar2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        if (composerD.changed(str)) {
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
                            if (composerD.R(function4)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                    }
                    if ((74899 & i8) != 74898) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i17 != 0) {
                            modifier4 = Modifier.INSTANCE;
                            i16 = i13;
                        } else {
                            i16 = i13;
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                        }
                        h2 h2VarY9 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = C0304d.f23473a;
                            composerD.I(objO);
                        }
                        Function1 function11 = (Function1) objO;
                        int i116 = i8 << 3;
                        h(h2VarY9, function11, modifier4, hVarC, jVarC, function4, composerD, (i116 & 57344) | (i116 & 896) | 48 | (i116 & 7168) | (i8 & 458752));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        hVar3 = hVarC;
                        jVar3 = jVarC;
                    } else {
                        composerD.r();
                        str2 = str;
                        modifier3 = modifier2;
                        hVar3 = hVar2;
                        jVar3 = jVar2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                    }
                }
                i8 |= 24576;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 196608) == 0) {
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    h2 h2VarY10 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = C0304d.f23473a;
                        composerD.I(objO);
                    }
                    Function1 function12 = (Function1) objO;
                    int i117 = i8 << 3;
                    h(h2VarY10, function12, modifier4, hVarC, jVarC, function4, composerD, (i117 & 57344) | (i117 & 896) | 48 | (i117 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            jVar2 = jVar;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    h2 h2VarY11 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = C0304d.f23473a;
                        composerD.I(objO);
                    }
                    Function1 function13 = (Function1) objO;
                    int i118 = i8 << 3;
                    h(h2VarY11, function13, modifier4, hVarC, jVarC, function4, composerD, (i118 & 57344) | (i118 & 896) | 48 | (i118 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                }
                h2 h2VarY12 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = C0304d.f23473a;
                    composerD.I(objO);
                }
                Function1 function14 = (Function1) objO;
                int i119 = i8 << 3;
                h(h2VarY12, function14, modifier4, hVarC, jVarC, function4, composerD, (i119 & 57344) | (i119 & 896) | 48 | (i119 & 7168) | (i8 & 458752));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                composerD.r();
                str2 = str;
                modifier3 = modifier2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 384;
        hVar2 = hVar;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                jVar2 = jVar;
                if (composerD.changed(jVar2)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    if (composerD.changed(str)) {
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
                        if (composerD.R(function4)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                }
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i16 = i13;
                    } else {
                        i16 = i13;
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                    }
                    h2 h2VarY13 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = C0304d.f23473a;
                        composerD.I(objO);
                    }
                    Function1 function15 = (Function1) objO;
                    int i1110 = i8 << 3;
                    h(h2VarY13, function15, modifier4, hVarC, jVarC, function4, composerD, (i1110 & 57344) | (i1110 & 896) | 48 | (i1110 & 7168) | (i8 & 458752));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    hVar3 = hVarC;
                    jVar3 = jVarC;
                } else {
                    composerD.r();
                    str2 = str;
                    modifier3 = modifier2;
                    hVar3 = hVar2;
                    jVar3 = jVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
                }
            }
            i8 |= 24576;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 196608) == 0) {
                    if (composerD.R(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                }
                h2 h2VarY14 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = C0304d.f23473a;
                    composerD.I(objO);
                }
                Function1 function16 = (Function1) objO;
                int i1111 = i8 << 3;
                h(h2VarY14, function16, modifier4, hVarC, jVarC, function4, composerD, (i1111 & 57344) | (i1111 & 896) | 48 | (i1111 & 7168) | (i8 & 458752));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                composerD.r();
                str2 = str;
                modifier3 = modifier2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 3072;
        jVar2 = jVar;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                if (composerD.changed(str)) {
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
                    if (composerD.R(function4)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
            }
            if ((74899 & i8) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    i16 = i13;
                } else {
                    i16 = i13;
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
                }
                h2 h2VarY15 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = C0304d.f23473a;
                    composerD.I(objO);
                }
                Function1 function17 = (Function1) objO;
                int i1112 = i8 << 3;
                h(h2VarY15, function17, modifier4, hVarC, jVarC, function4, composerD, (i1112 & 57344) | (i1112 & 896) | 48 | (i1112 & 7168) | (i8 & 458752));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                hVar3 = hVarC;
                jVar3 = jVarC;
            } else {
                composerD.r();
                str2 = str;
                modifier3 = modifier2;
                hVar3 = hVar2;
                jVar3 = jVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
            }
        }
        i8 |= 24576;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i6 & 196608) == 0) {
                if (composerD.R(function4)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
        }
        if ((74899 & i8) != 74898) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            if (i17 != 0) {
                modifier4 = Modifier.INSTANCE;
                i16 = i13;
            } else {
                i16 = i13;
                modifier4 = modifier2;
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
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1448730565, i8, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
            }
            h2 h2VarY16 = s2.y(Boolean.valueOf(z7), str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = C0304d.f23473a;
                composerD.I(objO);
            }
            Function1 function18 = (Function1) objO;
            int i1113 = i8 << 3;
            h(h2VarY16, function18, modifier4, hVarC, jVarC, function4, composerD, (i1113 & 57344) | (i1113 & 896) | 48 | (i1113 & 7168) | (i8 & 458752));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str2 = str3;
            modifier3 = modifier4;
            hVar3 = hVarC;
            jVar3 = jVarC;
        } else {
            composerD.r();
            str2 = str;
            modifier3 = modifier2;
            hVar3 = hVar2;
            jVar3 = jVar2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new e(z7, modifier3, hVar3, jVar3, str2, function3, i6, i7));
        }
    }

    public static final <T> void h(h2<T> h2Var, Function1<? super T, Boolean> function1, Modifier modifier, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, Function3<? super p010y.e, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i6) {
        int i7;
        androidx.compose.animation.j jVar2;
        Composer composerD = composer.D(1706321816);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(h2Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.changed(modifier) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.changed(hVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            jVar2 = jVar;
            i7 |= composerD.changed(jVar2) ? 16384 : 8192;
        } else {
            jVar2 = jVar;
        }
        if ((i6 & 196608) == 0) {
            i7 |= composerD.R(function3) ? 131072 : 65536;
        }
        if (composerD.g((74899 & i7) != 74898, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1706321816, i7, -1, "androidx.compose.animation.AnimatedVisibilityImpl (AnimatedVisibility.kt:677)");
            }
            int i8 = i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
            int i9 = i7 & 14;
            boolean z6 = (i8 == 32) | (i9 == 4);
            Object objO = composerD.O();
            if (z6 || objO == Composer.INSTANCE.a()) {
                objO = new l(function1, h2Var);
                composerD.I(objO);
            }
            Modifier modifierA = androidx.compose.ui.layout.j.a(modifier, (Function3) objO);
            Object objO2 = composerD.O();
            if (objO2 == Composer.INSTANCE.a()) {
                objO2 = m.f23514a;
                composerD.I(objO2);
            }
            a(h2Var, function1, modifierA, hVar, jVar2, (Function2) objO2, null, function3, composerD, i8 | 196608 | i9 | (i7 & 7168) | (57344 & i7) | ((i7 << 6) & 29360128), 64);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new n(h2Var, function1, modifier, hVar, jVar, function3, i6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(h2<p010y.k> h2Var) {
        p010y.k kVarP = h2Var.p();
        p010y.k kVar = p010y.k.PostExit;
        return kVarP == kVar && h2Var.w() == kVar;
    }

    private static final <T> p010y.k l(h2<T> h2Var, Function1<? super T, Boolean> function1, T t6, Composer composer, int i6) {
        p010y.k kVar;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(361571134, i6, -1, "androidx.compose.animation.targetEnterExit (AnimatedVisibility.kt:833)");
        }
        composer.T(-422486105, h2Var);
        if (h2Var.B()) {
            composer.v(-212146657);
            composer.t();
            if (((Boolean) function1.invoke(t6)).booleanValue()) {
                kVar = p010y.k.Visible;
            } else {
                kVar = ((Boolean) function1.invoke(h2Var.p())).booleanValue() ? p010y.k.PostExit : p010y.k.PreEnter;
            }
        } else {
            composer.v(-211872524);
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = k0.d(Boolean.FALSE, null, 2, null);
                composer.I(objO);
            }
            o1 o1Var = (o1) objO;
            if (((Boolean) function1.invoke(h2Var.p())).booleanValue()) {
                o1Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) function1.invoke(t6)).booleanValue()) {
                kVar = p010y.k.Visible;
            } else {
                kVar = ((Boolean) o1Var.getValue()).booleanValue() ? p010y.k.PostExit : p010y.k.PreEnter;
            }
            composer.t();
        }
        composer.Y();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return kVar;
    }
}
