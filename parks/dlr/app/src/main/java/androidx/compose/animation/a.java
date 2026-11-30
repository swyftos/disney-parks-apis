package androidx.compose.animation;

import a0.e4;
import a0.h0;
import a0.i2;
import a0.o1;
import a0.t2;
import androidx.collection.t0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.Function0;
import p008n1.b3;
import p008n1.i0;
import p008n1.j4;
import p008n1.v0;
import p008n1.w;
import p008n1.w0;
import p008n1.w3;
import p008n1.z4;
import p010z.u;
import x2.c0;
import x2.e0;
import x3.r;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a±\u0001\u0010\u0015\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001f\b\u0002\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2%\b\u0002\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042,\u0010\u0014\u001a(\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aW\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u0018\u001a\u00020\u00172>\b\u0002\u0010\u001d\u001a8\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001c0\u0011¢\u0006\u0004\b\u001f\u0010 \u001a\u001c\u0010$\u001a\u00020\u0006*\u00020!2\u0006\u0010#\u001a\u00020\"H\u0086\u0004¢\u0006\u0004\b$\u0010%\u001a©\u0001\u0010'\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000&2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001f\b\u0002\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2%\b\u0002\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042,\u0010\u0014\u001a(\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b'\u0010(\"\u0014\u0010*\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010)¨\u0006+"}, d2 = {"S", "targetState", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/animation/d;", "Lz/i;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Lb2/e;", "contentAlignment", "", "label", "Lkotlin/ParameterName;", "name", "", "contentKey", "Lkotlin/Function2;", "Lz/b;", "", "content", "b", "(Ljava/lang/Object;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lb2/e;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Ln1/m;II)V", "", "clip", "Lx3/r;", "initialSize", "targetSize", "La0/h0;", "sizeAnimationSpec", "Lz/u;", "c", "(ZLkotlin/jvm/functions/Function2;)Lz/u;", "Landroidx/compose/animation/h;", "Landroidx/compose/animation/j;", "exit", "f", "(Landroidx/compose/animation/h;Landroidx/compose/animation/j;)Lz/i;", "La0/i2;", "a", "(La0/i2;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lb2/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Ln1/m;II)V", "J", "UnspecifiedSize", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n1282#2,6:960\n1282#2,6:966\n1282#2,6:972\n1282#2,6:978\n1282#2,6:985\n1282#2,6:991\n1282#2,6:997\n1282#2,6:1015\n1282#2,6:1021\n75#3:984\n360#4,7:1003\n35#5,5:1010\n35#5,5:1054\n80#6,6:1027\n87#6,3:1042\n90#6,2:1051\n94#6:1061\n391#7,9:1033\n400#7:1053\n401#7,2:1059\n4360#8,6:1045\n30#9:1062\n80#10:1063\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt\n*L\n132#1:960,6\n139#1:966,6\n766#1:972,6\n772#1:978,6\n777#1:985,6\n781#1:991,6\n782#1:997,6\n868#1:1015,6\n875#1:1021,6\n775#1:984\n808#1:1003,7\n817#1:1010,5\n873#1:1054,5\n870#1:1027,6\n870#1:1042,3\n870#1:1051,2\n870#1:1061\n870#1:1033,9\n870#1:1053\n870#1:1059,2\n870#1:1045,6\n703#1:1062\n703#1:1063\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f2774a;

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: androidx.compose.animation.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C0021a<S> extends Lambda implements Function1<androidx.compose.animation.d<S>, p010z.i> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final C0021a f2775l = new C0021a();

        C0021a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p010z.i invoke(androidx.compose.animation.d<S> dVar) {
            return a.f(androidx.compose.animation.f.o(a0.l.l(220, 90, null, 4, null), 0.0f, 2, null).c(androidx.compose.animation.f.s(a0.l.l(220, 90, null, 4, null), 0.92f, 0L, 4, null)), androidx.compose.animation.f.q(a0.l.l(90, 0, null, 6, null), 0.0f, 2, null));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b<S> extends Lambda implements Function1<S, S> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f2776l = new b();

        b() {
            super(1);
        }

        public final S invoke(S s5) {
            return s5;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ S f2777l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f2778p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.animation.d<S>, p010z.i> f2779q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b2.e f2780r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ String f2781s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function1<S, Object> f2782t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function4<p010z.b, S, p008n1.m, Integer, Unit> f2783u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f2784v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f2785w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(S s5, androidx.compose.ui.e eVar, Function1<? super androidx.compose.animation.d<S>, p010z.i> function1, b2.e eVar2, String str, Function1<? super S, ? extends Object> function2, Function4<? super p010z.b, ? super S, ? super p008n1.m, ? super Integer, Unit> function4, int i6, int i7) {
            super(2);
            this.f2777l = s5;
            this.f2778p = eVar;
            this.f2779q = function1;
            this.f2780r = eVar2;
            this.f2781s = str;
            this.f2782t = function2;
            this.f2783u = function4;
            this.f2784v = i6;
            this.f2785w = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            a.b(this.f2777l, this.f2778p, this.f2779q, this.f2780r, this.f2781s, this.f2782t, this.f2783u, mVar, b3.a(this.f2784v | 1), this.f2785w);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d<S> extends Lambda implements Function1<androidx.compose.animation.d<S>, p010z.i> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final d f2786l = new d();

        d() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p010z.i invoke(androidx.compose.animation.d<S> dVar) {
            return a.f(androidx.compose.animation.f.o(a0.l.l(220, 90, null, 4, null), 0.0f, 2, null).c(androidx.compose.animation.f.s(a0.l.l(220, 90, null, 4, null), 0.92f, 0L, 4, null)), androidx.compose.animation.f.q(a0.l.l(90, 0, null, 6, null), 0.0f, 2, null));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e<S> extends Lambda implements Function1<S, S> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final e f2787l = new e();

        e() {
            super(1);
        }

        public final S invoke(S s5) {
            return s5;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1282#2,6:960\n1282#2,6:966\n1282#2,6:972\n1282#2,6:978\n1282#2,6:985\n1282#2,6:991\n1#3:984\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1\n*L\n819#1:960,6\n823#1:966,6\n830#1:972,6\n841#1:978,6\n837#1:985,6\n848#1:991,6\n*E\n"})
    static final class f extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ i2<S> f2788l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ S f2789p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.animation.d<S>, p010z.i> f2790q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f2791r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<S> f2792s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function4<p010z.b, S, p008n1.m, Integer, Unit> f2793t;

        /* JADX INFO: renamed from: androidx.compose.animation.a$f$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "a", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;"}, k = 3, mv = {2, 0, 0})
        static final class C0022a extends Lambda implements Function3<androidx.compose.ui.layout.m, c0, x3.b, e0> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ p010z.i f2794l;

            /* JADX INFO: renamed from: androidx.compose.animation.a$f$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0023a extends Lambda implements Function1<v.a, Unit> {

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ v f2795l;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ p010z.i f2796p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0023a(v vVar, p010z.i iVar) {
                    super(1);
                    this.f2795l = vVar;
                    this.f2796p = iVar;
                }

                public final void a(v.a aVar) {
                    aVar.H(this.f2795l, 0, 0, this.f2796p.d());
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((v.a) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0022a(p010z.i iVar) {
                super(3);
                this.f2794l = iVar;
            }

            public final e0 a(androidx.compose.ui.layout.m mVar, c0 c0Var, long j6) {
                v vVarU0 = c0Var.u0(j6);
                return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new C0023a(vVarU0, this.f2794l), 4, null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((androidx.compose.ui.layout.m) obj, (c0) obj2, ((x3.b) obj3).getValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [S] */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "it", "", "a", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
        static final class b<S> extends Lambda implements Function1<S, Boolean> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ S f2797l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(S s5) {
                super(1);
                this.f2797l = s5;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(S s5) {
                return Boolean.valueOf(Intrinsics.areEqual(s5, this.f2797l));
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz/k;", "currentState", "targetState", "", "a", "(Lz/k;Lz/k;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
        static final class c extends Lambda implements Function2<p010z.k, p010z.k, Boolean> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ j f2798l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(j jVar) {
                super(2);
                this.f2798l = jVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(p010z.k kVar, p010z.k kVar2) {
                p010z.k kVar3 = p010z.k.PostExit;
                return Boolean.valueOf(kVar == kVar3 && kVar2 == kVar3 && !this.f2798l.getData().getHold());
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz/e;", "", "a", "(Lz/e;Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
        @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1282#2,6:960\n1282#2,6:966\n1#3:972\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5\n*L\n855#1:960,6\n863#1:966,6\n*E\n"})
        static final class d extends Lambda implements Function3<p010z.e, p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<S> f2799l;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ S f2800p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f2801q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Function4<p010z.b, S, p008n1.m, Integer, Unit> f2802r;

            /* JADX INFO: renamed from: androidx.compose.animation.a$f$d$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ln1/w0;", "Ln1/v0;", "invoke", "(Ln1/w0;)Ln1/v0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
            @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,959:1\n66#2,5:960\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5$1$1\n*L\n856#1:960,5\n*E\n"})
            static final class C0024a extends Lambda implements Function1<w0, v0> {

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ SnapshotStateList<S> f2803l;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ S f2804p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f2805q;

                /* JADX INFO: renamed from: androidx.compose.animation.a$f$d$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/animation/a$f$d$a$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5$1$1\n*L\n1#1,69:1\n857#2,3:70\n*E\n"})
                public static final class C0025a implements v0 {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ SnapshotStateList f2806a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ Object f2807b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ AnimatedContentTransitionScopeImpl f2808c;

                    public C0025a(SnapshotStateList snapshotStateList, Object obj, AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl) {
                        this.f2806a = snapshotStateList;
                        this.f2807b = obj;
                        this.f2808c = animatedContentTransitionScopeImpl;
                    }

                    @Override // p008n1.v0
                    public void dispose() {
                        this.f2806a.remove(this.f2807b);
                        this.f2808c.i().u(this.f2807b);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0024a(SnapshotStateList<S> snapshotStateList, S s5, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl) {
                    super(1);
                    this.f2803l = snapshotStateList;
                    this.f2804p = s5;
                    this.f2805q = animatedContentTransitionScopeImpl;
                }

                public final v0 invoke(w0 w0Var) {
                    return new C0025a(this.f2803l, this.f2804p, this.f2805q);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            d(SnapshotStateList<S> snapshotStateList, S s5, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl, Function4<? super p010z.b, ? super S, ? super p008n1.m, ? super Integer, Unit> function4) {
                super(3);
                this.f2799l = snapshotStateList;
                this.f2800p = s5;
                this.f2801q = animatedContentTransitionScopeImpl;
                this.f2802r = function4;
            }

            public final void a(p010z.e eVar, p008n1.m mVar, int i6) {
                if ((i6 & 6) == 0) {
                    i6 |= (i6 & 8) == 0 ? mVar.changed(eVar) : mVar.P(eVar) ? 4 : 2;
                }
                if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-143346359, i6, -1, "androidx.compose.animation.AnimatedContent.<anonymous>.<anonymous>.<anonymous> (AnimatedContent.kt:854)");
                }
                boolean zChanged = mVar.changed(this.f2799l) | mVar.P(this.f2800p) | mVar.P(this.f2801q);
                SnapshotStateList<S> snapshotStateList = this.f2799l;
                S s5 = this.f2800p;
                AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl = this.f2801q;
                Object objN = mVar.N();
                if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                    objN = new C0024a(snapshotStateList, s5, animatedContentTransitionScopeImpl);
                    mVar.G(objN);
                }
                Function0.c(eVar, (Function1) objN, mVar, i6 & 14);
                t0 t0VarI = this.f2801q.i();
                S s6 = this.f2800p;
                Intrinsics.checkNotNull(eVar, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
                t0VarI.x(s6, ((p010z.f) eVar).a());
                Object objN2 = mVar.N();
                if (objN2 == p008n1.m.INSTANCE.a()) {
                    objN2 = new androidx.compose.animation.c(eVar);
                    mVar.G(objN2);
                }
                this.f2802r.invoke((androidx.compose.animation.c) objN2, this.f2800p, mVar, 0);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((p010z.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(i2<S> i2Var, S s5, Function1<? super androidx.compose.animation.d<S>, p010z.i> function1, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl, SnapshotStateList<S> snapshotStateList, Function4<? super p010z.b, ? super S, ? super p008n1.m, ? super Integer, Unit> function4) {
            super(2);
            this.f2788l = i2Var;
            this.f2789p = s5;
            this.f2790q = function1;
            this.f2791r = animatedContentTransitionScopeImpl;
            this.f2792s = snapshotStateList;
            this.f2793t = function4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-23915175, i6, -1, "androidx.compose.animation.AnimatedContent.<anonymous>.<anonymous> (AnimatedContent.kt:818)");
            }
            Function1<androidx.compose.animation.d<S>, p010z.i> function1 = this.f2790q;
            Object obj = this.f2791r;
            Object objN = mVar.N();
            p008n1.m.Companion companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = (p010z.i) function1.invoke(obj);
                mVar.G(objN);
            }
            p010z.i iVar = (p010z.i) objN;
            boolean zT = mVar.t(Intrinsics.areEqual(this.f2788l.u().c(), this.f2789p));
            i2<S> i2Var = this.f2788l;
            S s5 = this.f2789p;
            Function1<androidx.compose.animation.d<S>, p010z.i> function2 = this.f2790q;
            Object obj2 = this.f2791r;
            Object objN2 = mVar.N();
            if (zT || objN2 == companion.a()) {
                objN2 = Intrinsics.areEqual(i2Var.u().c(), s5) ? j.INSTANCE.a() : ((p010z.i) function2.invoke(obj2)).getInitialContentExit();
                mVar.G(objN2);
            }
            j jVar = (j) objN2;
            S s6 = this.f2789p;
            i2<S> i2Var2 = this.f2788l;
            Object objN3 = mVar.N();
            if (objN3 == companion.a()) {
                objN3 = new AnimatedContentTransitionScopeImpl.a(Intrinsics.areEqual(s6, i2Var2.w()));
                mVar.G(objN3);
            }
            AnimatedContentTransitionScopeImpl.a aVar = (AnimatedContentTransitionScopeImpl.a) objN3;
            androidx.compose.animation.h targetContentEnter = iVar.getTargetContentEnter();
            androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
            boolean zP = mVar.P(iVar);
            Object objN4 = mVar.N();
            if (zP || objN4 == companion.a()) {
                objN4 = new C0022a(iVar);
                mVar.G(objN4);
            }
            androidx.compose.ui.e eVarA = androidx.compose.ui.layout.j.a(companion2, (Function3) objN4);
            aVar.c(Intrinsics.areEqual(this.f2789p, this.f2788l.w()));
            androidx.compose.ui.e eVarThen = eVarA.then(aVar);
            i2<S> i2Var3 = this.f2788l;
            boolean zP2 = mVar.P(this.f2789p);
            S s7 = this.f2789p;
            Object objN5 = mVar.N();
            if (zP2 || objN5 == companion.a()) {
                objN5 = new b(s7);
                mVar.G(objN5);
            }
            Function1 function3 = (Function1) objN5;
            boolean zChanged = mVar.changed(jVar);
            Object objN6 = mVar.N();
            if (zChanged || objN6 == companion.a()) {
                objN6 = new c(jVar);
                mVar.G(objN6);
            }
            p010z.d.a(i2Var3, function3, eVarThen, targetContentEnter, jVar, (Function2) objN6, null, v1.v.e(-143346359, true, new d(this.f2792s, this.f2789p, this.f2791r, this.f2793t), mVar, 54), mVar, 12582912, 64);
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
    static final class g extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ i2<S> f2809l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f2810p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.animation.d<S>, p010z.i> f2811q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b2.e f2812r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function1<S, Object> f2813s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function4<p010z.b, S, p008n1.m, Integer, Unit> f2814t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f2815u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f2816v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(i2<S> i2Var, androidx.compose.ui.e eVar, Function1<? super androidx.compose.animation.d<S>, p010z.i> function1, b2.e eVar2, Function1<? super S, ? extends Object> function2, Function4<? super p010z.b, ? super S, ? super p008n1.m, ? super Integer, Unit> function4, int i6, int i7) {
            super(2);
            this.f2809l = i2Var;
            this.f2810p = eVar;
            this.f2811q = function1;
            this.f2812r = eVar2;
            this.f2813s = function2;
            this.f2814t = function4;
            this.f2815u = i6;
            this.f2816v = i7;
        }

        public final void a(p008n1.m mVar, int i6) {
            a.a(this.f2809l, this.f2810p, this.f2811q, this.f2812r, this.f2813s, this.f2814t, mVar, b3.a(this.f2815u | 1), this.f2816v);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx3/r;", "<unused var>", "La0/o1;", "b", "(JJ)La0/o1;"}, k = 3, mv = {2, 0, 0})
    public static final class h extends Lambda implements Function2<r, r, o1<r>> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final h f2817l = new h();

        h() {
            super(2);
        }

        public final o1<r> b(long j6, long j7) {
            return a0.l.j(0.0f, 400.0f, r.b(e4.f(r.INSTANCE)), 1, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return b(((r) obj).getPackedValue(), ((r) obj2).getPackedValue());
        }
    }

    static {
        long j6 = androidx.customview.widget.a.INVALID_ID;
        f2774a = r.c((j6 & 4294967295L) | (j6 << 32));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012f  */
    /* JADX WARN: Code duplicated, block: B:104:0x013c  */
    /* JADX WARN: Code duplicated, block: B:105:0x013e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0145  */
    /* JADX WARN: Code duplicated, block: B:110:0x014d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0161  */
    /* JADX WARN: Code duplicated, block: B:114:0x0163  */
    /* JADX WARN: Code duplicated, block: B:117:0x016a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0172  */
    /* JADX WARN: Code duplicated, block: B:122:0x0186  */
    /* JADX WARN: Code duplicated, block: B:125:0x019e  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:134:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:146:0x0210 A[LOOP:0: B:141:0x01f3->B:146:0x0210, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x0217  */
    /* JADX WARN: Code duplicated, block: B:150:0x021f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0232  */
    /* JADX WARN: Code duplicated, block: B:157:0x024a  */
    /* JADX WARN: Code duplicated, block: B:159:0x025a A[LOOP:2: B:158:0x0258->B:159:0x025a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x029d  */
    /* JADX WARN: Code duplicated, block: B:165:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:168:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:171:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:175:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:178:0x031a  */
    /* JADX WARN: Code duplicated, block: B:180:0x0328  */
    /* JADX WARN: Code duplicated, block: B:183:0x034a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0360  */
    /* JADX WARN: Code duplicated, block: B:186:0x036a  */
    /* JADX WARN: Code duplicated, block: B:190:0x038e  */
    /* JADX WARN: Code duplicated, block: B:193:0x0395  */
    /* JADX WARN: Code duplicated, block: B:196:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:198:0x0215 A[EDGE_INSN: B:198:0x0215->B:148:0x0215 BREAK  A[LOOP:0: B:141:0x01f3->B:146:0x0210], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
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
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:92:0x0107  */
    /* JADX WARN: Code duplicated, block: B:95:0x011e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0120  */
    /* JADX WARN: Code duplicated, block: B:99:0x0127  */
    public static final <S> void a(@NotNull i2<S> i2Var, @Nullable androidx.compose.ui.e eVar, @Nullable Function1<? super androidx.compose.animation.d<S>, p010z.i> function1, @Nullable b2.e eVar2, @Nullable Function1<? super S, ? extends Object> function2, @NotNull Function4<? super p010z.b, ? super S, ? super p008n1.m, ? super Integer, Unit> function4, @Nullable p008n1.m mVar, int i6, int i7) {
        int i8;
        androidx.compose.ui.e eVar3;
        int i9;
        Function1<? super androidx.compose.animation.d<S>, p010z.i> function3;
        int i10;
        int i11;
        b2.e eVarO;
        int i12;
        int i13;
        Function1<? super S, ? extends Object> function5;
        int i14;
        Function4<? super p010z.b, ? super S, ? super p008n1.m, ? super Integer, Unit> function6;
        int i15;
        boolean z5;
        androidx.compose.ui.e eVar4;
        Function1<? super androidx.compose.animation.d<S>, p010z.i> function7;
        b2.e eVar5;
        Function1<? super S, ? extends Object> function8;
        w3 w3VarC;
        androidx.compose.ui.e eVar6;
        t tVar;
        int i16;
        boolean z6;
        Object objN;
        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl;
        boolean z7;
        Object objN2;
        SnapshotStateList snapshotStateList;
        boolean z8;
        Object objN3;
        t0 t0Var;
        int size;
        int i17;
        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl2;
        SnapshotStateList snapshotStateList2;
        int i18;
        boolean zChanged;
        Object objN4;
        Object objN5;
        int iHashCode;
        kotlin.jvm.functions.Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        int size2;
        int i19;
        Function2 function9;
        Iterator<T> it;
        int i20;
        Object objN6;
        Object objN7;
        i2<S> i2Var2 = i2Var;
        p008n1.m mVarA2 = mVar.A(511725103);
        if ((i7 & androidx.customview.widget.a.INVALID_ID) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.changed(i2Var2) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i21 = i7 & 1;
        if (i21 == 0) {
            if ((i6 & 48) == 0) {
                eVar3 = eVar;
                i8 |= mVarA2.changed(eVar3) ? 32 : 16;
            }
            i9 = i7 & 2;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    function3 = function1;
                    if (mVarA2.P(function3)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 4;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        eVarO = eVar2;
                        if (mVarA2.changed(eVarO)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 8;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            function5 = function2;
                            if (mVarA2.P(function5)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i8 |= i14;
                        }
                        if ((i7 & 16) != 0) {
                            if ((i6 & 196608) == 0) {
                                function6 = function4;
                                if (mVarA2.P(function6)) {
                                    i15 = 131072;
                                } else {
                                    i15 = 65536;
                                }
                                i8 |= i15;
                            }
                            if ((74899 & i8) != 74898) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (mVarA2.e(z5, i8 & 1)) {
                                if (i21 != 0) {
                                    eVar6 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar6 = eVar3;
                                }
                                if (i9 != 0) {
                                    objN7 = mVarA2.N();
                                    if (objN7 == p008n1.m.INSTANCE.a()) {
                                        objN7 = d.f2786l;
                                        mVarA2.G(objN7);
                                    }
                                    function7 = (Function1) objN7;
                                } else {
                                    function7 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = b2.e.INSTANCE.o();
                                }
                                if (i13 != 0) {
                                    objN6 = mVarA2.N();
                                    if (objN6 == p008n1.m.INSTANCE.a()) {
                                        objN6 = e.f2787l;
                                        mVarA2.G(objN6);
                                    }
                                    function5 = (Function1) objN6;
                                }
                                if (w.P()) {
                                    w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                                }
                                tVar = (t) mVarA2.l(g1.l());
                                i16 = i8 & 14;
                                if (i16 == 4) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                objN = mVarA2.N();
                                if (z6 || objN == p008n1.m.INSTANCE.a()) {
                                    objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                                    mVarA2.G(objN);
                                }
                                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                                if (i16 == 4) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                objN2 = mVarA2.N();
                                if (z7 || objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = j4.g(i2Var2.p());
                                    mVarA2.G(objN2);
                                }
                                snapshotStateList = (SnapshotStateList) objN2;
                                if (i16 == 4) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                objN3 = mVarA2.N();
                                if (z8 || objN3 == p008n1.m.INSTANCE.a()) {
                                    objN3 = androidx.collection.g1.c();
                                    mVarA2.G(objN3);
                                }
                                t0Var = (t0) objN3;
                                if (!snapshotStateList.contains(i2Var2.p())) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(i2Var2.p());
                                }
                                if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                                    if (snapshotStateList.size() == 1 || !Intrinsics.areEqual(snapshotStateList.get(0), i2Var2.p())) {
                                        snapshotStateList.clear();
                                        snapshotStateList.add(i2Var2.p());
                                    }
                                    if (t0Var.get_size() == 1 || t0Var.c(i2Var2.p())) {
                                        t0Var.k();
                                    }
                                    animatedContentTransitionScopeImpl.k(eVarO);
                                    animatedContentTransitionScopeImpl.l(tVar);
                                }
                                if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w()) && !snapshotStateList.contains(i2Var2.w())) {
                                    it = snapshotStateList.iterator();
                                    i20 = 0;
                                    while (true) {
                                        if (it.hasNext()) {
                                            i20 = -1;
                                            break;
                                        } else if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                            break;
                                        } else {
                                            i20++;
                                        }
                                    }
                                    if (i20 == -1) {
                                        snapshotStateList.add(i2Var2.w());
                                    } else {
                                        snapshotStateList.set(i20, i2Var2.w());
                                        Unit unit = Unit.INSTANCE;
                                    }
                                }
                                if (t0Var.c(i2Var2.w()) || !t0Var.c(i2Var2.p())) {
                                    mVarA2.s(1966468977);
                                    t0Var.k();
                                    size = snapshotStateList.size();
                                    i17 = 0;
                                    while (i17 < size) {
                                        int i22 = i17;
                                        T t5 = snapshotStateList.get(i22);
                                        SnapshotStateList snapshotStateList3 = snapshotStateList;
                                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl3 = animatedContentTransitionScopeImpl;
                                        t0Var.x(t5, v1.v.e(-23915175, true, new f(i2Var2, t5, function7, animatedContentTransitionScopeImpl3, snapshotStateList3, function6), mVarA2, 54));
                                        i17 = i22 + 1;
                                        i2Var2 = i2Var;
                                        function6 = function4;
                                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl3;
                                        size = size;
                                        snapshotStateList = snapshotStateList3;
                                    }
                                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                    snapshotStateList2 = snapshotStateList;
                                    i18 = 0;
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(1969054067);
                                    mVarA2.q();
                                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                    snapshotStateList2 = snapshotStateList;
                                    i18 = 0;
                                }
                                zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                                objN4 = mVarA2.N();
                                if (zChanged || objN4 == p008n1.m.INSTANCE.a()) {
                                    objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                    mVarA2.G(objN4);
                                }
                                androidx.compose.ui.e eVarThen = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                                objN5 = mVarA2.N();
                                if (objN5 == p008n1.m.INSTANCE.a()) {
                                    objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                    mVarA2.G(objN5);
                                }
                                androidx.compose.animation.b bVar = (androidx.compose.animation.b) objN5;
                                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                                i0 i0VarF = mVarA2.f();
                                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarThen);
                                z2.g.Companion aVar = z2.g.INSTANCE;
                                function0A = aVar.a();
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
                                z4.b(mVarA, bVar, aVar.e());
                                z4.b(mVarA, i0VarF, aVar.g());
                                function2B = aVar.b();
                                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                    mVarA.G(Integer.valueOf(iHashCode));
                                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                                }
                                z4.b(mVarA, eVarE, aVar.f());
                                mVarA2.s(-860173498);
                                size2 = snapshotStateList2.size();
                                for (i19 = i18; i19 < size2; i19++) {
                                    T t6 = snapshotStateList2.get(i19);
                                    mVarA2.R(-2026002954, function5.invoke(t6));
                                    function9 = (Function2) t0Var.e(t6);
                                    if (function9 == null) {
                                        mVarA2.s(1618454323);
                                        mVarA2.q();
                                    } else {
                                        mVarA2.s(-2026001778);
                                        function9.invoke(mVarA2, Integer.valueOf(i18));
                                        mVarA2.q();
                                        Unit unit2 = Unit.INSTANCE;
                                    }
                                    mVarA2.W();
                                }
                                mVarA2.q();
                                mVarA2.i();
                                if (w.P()) {
                                    w.X();
                                }
                                eVar4 = eVar6;
                            } else {
                                mVarA2.n();
                                eVar4 = eVar3;
                                function7 = function3;
                            }
                            eVar5 = eVarO;
                            function8 = function5;
                            w3VarC = mVarA2.C();
                            if (w3VarC != null) {
                                w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 196608;
                        function6 = function4;
                        if ((74899 & i8) != 74898) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA2.e(z5, i8 & 1)) {
                            if (i21 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar6 = eVar3;
                            }
                            if (i9 != 0) {
                                objN7 = mVarA2.N();
                                if (objN7 == p008n1.m.INSTANCE.a()) {
                                    objN7 = d.f2786l;
                                    mVarA2.G(objN7);
                                }
                                function7 = (Function1) objN7;
                            } else {
                                function7 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                            }
                            if (i13 != 0) {
                                objN6 = mVarA2.N();
                                if (objN6 == p008n1.m.INSTANCE.a()) {
                                    objN6 = e.f2787l;
                                    mVarA2.G(objN6);
                                }
                                function5 = (Function1) objN6;
                            }
                            if (w.P()) {
                                w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                            }
                            tVar = (t) mVarA2.l(g1.l());
                            i16 = i8 & 14;
                            if (i16 == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN = mVarA2.N();
                            if (z6) {
                                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                                mVarA2.G(objN);
                            } else {
                                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                                mVarA2.G(objN);
                            }
                            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                            if (i16 == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objN2 = mVarA2.N();
                            if (z7) {
                                objN2 = j4.g(i2Var2.p());
                                mVarA2.G(objN2);
                            } else {
                                objN2 = j4.g(i2Var2.p());
                                mVarA2.G(objN2);
                            }
                            snapshotStateList = (SnapshotStateList) objN2;
                            if (i16 == 4) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z8) {
                                objN3 = androidx.collection.g1.c();
                                mVarA2.G(objN3);
                            } else {
                                objN3 = androidx.collection.g1.c();
                                mVarA2.G(objN3);
                            }
                            t0Var = (t0) objN3;
                            if (!snapshotStateList.contains(i2Var2.p())) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                                if (snapshotStateList.size() == 1) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(i2Var2.p());
                                } else {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(i2Var2.p());
                                }
                                if (t0Var.get_size() == 1) {
                                    t0Var.k();
                                } else {
                                    t0Var.k();
                                }
                                animatedContentTransitionScopeImpl.k(eVarO);
                                animatedContentTransitionScopeImpl.l(tVar);
                            }
                            if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                                it = snapshotStateList.iterator();
                                i20 = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        i20 = -1;
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                            break;
                                            break;
                                        }
                                        i20++;
                                    }
                                }
                                if (i20 == -1) {
                                    snapshotStateList.add(i2Var2.w());
                                } else {
                                    snapshotStateList.set(i20, i2Var2.w());
                                    Unit unit3 = Unit.INSTANCE;
                                }
                            }
                            if (t0Var.c(i2Var2.w())) {
                                mVarA2.s(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i23 = i17;
                                    T t7 = snapshotStateList.get(i23);
                                    SnapshotStateList snapshotStateList4 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl4 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t7, v1.v.e(-23915175, true, new f(i2Var2, t7, function7, animatedContentTransitionScopeImpl4, snapshotStateList4, function6), mVarA2, 54));
                                    i17 = i23 + 1;
                                    i2Var2 = i2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl4;
                                    size = size;
                                    snapshotStateList = snapshotStateList4;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                mVarA2.q();
                            } else {
                                mVarA2.s(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i24 = i17;
                                    T t8 = snapshotStateList.get(i24);
                                    SnapshotStateList snapshotStateList5 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl5 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t8, v1.v.e(-23915175, true, new f(i2Var2, t8, function7, animatedContentTransitionScopeImpl5, snapshotStateList5, function6), mVarA2, 54));
                                    i17 = i24 + 1;
                                    i2Var2 = i2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl5;
                                    size = size;
                                    snapshotStateList = snapshotStateList5;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                mVarA2.q();
                            }
                            zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                            objN4 = mVarA2.N();
                            if (zChanged) {
                                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN4);
                            } else {
                                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN4);
                            }
                            androidx.compose.ui.e eVarThen2 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                            objN5 = mVarA2.N();
                            if (objN5 == p008n1.m.INSTANCE.a()) {
                                objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN5);
                            }
                            androidx.compose.animation.b bVar2 = (androidx.compose.animation.b) objN5;
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                            i0 i0VarF2 = mVarA2.f();
                            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarThen2);
                            z2.g.Companion aVar2 = z2.g.INSTANCE;
                            function0A = aVar2.a();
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
                            z4.b(mVarA, bVar2, aVar2.e());
                            z4.b(mVarA, i0VarF2, aVar2.g());
                            function2B = aVar2.b();
                            if (mVarA.getInserting()) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            } else {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE2, aVar2.f());
                            mVarA2.s(-860173498);
                            size2 = snapshotStateList2.size();
                            while (i19 < size2) {
                                T t9 = snapshotStateList2.get(i19);
                                mVarA2.R(-2026002954, function5.invoke(t9));
                                function9 = (Function2) t0Var.e(t9);
                                if (function9 == null) {
                                    mVarA2.s(1618454323);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(-2026001778);
                                    function9.invoke(mVarA2, Integer.valueOf(i18));
                                    mVarA2.q();
                                    Unit unit4 = Unit.INSTANCE;
                                }
                                mVarA2.W();
                            }
                            mVarA2.q();
                            mVarA2.i();
                            if (w.P()) {
                                w.X();
                            }
                            eVar4 = eVar6;
                        } else {
                            mVarA2.n();
                            eVar4 = eVar3;
                            function7 = function3;
                        }
                        eVar5 = eVarO;
                        function8 = function5;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 24576;
                    function5 = function2;
                    if ((i7 & 16) != 0) {
                        if ((i6 & 196608) == 0) {
                            function6 = function4;
                            if (mVarA2.P(function6)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((74899 & i8) != 74898) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA2.e(z5, i8 & 1)) {
                            if (i21 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar6 = eVar3;
                            }
                            if (i9 != 0) {
                                objN7 = mVarA2.N();
                                if (objN7 == p008n1.m.INSTANCE.a()) {
                                    objN7 = d.f2786l;
                                    mVarA2.G(objN7);
                                }
                                function7 = (Function1) objN7;
                            } else {
                                function7 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                            }
                            if (i13 != 0) {
                                objN6 = mVarA2.N();
                                if (objN6 == p008n1.m.INSTANCE.a()) {
                                    objN6 = e.f2787l;
                                    mVarA2.G(objN6);
                                }
                                function5 = (Function1) objN6;
                            }
                            if (w.P()) {
                                w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                            }
                            tVar = (t) mVarA2.l(g1.l());
                            i16 = i8 & 14;
                            if (i16 == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN = mVarA2.N();
                            if (z6) {
                                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                                mVarA2.G(objN);
                            } else {
                                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                                mVarA2.G(objN);
                            }
                            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                            if (i16 == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objN2 = mVarA2.N();
                            if (z7) {
                                objN2 = j4.g(i2Var2.p());
                                mVarA2.G(objN2);
                            } else {
                                objN2 = j4.g(i2Var2.p());
                                mVarA2.G(objN2);
                            }
                            snapshotStateList = (SnapshotStateList) objN2;
                            if (i16 == 4) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z8) {
                                objN3 = androidx.collection.g1.c();
                                mVarA2.G(objN3);
                            } else {
                                objN3 = androidx.collection.g1.c();
                                mVarA2.G(objN3);
                            }
                            t0Var = (t0) objN3;
                            if (!snapshotStateList.contains(i2Var2.p())) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                                if (snapshotStateList.size() == 1) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(i2Var2.p());
                                } else {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(i2Var2.p());
                                }
                                if (t0Var.get_size() == 1) {
                                    t0Var.k();
                                } else {
                                    t0Var.k();
                                }
                                animatedContentTransitionScopeImpl.k(eVarO);
                                animatedContentTransitionScopeImpl.l(tVar);
                            }
                            if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                                it = snapshotStateList.iterator();
                                i20 = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        i20 = -1;
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                            break;
                                            break;
                                        }
                                        i20++;
                                    }
                                }
                                if (i20 == -1) {
                                    snapshotStateList.add(i2Var2.w());
                                } else {
                                    snapshotStateList.set(i20, i2Var2.w());
                                    Unit unit5 = Unit.INSTANCE;
                                }
                            }
                            if (t0Var.c(i2Var2.w())) {
                                mVarA2.s(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i25 = i17;
                                    T t10 = snapshotStateList.get(i25);
                                    SnapshotStateList snapshotStateList6 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl6 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t10, v1.v.e(-23915175, true, new f(i2Var2, t10, function7, animatedContentTransitionScopeImpl6, snapshotStateList6, function6), mVarA2, 54));
                                    i17 = i25 + 1;
                                    i2Var2 = i2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl6;
                                    size = size;
                                    snapshotStateList = snapshotStateList6;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                mVarA2.q();
                            } else {
                                mVarA2.s(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i26 = i17;
                                    T t11 = snapshotStateList.get(i26);
                                    SnapshotStateList snapshotStateList7 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl7 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t11, v1.v.e(-23915175, true, new f(i2Var2, t11, function7, animatedContentTransitionScopeImpl7, snapshotStateList7, function6), mVarA2, 54));
                                    i17 = i26 + 1;
                                    i2Var2 = i2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl7;
                                    size = size;
                                    snapshotStateList = snapshotStateList7;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                mVarA2.q();
                            }
                            zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                            objN4 = mVarA2.N();
                            if (zChanged) {
                                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN4);
                            } else {
                                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN4);
                            }
                            androidx.compose.ui.e eVarThen3 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                            objN5 = mVarA2.N();
                            if (objN5 == p008n1.m.INSTANCE.a()) {
                                objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN5);
                            }
                            androidx.compose.animation.b bVar3 = (androidx.compose.animation.b) objN5;
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                            i0 i0VarF3 = mVarA2.f();
                            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarThen3);
                            z2.g.Companion aVar3 = z2.g.INSTANCE;
                            function0A = aVar3.a();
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
                            z4.b(mVarA, bVar3, aVar3.e());
                            z4.b(mVarA, i0VarF3, aVar3.g());
                            function2B = aVar3.b();
                            if (mVarA.getInserting()) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            } else {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE3, aVar3.f());
                            mVarA2.s(-860173498);
                            size2 = snapshotStateList2.size();
                            while (i19 < size2) {
                                T t12 = snapshotStateList2.get(i19);
                                mVarA2.R(-2026002954, function5.invoke(t12));
                                function9 = (Function2) t0Var.e(t12);
                                if (function9 == null) {
                                    mVarA2.s(1618454323);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(-2026001778);
                                    function9.invoke(mVarA2, Integer.valueOf(i18));
                                    mVarA2.q();
                                    Unit unit6 = Unit.INSTANCE;
                                }
                                mVarA2.W();
                            }
                            mVarA2.q();
                            mVarA2.i();
                            if (w.P()) {
                                w.X();
                            }
                            eVar4 = eVar6;
                        } else {
                            mVarA2.n();
                            eVar4 = eVar3;
                            function7 = function3;
                        }
                        eVar5 = eVarO;
                        function8 = function5;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function6 = function4;
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i21 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar6 = eVar3;
                        }
                        if (i9 != 0) {
                            objN7 = mVarA2.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = d.f2786l;
                                mVarA2.G(objN7);
                            }
                            function7 = (Function1) objN7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = e.f2787l;
                                mVarA2.G(objN6);
                            }
                            function5 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) mVarA2.l(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN = mVarA2.N();
                        if (z6) {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        } else {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z7) {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        } else {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        }
                        snapshotStateList = (SnapshotStateList) objN2;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z8) {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        } else {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        }
                        t0Var = (t0) objN3;
                        if (!snapshotStateList.contains(i2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(i2Var2.w());
                            } else {
                                snapshotStateList.set(i20, i2Var2.w());
                                Unit unit7 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(i2Var2.w())) {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i27 = i17;
                                T t13 = snapshotStateList.get(i27);
                                SnapshotStateList snapshotStateList8 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl8 = animatedContentTransitionScopeImpl;
                                t0Var.x(t13, v1.v.e(-23915175, true, new f(i2Var2, t13, function7, animatedContentTransitionScopeImpl8, snapshotStateList8, function6), mVarA2, 54));
                                i17 = i27 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl8;
                                size = size;
                                snapshotStateList = snapshotStateList8;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        } else {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i28 = i17;
                                T t14 = snapshotStateList.get(i28);
                                SnapshotStateList snapshotStateList9 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl9 = animatedContentTransitionScopeImpl;
                                t0Var.x(t14, v1.v.e(-23915175, true, new f(i2Var2, t14, function7, animatedContentTransitionScopeImpl9, snapshotStateList9, function6), mVarA2, 54));
                                i17 = i28 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl9;
                                size = size;
                                snapshotStateList = snapshotStateList9;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        }
                        zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                        objN4 = mVarA2.N();
                        if (zChanged) {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        } else {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        }
                        androidx.compose.ui.e eVarThen4 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                        objN5 = mVarA2.N();
                        if (objN5 == p008n1.m.INSTANCE.a()) {
                            objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN5);
                        }
                        androidx.compose.animation.b bVar4 = (androidx.compose.animation.b) objN5;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        i0 i0VarF4 = mVarA2.f();
                        androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarThen4);
                        z2.g.Companion aVar4 = z2.g.INSTANCE;
                        function0A = aVar4.a();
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
                        z4.b(mVarA, bVar4, aVar4.e());
                        z4.b(mVarA, i0VarF4, aVar4.g());
                        function2B = aVar4.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE4, aVar4.f());
                        mVarA2.s(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t15 = snapshotStateList2.get(i19);
                            mVarA2.R(-2026002954, function5.invoke(t15));
                            function9 = (Function2) t0Var.e(t15);
                            if (function9 == null) {
                                mVarA2.s(1618454323);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-2026001778);
                                function9.invoke(mVarA2, Integer.valueOf(i18));
                                mVarA2.q();
                                Unit unit8 = Unit.INSTANCE;
                            }
                            mVarA2.W();
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar4 = eVar6;
                    } else {
                        mVarA2.n();
                        eVar4 = eVar3;
                        function7 = function3;
                    }
                    eVar5 = eVarO;
                    function8 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                    }
                }
                i8 |= 3072;
                eVarO = eVar2;
                i13 = i7 & 8;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 16) != 0) {
                        if ((i6 & 196608) == 0) {
                            function6 = function4;
                            if (mVarA2.P(function6)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((74899 & i8) != 74898) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA2.e(z5, i8 & 1)) {
                            if (i21 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar6 = eVar3;
                            }
                            if (i9 != 0) {
                                objN7 = mVarA2.N();
                                if (objN7 == p008n1.m.INSTANCE.a()) {
                                    objN7 = d.f2786l;
                                    mVarA2.G(objN7);
                                }
                                function7 = (Function1) objN7;
                            } else {
                                function7 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                            }
                            if (i13 != 0) {
                                objN6 = mVarA2.N();
                                if (objN6 == p008n1.m.INSTANCE.a()) {
                                    objN6 = e.f2787l;
                                    mVarA2.G(objN6);
                                }
                                function5 = (Function1) objN6;
                            }
                            if (w.P()) {
                                w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                            }
                            tVar = (t) mVarA2.l(g1.l());
                            i16 = i8 & 14;
                            if (i16 == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN = mVarA2.N();
                            if (z6) {
                                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                                mVarA2.G(objN);
                            } else {
                                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                                mVarA2.G(objN);
                            }
                            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                            if (i16 == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objN2 = mVarA2.N();
                            if (z7) {
                                objN2 = j4.g(i2Var2.p());
                                mVarA2.G(objN2);
                            } else {
                                objN2 = j4.g(i2Var2.p());
                                mVarA2.G(objN2);
                            }
                            snapshotStateList = (SnapshotStateList) objN2;
                            if (i16 == 4) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z8) {
                                objN3 = androidx.collection.g1.c();
                                mVarA2.G(objN3);
                            } else {
                                objN3 = androidx.collection.g1.c();
                                mVarA2.G(objN3);
                            }
                            t0Var = (t0) objN3;
                            if (!snapshotStateList.contains(i2Var2.p())) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                                if (snapshotStateList.size() == 1) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(i2Var2.p());
                                } else {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(i2Var2.p());
                                }
                                if (t0Var.get_size() == 1) {
                                    t0Var.k();
                                } else {
                                    t0Var.k();
                                }
                                animatedContentTransitionScopeImpl.k(eVarO);
                                animatedContentTransitionScopeImpl.l(tVar);
                            }
                            if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                                it = snapshotStateList.iterator();
                                i20 = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        i20 = -1;
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                            break;
                                            break;
                                        }
                                        i20++;
                                    }
                                }
                                if (i20 == -1) {
                                    snapshotStateList.add(i2Var2.w());
                                } else {
                                    snapshotStateList.set(i20, i2Var2.w());
                                    Unit unit9 = Unit.INSTANCE;
                                }
                            }
                            if (t0Var.c(i2Var2.w())) {
                                mVarA2.s(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i29 = i17;
                                    T t16 = snapshotStateList.get(i29);
                                    SnapshotStateList snapshotStateList10 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl10 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t16, v1.v.e(-23915175, true, new f(i2Var2, t16, function7, animatedContentTransitionScopeImpl10, snapshotStateList10, function6), mVarA2, 54));
                                    i17 = i29 + 1;
                                    i2Var2 = i2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl10;
                                    size = size;
                                    snapshotStateList = snapshotStateList10;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                mVarA2.q();
                            } else {
                                mVarA2.s(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i210 = i17;
                                    T t17 = snapshotStateList.get(i210);
                                    SnapshotStateList snapshotStateList11 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t17, v1.v.e(-23915175, true, new f(i2Var2, t17, function7, animatedContentTransitionScopeImpl11, snapshotStateList11, function6), mVarA2, 54));
                                    i17 = i210 + 1;
                                    i2Var2 = i2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11;
                                    size = size;
                                    snapshotStateList = snapshotStateList11;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                mVarA2.q();
                            }
                            zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                            objN4 = mVarA2.N();
                            if (zChanged) {
                                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN4);
                            } else {
                                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN4);
                            }
                            androidx.compose.ui.e eVarThen5 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                            objN5 = mVarA2.N();
                            if (objN5 == p008n1.m.INSTANCE.a()) {
                                objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN5);
                            }
                            androidx.compose.animation.b bVar5 = (androidx.compose.animation.b) objN5;
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                            i0 i0VarF5 = mVarA2.f();
                            androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarThen5);
                            z2.g.Companion aVar5 = z2.g.INSTANCE;
                            function0A = aVar5.a();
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
                            z4.b(mVarA, bVar5, aVar5.e());
                            z4.b(mVarA, i0VarF5, aVar5.g());
                            function2B = aVar5.b();
                            if (mVarA.getInserting()) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            } else {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE5, aVar5.f());
                            mVarA2.s(-860173498);
                            size2 = snapshotStateList2.size();
                            while (i19 < size2) {
                                T t18 = snapshotStateList2.get(i19);
                                mVarA2.R(-2026002954, function5.invoke(t18));
                                function9 = (Function2) t0Var.e(t18);
                                if (function9 == null) {
                                    mVarA2.s(1618454323);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(-2026001778);
                                    function9.invoke(mVarA2, Integer.valueOf(i18));
                                    mVarA2.q();
                                    Unit unit10 = Unit.INSTANCE;
                                }
                                mVarA2.W();
                            }
                            mVarA2.q();
                            mVarA2.i();
                            if (w.P()) {
                                w.X();
                            }
                            eVar4 = eVar6;
                        } else {
                            mVarA2.n();
                            eVar4 = eVar3;
                            function7 = function3;
                        }
                        eVar5 = eVarO;
                        function8 = function5;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function6 = function4;
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i21 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar6 = eVar3;
                        }
                        if (i9 != 0) {
                            objN7 = mVarA2.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = d.f2786l;
                                mVarA2.G(objN7);
                            }
                            function7 = (Function1) objN7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = e.f2787l;
                                mVarA2.G(objN6);
                            }
                            function5 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) mVarA2.l(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN = mVarA2.N();
                        if (z6) {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        } else {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z7) {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        } else {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        }
                        snapshotStateList = (SnapshotStateList) objN2;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z8) {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        } else {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        }
                        t0Var = (t0) objN3;
                        if (!snapshotStateList.contains(i2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(i2Var2.w());
                            } else {
                                snapshotStateList.set(i20, i2Var2.w());
                                Unit unit11 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(i2Var2.w())) {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i211 = i17;
                                T t19 = snapshotStateList.get(i211);
                                SnapshotStateList snapshotStateList12 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl12 = animatedContentTransitionScopeImpl;
                                t0Var.x(t19, v1.v.e(-23915175, true, new f(i2Var2, t19, function7, animatedContentTransitionScopeImpl12, snapshotStateList12, function6), mVarA2, 54));
                                i17 = i211 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl12;
                                size = size;
                                snapshotStateList = snapshotStateList12;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        } else {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i212 = i17;
                                T t110 = snapshotStateList.get(i212);
                                SnapshotStateList snapshotStateList13 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl13 = animatedContentTransitionScopeImpl;
                                t0Var.x(t110, v1.v.e(-23915175, true, new f(i2Var2, t110, function7, animatedContentTransitionScopeImpl13, snapshotStateList13, function6), mVarA2, 54));
                                i17 = i212 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl13;
                                size = size;
                                snapshotStateList = snapshotStateList13;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        }
                        zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                        objN4 = mVarA2.N();
                        if (zChanged) {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        } else {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        }
                        androidx.compose.ui.e eVarThen6 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                        objN5 = mVarA2.N();
                        if (objN5 == p008n1.m.INSTANCE.a()) {
                            objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN5);
                        }
                        androidx.compose.animation.b bVar6 = (androidx.compose.animation.b) objN5;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        i0 i0VarF6 = mVarA2.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarThen6);
                        z2.g.Companion aVar6 = z2.g.INSTANCE;
                        function0A = aVar6.a();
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
                        z4.b(mVarA, bVar6, aVar6.e());
                        z4.b(mVarA, i0VarF6, aVar6.g());
                        function2B = aVar6.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE6, aVar6.f());
                        mVarA2.s(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t111 = snapshotStateList2.get(i19);
                            mVarA2.R(-2026002954, function5.invoke(t111));
                            function9 = (Function2) t0Var.e(t111);
                            if (function9 == null) {
                                mVarA2.s(1618454323);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-2026001778);
                                function9.invoke(mVarA2, Integer.valueOf(i18));
                                mVarA2.q();
                                Unit unit12 = Unit.INSTANCE;
                            }
                            mVarA2.W();
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar4 = eVar6;
                    } else {
                        mVarA2.n();
                        eVar4 = eVar3;
                        function7 = function3;
                    }
                    eVar5 = eVarO;
                    function8 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                function5 = function2;
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (mVarA2.P(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i21 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar6 = eVar3;
                        }
                        if (i9 != 0) {
                            objN7 = mVarA2.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = d.f2786l;
                                mVarA2.G(objN7);
                            }
                            function7 = (Function1) objN7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = e.f2787l;
                                mVarA2.G(objN6);
                            }
                            function5 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) mVarA2.l(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN = mVarA2.N();
                        if (z6) {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        } else {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z7) {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        } else {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        }
                        snapshotStateList = (SnapshotStateList) objN2;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z8) {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        } else {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        }
                        t0Var = (t0) objN3;
                        if (!snapshotStateList.contains(i2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(i2Var2.w());
                            } else {
                                snapshotStateList.set(i20, i2Var2.w());
                                Unit unit13 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(i2Var2.w())) {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i213 = i17;
                                T t112 = snapshotStateList.get(i213);
                                SnapshotStateList snapshotStateList14 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl14 = animatedContentTransitionScopeImpl;
                                t0Var.x(t112, v1.v.e(-23915175, true, new f(i2Var2, t112, function7, animatedContentTransitionScopeImpl14, snapshotStateList14, function6), mVarA2, 54));
                                i17 = i213 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl14;
                                size = size;
                                snapshotStateList = snapshotStateList14;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        } else {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i214 = i17;
                                T t113 = snapshotStateList.get(i214);
                                SnapshotStateList snapshotStateList15 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl15 = animatedContentTransitionScopeImpl;
                                t0Var.x(t113, v1.v.e(-23915175, true, new f(i2Var2, t113, function7, animatedContentTransitionScopeImpl15, snapshotStateList15, function6), mVarA2, 54));
                                i17 = i214 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl15;
                                size = size;
                                snapshotStateList = snapshotStateList15;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        }
                        zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                        objN4 = mVarA2.N();
                        if (zChanged) {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        } else {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        }
                        androidx.compose.ui.e eVarThen7 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                        objN5 = mVarA2.N();
                        if (objN5 == p008n1.m.INSTANCE.a()) {
                            objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN5);
                        }
                        androidx.compose.animation.b bVar7 = (androidx.compose.animation.b) objN5;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        i0 i0VarF7 = mVarA2.f();
                        androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarThen7);
                        z2.g.Companion aVar7 = z2.g.INSTANCE;
                        function0A = aVar7.a();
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
                        z4.b(mVarA, bVar7, aVar7.e());
                        z4.b(mVarA, i0VarF7, aVar7.g());
                        function2B = aVar7.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE7, aVar7.f());
                        mVarA2.s(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t114 = snapshotStateList2.get(i19);
                            mVarA2.R(-2026002954, function5.invoke(t114));
                            function9 = (Function2) t0Var.e(t114);
                            if (function9 == null) {
                                mVarA2.s(1618454323);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-2026001778);
                                function9.invoke(mVarA2, Integer.valueOf(i18));
                                mVarA2.q();
                                Unit unit14 = Unit.INSTANCE;
                            }
                            mVarA2.W();
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar4 = eVar6;
                    } else {
                        mVarA2.n();
                        eVar4 = eVar3;
                        function7 = function3;
                    }
                    eVar5 = eVarO;
                    function8 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i21 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar6 = eVar3;
                    }
                    if (i9 != 0) {
                        objN7 = mVarA2.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = d.f2786l;
                            mVarA2.G(objN7);
                        }
                        function7 = (Function1) objN7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = e.f2787l;
                            mVarA2.G(objN6);
                        }
                        function5 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) mVarA2.l(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN = mVarA2.N();
                    if (z6) {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    } else {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z7) {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    } else {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    }
                    snapshotStateList = (SnapshotStateList) objN2;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z8) {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    } else {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    }
                    t0Var = (t0) objN3;
                    if (!snapshotStateList.contains(i2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(i2Var2.w());
                        } else {
                            snapshotStateList.set(i20, i2Var2.w());
                            Unit unit15 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(i2Var2.w())) {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i215 = i17;
                            T t115 = snapshotStateList.get(i215);
                            SnapshotStateList snapshotStateList16 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl16 = animatedContentTransitionScopeImpl;
                            t0Var.x(t115, v1.v.e(-23915175, true, new f(i2Var2, t115, function7, animatedContentTransitionScopeImpl16, snapshotStateList16, function6), mVarA2, 54));
                            i17 = i215 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl16;
                            size = size;
                            snapshotStateList = snapshotStateList16;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    } else {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i216 = i17;
                            T t116 = snapshotStateList.get(i216);
                            SnapshotStateList snapshotStateList17 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl17 = animatedContentTransitionScopeImpl;
                            t0Var.x(t116, v1.v.e(-23915175, true, new f(i2Var2, t116, function7, animatedContentTransitionScopeImpl17, snapshotStateList17, function6), mVarA2, 54));
                            i17 = i216 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl17;
                            size = size;
                            snapshotStateList = snapshotStateList17;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    }
                    zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                    objN4 = mVarA2.N();
                    if (zChanged) {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    } else {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarThen8 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                    objN5 = mVarA2.N();
                    if (objN5 == p008n1.m.INSTANCE.a()) {
                        objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN5);
                    }
                    androidx.compose.animation.b bVar8 = (androidx.compose.animation.b) objN5;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    i0 i0VarF8 = mVarA2.f();
                    androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarThen8);
                    z2.g.Companion aVar8 = z2.g.INSTANCE;
                    function0A = aVar8.a();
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
                    z4.b(mVarA, bVar8, aVar8.e());
                    z4.b(mVarA, i0VarF8, aVar8.g());
                    function2B = aVar8.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE8, aVar8.f());
                    mVarA2.s(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t117 = snapshotStateList2.get(i19);
                        mVarA2.R(-2026002954, function5.invoke(t117));
                        function9 = (Function2) t0Var.e(t117);
                        if (function9 == null) {
                            mVarA2.s(1618454323);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-2026001778);
                            function9.invoke(mVarA2, Integer.valueOf(i18));
                            mVarA2.q();
                            Unit unit16 = Unit.INSTANCE;
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar4 = eVar6;
                } else {
                    mVarA2.n();
                    eVar4 = eVar3;
                    function7 = function3;
                }
                eVar5 = eVarO;
                function8 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                }
            }
            i8 |= 384;
            function3 = function1;
            i11 = i7 & 4;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    eVarO = eVar2;
                    if (mVarA2.changed(eVarO)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 8;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 16) != 0) {
                        if ((i6 & 196608) == 0) {
                            function6 = function4;
                            if (mVarA2.P(function6)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((74899 & i8) != 74898) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA2.e(z5, i8 & 1)) {
                            if (i21 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar6 = eVar3;
                            }
                            if (i9 != 0) {
                                objN7 = mVarA2.N();
                                if (objN7 == p008n1.m.INSTANCE.a()) {
                                    objN7 = d.f2786l;
                                    mVarA2.G(objN7);
                                }
                                function7 = (Function1) objN7;
                            } else {
                                function7 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                            }
                            if (i13 != 0) {
                                objN6 = mVarA2.N();
                                if (objN6 == p008n1.m.INSTANCE.a()) {
                                    objN6 = e.f2787l;
                                    mVarA2.G(objN6);
                                }
                                function5 = (Function1) objN6;
                            }
                            if (w.P()) {
                                w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                            }
                            tVar = (t) mVarA2.l(g1.l());
                            i16 = i8 & 14;
                            if (i16 == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN = mVarA2.N();
                            if (z6) {
                                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                                mVarA2.G(objN);
                            } else {
                                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                                mVarA2.G(objN);
                            }
                            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                            if (i16 == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objN2 = mVarA2.N();
                            if (z7) {
                                objN2 = j4.g(i2Var2.p());
                                mVarA2.G(objN2);
                            } else {
                                objN2 = j4.g(i2Var2.p());
                                mVarA2.G(objN2);
                            }
                            snapshotStateList = (SnapshotStateList) objN2;
                            if (i16 == 4) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z8) {
                                objN3 = androidx.collection.g1.c();
                                mVarA2.G(objN3);
                            } else {
                                objN3 = androidx.collection.g1.c();
                                mVarA2.G(objN3);
                            }
                            t0Var = (t0) objN3;
                            if (!snapshotStateList.contains(i2Var2.p())) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                                if (snapshotStateList.size() == 1) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(i2Var2.p());
                                } else {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(i2Var2.p());
                                }
                                if (t0Var.get_size() == 1) {
                                    t0Var.k();
                                } else {
                                    t0Var.k();
                                }
                                animatedContentTransitionScopeImpl.k(eVarO);
                                animatedContentTransitionScopeImpl.l(tVar);
                            }
                            if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                                it = snapshotStateList.iterator();
                                i20 = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        i20 = -1;
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                            break;
                                            break;
                                        }
                                        i20++;
                                    }
                                }
                                if (i20 == -1) {
                                    snapshotStateList.add(i2Var2.w());
                                } else {
                                    snapshotStateList.set(i20, i2Var2.w());
                                    Unit unit17 = Unit.INSTANCE;
                                }
                            }
                            if (t0Var.c(i2Var2.w())) {
                                mVarA2.s(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i217 = i17;
                                    T t118 = snapshotStateList.get(i217);
                                    SnapshotStateList snapshotStateList18 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl18 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t118, v1.v.e(-23915175, true, new f(i2Var2, t118, function7, animatedContentTransitionScopeImpl18, snapshotStateList18, function6), mVarA2, 54));
                                    i17 = i217 + 1;
                                    i2Var2 = i2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl18;
                                    size = size;
                                    snapshotStateList = snapshotStateList18;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                mVarA2.q();
                            } else {
                                mVarA2.s(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i218 = i17;
                                    T t119 = snapshotStateList.get(i218);
                                    SnapshotStateList snapshotStateList19 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl19 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t119, v1.v.e(-23915175, true, new f(i2Var2, t119, function7, animatedContentTransitionScopeImpl19, snapshotStateList19, function6), mVarA2, 54));
                                    i17 = i218 + 1;
                                    i2Var2 = i2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl19;
                                    size = size;
                                    snapshotStateList = snapshotStateList19;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                mVarA2.q();
                            }
                            zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                            objN4 = mVarA2.N();
                            if (zChanged) {
                                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN4);
                            } else {
                                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN4);
                            }
                            androidx.compose.ui.e eVarThen9 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                            objN5 = mVarA2.N();
                            if (objN5 == p008n1.m.INSTANCE.a()) {
                                objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN5);
                            }
                            androidx.compose.animation.b bVar9 = (androidx.compose.animation.b) objN5;
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                            i0 i0VarF9 = mVarA2.f();
                            androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA2, eVarThen9);
                            z2.g.Companion aVar9 = z2.g.INSTANCE;
                            function0A = aVar9.a();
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
                            z4.b(mVarA, bVar9, aVar9.e());
                            z4.b(mVarA, i0VarF9, aVar9.g());
                            function2B = aVar9.b();
                            if (mVarA.getInserting()) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            } else {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE9, aVar9.f());
                            mVarA2.s(-860173498);
                            size2 = snapshotStateList2.size();
                            while (i19 < size2) {
                                T t1110 = snapshotStateList2.get(i19);
                                mVarA2.R(-2026002954, function5.invoke(t1110));
                                function9 = (Function2) t0Var.e(t1110);
                                if (function9 == null) {
                                    mVarA2.s(1618454323);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(-2026001778);
                                    function9.invoke(mVarA2, Integer.valueOf(i18));
                                    mVarA2.q();
                                    Unit unit18 = Unit.INSTANCE;
                                }
                                mVarA2.W();
                            }
                            mVarA2.q();
                            mVarA2.i();
                            if (w.P()) {
                                w.X();
                            }
                            eVar4 = eVar6;
                        } else {
                            mVarA2.n();
                            eVar4 = eVar3;
                            function7 = function3;
                        }
                        eVar5 = eVarO;
                        function8 = function5;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function6 = function4;
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i21 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar6 = eVar3;
                        }
                        if (i9 != 0) {
                            objN7 = mVarA2.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = d.f2786l;
                                mVarA2.G(objN7);
                            }
                            function7 = (Function1) objN7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = e.f2787l;
                                mVarA2.G(objN6);
                            }
                            function5 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) mVarA2.l(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN = mVarA2.N();
                        if (z6) {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        } else {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z7) {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        } else {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        }
                        snapshotStateList = (SnapshotStateList) objN2;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z8) {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        } else {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        }
                        t0Var = (t0) objN3;
                        if (!snapshotStateList.contains(i2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(i2Var2.w());
                            } else {
                                snapshotStateList.set(i20, i2Var2.w());
                                Unit unit19 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(i2Var2.w())) {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i219 = i17;
                                T t1111 = snapshotStateList.get(i219);
                                SnapshotStateList snapshotStateList110 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl110 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1111, v1.v.e(-23915175, true, new f(i2Var2, t1111, function7, animatedContentTransitionScopeImpl110, snapshotStateList110, function6), mVarA2, 54));
                                i17 = i219 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl110;
                                size = size;
                                snapshotStateList = snapshotStateList110;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        } else {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2110 = i17;
                                T t1112 = snapshotStateList.get(i2110);
                                SnapshotStateList snapshotStateList111 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1112, v1.v.e(-23915175, true, new f(i2Var2, t1112, function7, animatedContentTransitionScopeImpl111, snapshotStateList111, function6), mVarA2, 54));
                                i17 = i2110 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111;
                                size = size;
                                snapshotStateList = snapshotStateList111;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        }
                        zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                        objN4 = mVarA2.N();
                        if (zChanged) {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        } else {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        }
                        androidx.compose.ui.e eVarThen10 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                        objN5 = mVarA2.N();
                        if (objN5 == p008n1.m.INSTANCE.a()) {
                            objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN5);
                        }
                        androidx.compose.animation.b bVar10 = (androidx.compose.animation.b) objN5;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        i0 i0VarF10 = mVarA2.f();
                        androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA2, eVarThen10);
                        z2.g.Companion aVar10 = z2.g.INSTANCE;
                        function0A = aVar10.a();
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
                        z4.b(mVarA, bVar10, aVar10.e());
                        z4.b(mVarA, i0VarF10, aVar10.g());
                        function2B = aVar10.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE10, aVar10.f());
                        mVarA2.s(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t1113 = snapshotStateList2.get(i19);
                            mVarA2.R(-2026002954, function5.invoke(t1113));
                            function9 = (Function2) t0Var.e(t1113);
                            if (function9 == null) {
                                mVarA2.s(1618454323);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-2026001778);
                                function9.invoke(mVarA2, Integer.valueOf(i18));
                                mVarA2.q();
                                Unit unit110 = Unit.INSTANCE;
                            }
                            mVarA2.W();
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar4 = eVar6;
                    } else {
                        mVarA2.n();
                        eVar4 = eVar3;
                        function7 = function3;
                    }
                    eVar5 = eVarO;
                    function8 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                function5 = function2;
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (mVarA2.P(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i21 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar6 = eVar3;
                        }
                        if (i9 != 0) {
                            objN7 = mVarA2.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = d.f2786l;
                                mVarA2.G(objN7);
                            }
                            function7 = (Function1) objN7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = e.f2787l;
                                mVarA2.G(objN6);
                            }
                            function5 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) mVarA2.l(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN = mVarA2.N();
                        if (z6) {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        } else {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z7) {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        } else {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        }
                        snapshotStateList = (SnapshotStateList) objN2;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z8) {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        } else {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        }
                        t0Var = (t0) objN3;
                        if (!snapshotStateList.contains(i2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(i2Var2.w());
                            } else {
                                snapshotStateList.set(i20, i2Var2.w());
                                Unit unit111 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(i2Var2.w())) {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2111 = i17;
                                T t1114 = snapshotStateList.get(i2111);
                                SnapshotStateList snapshotStateList112 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl112 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1114, v1.v.e(-23915175, true, new f(i2Var2, t1114, function7, animatedContentTransitionScopeImpl112, snapshotStateList112, function6), mVarA2, 54));
                                i17 = i2111 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl112;
                                size = size;
                                snapshotStateList = snapshotStateList112;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        } else {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2112 = i17;
                                T t1115 = snapshotStateList.get(i2112);
                                SnapshotStateList snapshotStateList113 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl113 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1115, v1.v.e(-23915175, true, new f(i2Var2, t1115, function7, animatedContentTransitionScopeImpl113, snapshotStateList113, function6), mVarA2, 54));
                                i17 = i2112 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl113;
                                size = size;
                                snapshotStateList = snapshotStateList113;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        }
                        zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                        objN4 = mVarA2.N();
                        if (zChanged) {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        } else {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        }
                        androidx.compose.ui.e eVarThen11 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                        objN5 = mVarA2.N();
                        if (objN5 == p008n1.m.INSTANCE.a()) {
                            objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN5);
                        }
                        androidx.compose.animation.b bVar11 = (androidx.compose.animation.b) objN5;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        i0 i0VarF11 = mVarA2.f();
                        androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA2, eVarThen11);
                        z2.g.Companion aVar11 = z2.g.INSTANCE;
                        function0A = aVar11.a();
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
                        z4.b(mVarA, bVar11, aVar11.e());
                        z4.b(mVarA, i0VarF11, aVar11.g());
                        function2B = aVar11.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE11, aVar11.f());
                        mVarA2.s(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t1116 = snapshotStateList2.get(i19);
                            mVarA2.R(-2026002954, function5.invoke(t1116));
                            function9 = (Function2) t0Var.e(t1116);
                            if (function9 == null) {
                                mVarA2.s(1618454323);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-2026001778);
                                function9.invoke(mVarA2, Integer.valueOf(i18));
                                mVarA2.q();
                                Unit unit112 = Unit.INSTANCE;
                            }
                            mVarA2.W();
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar4 = eVar6;
                    } else {
                        mVarA2.n();
                        eVar4 = eVar3;
                        function7 = function3;
                    }
                    eVar5 = eVarO;
                    function8 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i21 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar6 = eVar3;
                    }
                    if (i9 != 0) {
                        objN7 = mVarA2.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = d.f2786l;
                            mVarA2.G(objN7);
                        }
                        function7 = (Function1) objN7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = e.f2787l;
                            mVarA2.G(objN6);
                        }
                        function5 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) mVarA2.l(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN = mVarA2.N();
                    if (z6) {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    } else {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z7) {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    } else {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    }
                    snapshotStateList = (SnapshotStateList) objN2;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z8) {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    } else {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    }
                    t0Var = (t0) objN3;
                    if (!snapshotStateList.contains(i2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(i2Var2.w());
                        } else {
                            snapshotStateList.set(i20, i2Var2.w());
                            Unit unit113 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(i2Var2.w())) {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2113 = i17;
                            T t1117 = snapshotStateList.get(i2113);
                            SnapshotStateList snapshotStateList114 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl114 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1117, v1.v.e(-23915175, true, new f(i2Var2, t1117, function7, animatedContentTransitionScopeImpl114, snapshotStateList114, function6), mVarA2, 54));
                            i17 = i2113 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl114;
                            size = size;
                            snapshotStateList = snapshotStateList114;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    } else {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2114 = i17;
                            T t1118 = snapshotStateList.get(i2114);
                            SnapshotStateList snapshotStateList115 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl115 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1118, v1.v.e(-23915175, true, new f(i2Var2, t1118, function7, animatedContentTransitionScopeImpl115, snapshotStateList115, function6), mVarA2, 54));
                            i17 = i2114 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl115;
                            size = size;
                            snapshotStateList = snapshotStateList115;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    }
                    zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                    objN4 = mVarA2.N();
                    if (zChanged) {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    } else {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarThen12 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                    objN5 = mVarA2.N();
                    if (objN5 == p008n1.m.INSTANCE.a()) {
                        objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN5);
                    }
                    androidx.compose.animation.b bVar12 = (androidx.compose.animation.b) objN5;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    i0 i0VarF12 = mVarA2.f();
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA2, eVarThen12);
                    z2.g.Companion aVar12 = z2.g.INSTANCE;
                    function0A = aVar12.a();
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
                    z4.b(mVarA, bVar12, aVar12.e());
                    z4.b(mVarA, i0VarF12, aVar12.g());
                    function2B = aVar12.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE12, aVar12.f());
                    mVarA2.s(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t1119 = snapshotStateList2.get(i19);
                        mVarA2.R(-2026002954, function5.invoke(t1119));
                        function9 = (Function2) t0Var.e(t1119);
                        if (function9 == null) {
                            mVarA2.s(1618454323);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-2026001778);
                            function9.invoke(mVarA2, Integer.valueOf(i18));
                            mVarA2.q();
                            Unit unit114 = Unit.INSTANCE;
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar4 = eVar6;
                } else {
                    mVarA2.n();
                    eVar4 = eVar3;
                    function7 = function3;
                }
                eVar5 = eVarO;
                function8 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                }
            }
            i8 |= 3072;
            eVarO = eVar2;
            i13 = i7 & 8;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function5 = function2;
                    if (mVarA2.P(function5)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (mVarA2.P(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i21 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar6 = eVar3;
                        }
                        if (i9 != 0) {
                            objN7 = mVarA2.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = d.f2786l;
                                mVarA2.G(objN7);
                            }
                            function7 = (Function1) objN7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = e.f2787l;
                                mVarA2.G(objN6);
                            }
                            function5 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) mVarA2.l(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN = mVarA2.N();
                        if (z6) {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        } else {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z7) {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        } else {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        }
                        snapshotStateList = (SnapshotStateList) objN2;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z8) {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        } else {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        }
                        t0Var = (t0) objN3;
                        if (!snapshotStateList.contains(i2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(i2Var2.w());
                            } else {
                                snapshotStateList.set(i20, i2Var2.w());
                                Unit unit115 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(i2Var2.w())) {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2115 = i17;
                                T t11110 = snapshotStateList.get(i2115);
                                SnapshotStateList snapshotStateList116 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl116 = animatedContentTransitionScopeImpl;
                                t0Var.x(t11110, v1.v.e(-23915175, true, new f(i2Var2, t11110, function7, animatedContentTransitionScopeImpl116, snapshotStateList116, function6), mVarA2, 54));
                                i17 = i2115 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl116;
                                size = size;
                                snapshotStateList = snapshotStateList116;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        } else {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2116 = i17;
                                T t11111 = snapshotStateList.get(i2116);
                                SnapshotStateList snapshotStateList117 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl117 = animatedContentTransitionScopeImpl;
                                t0Var.x(t11111, v1.v.e(-23915175, true, new f(i2Var2, t11111, function7, animatedContentTransitionScopeImpl117, snapshotStateList117, function6), mVarA2, 54));
                                i17 = i2116 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl117;
                                size = size;
                                snapshotStateList = snapshotStateList117;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        }
                        zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                        objN4 = mVarA2.N();
                        if (zChanged) {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        } else {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        }
                        androidx.compose.ui.e eVarThen13 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                        objN5 = mVarA2.N();
                        if (objN5 == p008n1.m.INSTANCE.a()) {
                            objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN5);
                        }
                        androidx.compose.animation.b bVar13 = (androidx.compose.animation.b) objN5;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        i0 i0VarF13 = mVarA2.f();
                        androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA2, eVarThen13);
                        z2.g.Companion aVar13 = z2.g.INSTANCE;
                        function0A = aVar13.a();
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
                        z4.b(mVarA, bVar13, aVar13.e());
                        z4.b(mVarA, i0VarF13, aVar13.g());
                        function2B = aVar13.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE13, aVar13.f());
                        mVarA2.s(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t11112 = snapshotStateList2.get(i19);
                            mVarA2.R(-2026002954, function5.invoke(t11112));
                            function9 = (Function2) t0Var.e(t11112);
                            if (function9 == null) {
                                mVarA2.s(1618454323);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-2026001778);
                                function9.invoke(mVarA2, Integer.valueOf(i18));
                                mVarA2.q();
                                Unit unit116 = Unit.INSTANCE;
                            }
                            mVarA2.W();
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar4 = eVar6;
                    } else {
                        mVarA2.n();
                        eVar4 = eVar3;
                        function7 = function3;
                    }
                    eVar5 = eVarO;
                    function8 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i21 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar6 = eVar3;
                    }
                    if (i9 != 0) {
                        objN7 = mVarA2.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = d.f2786l;
                            mVarA2.G(objN7);
                        }
                        function7 = (Function1) objN7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = e.f2787l;
                            mVarA2.G(objN6);
                        }
                        function5 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) mVarA2.l(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN = mVarA2.N();
                    if (z6) {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    } else {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z7) {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    } else {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    }
                    snapshotStateList = (SnapshotStateList) objN2;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z8) {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    } else {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    }
                    t0Var = (t0) objN3;
                    if (!snapshotStateList.contains(i2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(i2Var2.w());
                        } else {
                            snapshotStateList.set(i20, i2Var2.w());
                            Unit unit117 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(i2Var2.w())) {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2117 = i17;
                            T t11113 = snapshotStateList.get(i2117);
                            SnapshotStateList snapshotStateList118 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl118 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11113, v1.v.e(-23915175, true, new f(i2Var2, t11113, function7, animatedContentTransitionScopeImpl118, snapshotStateList118, function6), mVarA2, 54));
                            i17 = i2117 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl118;
                            size = size;
                            snapshotStateList = snapshotStateList118;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    } else {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2118 = i17;
                            T t11114 = snapshotStateList.get(i2118);
                            SnapshotStateList snapshotStateList119 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl119 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11114, v1.v.e(-23915175, true, new f(i2Var2, t11114, function7, animatedContentTransitionScopeImpl119, snapshotStateList119, function6), mVarA2, 54));
                            i17 = i2118 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl119;
                            size = size;
                            snapshotStateList = snapshotStateList119;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    }
                    zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                    objN4 = mVarA2.N();
                    if (zChanged) {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    } else {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarThen14 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                    objN5 = mVarA2.N();
                    if (objN5 == p008n1.m.INSTANCE.a()) {
                        objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN5);
                    }
                    androidx.compose.animation.b bVar14 = (androidx.compose.animation.b) objN5;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    i0 i0VarF14 = mVarA2.f();
                    androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA2, eVarThen14);
                    z2.g.Companion aVar14 = z2.g.INSTANCE;
                    function0A = aVar14.a();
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
                    z4.b(mVarA, bVar14, aVar14.e());
                    z4.b(mVarA, i0VarF14, aVar14.g());
                    function2B = aVar14.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE14, aVar14.f());
                    mVarA2.s(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t11115 = snapshotStateList2.get(i19);
                        mVarA2.R(-2026002954, function5.invoke(t11115));
                        function9 = (Function2) t0Var.e(t11115);
                        if (function9 == null) {
                            mVarA2.s(1618454323);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-2026001778);
                            function9.invoke(mVarA2, Integer.valueOf(i18));
                            mVarA2.q();
                            Unit unit118 = Unit.INSTANCE;
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar4 = eVar6;
                } else {
                    mVarA2.n();
                    eVar4 = eVar3;
                    function7 = function3;
                }
                eVar5 = eVarO;
                function8 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            function5 = function2;
            if ((i7 & 16) != 0) {
                if ((i6 & 196608) == 0) {
                    function6 = function4;
                    if (mVarA2.P(function6)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i21 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar6 = eVar3;
                    }
                    if (i9 != 0) {
                        objN7 = mVarA2.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = d.f2786l;
                            mVarA2.G(objN7);
                        }
                        function7 = (Function1) objN7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = e.f2787l;
                            mVarA2.G(objN6);
                        }
                        function5 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) mVarA2.l(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN = mVarA2.N();
                    if (z6) {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    } else {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z7) {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    } else {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    }
                    snapshotStateList = (SnapshotStateList) objN2;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z8) {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    } else {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    }
                    t0Var = (t0) objN3;
                    if (!snapshotStateList.contains(i2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(i2Var2.w());
                        } else {
                            snapshotStateList.set(i20, i2Var2.w());
                            Unit unit119 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(i2Var2.w())) {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2119 = i17;
                            T t11116 = snapshotStateList.get(i2119);
                            SnapshotStateList snapshotStateList1110 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1110 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11116, v1.v.e(-23915175, true, new f(i2Var2, t11116, function7, animatedContentTransitionScopeImpl1110, snapshotStateList1110, function6), mVarA2, 54));
                            i17 = i2119 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1110;
                            size = size;
                            snapshotStateList = snapshotStateList1110;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    } else {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i21110 = i17;
                            T t11117 = snapshotStateList.get(i21110);
                            SnapshotStateList snapshotStateList1111 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11117, v1.v.e(-23915175, true, new f(i2Var2, t11117, function7, animatedContentTransitionScopeImpl1111, snapshotStateList1111, function6), mVarA2, 54));
                            i17 = i21110 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111;
                            size = size;
                            snapshotStateList = snapshotStateList1111;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    }
                    zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                    objN4 = mVarA2.N();
                    if (zChanged) {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    } else {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarThen15 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                    objN5 = mVarA2.N();
                    if (objN5 == p008n1.m.INSTANCE.a()) {
                        objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN5);
                    }
                    androidx.compose.animation.b bVar15 = (androidx.compose.animation.b) objN5;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    i0 i0VarF15 = mVarA2.f();
                    androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA2, eVarThen15);
                    z2.g.Companion aVar15 = z2.g.INSTANCE;
                    function0A = aVar15.a();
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
                    z4.b(mVarA, bVar15, aVar15.e());
                    z4.b(mVarA, i0VarF15, aVar15.g());
                    function2B = aVar15.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE15, aVar15.f());
                    mVarA2.s(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t11118 = snapshotStateList2.get(i19);
                        mVarA2.R(-2026002954, function5.invoke(t11118));
                        function9 = (Function2) t0Var.e(t11118);
                        if (function9 == null) {
                            mVarA2.s(1618454323);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-2026001778);
                            function9.invoke(mVarA2, Integer.valueOf(i18));
                            mVarA2.q();
                            Unit unit1110 = Unit.INSTANCE;
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar4 = eVar6;
                } else {
                    mVarA2.n();
                    eVar4 = eVar3;
                    function7 = function3;
                }
                eVar5 = eVarO;
                function8 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function6 = function4;
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i21 != 0) {
                    eVar6 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar6 = eVar3;
                }
                if (i9 != 0) {
                    objN7 = mVarA2.N();
                    if (objN7 == p008n1.m.INSTANCE.a()) {
                        objN7 = d.f2786l;
                        mVarA2.G(objN7);
                    }
                    function7 = (Function1) objN7;
                } else {
                    function7 = function3;
                }
                if (i11 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                }
                if (i13 != 0) {
                    objN6 = mVarA2.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = e.f2787l;
                        mVarA2.G(objN6);
                    }
                    function5 = (Function1) objN6;
                }
                if (w.P()) {
                    w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                }
                tVar = (t) mVarA2.l(g1.l());
                i16 = i8 & 14;
                if (i16 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objN = mVarA2.N();
                if (z6) {
                    objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                    mVarA2.G(objN);
                } else {
                    objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                    mVarA2.G(objN);
                }
                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                if (i16 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objN2 = mVarA2.N();
                if (z7) {
                    objN2 = j4.g(i2Var2.p());
                    mVarA2.G(objN2);
                } else {
                    objN2 = j4.g(i2Var2.p());
                    mVarA2.G(objN2);
                }
                snapshotStateList = (SnapshotStateList) objN2;
                if (i16 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objN3 = mVarA2.N();
                if (z8) {
                    objN3 = androidx.collection.g1.c();
                    mVarA2.G(objN3);
                } else {
                    objN3 = androidx.collection.g1.c();
                    mVarA2.G(objN3);
                }
                t0Var = (t0) objN3;
                if (!snapshotStateList.contains(i2Var2.p())) {
                    snapshotStateList.clear();
                    snapshotStateList.add(i2Var2.p());
                }
                if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                    if (snapshotStateList.size() == 1) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    } else {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (t0Var.get_size() == 1) {
                        t0Var.k();
                    } else {
                        t0Var.k();
                    }
                    animatedContentTransitionScopeImpl.k(eVarO);
                    animatedContentTransitionScopeImpl.l(tVar);
                }
                if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                    it = snapshotStateList.iterator();
                    i20 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        snapshotStateList.add(i2Var2.w());
                    } else {
                        snapshotStateList.set(i20, i2Var2.w());
                        Unit unit1111 = Unit.INSTANCE;
                    }
                }
                if (t0Var.c(i2Var2.w())) {
                    mVarA2.s(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i21111 = i17;
                        T t11119 = snapshotStateList.get(i21111);
                        SnapshotStateList snapshotStateList1112 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1112 = animatedContentTransitionScopeImpl;
                        t0Var.x(t11119, v1.v.e(-23915175, true, new f(i2Var2, t11119, function7, animatedContentTransitionScopeImpl1112, snapshotStateList1112, function6), mVarA2, 54));
                        i17 = i21111 + 1;
                        i2Var2 = i2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1112;
                        size = size;
                        snapshotStateList = snapshotStateList1112;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    mVarA2.q();
                } else {
                    mVarA2.s(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i21112 = i17;
                        T t111110 = snapshotStateList.get(i21112);
                        SnapshotStateList snapshotStateList1113 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1113 = animatedContentTransitionScopeImpl;
                        t0Var.x(t111110, v1.v.e(-23915175, true, new f(i2Var2, t111110, function7, animatedContentTransitionScopeImpl1113, snapshotStateList1113, function6), mVarA2, 54));
                        i17 = i21112 + 1;
                        i2Var2 = i2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1113;
                        size = size;
                        snapshotStateList = snapshotStateList1113;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    mVarA2.q();
                }
                zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                objN4 = mVarA2.N();
                if (zChanged) {
                    objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN4);
                } else {
                    objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN4);
                }
                androidx.compose.ui.e eVarThen16 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                objN5 = mVarA2.N();
                if (objN5 == p008n1.m.INSTANCE.a()) {
                    objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN5);
                }
                androidx.compose.animation.b bVar16 = (androidx.compose.animation.b) objN5;
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                i0 i0VarF16 = mVarA2.f();
                androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA2, eVarThen16);
                z2.g.Companion aVar16 = z2.g.INSTANCE;
                function0A = aVar16.a();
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
                z4.b(mVarA, bVar16, aVar16.e());
                z4.b(mVarA, i0VarF16, aVar16.g());
                function2B = aVar16.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE16, aVar16.f());
                mVarA2.s(-860173498);
                size2 = snapshotStateList2.size();
                while (i19 < size2) {
                    T t111111 = snapshotStateList2.get(i19);
                    mVarA2.R(-2026002954, function5.invoke(t111111));
                    function9 = (Function2) t0Var.e(t111111);
                    if (function9 == null) {
                        mVarA2.s(1618454323);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-2026001778);
                        function9.invoke(mVarA2, Integer.valueOf(i18));
                        mVarA2.q();
                        Unit unit1112 = Unit.INSTANCE;
                    }
                    mVarA2.W();
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar4 = eVar6;
            } else {
                mVarA2.n();
                eVar4 = eVar3;
                function7 = function3;
            }
            eVar5 = eVarO;
            function8 = function5;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
            }
        }
        i8 |= 48;
        eVar3 = eVar;
        i9 = i7 & 2;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                function3 = function1;
                if (mVarA2.P(function3)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 4;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    eVarO = eVar2;
                    if (mVarA2.changed(eVarO)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 8;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 16) != 0) {
                        if ((i6 & 196608) == 0) {
                            function6 = function4;
                            if (mVarA2.P(function6)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((74899 & i8) != 74898) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA2.e(z5, i8 & 1)) {
                            if (i21 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar6 = eVar3;
                            }
                            if (i9 != 0) {
                                objN7 = mVarA2.N();
                                if (objN7 == p008n1.m.INSTANCE.a()) {
                                    objN7 = d.f2786l;
                                    mVarA2.G(objN7);
                                }
                                function7 = (Function1) objN7;
                            } else {
                                function7 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                            }
                            if (i13 != 0) {
                                objN6 = mVarA2.N();
                                if (objN6 == p008n1.m.INSTANCE.a()) {
                                    objN6 = e.f2787l;
                                    mVarA2.G(objN6);
                                }
                                function5 = (Function1) objN6;
                            }
                            if (w.P()) {
                                w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                            }
                            tVar = (t) mVarA2.l(g1.l());
                            i16 = i8 & 14;
                            if (i16 == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN = mVarA2.N();
                            if (z6) {
                                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                                mVarA2.G(objN);
                            } else {
                                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                                mVarA2.G(objN);
                            }
                            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                            if (i16 == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objN2 = mVarA2.N();
                            if (z7) {
                                objN2 = j4.g(i2Var2.p());
                                mVarA2.G(objN2);
                            } else {
                                objN2 = j4.g(i2Var2.p());
                                mVarA2.G(objN2);
                            }
                            snapshotStateList = (SnapshotStateList) objN2;
                            if (i16 == 4) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z8) {
                                objN3 = androidx.collection.g1.c();
                                mVarA2.G(objN3);
                            } else {
                                objN3 = androidx.collection.g1.c();
                                mVarA2.G(objN3);
                            }
                            t0Var = (t0) objN3;
                            if (!snapshotStateList.contains(i2Var2.p())) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                                if (snapshotStateList.size() == 1) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(i2Var2.p());
                                } else {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(i2Var2.p());
                                }
                                if (t0Var.get_size() == 1) {
                                    t0Var.k();
                                } else {
                                    t0Var.k();
                                }
                                animatedContentTransitionScopeImpl.k(eVarO);
                                animatedContentTransitionScopeImpl.l(tVar);
                            }
                            if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                                it = snapshotStateList.iterator();
                                i20 = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        i20 = -1;
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                            break;
                                            break;
                                        }
                                        i20++;
                                    }
                                }
                                if (i20 == -1) {
                                    snapshotStateList.add(i2Var2.w());
                                } else {
                                    snapshotStateList.set(i20, i2Var2.w());
                                    Unit unit1113 = Unit.INSTANCE;
                                }
                            }
                            if (t0Var.c(i2Var2.w())) {
                                mVarA2.s(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i21113 = i17;
                                    T t111112 = snapshotStateList.get(i21113);
                                    SnapshotStateList snapshotStateList1114 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1114 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t111112, v1.v.e(-23915175, true, new f(i2Var2, t111112, function7, animatedContentTransitionScopeImpl1114, snapshotStateList1114, function6), mVarA2, 54));
                                    i17 = i21113 + 1;
                                    i2Var2 = i2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1114;
                                    size = size;
                                    snapshotStateList = snapshotStateList1114;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                mVarA2.q();
                            } else {
                                mVarA2.s(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i21114 = i17;
                                    T t111113 = snapshotStateList.get(i21114);
                                    SnapshotStateList snapshotStateList1115 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1115 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t111113, v1.v.e(-23915175, true, new f(i2Var2, t111113, function7, animatedContentTransitionScopeImpl1115, snapshotStateList1115, function6), mVarA2, 54));
                                    i17 = i21114 + 1;
                                    i2Var2 = i2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1115;
                                    size = size;
                                    snapshotStateList = snapshotStateList1115;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                mVarA2.q();
                            }
                            zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                            objN4 = mVarA2.N();
                            if (zChanged) {
                                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN4);
                            } else {
                                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN4);
                            }
                            androidx.compose.ui.e eVarThen17 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                            objN5 = mVarA2.N();
                            if (objN5 == p008n1.m.INSTANCE.a()) {
                                objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                mVarA2.G(objN5);
                            }
                            androidx.compose.animation.b bVar17 = (androidx.compose.animation.b) objN5;
                            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                            i0 i0VarF17 = mVarA2.f();
                            androidx.compose.ui.e eVarE17 = androidx.compose.ui.c.e(mVarA2, eVarThen17);
                            z2.g.Companion aVar17 = z2.g.INSTANCE;
                            function0A = aVar17.a();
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
                            z4.b(mVarA, bVar17, aVar17.e());
                            z4.b(mVarA, i0VarF17, aVar17.g());
                            function2B = aVar17.b();
                            if (mVarA.getInserting()) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            } else {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE17, aVar17.f());
                            mVarA2.s(-860173498);
                            size2 = snapshotStateList2.size();
                            while (i19 < size2) {
                                T t111114 = snapshotStateList2.get(i19);
                                mVarA2.R(-2026002954, function5.invoke(t111114));
                                function9 = (Function2) t0Var.e(t111114);
                                if (function9 == null) {
                                    mVarA2.s(1618454323);
                                    mVarA2.q();
                                } else {
                                    mVarA2.s(-2026001778);
                                    function9.invoke(mVarA2, Integer.valueOf(i18));
                                    mVarA2.q();
                                    Unit unit1114 = Unit.INSTANCE;
                                }
                                mVarA2.W();
                            }
                            mVarA2.q();
                            mVarA2.i();
                            if (w.P()) {
                                w.X();
                            }
                            eVar4 = eVar6;
                        } else {
                            mVarA2.n();
                            eVar4 = eVar3;
                            function7 = function3;
                        }
                        eVar5 = eVarO;
                        function8 = function5;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function6 = function4;
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i21 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar6 = eVar3;
                        }
                        if (i9 != 0) {
                            objN7 = mVarA2.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = d.f2786l;
                                mVarA2.G(objN7);
                            }
                            function7 = (Function1) objN7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = e.f2787l;
                                mVarA2.G(objN6);
                            }
                            function5 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) mVarA2.l(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN = mVarA2.N();
                        if (z6) {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        } else {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z7) {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        } else {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        }
                        snapshotStateList = (SnapshotStateList) objN2;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z8) {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        } else {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        }
                        t0Var = (t0) objN3;
                        if (!snapshotStateList.contains(i2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(i2Var2.w());
                            } else {
                                snapshotStateList.set(i20, i2Var2.w());
                                Unit unit1115 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(i2Var2.w())) {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i21115 = i17;
                                T t111115 = snapshotStateList.get(i21115);
                                SnapshotStateList snapshotStateList1116 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1116 = animatedContentTransitionScopeImpl;
                                t0Var.x(t111115, v1.v.e(-23915175, true, new f(i2Var2, t111115, function7, animatedContentTransitionScopeImpl1116, snapshotStateList1116, function6), mVarA2, 54));
                                i17 = i21115 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1116;
                                size = size;
                                snapshotStateList = snapshotStateList1116;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        } else {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i21116 = i17;
                                T t111116 = snapshotStateList.get(i21116);
                                SnapshotStateList snapshotStateList1117 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1117 = animatedContentTransitionScopeImpl;
                                t0Var.x(t111116, v1.v.e(-23915175, true, new f(i2Var2, t111116, function7, animatedContentTransitionScopeImpl1117, snapshotStateList1117, function6), mVarA2, 54));
                                i17 = i21116 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1117;
                                size = size;
                                snapshotStateList = snapshotStateList1117;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        }
                        zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                        objN4 = mVarA2.N();
                        if (zChanged) {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        } else {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        }
                        androidx.compose.ui.e eVarThen18 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                        objN5 = mVarA2.N();
                        if (objN5 == p008n1.m.INSTANCE.a()) {
                            objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN5);
                        }
                        androidx.compose.animation.b bVar18 = (androidx.compose.animation.b) objN5;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        i0 i0VarF18 = mVarA2.f();
                        androidx.compose.ui.e eVarE18 = androidx.compose.ui.c.e(mVarA2, eVarThen18);
                        z2.g.Companion aVar18 = z2.g.INSTANCE;
                        function0A = aVar18.a();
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
                        z4.b(mVarA, bVar18, aVar18.e());
                        z4.b(mVarA, i0VarF18, aVar18.g());
                        function2B = aVar18.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE18, aVar18.f());
                        mVarA2.s(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t111117 = snapshotStateList2.get(i19);
                            mVarA2.R(-2026002954, function5.invoke(t111117));
                            function9 = (Function2) t0Var.e(t111117);
                            if (function9 == null) {
                                mVarA2.s(1618454323);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-2026001778);
                                function9.invoke(mVarA2, Integer.valueOf(i18));
                                mVarA2.q();
                                Unit unit1116 = Unit.INSTANCE;
                            }
                            mVarA2.W();
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar4 = eVar6;
                    } else {
                        mVarA2.n();
                        eVar4 = eVar3;
                        function7 = function3;
                    }
                    eVar5 = eVarO;
                    function8 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                function5 = function2;
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (mVarA2.P(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i21 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar6 = eVar3;
                        }
                        if (i9 != 0) {
                            objN7 = mVarA2.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = d.f2786l;
                                mVarA2.G(objN7);
                            }
                            function7 = (Function1) objN7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = e.f2787l;
                                mVarA2.G(objN6);
                            }
                            function5 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) mVarA2.l(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN = mVarA2.N();
                        if (z6) {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        } else {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z7) {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        } else {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        }
                        snapshotStateList = (SnapshotStateList) objN2;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z8) {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        } else {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        }
                        t0Var = (t0) objN3;
                        if (!snapshotStateList.contains(i2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(i2Var2.w());
                            } else {
                                snapshotStateList.set(i20, i2Var2.w());
                                Unit unit1117 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(i2Var2.w())) {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i21117 = i17;
                                T t111118 = snapshotStateList.get(i21117);
                                SnapshotStateList snapshotStateList1118 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1118 = animatedContentTransitionScopeImpl;
                                t0Var.x(t111118, v1.v.e(-23915175, true, new f(i2Var2, t111118, function7, animatedContentTransitionScopeImpl1118, snapshotStateList1118, function6), mVarA2, 54));
                                i17 = i21117 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1118;
                                size = size;
                                snapshotStateList = snapshotStateList1118;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        } else {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i21118 = i17;
                                T t111119 = snapshotStateList.get(i21118);
                                SnapshotStateList snapshotStateList1119 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1119 = animatedContentTransitionScopeImpl;
                                t0Var.x(t111119, v1.v.e(-23915175, true, new f(i2Var2, t111119, function7, animatedContentTransitionScopeImpl1119, snapshotStateList1119, function6), mVarA2, 54));
                                i17 = i21118 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1119;
                                size = size;
                                snapshotStateList = snapshotStateList1119;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        }
                        zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                        objN4 = mVarA2.N();
                        if (zChanged) {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        } else {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        }
                        androidx.compose.ui.e eVarThen19 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                        objN5 = mVarA2.N();
                        if (objN5 == p008n1.m.INSTANCE.a()) {
                            objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN5);
                        }
                        androidx.compose.animation.b bVar19 = (androidx.compose.animation.b) objN5;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        i0 i0VarF19 = mVarA2.f();
                        androidx.compose.ui.e eVarE19 = androidx.compose.ui.c.e(mVarA2, eVarThen19);
                        z2.g.Companion aVar19 = z2.g.INSTANCE;
                        function0A = aVar19.a();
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
                        z4.b(mVarA, bVar19, aVar19.e());
                        z4.b(mVarA, i0VarF19, aVar19.g());
                        function2B = aVar19.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE19, aVar19.f());
                        mVarA2.s(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t1111110 = snapshotStateList2.get(i19);
                            mVarA2.R(-2026002954, function5.invoke(t1111110));
                            function9 = (Function2) t0Var.e(t1111110);
                            if (function9 == null) {
                                mVarA2.s(1618454323);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-2026001778);
                                function9.invoke(mVarA2, Integer.valueOf(i18));
                                mVarA2.q();
                                Unit unit1118 = Unit.INSTANCE;
                            }
                            mVarA2.W();
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar4 = eVar6;
                    } else {
                        mVarA2.n();
                        eVar4 = eVar3;
                        function7 = function3;
                    }
                    eVar5 = eVarO;
                    function8 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i21 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar6 = eVar3;
                    }
                    if (i9 != 0) {
                        objN7 = mVarA2.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = d.f2786l;
                            mVarA2.G(objN7);
                        }
                        function7 = (Function1) objN7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = e.f2787l;
                            mVarA2.G(objN6);
                        }
                        function5 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) mVarA2.l(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN = mVarA2.N();
                    if (z6) {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    } else {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z7) {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    } else {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    }
                    snapshotStateList = (SnapshotStateList) objN2;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z8) {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    } else {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    }
                    t0Var = (t0) objN3;
                    if (!snapshotStateList.contains(i2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(i2Var2.w());
                        } else {
                            snapshotStateList.set(i20, i2Var2.w());
                            Unit unit1119 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(i2Var2.w())) {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i21119 = i17;
                            T t1111111 = snapshotStateList.get(i21119);
                            SnapshotStateList snapshotStateList11110 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11110 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1111111, v1.v.e(-23915175, true, new f(i2Var2, t1111111, function7, animatedContentTransitionScopeImpl11110, snapshotStateList11110, function6), mVarA2, 54));
                            i17 = i21119 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11110;
                            size = size;
                            snapshotStateList = snapshotStateList11110;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    } else {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i211110 = i17;
                            T t1111112 = snapshotStateList.get(i211110);
                            SnapshotStateList snapshotStateList11111 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11111 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1111112, v1.v.e(-23915175, true, new f(i2Var2, t1111112, function7, animatedContentTransitionScopeImpl11111, snapshotStateList11111, function6), mVarA2, 54));
                            i17 = i211110 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11111;
                            size = size;
                            snapshotStateList = snapshotStateList11111;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    }
                    zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                    objN4 = mVarA2.N();
                    if (zChanged) {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    } else {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarThen110 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                    objN5 = mVarA2.N();
                    if (objN5 == p008n1.m.INSTANCE.a()) {
                        objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN5);
                    }
                    androidx.compose.animation.b bVar110 = (androidx.compose.animation.b) objN5;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    i0 i0VarF110 = mVarA2.f();
                    androidx.compose.ui.e eVarE110 = androidx.compose.ui.c.e(mVarA2, eVarThen110);
                    z2.g.Companion aVar110 = z2.g.INSTANCE;
                    function0A = aVar110.a();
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
                    z4.b(mVarA, bVar110, aVar110.e());
                    z4.b(mVarA, i0VarF110, aVar110.g());
                    function2B = aVar110.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE110, aVar110.f());
                    mVarA2.s(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t1111113 = snapshotStateList2.get(i19);
                        mVarA2.R(-2026002954, function5.invoke(t1111113));
                        function9 = (Function2) t0Var.e(t1111113);
                        if (function9 == null) {
                            mVarA2.s(1618454323);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-2026001778);
                            function9.invoke(mVarA2, Integer.valueOf(i18));
                            mVarA2.q();
                            Unit unit11110 = Unit.INSTANCE;
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar4 = eVar6;
                } else {
                    mVarA2.n();
                    eVar4 = eVar3;
                    function7 = function3;
                }
                eVar5 = eVarO;
                function8 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                }
            }
            i8 |= 3072;
            eVarO = eVar2;
            i13 = i7 & 8;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function5 = function2;
                    if (mVarA2.P(function5)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (mVarA2.P(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i21 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar6 = eVar3;
                        }
                        if (i9 != 0) {
                            objN7 = mVarA2.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = d.f2786l;
                                mVarA2.G(objN7);
                            }
                            function7 = (Function1) objN7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = e.f2787l;
                                mVarA2.G(objN6);
                            }
                            function5 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) mVarA2.l(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN = mVarA2.N();
                        if (z6) {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        } else {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z7) {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        } else {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        }
                        snapshotStateList = (SnapshotStateList) objN2;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z8) {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        } else {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        }
                        t0Var = (t0) objN3;
                        if (!snapshotStateList.contains(i2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(i2Var2.w());
                            } else {
                                snapshotStateList.set(i20, i2Var2.w());
                                Unit unit11111 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(i2Var2.w())) {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i211111 = i17;
                                T t1111114 = snapshotStateList.get(i211111);
                                SnapshotStateList snapshotStateList11112 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11112 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1111114, v1.v.e(-23915175, true, new f(i2Var2, t1111114, function7, animatedContentTransitionScopeImpl11112, snapshotStateList11112, function6), mVarA2, 54));
                                i17 = i211111 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11112;
                                size = size;
                                snapshotStateList = snapshotStateList11112;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        } else {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i211112 = i17;
                                T t1111115 = snapshotStateList.get(i211112);
                                SnapshotStateList snapshotStateList11113 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11113 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1111115, v1.v.e(-23915175, true, new f(i2Var2, t1111115, function7, animatedContentTransitionScopeImpl11113, snapshotStateList11113, function6), mVarA2, 54));
                                i17 = i211112 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11113;
                                size = size;
                                snapshotStateList = snapshotStateList11113;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        }
                        zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                        objN4 = mVarA2.N();
                        if (zChanged) {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        } else {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        }
                        androidx.compose.ui.e eVarThen111 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                        objN5 = mVarA2.N();
                        if (objN5 == p008n1.m.INSTANCE.a()) {
                            objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN5);
                        }
                        androidx.compose.animation.b bVar111 = (androidx.compose.animation.b) objN5;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        i0 i0VarF111 = mVarA2.f();
                        androidx.compose.ui.e eVarE111 = androidx.compose.ui.c.e(mVarA2, eVarThen111);
                        z2.g.Companion aVar111 = z2.g.INSTANCE;
                        function0A = aVar111.a();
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
                        z4.b(mVarA, bVar111, aVar111.e());
                        z4.b(mVarA, i0VarF111, aVar111.g());
                        function2B = aVar111.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE111, aVar111.f());
                        mVarA2.s(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t1111116 = snapshotStateList2.get(i19);
                            mVarA2.R(-2026002954, function5.invoke(t1111116));
                            function9 = (Function2) t0Var.e(t1111116);
                            if (function9 == null) {
                                mVarA2.s(1618454323);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-2026001778);
                                function9.invoke(mVarA2, Integer.valueOf(i18));
                                mVarA2.q();
                                Unit unit11112 = Unit.INSTANCE;
                            }
                            mVarA2.W();
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar4 = eVar6;
                    } else {
                        mVarA2.n();
                        eVar4 = eVar3;
                        function7 = function3;
                    }
                    eVar5 = eVarO;
                    function8 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i21 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar6 = eVar3;
                    }
                    if (i9 != 0) {
                        objN7 = mVarA2.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = d.f2786l;
                            mVarA2.G(objN7);
                        }
                        function7 = (Function1) objN7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = e.f2787l;
                            mVarA2.G(objN6);
                        }
                        function5 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) mVarA2.l(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN = mVarA2.N();
                    if (z6) {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    } else {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z7) {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    } else {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    }
                    snapshotStateList = (SnapshotStateList) objN2;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z8) {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    } else {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    }
                    t0Var = (t0) objN3;
                    if (!snapshotStateList.contains(i2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(i2Var2.w());
                        } else {
                            snapshotStateList.set(i20, i2Var2.w());
                            Unit unit11113 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(i2Var2.w())) {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i211113 = i17;
                            T t1111117 = snapshotStateList.get(i211113);
                            SnapshotStateList snapshotStateList11114 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11114 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1111117, v1.v.e(-23915175, true, new f(i2Var2, t1111117, function7, animatedContentTransitionScopeImpl11114, snapshotStateList11114, function6), mVarA2, 54));
                            i17 = i211113 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11114;
                            size = size;
                            snapshotStateList = snapshotStateList11114;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    } else {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i211114 = i17;
                            T t1111118 = snapshotStateList.get(i211114);
                            SnapshotStateList snapshotStateList11115 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11115 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1111118, v1.v.e(-23915175, true, new f(i2Var2, t1111118, function7, animatedContentTransitionScopeImpl11115, snapshotStateList11115, function6), mVarA2, 54));
                            i17 = i211114 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11115;
                            size = size;
                            snapshotStateList = snapshotStateList11115;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    }
                    zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                    objN4 = mVarA2.N();
                    if (zChanged) {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    } else {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarThen112 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                    objN5 = mVarA2.N();
                    if (objN5 == p008n1.m.INSTANCE.a()) {
                        objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN5);
                    }
                    androidx.compose.animation.b bVar112 = (androidx.compose.animation.b) objN5;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    i0 i0VarF112 = mVarA2.f();
                    androidx.compose.ui.e eVarE112 = androidx.compose.ui.c.e(mVarA2, eVarThen112);
                    z2.g.Companion aVar112 = z2.g.INSTANCE;
                    function0A = aVar112.a();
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
                    z4.b(mVarA, bVar112, aVar112.e());
                    z4.b(mVarA, i0VarF112, aVar112.g());
                    function2B = aVar112.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE112, aVar112.f());
                    mVarA2.s(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t1111119 = snapshotStateList2.get(i19);
                        mVarA2.R(-2026002954, function5.invoke(t1111119));
                        function9 = (Function2) t0Var.e(t1111119);
                        if (function9 == null) {
                            mVarA2.s(1618454323);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-2026001778);
                            function9.invoke(mVarA2, Integer.valueOf(i18));
                            mVarA2.q();
                            Unit unit11114 = Unit.INSTANCE;
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar4 = eVar6;
                } else {
                    mVarA2.n();
                    eVar4 = eVar3;
                    function7 = function3;
                }
                eVar5 = eVarO;
                function8 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            function5 = function2;
            if ((i7 & 16) != 0) {
                if ((i6 & 196608) == 0) {
                    function6 = function4;
                    if (mVarA2.P(function6)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i21 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar6 = eVar3;
                    }
                    if (i9 != 0) {
                        objN7 = mVarA2.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = d.f2786l;
                            mVarA2.G(objN7);
                        }
                        function7 = (Function1) objN7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = e.f2787l;
                            mVarA2.G(objN6);
                        }
                        function5 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) mVarA2.l(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN = mVarA2.N();
                    if (z6) {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    } else {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z7) {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    } else {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    }
                    snapshotStateList = (SnapshotStateList) objN2;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z8) {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    } else {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    }
                    t0Var = (t0) objN3;
                    if (!snapshotStateList.contains(i2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(i2Var2.w());
                        } else {
                            snapshotStateList.set(i20, i2Var2.w());
                            Unit unit11115 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(i2Var2.w())) {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i211115 = i17;
                            T t11111110 = snapshotStateList.get(i211115);
                            SnapshotStateList snapshotStateList11116 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11116 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11111110, v1.v.e(-23915175, true, new f(i2Var2, t11111110, function7, animatedContentTransitionScopeImpl11116, snapshotStateList11116, function6), mVarA2, 54));
                            i17 = i211115 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11116;
                            size = size;
                            snapshotStateList = snapshotStateList11116;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    } else {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i211116 = i17;
                            T t11111111 = snapshotStateList.get(i211116);
                            SnapshotStateList snapshotStateList11117 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11117 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11111111, v1.v.e(-23915175, true, new f(i2Var2, t11111111, function7, animatedContentTransitionScopeImpl11117, snapshotStateList11117, function6), mVarA2, 54));
                            i17 = i211116 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11117;
                            size = size;
                            snapshotStateList = snapshotStateList11117;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    }
                    zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                    objN4 = mVarA2.N();
                    if (zChanged) {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    } else {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarThen113 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                    objN5 = mVarA2.N();
                    if (objN5 == p008n1.m.INSTANCE.a()) {
                        objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN5);
                    }
                    androidx.compose.animation.b bVar113 = (androidx.compose.animation.b) objN5;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    i0 i0VarF113 = mVarA2.f();
                    androidx.compose.ui.e eVarE113 = androidx.compose.ui.c.e(mVarA2, eVarThen113);
                    z2.g.Companion aVar113 = z2.g.INSTANCE;
                    function0A = aVar113.a();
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
                    z4.b(mVarA, bVar113, aVar113.e());
                    z4.b(mVarA, i0VarF113, aVar113.g());
                    function2B = aVar113.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE113, aVar113.f());
                    mVarA2.s(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t11111112 = snapshotStateList2.get(i19);
                        mVarA2.R(-2026002954, function5.invoke(t11111112));
                        function9 = (Function2) t0Var.e(t11111112);
                        if (function9 == null) {
                            mVarA2.s(1618454323);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-2026001778);
                            function9.invoke(mVarA2, Integer.valueOf(i18));
                            mVarA2.q();
                            Unit unit11116 = Unit.INSTANCE;
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar4 = eVar6;
                } else {
                    mVarA2.n();
                    eVar4 = eVar3;
                    function7 = function3;
                }
                eVar5 = eVarO;
                function8 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function6 = function4;
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i21 != 0) {
                    eVar6 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar6 = eVar3;
                }
                if (i9 != 0) {
                    objN7 = mVarA2.N();
                    if (objN7 == p008n1.m.INSTANCE.a()) {
                        objN7 = d.f2786l;
                        mVarA2.G(objN7);
                    }
                    function7 = (Function1) objN7;
                } else {
                    function7 = function3;
                }
                if (i11 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                }
                if (i13 != 0) {
                    objN6 = mVarA2.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = e.f2787l;
                        mVarA2.G(objN6);
                    }
                    function5 = (Function1) objN6;
                }
                if (w.P()) {
                    w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                }
                tVar = (t) mVarA2.l(g1.l());
                i16 = i8 & 14;
                if (i16 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objN = mVarA2.N();
                if (z6) {
                    objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                    mVarA2.G(objN);
                } else {
                    objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                    mVarA2.G(objN);
                }
                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                if (i16 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objN2 = mVarA2.N();
                if (z7) {
                    objN2 = j4.g(i2Var2.p());
                    mVarA2.G(objN2);
                } else {
                    objN2 = j4.g(i2Var2.p());
                    mVarA2.G(objN2);
                }
                snapshotStateList = (SnapshotStateList) objN2;
                if (i16 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objN3 = mVarA2.N();
                if (z8) {
                    objN3 = androidx.collection.g1.c();
                    mVarA2.G(objN3);
                } else {
                    objN3 = androidx.collection.g1.c();
                    mVarA2.G(objN3);
                }
                t0Var = (t0) objN3;
                if (!snapshotStateList.contains(i2Var2.p())) {
                    snapshotStateList.clear();
                    snapshotStateList.add(i2Var2.p());
                }
                if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                    if (snapshotStateList.size() == 1) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    } else {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (t0Var.get_size() == 1) {
                        t0Var.k();
                    } else {
                        t0Var.k();
                    }
                    animatedContentTransitionScopeImpl.k(eVarO);
                    animatedContentTransitionScopeImpl.l(tVar);
                }
                if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                    it = snapshotStateList.iterator();
                    i20 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        snapshotStateList.add(i2Var2.w());
                    } else {
                        snapshotStateList.set(i20, i2Var2.w());
                        Unit unit11117 = Unit.INSTANCE;
                    }
                }
                if (t0Var.c(i2Var2.w())) {
                    mVarA2.s(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i211117 = i17;
                        T t11111113 = snapshotStateList.get(i211117);
                        SnapshotStateList snapshotStateList11118 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11118 = animatedContentTransitionScopeImpl;
                        t0Var.x(t11111113, v1.v.e(-23915175, true, new f(i2Var2, t11111113, function7, animatedContentTransitionScopeImpl11118, snapshotStateList11118, function6), mVarA2, 54));
                        i17 = i211117 + 1;
                        i2Var2 = i2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11118;
                        size = size;
                        snapshotStateList = snapshotStateList11118;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    mVarA2.q();
                } else {
                    mVarA2.s(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i211118 = i17;
                        T t11111114 = snapshotStateList.get(i211118);
                        SnapshotStateList snapshotStateList11119 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11119 = animatedContentTransitionScopeImpl;
                        t0Var.x(t11111114, v1.v.e(-23915175, true, new f(i2Var2, t11111114, function7, animatedContentTransitionScopeImpl11119, snapshotStateList11119, function6), mVarA2, 54));
                        i17 = i211118 + 1;
                        i2Var2 = i2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11119;
                        size = size;
                        snapshotStateList = snapshotStateList11119;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    mVarA2.q();
                }
                zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                objN4 = mVarA2.N();
                if (zChanged) {
                    objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN4);
                } else {
                    objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN4);
                }
                androidx.compose.ui.e eVarThen114 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                objN5 = mVarA2.N();
                if (objN5 == p008n1.m.INSTANCE.a()) {
                    objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN5);
                }
                androidx.compose.animation.b bVar114 = (androidx.compose.animation.b) objN5;
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                i0 i0VarF114 = mVarA2.f();
                androidx.compose.ui.e eVarE114 = androidx.compose.ui.c.e(mVarA2, eVarThen114);
                z2.g.Companion aVar114 = z2.g.INSTANCE;
                function0A = aVar114.a();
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
                z4.b(mVarA, bVar114, aVar114.e());
                z4.b(mVarA, i0VarF114, aVar114.g());
                function2B = aVar114.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE114, aVar114.f());
                mVarA2.s(-860173498);
                size2 = snapshotStateList2.size();
                while (i19 < size2) {
                    T t11111115 = snapshotStateList2.get(i19);
                    mVarA2.R(-2026002954, function5.invoke(t11111115));
                    function9 = (Function2) t0Var.e(t11111115);
                    if (function9 == null) {
                        mVarA2.s(1618454323);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-2026001778);
                        function9.invoke(mVarA2, Integer.valueOf(i18));
                        mVarA2.q();
                        Unit unit11118 = Unit.INSTANCE;
                    }
                    mVarA2.W();
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar4 = eVar6;
            } else {
                mVarA2.n();
                eVar4 = eVar3;
                function7 = function3;
            }
            eVar5 = eVarO;
            function8 = function5;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
            }
        }
        i8 |= 384;
        function3 = function1;
        i11 = i7 & 4;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                eVarO = eVar2;
                if (mVarA2.changed(eVarO)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 8;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function5 = function2;
                    if (mVarA2.P(function5)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (mVarA2.P(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i21 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar6 = eVar3;
                        }
                        if (i9 != 0) {
                            objN7 = mVarA2.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = d.f2786l;
                                mVarA2.G(objN7);
                            }
                            function7 = (Function1) objN7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = e.f2787l;
                                mVarA2.G(objN6);
                            }
                            function5 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) mVarA2.l(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN = mVarA2.N();
                        if (z6) {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        } else {
                            objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                            mVarA2.G(objN);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objN2 = mVarA2.N();
                        if (z7) {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        } else {
                            objN2 = j4.g(i2Var2.p());
                            mVarA2.G(objN2);
                        }
                        snapshotStateList = (SnapshotStateList) objN2;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z8) {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        } else {
                            objN3 = androidx.collection.g1.c();
                            mVarA2.G(objN3);
                        }
                        t0Var = (t0) objN3;
                        if (!snapshotStateList.contains(i2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(i2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(i2Var2.w());
                            } else {
                                snapshotStateList.set(i20, i2Var2.w());
                                Unit unit11119 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(i2Var2.w())) {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i211119 = i17;
                                T t11111116 = snapshotStateList.get(i211119);
                                SnapshotStateList snapshotStateList111110 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111110 = animatedContentTransitionScopeImpl;
                                t0Var.x(t11111116, v1.v.e(-23915175, true, new f(i2Var2, t11111116, function7, animatedContentTransitionScopeImpl111110, snapshotStateList111110, function6), mVarA2, 54));
                                i17 = i211119 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111110;
                                size = size;
                                snapshotStateList = snapshotStateList111110;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        } else {
                            mVarA2.s(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2111110 = i17;
                                T t11111117 = snapshotStateList.get(i2111110);
                                SnapshotStateList snapshotStateList111111 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111111 = animatedContentTransitionScopeImpl;
                                t0Var.x(t11111117, v1.v.e(-23915175, true, new f(i2Var2, t11111117, function7, animatedContentTransitionScopeImpl111111, snapshotStateList111111, function6), mVarA2, 54));
                                i17 = i2111110 + 1;
                                i2Var2 = i2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111111;
                                size = size;
                                snapshotStateList = snapshotStateList111111;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            mVarA2.q();
                        }
                        zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                        objN4 = mVarA2.N();
                        if (zChanged) {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        } else {
                            objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN4);
                        }
                        androidx.compose.ui.e eVarThen115 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                        objN5 = mVarA2.N();
                        if (objN5 == p008n1.m.INSTANCE.a()) {
                            objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            mVarA2.G(objN5);
                        }
                        androidx.compose.animation.b bVar115 = (androidx.compose.animation.b) objN5;
                        iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                        i0 i0VarF115 = mVarA2.f();
                        androidx.compose.ui.e eVarE115 = androidx.compose.ui.c.e(mVarA2, eVarThen115);
                        z2.g.Companion aVar115 = z2.g.INSTANCE;
                        function0A = aVar115.a();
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
                        z4.b(mVarA, bVar115, aVar115.e());
                        z4.b(mVarA, i0VarF115, aVar115.g());
                        function2B = aVar115.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE115, aVar115.f());
                        mVarA2.s(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t11111118 = snapshotStateList2.get(i19);
                            mVarA2.R(-2026002954, function5.invoke(t11111118));
                            function9 = (Function2) t0Var.e(t11111118);
                            if (function9 == null) {
                                mVarA2.s(1618454323);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-2026001778);
                                function9.invoke(mVarA2, Integer.valueOf(i18));
                                mVarA2.q();
                                Unit unit111110 = Unit.INSTANCE;
                            }
                            mVarA2.W();
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar4 = eVar6;
                    } else {
                        mVarA2.n();
                        eVar4 = eVar3;
                        function7 = function3;
                    }
                    eVar5 = eVarO;
                    function8 = function5;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i21 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar6 = eVar3;
                    }
                    if (i9 != 0) {
                        objN7 = mVarA2.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = d.f2786l;
                            mVarA2.G(objN7);
                        }
                        function7 = (Function1) objN7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = e.f2787l;
                            mVarA2.G(objN6);
                        }
                        function5 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) mVarA2.l(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN = mVarA2.N();
                    if (z6) {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    } else {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z7) {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    } else {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    }
                    snapshotStateList = (SnapshotStateList) objN2;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z8) {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    } else {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    }
                    t0Var = (t0) objN3;
                    if (!snapshotStateList.contains(i2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(i2Var2.w());
                        } else {
                            snapshotStateList.set(i20, i2Var2.w());
                            Unit unit111111 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(i2Var2.w())) {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111111 = i17;
                            T t11111119 = snapshotStateList.get(i2111111);
                            SnapshotStateList snapshotStateList111112 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111112 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11111119, v1.v.e(-23915175, true, new f(i2Var2, t11111119, function7, animatedContentTransitionScopeImpl111112, snapshotStateList111112, function6), mVarA2, 54));
                            i17 = i2111111 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111112;
                            size = size;
                            snapshotStateList = snapshotStateList111112;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    } else {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111112 = i17;
                            T t111111110 = snapshotStateList.get(i2111112);
                            SnapshotStateList snapshotStateList111113 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111113 = animatedContentTransitionScopeImpl;
                            t0Var.x(t111111110, v1.v.e(-23915175, true, new f(i2Var2, t111111110, function7, animatedContentTransitionScopeImpl111113, snapshotStateList111113, function6), mVarA2, 54));
                            i17 = i2111112 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111113;
                            size = size;
                            snapshotStateList = snapshotStateList111113;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    }
                    zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                    objN4 = mVarA2.N();
                    if (zChanged) {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    } else {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarThen116 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                    objN5 = mVarA2.N();
                    if (objN5 == p008n1.m.INSTANCE.a()) {
                        objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN5);
                    }
                    androidx.compose.animation.b bVar116 = (androidx.compose.animation.b) objN5;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    i0 i0VarF116 = mVarA2.f();
                    androidx.compose.ui.e eVarE116 = androidx.compose.ui.c.e(mVarA2, eVarThen116);
                    z2.g.Companion aVar116 = z2.g.INSTANCE;
                    function0A = aVar116.a();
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
                    z4.b(mVarA, bVar116, aVar116.e());
                    z4.b(mVarA, i0VarF116, aVar116.g());
                    function2B = aVar116.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE116, aVar116.f());
                    mVarA2.s(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t111111111 = snapshotStateList2.get(i19);
                        mVarA2.R(-2026002954, function5.invoke(t111111111));
                        function9 = (Function2) t0Var.e(t111111111);
                        if (function9 == null) {
                            mVarA2.s(1618454323);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-2026001778);
                            function9.invoke(mVarA2, Integer.valueOf(i18));
                            mVarA2.q();
                            Unit unit111112 = Unit.INSTANCE;
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar4 = eVar6;
                } else {
                    mVarA2.n();
                    eVar4 = eVar3;
                    function7 = function3;
                }
                eVar5 = eVarO;
                function8 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            function5 = function2;
            if ((i7 & 16) != 0) {
                if ((i6 & 196608) == 0) {
                    function6 = function4;
                    if (mVarA2.P(function6)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i21 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar6 = eVar3;
                    }
                    if (i9 != 0) {
                        objN7 = mVarA2.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = d.f2786l;
                            mVarA2.G(objN7);
                        }
                        function7 = (Function1) objN7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = e.f2787l;
                            mVarA2.G(objN6);
                        }
                        function5 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) mVarA2.l(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN = mVarA2.N();
                    if (z6) {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    } else {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z7) {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    } else {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    }
                    snapshotStateList = (SnapshotStateList) objN2;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z8) {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    } else {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    }
                    t0Var = (t0) objN3;
                    if (!snapshotStateList.contains(i2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(i2Var2.w());
                        } else {
                            snapshotStateList.set(i20, i2Var2.w());
                            Unit unit111113 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(i2Var2.w())) {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111113 = i17;
                            T t111111112 = snapshotStateList.get(i2111113);
                            SnapshotStateList snapshotStateList111114 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111114 = animatedContentTransitionScopeImpl;
                            t0Var.x(t111111112, v1.v.e(-23915175, true, new f(i2Var2, t111111112, function7, animatedContentTransitionScopeImpl111114, snapshotStateList111114, function6), mVarA2, 54));
                            i17 = i2111113 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111114;
                            size = size;
                            snapshotStateList = snapshotStateList111114;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    } else {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111114 = i17;
                            T t111111113 = snapshotStateList.get(i2111114);
                            SnapshotStateList snapshotStateList111115 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111115 = animatedContentTransitionScopeImpl;
                            t0Var.x(t111111113, v1.v.e(-23915175, true, new f(i2Var2, t111111113, function7, animatedContentTransitionScopeImpl111115, snapshotStateList111115, function6), mVarA2, 54));
                            i17 = i2111114 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111115;
                            size = size;
                            snapshotStateList = snapshotStateList111115;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    }
                    zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                    objN4 = mVarA2.N();
                    if (zChanged) {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    } else {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarThen117 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                    objN5 = mVarA2.N();
                    if (objN5 == p008n1.m.INSTANCE.a()) {
                        objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN5);
                    }
                    androidx.compose.animation.b bVar117 = (androidx.compose.animation.b) objN5;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    i0 i0VarF117 = mVarA2.f();
                    androidx.compose.ui.e eVarE117 = androidx.compose.ui.c.e(mVarA2, eVarThen117);
                    z2.g.Companion aVar117 = z2.g.INSTANCE;
                    function0A = aVar117.a();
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
                    z4.b(mVarA, bVar117, aVar117.e());
                    z4.b(mVarA, i0VarF117, aVar117.g());
                    function2B = aVar117.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE117, aVar117.f());
                    mVarA2.s(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t111111114 = snapshotStateList2.get(i19);
                        mVarA2.R(-2026002954, function5.invoke(t111111114));
                        function9 = (Function2) t0Var.e(t111111114);
                        if (function9 == null) {
                            mVarA2.s(1618454323);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-2026001778);
                            function9.invoke(mVarA2, Integer.valueOf(i18));
                            mVarA2.q();
                            Unit unit111114 = Unit.INSTANCE;
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar4 = eVar6;
                } else {
                    mVarA2.n();
                    eVar4 = eVar3;
                    function7 = function3;
                }
                eVar5 = eVarO;
                function8 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function6 = function4;
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i21 != 0) {
                    eVar6 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar6 = eVar3;
                }
                if (i9 != 0) {
                    objN7 = mVarA2.N();
                    if (objN7 == p008n1.m.INSTANCE.a()) {
                        objN7 = d.f2786l;
                        mVarA2.G(objN7);
                    }
                    function7 = (Function1) objN7;
                } else {
                    function7 = function3;
                }
                if (i11 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                }
                if (i13 != 0) {
                    objN6 = mVarA2.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = e.f2787l;
                        mVarA2.G(objN6);
                    }
                    function5 = (Function1) objN6;
                }
                if (w.P()) {
                    w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                }
                tVar = (t) mVarA2.l(g1.l());
                i16 = i8 & 14;
                if (i16 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objN = mVarA2.N();
                if (z6) {
                    objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                    mVarA2.G(objN);
                } else {
                    objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                    mVarA2.G(objN);
                }
                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                if (i16 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objN2 = mVarA2.N();
                if (z7) {
                    objN2 = j4.g(i2Var2.p());
                    mVarA2.G(objN2);
                } else {
                    objN2 = j4.g(i2Var2.p());
                    mVarA2.G(objN2);
                }
                snapshotStateList = (SnapshotStateList) objN2;
                if (i16 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objN3 = mVarA2.N();
                if (z8) {
                    objN3 = androidx.collection.g1.c();
                    mVarA2.G(objN3);
                } else {
                    objN3 = androidx.collection.g1.c();
                    mVarA2.G(objN3);
                }
                t0Var = (t0) objN3;
                if (!snapshotStateList.contains(i2Var2.p())) {
                    snapshotStateList.clear();
                    snapshotStateList.add(i2Var2.p());
                }
                if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                    if (snapshotStateList.size() == 1) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    } else {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (t0Var.get_size() == 1) {
                        t0Var.k();
                    } else {
                        t0Var.k();
                    }
                    animatedContentTransitionScopeImpl.k(eVarO);
                    animatedContentTransitionScopeImpl.l(tVar);
                }
                if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                    it = snapshotStateList.iterator();
                    i20 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        snapshotStateList.add(i2Var2.w());
                    } else {
                        snapshotStateList.set(i20, i2Var2.w());
                        Unit unit111115 = Unit.INSTANCE;
                    }
                }
                if (t0Var.c(i2Var2.w())) {
                    mVarA2.s(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i2111115 = i17;
                        T t111111115 = snapshotStateList.get(i2111115);
                        SnapshotStateList snapshotStateList111116 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111116 = animatedContentTransitionScopeImpl;
                        t0Var.x(t111111115, v1.v.e(-23915175, true, new f(i2Var2, t111111115, function7, animatedContentTransitionScopeImpl111116, snapshotStateList111116, function6), mVarA2, 54));
                        i17 = i2111115 + 1;
                        i2Var2 = i2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111116;
                        size = size;
                        snapshotStateList = snapshotStateList111116;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    mVarA2.q();
                } else {
                    mVarA2.s(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i2111116 = i17;
                        T t111111116 = snapshotStateList.get(i2111116);
                        SnapshotStateList snapshotStateList111117 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111117 = animatedContentTransitionScopeImpl;
                        t0Var.x(t111111116, v1.v.e(-23915175, true, new f(i2Var2, t111111116, function7, animatedContentTransitionScopeImpl111117, snapshotStateList111117, function6), mVarA2, 54));
                        i17 = i2111116 + 1;
                        i2Var2 = i2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111117;
                        size = size;
                        snapshotStateList = snapshotStateList111117;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    mVarA2.q();
                }
                zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                objN4 = mVarA2.N();
                if (zChanged) {
                    objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN4);
                } else {
                    objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN4);
                }
                androidx.compose.ui.e eVarThen118 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                objN5 = mVarA2.N();
                if (objN5 == p008n1.m.INSTANCE.a()) {
                    objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN5);
                }
                androidx.compose.animation.b bVar118 = (androidx.compose.animation.b) objN5;
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                i0 i0VarF118 = mVarA2.f();
                androidx.compose.ui.e eVarE118 = androidx.compose.ui.c.e(mVarA2, eVarThen118);
                z2.g.Companion aVar118 = z2.g.INSTANCE;
                function0A = aVar118.a();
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
                z4.b(mVarA, bVar118, aVar118.e());
                z4.b(mVarA, i0VarF118, aVar118.g());
                function2B = aVar118.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE118, aVar118.f());
                mVarA2.s(-860173498);
                size2 = snapshotStateList2.size();
                while (i19 < size2) {
                    T t111111117 = snapshotStateList2.get(i19);
                    mVarA2.R(-2026002954, function5.invoke(t111111117));
                    function9 = (Function2) t0Var.e(t111111117);
                    if (function9 == null) {
                        mVarA2.s(1618454323);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-2026001778);
                        function9.invoke(mVarA2, Integer.valueOf(i18));
                        mVarA2.q();
                        Unit unit111116 = Unit.INSTANCE;
                    }
                    mVarA2.W();
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar4 = eVar6;
            } else {
                mVarA2.n();
                eVar4 = eVar3;
                function7 = function3;
            }
            eVar5 = eVarO;
            function8 = function5;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
            }
        }
        i8 |= 3072;
        eVarO = eVar2;
        i13 = i7 & 8;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                function5 = function2;
                if (mVarA2.P(function5)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i8 |= i14;
            }
            if ((i7 & 16) != 0) {
                if ((i6 & 196608) == 0) {
                    function6 = function4;
                    if (mVarA2.P(function6)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i21 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar6 = eVar3;
                    }
                    if (i9 != 0) {
                        objN7 = mVarA2.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = d.f2786l;
                            mVarA2.G(objN7);
                        }
                        function7 = (Function1) objN7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = e.f2787l;
                            mVarA2.G(objN6);
                        }
                        function5 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) mVarA2.l(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN = mVarA2.N();
                    if (z6) {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    } else {
                        objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                        mVarA2.G(objN);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z7) {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    } else {
                        objN2 = j4.g(i2Var2.p());
                        mVarA2.G(objN2);
                    }
                    snapshotStateList = (SnapshotStateList) objN2;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z8) {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    } else {
                        objN3 = androidx.collection.g1.c();
                        mVarA2.G(objN3);
                    }
                    t0Var = (t0) objN3;
                    if (!snapshotStateList.contains(i2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(i2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(i2Var2.w());
                        } else {
                            snapshotStateList.set(i20, i2Var2.w());
                            Unit unit111117 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(i2Var2.w())) {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111117 = i17;
                            T t111111118 = snapshotStateList.get(i2111117);
                            SnapshotStateList snapshotStateList111118 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111118 = animatedContentTransitionScopeImpl;
                            t0Var.x(t111111118, v1.v.e(-23915175, true, new f(i2Var2, t111111118, function7, animatedContentTransitionScopeImpl111118, snapshotStateList111118, function6), mVarA2, 54));
                            i17 = i2111117 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111118;
                            size = size;
                            snapshotStateList = snapshotStateList111118;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    } else {
                        mVarA2.s(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111118 = i17;
                            T t111111119 = snapshotStateList.get(i2111118);
                            SnapshotStateList snapshotStateList111119 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111119 = animatedContentTransitionScopeImpl;
                            t0Var.x(t111111119, v1.v.e(-23915175, true, new f(i2Var2, t111111119, function7, animatedContentTransitionScopeImpl111119, snapshotStateList111119, function6), mVarA2, 54));
                            i17 = i2111118 + 1;
                            i2Var2 = i2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111119;
                            size = size;
                            snapshotStateList = snapshotStateList111119;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        mVarA2.q();
                    }
                    zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                    objN4 = mVarA2.N();
                    if (zChanged) {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    } else {
                        objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN4);
                    }
                    androidx.compose.ui.e eVarThen119 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                    objN5 = mVarA2.N();
                    if (objN5 == p008n1.m.INSTANCE.a()) {
                        objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        mVarA2.G(objN5);
                    }
                    androidx.compose.animation.b bVar119 = (androidx.compose.animation.b) objN5;
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                    i0 i0VarF119 = mVarA2.f();
                    androidx.compose.ui.e eVarE119 = androidx.compose.ui.c.e(mVarA2, eVarThen119);
                    z2.g.Companion aVar119 = z2.g.INSTANCE;
                    function0A = aVar119.a();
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
                    z4.b(mVarA, bVar119, aVar119.e());
                    z4.b(mVarA, i0VarF119, aVar119.g());
                    function2B = aVar119.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE119, aVar119.f());
                    mVarA2.s(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t1111111110 = snapshotStateList2.get(i19);
                        mVarA2.R(-2026002954, function5.invoke(t1111111110));
                        function9 = (Function2) t0Var.e(t1111111110);
                        if (function9 == null) {
                            mVarA2.s(1618454323);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-2026001778);
                            function9.invoke(mVarA2, Integer.valueOf(i18));
                            mVarA2.q();
                            Unit unit111118 = Unit.INSTANCE;
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar4 = eVar6;
                } else {
                    mVarA2.n();
                    eVar4 = eVar3;
                    function7 = function3;
                }
                eVar5 = eVarO;
                function8 = function5;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function6 = function4;
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i21 != 0) {
                    eVar6 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar6 = eVar3;
                }
                if (i9 != 0) {
                    objN7 = mVarA2.N();
                    if (objN7 == p008n1.m.INSTANCE.a()) {
                        objN7 = d.f2786l;
                        mVarA2.G(objN7);
                    }
                    function7 = (Function1) objN7;
                } else {
                    function7 = function3;
                }
                if (i11 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                }
                if (i13 != 0) {
                    objN6 = mVarA2.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = e.f2787l;
                        mVarA2.G(objN6);
                    }
                    function5 = (Function1) objN6;
                }
                if (w.P()) {
                    w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                }
                tVar = (t) mVarA2.l(g1.l());
                i16 = i8 & 14;
                if (i16 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objN = mVarA2.N();
                if (z6) {
                    objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                    mVarA2.G(objN);
                } else {
                    objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                    mVarA2.G(objN);
                }
                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                if (i16 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objN2 = mVarA2.N();
                if (z7) {
                    objN2 = j4.g(i2Var2.p());
                    mVarA2.G(objN2);
                } else {
                    objN2 = j4.g(i2Var2.p());
                    mVarA2.G(objN2);
                }
                snapshotStateList = (SnapshotStateList) objN2;
                if (i16 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objN3 = mVarA2.N();
                if (z8) {
                    objN3 = androidx.collection.g1.c();
                    mVarA2.G(objN3);
                } else {
                    objN3 = androidx.collection.g1.c();
                    mVarA2.G(objN3);
                }
                t0Var = (t0) objN3;
                if (!snapshotStateList.contains(i2Var2.p())) {
                    snapshotStateList.clear();
                    snapshotStateList.add(i2Var2.p());
                }
                if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                    if (snapshotStateList.size() == 1) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    } else {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (t0Var.get_size() == 1) {
                        t0Var.k();
                    } else {
                        t0Var.k();
                    }
                    animatedContentTransitionScopeImpl.k(eVarO);
                    animatedContentTransitionScopeImpl.l(tVar);
                }
                if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                    it = snapshotStateList.iterator();
                    i20 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        snapshotStateList.add(i2Var2.w());
                    } else {
                        snapshotStateList.set(i20, i2Var2.w());
                        Unit unit111119 = Unit.INSTANCE;
                    }
                }
                if (t0Var.c(i2Var2.w())) {
                    mVarA2.s(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i2111119 = i17;
                        T t1111111111 = snapshotStateList.get(i2111119);
                        SnapshotStateList snapshotStateList1111110 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111110 = animatedContentTransitionScopeImpl;
                        t0Var.x(t1111111111, v1.v.e(-23915175, true, new f(i2Var2, t1111111111, function7, animatedContentTransitionScopeImpl1111110, snapshotStateList1111110, function6), mVarA2, 54));
                        i17 = i2111119 + 1;
                        i2Var2 = i2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111110;
                        size = size;
                        snapshotStateList = snapshotStateList1111110;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    mVarA2.q();
                } else {
                    mVarA2.s(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i21111110 = i17;
                        T t1111111112 = snapshotStateList.get(i21111110);
                        SnapshotStateList snapshotStateList1111111 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111111 = animatedContentTransitionScopeImpl;
                        t0Var.x(t1111111112, v1.v.e(-23915175, true, new f(i2Var2, t1111111112, function7, animatedContentTransitionScopeImpl1111111, snapshotStateList1111111, function6), mVarA2, 54));
                        i17 = i21111110 + 1;
                        i2Var2 = i2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111111;
                        size = size;
                        snapshotStateList = snapshotStateList1111111;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    mVarA2.q();
                }
                zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                objN4 = mVarA2.N();
                if (zChanged) {
                    objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN4);
                } else {
                    objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN4);
                }
                androidx.compose.ui.e eVarThen1110 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                objN5 = mVarA2.N();
                if (objN5 == p008n1.m.INSTANCE.a()) {
                    objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN5);
                }
                androidx.compose.animation.b bVar1110 = (androidx.compose.animation.b) objN5;
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                i0 i0VarF1110 = mVarA2.f();
                androidx.compose.ui.e eVarE1110 = androidx.compose.ui.c.e(mVarA2, eVarThen1110);
                z2.g.Companion aVar1110 = z2.g.INSTANCE;
                function0A = aVar1110.a();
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
                z4.b(mVarA, bVar1110, aVar1110.e());
                z4.b(mVarA, i0VarF1110, aVar1110.g());
                function2B = aVar1110.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE1110, aVar1110.f());
                mVarA2.s(-860173498);
                size2 = snapshotStateList2.size();
                while (i19 < size2) {
                    T t1111111113 = snapshotStateList2.get(i19);
                    mVarA2.R(-2026002954, function5.invoke(t1111111113));
                    function9 = (Function2) t0Var.e(t1111111113);
                    if (function9 == null) {
                        mVarA2.s(1618454323);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-2026001778);
                        function9.invoke(mVarA2, Integer.valueOf(i18));
                        mVarA2.q();
                        Unit unit1111110 = Unit.INSTANCE;
                    }
                    mVarA2.W();
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar4 = eVar6;
            } else {
                mVarA2.n();
                eVar4 = eVar3;
                function7 = function3;
            }
            eVar5 = eVarO;
            function8 = function5;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
            }
        }
        i8 |= 24576;
        function5 = function2;
        if ((i7 & 16) != 0) {
            if ((i6 & 196608) == 0) {
                function6 = function4;
                if (mVarA2.P(function6)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
            if ((74899 & i8) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i21 != 0) {
                    eVar6 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar6 = eVar3;
                }
                if (i9 != 0) {
                    objN7 = mVarA2.N();
                    if (objN7 == p008n1.m.INSTANCE.a()) {
                        objN7 = d.f2786l;
                        mVarA2.G(objN7);
                    }
                    function7 = (Function1) objN7;
                } else {
                    function7 = function3;
                }
                if (i11 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                }
                if (i13 != 0) {
                    objN6 = mVarA2.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = e.f2787l;
                        mVarA2.G(objN6);
                    }
                    function5 = (Function1) objN6;
                }
                if (w.P()) {
                    w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                }
                tVar = (t) mVarA2.l(g1.l());
                i16 = i8 & 14;
                if (i16 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objN = mVarA2.N();
                if (z6) {
                    objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                    mVarA2.G(objN);
                } else {
                    objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                    mVarA2.G(objN);
                }
                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
                if (i16 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objN2 = mVarA2.N();
                if (z7) {
                    objN2 = j4.g(i2Var2.p());
                    mVarA2.G(objN2);
                } else {
                    objN2 = j4.g(i2Var2.p());
                    mVarA2.G(objN2);
                }
                snapshotStateList = (SnapshotStateList) objN2;
                if (i16 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objN3 = mVarA2.N();
                if (z8) {
                    objN3 = androidx.collection.g1.c();
                    mVarA2.G(objN3);
                } else {
                    objN3 = androidx.collection.g1.c();
                    mVarA2.G(objN3);
                }
                t0Var = (t0) objN3;
                if (!snapshotStateList.contains(i2Var2.p())) {
                    snapshotStateList.clear();
                    snapshotStateList.add(i2Var2.p());
                }
                if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                    if (snapshotStateList.size() == 1) {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    } else {
                        snapshotStateList.clear();
                        snapshotStateList.add(i2Var2.p());
                    }
                    if (t0Var.get_size() == 1) {
                        t0Var.k();
                    } else {
                        t0Var.k();
                    }
                    animatedContentTransitionScopeImpl.k(eVarO);
                    animatedContentTransitionScopeImpl.l(tVar);
                }
                if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                    it = snapshotStateList.iterator();
                    i20 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        snapshotStateList.add(i2Var2.w());
                    } else {
                        snapshotStateList.set(i20, i2Var2.w());
                        Unit unit1111111 = Unit.INSTANCE;
                    }
                }
                if (t0Var.c(i2Var2.w())) {
                    mVarA2.s(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i21111111 = i17;
                        T t1111111114 = snapshotStateList.get(i21111111);
                        SnapshotStateList snapshotStateList1111112 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111112 = animatedContentTransitionScopeImpl;
                        t0Var.x(t1111111114, v1.v.e(-23915175, true, new f(i2Var2, t1111111114, function7, animatedContentTransitionScopeImpl1111112, snapshotStateList1111112, function6), mVarA2, 54));
                        i17 = i21111111 + 1;
                        i2Var2 = i2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111112;
                        size = size;
                        snapshotStateList = snapshotStateList1111112;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    mVarA2.q();
                } else {
                    mVarA2.s(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i21111112 = i17;
                        T t1111111115 = snapshotStateList.get(i21111112);
                        SnapshotStateList snapshotStateList1111113 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111113 = animatedContentTransitionScopeImpl;
                        t0Var.x(t1111111115, v1.v.e(-23915175, true, new f(i2Var2, t1111111115, function7, animatedContentTransitionScopeImpl1111113, snapshotStateList1111113, function6), mVarA2, 54));
                        i17 = i21111112 + 1;
                        i2Var2 = i2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111113;
                        size = size;
                        snapshotStateList = snapshotStateList1111113;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    mVarA2.q();
                }
                zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
                objN4 = mVarA2.N();
                if (zChanged) {
                    objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN4);
                } else {
                    objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN4);
                }
                androidx.compose.ui.e eVarThen1111 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
                objN5 = mVarA2.N();
                if (objN5 == p008n1.m.INSTANCE.a()) {
                    objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                    mVarA2.G(objN5);
                }
                androidx.compose.animation.b bVar1111 = (androidx.compose.animation.b) objN5;
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
                i0 i0VarF1111 = mVarA2.f();
                androidx.compose.ui.e eVarE1111 = androidx.compose.ui.c.e(mVarA2, eVarThen1111);
                z2.g.Companion aVar1111 = z2.g.INSTANCE;
                function0A = aVar1111.a();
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
                z4.b(mVarA, bVar1111, aVar1111.e());
                z4.b(mVarA, i0VarF1111, aVar1111.g());
                function2B = aVar1111.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE1111, aVar1111.f());
                mVarA2.s(-860173498);
                size2 = snapshotStateList2.size();
                while (i19 < size2) {
                    T t1111111116 = snapshotStateList2.get(i19);
                    mVarA2.R(-2026002954, function5.invoke(t1111111116));
                    function9 = (Function2) t0Var.e(t1111111116);
                    if (function9 == null) {
                        mVarA2.s(1618454323);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-2026001778);
                        function9.invoke(mVarA2, Integer.valueOf(i18));
                        mVarA2.q();
                        Unit unit1111112 = Unit.INSTANCE;
                    }
                    mVarA2.W();
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                eVar4 = eVar6;
            } else {
                mVarA2.n();
                eVar4 = eVar3;
                function7 = function3;
            }
            eVar5 = eVarO;
            function8 = function5;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
            }
        }
        i8 |= 196608;
        function6 = function4;
        if ((74899 & i8) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA2.e(z5, i8 & 1)) {
            if (i21 != 0) {
                eVar6 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar6 = eVar3;
            }
            if (i9 != 0) {
                objN7 = mVarA2.N();
                if (objN7 == p008n1.m.INSTANCE.a()) {
                    objN7 = d.f2786l;
                    mVarA2.G(objN7);
                }
                function7 = (Function1) objN7;
            } else {
                function7 = function3;
            }
            if (i11 != 0) {
                eVarO = b2.e.INSTANCE.o();
            }
            if (i13 != 0) {
                objN6 = mVarA2.N();
                if (objN6 == p008n1.m.INSTANCE.a()) {
                    objN6 = e.f2787l;
                    mVarA2.G(objN6);
                }
                function5 = (Function1) objN6;
            }
            if (w.P()) {
                w.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
            }
            tVar = (t) mVarA2.l(g1.l());
            i16 = i8 & 14;
            if (i16 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            objN = mVarA2.N();
            if (z6) {
                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                mVarA2.G(objN);
            } else {
                objN = new AnimatedContentTransitionScopeImpl(i2Var2, eVarO, tVar);
                mVarA2.G(objN);
            }
            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objN;
            if (i16 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            objN2 = mVarA2.N();
            if (z7) {
                objN2 = j4.g(i2Var2.p());
                mVarA2.G(objN2);
            } else {
                objN2 = j4.g(i2Var2.p());
                mVarA2.G(objN2);
            }
            snapshotStateList = (SnapshotStateList) objN2;
            if (i16 == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            objN3 = mVarA2.N();
            if (z8) {
                objN3 = androidx.collection.g1.c();
                mVarA2.G(objN3);
            } else {
                objN3 = androidx.collection.g1.c();
                mVarA2.G(objN3);
            }
            t0Var = (t0) objN3;
            if (!snapshotStateList.contains(i2Var2.p())) {
                snapshotStateList.clear();
                snapshotStateList.add(i2Var2.p());
            }
            if (Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                if (snapshotStateList.size() == 1) {
                    snapshotStateList.clear();
                    snapshotStateList.add(i2Var2.p());
                } else {
                    snapshotStateList.clear();
                    snapshotStateList.add(i2Var2.p());
                }
                if (t0Var.get_size() == 1) {
                    t0Var.k();
                } else {
                    t0Var.k();
                }
                animatedContentTransitionScopeImpl.k(eVarO);
                animatedContentTransitionScopeImpl.l(tVar);
            }
            if (!Intrinsics.areEqual(i2Var2.p(), i2Var2.w())) {
                it = snapshotStateList.iterator();
                i20 = 0;
                while (true) {
                    if (it.hasNext()) {
                        i20 = -1;
                        break;
                    } else {
                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(i2Var2.w()))) {
                            break;
                            break;
                        }
                        i20++;
                    }
                }
                if (i20 == -1) {
                    snapshotStateList.add(i2Var2.w());
                } else {
                    snapshotStateList.set(i20, i2Var2.w());
                    Unit unit1111113 = Unit.INSTANCE;
                }
            }
            if (t0Var.c(i2Var2.w())) {
                mVarA2.s(1966468977);
                t0Var.k();
                size = snapshotStateList.size();
                i17 = 0;
                while (i17 < size) {
                    int i21111113 = i17;
                    T t1111111117 = snapshotStateList.get(i21111113);
                    SnapshotStateList snapshotStateList1111114 = snapshotStateList;
                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111114 = animatedContentTransitionScopeImpl;
                    t0Var.x(t1111111117, v1.v.e(-23915175, true, new f(i2Var2, t1111111117, function7, animatedContentTransitionScopeImpl1111114, snapshotStateList1111114, function6), mVarA2, 54));
                    i17 = i21111113 + 1;
                    i2Var2 = i2Var;
                    function6 = function4;
                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111114;
                    size = size;
                    snapshotStateList = snapshotStateList1111114;
                }
                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                snapshotStateList2 = snapshotStateList;
                i18 = 0;
                mVarA2.q();
            } else {
                mVarA2.s(1966468977);
                t0Var.k();
                size = snapshotStateList.size();
                i17 = 0;
                while (i17 < size) {
                    int i21111114 = i17;
                    T t1111111118 = snapshotStateList.get(i21111114);
                    SnapshotStateList snapshotStateList1111115 = snapshotStateList;
                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111115 = animatedContentTransitionScopeImpl;
                    t0Var.x(t1111111118, v1.v.e(-23915175, true, new f(i2Var2, t1111111118, function7, animatedContentTransitionScopeImpl1111115, snapshotStateList1111115, function6), mVarA2, 54));
                    i17 = i21111114 + 1;
                    i2Var2 = i2Var;
                    function6 = function4;
                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111115;
                    size = size;
                    snapshotStateList = snapshotStateList1111115;
                }
                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                snapshotStateList2 = snapshotStateList;
                i18 = 0;
                mVarA2.q();
            }
            zChanged = mVarA2.changed(i2Var.u()) | mVarA2.changed(animatedContentTransitionScopeImpl2);
            objN4 = mVarA2.N();
            if (zChanged) {
                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                mVarA2.G(objN4);
            } else {
                objN4 = (p010z.i) function7.invoke(animatedContentTransitionScopeImpl2);
                mVarA2.G(objN4);
            }
            androidx.compose.ui.e eVarThen1112 = eVar6.then(animatedContentTransitionScopeImpl2.e((p010z.i) objN4, mVarA2, i18));
            objN5 = mVarA2.N();
            if (objN5 == p008n1.m.INSTANCE.a()) {
                objN5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                mVarA2.G(objN5);
            }
            androidx.compose.animation.b bVar1112 = (androidx.compose.animation.b) objN5;
            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, i18));
            i0 i0VarF1112 = mVarA2.f();
            androidx.compose.ui.e eVarE1112 = androidx.compose.ui.c.e(mVarA2, eVarThen1112);
            z2.g.Companion aVar1112 = z2.g.INSTANCE;
            function0A = aVar1112.a();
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
            z4.b(mVarA, bVar1112, aVar1112.e());
            z4.b(mVarA, i0VarF1112, aVar1112.g());
            function2B = aVar1112.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE1112, aVar1112.f());
            mVarA2.s(-860173498);
            size2 = snapshotStateList2.size();
            while (i19 < size2) {
                T t1111111119 = snapshotStateList2.get(i19);
                mVarA2.R(-2026002954, function5.invoke(t1111111119));
                function9 = (Function2) t0Var.e(t1111111119);
                if (function9 == null) {
                    mVarA2.s(1618454323);
                    mVarA2.q();
                } else {
                    mVarA2.s(-2026001778);
                    function9.invoke(mVarA2, Integer.valueOf(i18));
                    mVarA2.q();
                    Unit unit1111114 = Unit.INSTANCE;
                }
                mVarA2.W();
            }
            mVarA2.q();
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            eVar4 = eVar6;
        } else {
            mVarA2.n();
            eVar4 = eVar3;
            function7 = function3;
        }
        eVar5 = eVarO;
        function8 = function5;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new g(i2Var, eVar4, function7, eVar5, function8, function4, i6, i7));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0121  */
    /* JADX WARN: Code duplicated, block: B:102:0x0124  */
    /* JADX WARN: Code duplicated, block: B:104:0x0128  */
    /* JADX WARN: Code duplicated, block: B:106:0x0134  */
    /* JADX WARN: Code duplicated, block: B:110:0x0142  */
    /* JADX WARN: Code duplicated, block: B:113:0x016f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0178  */
    /* JADX WARN: Code duplicated, block: B:119:0x0188  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:64:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:75:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:84:0x00df  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:94:0x0105  */
    /* JADX WARN: Code duplicated, block: B:96:0x010e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x011d  */
    public static final <S> void b(S s5, @Nullable androidx.compose.ui.e eVar, @Nullable Function1<? super androidx.compose.animation.d<S>, p010z.i> function1, @Nullable b2.e eVar2, @Nullable String str, @Nullable Function1<? super S, ? extends Object> function2, @NotNull Function4<? super p010z.b, ? super S, ? super p008n1.m, ? super Integer, Unit> function4, @Nullable p008n1.m mVar, int i6, int i7) {
        int i8;
        int i9;
        Function1<? super androidx.compose.animation.d<S>, p010z.i> function3;
        int i10;
        int i11;
        b2.e eVar3;
        int i12;
        int i13;
        int i14;
        int i15;
        Function1<? super S, ? extends Object> function5;
        int i16;
        Function4<? super p010z.b, ? super S, ? super p008n1.m, ? super Integer, Unit> function6;
        int i17;
        boolean z5;
        androidx.compose.ui.e eVar4;
        String str2;
        Function1<? super androidx.compose.animation.d<S>, p010z.i> function7;
        b2.e eVar5;
        Function1<? super S, ? extends Object> function8;
        w3 w3VarC;
        int i18;
        androidx.compose.ui.e eVar6;
        Function1<? super androidx.compose.animation.d<S>, p010z.i> function9;
        int i19;
        b2.e eVarO;
        String str3;
        Object objN;
        Object objN2;
        p008n1.m mVarA = mVar.A(1501828832);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? mVarA.changed(s5) : mVarA.P(s5) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i20 = i7 & 2;
        if (i20 == 0) {
            if ((i6 & 48) == 0) {
                i8 |= mVarA.changed(eVar) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    function3 = function1;
                    if (mVarA.P(function3)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        eVar3 = eVar2;
                        if (mVarA.changed(eVar3)) {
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
                        i15 = i7 & 32;
                        if (i15 != 0) {
                            if ((196608 & i6) == 0) {
                                function5 = function2;
                                if (mVarA.P(function5)) {
                                    i16 = 131072;
                                } else {
                                    i16 = 65536;
                                }
                                i8 |= i16;
                            }
                            if ((i7 & 64) != 0) {
                                if ((i6 & 1572864) == 0) {
                                    function6 = function4;
                                    if (mVarA.P(function6)) {
                                        i17 = 1048576;
                                    } else {
                                        i17 = 524288;
                                    }
                                    i8 |= i17;
                                }
                                if ((i8 & 599187) != 599186) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (mVarA.e(z5, i8 & 1)) {
                                    if (i20 != 0) {
                                        eVar6 = androidx.compose.ui.e.INSTANCE;
                                        i18 = i13;
                                    } else {
                                        i18 = i13;
                                        eVar6 = eVar;
                                    }
                                    if (i9 != 0) {
                                        objN2 = mVarA.N();
                                        if (objN2 == p008n1.m.INSTANCE.a()) {
                                            objN2 = C0021a.f2775l;
                                            mVarA.G(objN2);
                                        }
                                        function9 = (Function1) objN2;
                                    } else {
                                        function9 = function3;
                                    }
                                    if (i11 != 0) {
                                        eVarO = b2.e.INSTANCE.o();
                                        i19 = i15;
                                    } else {
                                        i19 = i15;
                                        eVarO = eVar3;
                                    }
                                    if (i18 != 0) {
                                        str3 = "AnimatedContent";
                                    } else {
                                        str3 = str;
                                    }
                                    if (i19 != 0) {
                                        objN = mVarA.N();
                                        if (objN == p008n1.m.INSTANCE.a()) {
                                            objN = b.f2776l;
                                            mVarA.G(objN);
                                        }
                                        function5 = (Function1) objN;
                                    }
                                    if (w.P()) {
                                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                    }
                                    i2 i2VarZ = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                                    int i21 = i8 & 8176;
                                    int i22 = i8 >> 3;
                                    a(i2VarZ, eVar6, function9, eVarO, function5, function6, mVarA, i21 | (57344 & i22) | (i22 & 458752), 0);
                                    if (w.P()) {
                                        w.X();
                                    }
                                    str2 = str3;
                                    eVar4 = eVar6;
                                    function7 = function9;
                                    eVar5 = eVarO;
                                } else {
                                    mVarA.n();
                                    eVar4 = eVar;
                                    str2 = str;
                                    function7 = function3;
                                    eVar5 = eVar3;
                                }
                                function8 = function5;
                                w3VarC = mVarA.C();
                                if (w3VarC != null) {
                                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                                }
                            }
                            i8 |= 1572864;
                            function6 = function4;
                            if ((i8 & 599187) != 599186) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (mVarA.e(z5, i8 & 1)) {
                                if (i20 != 0) {
                                    eVar6 = androidx.compose.ui.e.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    eVar6 = eVar;
                                }
                                if (i9 != 0) {
                                    objN2 = mVarA.N();
                                    if (objN2 == p008n1.m.INSTANCE.a()) {
                                        objN2 = C0021a.f2775l;
                                        mVarA.G(objN2);
                                    }
                                    function9 = (Function1) objN2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = b2.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar3;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objN = mVarA.N();
                                    if (objN == p008n1.m.INSTANCE.a()) {
                                        objN = b.f2776l;
                                        mVarA.G(objN);
                                    }
                                    function5 = (Function1) objN;
                                }
                                if (w.P()) {
                                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                i2 i2VarZ2 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                                int i23 = i8 & 8176;
                                int i24 = i8 >> 3;
                                a(i2VarZ2, eVar6, function9, eVarO, function5, function6, mVarA, i23 | (57344 & i24) | (i24 & 458752), 0);
                                if (w.P()) {
                                    w.X();
                                }
                                str2 = str3;
                                eVar4 = eVar6;
                                function7 = function9;
                                eVar5 = eVarO;
                            } else {
                                mVarA.n();
                                eVar4 = eVar;
                                str2 = str;
                                function7 = function3;
                                eVar5 = eVar3;
                            }
                            function8 = function5;
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 196608;
                        function5 = function2;
                        if ((i7 & 64) != 0) {
                            if ((i6 & 1572864) == 0) {
                                function6 = function4;
                                if (mVarA.P(function6)) {
                                    i17 = 1048576;
                                } else {
                                    i17 = 524288;
                                }
                                i8 |= i17;
                            }
                            if ((i8 & 599187) != 599186) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (mVarA.e(z5, i8 & 1)) {
                                if (i20 != 0) {
                                    eVar6 = androidx.compose.ui.e.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    eVar6 = eVar;
                                }
                                if (i9 != 0) {
                                    objN2 = mVarA.N();
                                    if (objN2 == p008n1.m.INSTANCE.a()) {
                                        objN2 = C0021a.f2775l;
                                        mVarA.G(objN2);
                                    }
                                    function9 = (Function1) objN2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = b2.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar3;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objN = mVarA.N();
                                    if (objN == p008n1.m.INSTANCE.a()) {
                                        objN = b.f2776l;
                                        mVarA.G(objN);
                                    }
                                    function5 = (Function1) objN;
                                }
                                if (w.P()) {
                                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                i2 i2VarZ3 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                                int i25 = i8 & 8176;
                                int i26 = i8 >> 3;
                                a(i2VarZ3, eVar6, function9, eVarO, function5, function6, mVarA, i25 | (57344 & i26) | (i26 & 458752), 0);
                                if (w.P()) {
                                    w.X();
                                }
                                str2 = str3;
                                eVar4 = eVar6;
                                function7 = function9;
                                eVar5 = eVarO;
                            } else {
                                mVarA.n();
                                eVar4 = eVar;
                                str2 = str;
                                function7 = function3;
                                eVar5 = eVar3;
                            }
                            function8 = function5;
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 1572864;
                        function6 = function4;
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ4 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i27 = i8 & 8176;
                            int i28 = i8 >> 3;
                            a(i2VarZ4, eVar6, function9, eVarO, function5, function6, mVarA, i27 | (57344 & i28) | (i28 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 24576;
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (mVarA.P(function5)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 64) != 0) {
                            if ((i6 & 1572864) == 0) {
                                function6 = function4;
                                if (mVarA.P(function6)) {
                                    i17 = 1048576;
                                } else {
                                    i17 = 524288;
                                }
                                i8 |= i17;
                            }
                            if ((i8 & 599187) != 599186) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (mVarA.e(z5, i8 & 1)) {
                                if (i20 != 0) {
                                    eVar6 = androidx.compose.ui.e.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    eVar6 = eVar;
                                }
                                if (i9 != 0) {
                                    objN2 = mVarA.N();
                                    if (objN2 == p008n1.m.INSTANCE.a()) {
                                        objN2 = C0021a.f2775l;
                                        mVarA.G(objN2);
                                    }
                                    function9 = (Function1) objN2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = b2.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar3;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objN = mVarA.N();
                                    if (objN == p008n1.m.INSTANCE.a()) {
                                        objN = b.f2776l;
                                        mVarA.G(objN);
                                    }
                                    function5 = (Function1) objN;
                                }
                                if (w.P()) {
                                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                i2 i2VarZ5 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                                int i29 = i8 & 8176;
                                int i210 = i8 >> 3;
                                a(i2VarZ5, eVar6, function9, eVarO, function5, function6, mVarA, i29 | (57344 & i210) | (i210 & 458752), 0);
                                if (w.P()) {
                                    w.X();
                                }
                                str2 = str3;
                                eVar4 = eVar6;
                                function7 = function9;
                                eVar5 = eVarO;
                            } else {
                                mVarA.n();
                                eVar4 = eVar;
                                str2 = str;
                                function7 = function3;
                                eVar5 = eVar3;
                            }
                            function8 = function5;
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 1572864;
                        function6 = function4;
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ6 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i211 = i8 & 8176;
                            int i212 = i8 >> 3;
                            a(i2VarZ6, eVar6, function9, eVarO, function5, function6, mVarA, i211 | (57344 & i212) | (i212 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (mVarA.P(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ7 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i213 = i8 & 8176;
                            int i214 = i8 >> 3;
                            a(i2VarZ7, eVar6, function9, eVarO, function5, function6, mVarA, i213 | (57344 & i214) | (i214 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ8 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i215 = i8 & 8176;
                        int i216 = i8 >> 3;
                        a(i2VarZ8, eVar6, function9, eVarO, function5, function6, mVarA, i215 | (57344 & i216) | (i216 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 3072;
                eVar3 = eVar2;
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
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (mVarA.P(function5)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 64) != 0) {
                            if ((i6 & 1572864) == 0) {
                                function6 = function4;
                                if (mVarA.P(function6)) {
                                    i17 = 1048576;
                                } else {
                                    i17 = 524288;
                                }
                                i8 |= i17;
                            }
                            if ((i8 & 599187) != 599186) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (mVarA.e(z5, i8 & 1)) {
                                if (i20 != 0) {
                                    eVar6 = androidx.compose.ui.e.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    eVar6 = eVar;
                                }
                                if (i9 != 0) {
                                    objN2 = mVarA.N();
                                    if (objN2 == p008n1.m.INSTANCE.a()) {
                                        objN2 = C0021a.f2775l;
                                        mVarA.G(objN2);
                                    }
                                    function9 = (Function1) objN2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = b2.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar3;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objN = mVarA.N();
                                    if (objN == p008n1.m.INSTANCE.a()) {
                                        objN = b.f2776l;
                                        mVarA.G(objN);
                                    }
                                    function5 = (Function1) objN;
                                }
                                if (w.P()) {
                                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                i2 i2VarZ9 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                                int i217 = i8 & 8176;
                                int i218 = i8 >> 3;
                                a(i2VarZ9, eVar6, function9, eVarO, function5, function6, mVarA, i217 | (57344 & i218) | (i218 & 458752), 0);
                                if (w.P()) {
                                    w.X();
                                }
                                str2 = str3;
                                eVar4 = eVar6;
                                function7 = function9;
                                eVar5 = eVarO;
                            } else {
                                mVarA.n();
                                eVar4 = eVar;
                                str2 = str;
                                function7 = function3;
                                eVar5 = eVar3;
                            }
                            function8 = function5;
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 1572864;
                        function6 = function4;
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ10 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i219 = i8 & 8176;
                            int i2110 = i8 >> 3;
                            a(i2VarZ10, eVar6, function9, eVarO, function5, function6, mVarA, i219 | (57344 & i2110) | (i2110 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (mVarA.P(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ11 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i2111 = i8 & 8176;
                            int i2112 = i8 >> 3;
                            a(i2VarZ11, eVar6, function9, eVarO, function5, function6, mVarA, i2111 | (57344 & i2112) | (i2112 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ12 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i2113 = i8 & 8176;
                        int i2114 = i8 >> 3;
                        a(i2VarZ12, eVar6, function9, eVarO, function5, function6, mVarA, i2113 | (57344 & i2114) | (i2114 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA.P(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (mVarA.P(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ13 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i2115 = i8 & 8176;
                            int i2116 = i8 >> 3;
                            a(i2VarZ13, eVar6, function9, eVarO, function5, function6, mVarA, i2115 | (57344 & i2116) | (i2116 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ14 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i2117 = i8 & 8176;
                        int i2118 = i8 >> 3;
                        a(i2VarZ14, eVar6, function9, eVarO, function5, function6, mVarA, i2117 | (57344 & i2118) | (i2118 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ15 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i2119 = i8 & 8176;
                        int i21110 = i8 >> 3;
                        a(i2VarZ15, eVar6, function9, eVarO, function5, function6, mVarA, i2119 | (57344 & i21110) | (i21110 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ16 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i21111 = i8 & 8176;
                    int i21112 = i8 >> 3;
                    a(i2VarZ16, eVar6, function9, eVarO, function5, function6, mVarA, i21111 | (57344 & i21112) | (i21112 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 384;
            function3 = function1;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    eVar3 = eVar2;
                    if (mVarA.changed(eVar3)) {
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
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (mVarA.P(function5)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 64) != 0) {
                            if ((i6 & 1572864) == 0) {
                                function6 = function4;
                                if (mVarA.P(function6)) {
                                    i17 = 1048576;
                                } else {
                                    i17 = 524288;
                                }
                                i8 |= i17;
                            }
                            if ((i8 & 599187) != 599186) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (mVarA.e(z5, i8 & 1)) {
                                if (i20 != 0) {
                                    eVar6 = androidx.compose.ui.e.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    eVar6 = eVar;
                                }
                                if (i9 != 0) {
                                    objN2 = mVarA.N();
                                    if (objN2 == p008n1.m.INSTANCE.a()) {
                                        objN2 = C0021a.f2775l;
                                        mVarA.G(objN2);
                                    }
                                    function9 = (Function1) objN2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = b2.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar3;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objN = mVarA.N();
                                    if (objN == p008n1.m.INSTANCE.a()) {
                                        objN = b.f2776l;
                                        mVarA.G(objN);
                                    }
                                    function5 = (Function1) objN;
                                }
                                if (w.P()) {
                                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                i2 i2VarZ17 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                                int i21113 = i8 & 8176;
                                int i21114 = i8 >> 3;
                                a(i2VarZ17, eVar6, function9, eVarO, function5, function6, mVarA, i21113 | (57344 & i21114) | (i21114 & 458752), 0);
                                if (w.P()) {
                                    w.X();
                                }
                                str2 = str3;
                                eVar4 = eVar6;
                                function7 = function9;
                                eVar5 = eVarO;
                            } else {
                                mVarA.n();
                                eVar4 = eVar;
                                str2 = str;
                                function7 = function3;
                                eVar5 = eVar3;
                            }
                            function8 = function5;
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 1572864;
                        function6 = function4;
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ18 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i21115 = i8 & 8176;
                            int i21116 = i8 >> 3;
                            a(i2VarZ18, eVar6, function9, eVarO, function5, function6, mVarA, i21115 | (57344 & i21116) | (i21116 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (mVarA.P(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ19 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i21117 = i8 & 8176;
                            int i21118 = i8 >> 3;
                            a(i2VarZ19, eVar6, function9, eVarO, function5, function6, mVarA, i21117 | (57344 & i21118) | (i21118 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ110 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i21119 = i8 & 8176;
                        int i211110 = i8 >> 3;
                        a(i2VarZ110, eVar6, function9, eVarO, function5, function6, mVarA, i21119 | (57344 & i211110) | (i211110 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA.P(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (mVarA.P(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ111 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i211111 = i8 & 8176;
                            int i211112 = i8 >> 3;
                            a(i2VarZ111, eVar6, function9, eVarO, function5, function6, mVarA, i211111 | (57344 & i211112) | (i211112 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ112 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i211113 = i8 & 8176;
                        int i211114 = i8 >> 3;
                        a(i2VarZ112, eVar6, function9, eVarO, function5, function6, mVarA, i211113 | (57344 & i211114) | (i211114 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ113 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i211115 = i8 & 8176;
                        int i211116 = i8 >> 3;
                        a(i2VarZ113, eVar6, function9, eVarO, function5, function6, mVarA, i211115 | (57344 & i211116) | (i211116 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ114 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i211117 = i8 & 8176;
                    int i211118 = i8 >> 3;
                    a(i2VarZ114, eVar6, function9, eVarO, function5, function6, mVarA, i211117 | (57344 & i211118) | (i211118 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 3072;
            eVar3 = eVar2;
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
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA.P(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (mVarA.P(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ115 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i211119 = i8 & 8176;
                            int i2111110 = i8 >> 3;
                            a(i2VarZ115, eVar6, function9, eVarO, function5, function6, mVarA, i211119 | (57344 & i2111110) | (i2111110 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ116 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i2111111 = i8 & 8176;
                        int i2111112 = i8 >> 3;
                        a(i2VarZ116, eVar6, function9, eVarO, function5, function6, mVarA, i2111111 | (57344 & i2111112) | (i2111112 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ117 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i2111113 = i8 & 8176;
                        int i2111114 = i8 >> 3;
                        a(i2VarZ117, eVar6, function9, eVarO, function5, function6, mVarA, i2111113 | (57344 & i2111114) | (i2111114 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ118 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i2111115 = i8 & 8176;
                    int i2111116 = i8 >> 3;
                    a(i2VarZ118, eVar6, function9, eVarO, function5, function6, mVarA, i2111115 | (57344 & i2111116) | (i2111116 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            i15 = i7 & 32;
            if (i15 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (mVarA.P(function5)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ119 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i2111117 = i8 & 8176;
                        int i2111118 = i8 >> 3;
                        a(i2VarZ119, eVar6, function9, eVarO, function5, function6, mVarA, i2111117 | (57344 & i2111118) | (i2111118 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ1110 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i2111119 = i8 & 8176;
                    int i21111110 = i8 >> 3;
                    a(i2VarZ1110, eVar6, function9, eVarO, function5, function6, mVarA, i2111119 | (57344 & i21111110) | (i21111110 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    function6 = function4;
                    if (mVarA.P(function6)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ1111 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i21111111 = i8 & 8176;
                    int i21111112 = i8 >> 3;
                    a(i2VarZ1111, eVar6, function9, eVarO, function5, function6, mVarA, i21111111 | (57344 & i21111112) | (i21111112 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 1572864;
            function6 = function4;
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i20 != 0) {
                    eVar6 = androidx.compose.ui.e.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    eVar6 = eVar;
                }
                if (i9 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = C0021a.f2775l;
                        mVarA.G(objN2);
                    }
                    function9 = (Function1) objN2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar3;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = b.f2776l;
                        mVarA.G(objN);
                    }
                    function5 = (Function1) objN;
                }
                if (w.P()) {
                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                i2 i2VarZ1112 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                int i21111113 = i8 & 8176;
                int i21111114 = i8 >> 3;
                a(i2VarZ1112, eVar6, function9, eVarO, function5, function6, mVarA, i21111113 | (57344 & i21111114) | (i21111114 & 458752), 0);
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar4 = eVar6;
                function7 = function9;
                eVar5 = eVarO;
            } else {
                mVarA.n();
                eVar4 = eVar;
                str2 = str;
                function7 = function3;
                eVar5 = eVar3;
            }
            function8 = function5;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 48;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                function3 = function1;
                if (mVarA.P(function3)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    eVar3 = eVar2;
                    if (mVarA.changed(eVar3)) {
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
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (mVarA.P(function5)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 64) != 0) {
                            if ((i6 & 1572864) == 0) {
                                function6 = function4;
                                if (mVarA.P(function6)) {
                                    i17 = 1048576;
                                } else {
                                    i17 = 524288;
                                }
                                i8 |= i17;
                            }
                            if ((i8 & 599187) != 599186) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (mVarA.e(z5, i8 & 1)) {
                                if (i20 != 0) {
                                    eVar6 = androidx.compose.ui.e.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    eVar6 = eVar;
                                }
                                if (i9 != 0) {
                                    objN2 = mVarA.N();
                                    if (objN2 == p008n1.m.INSTANCE.a()) {
                                        objN2 = C0021a.f2775l;
                                        mVarA.G(objN2);
                                    }
                                    function9 = (Function1) objN2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = b2.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar3;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objN = mVarA.N();
                                    if (objN == p008n1.m.INSTANCE.a()) {
                                        objN = b.f2776l;
                                        mVarA.G(objN);
                                    }
                                    function5 = (Function1) objN;
                                }
                                if (w.P()) {
                                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                i2 i2VarZ1113 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                                int i21111115 = i8 & 8176;
                                int i21111116 = i8 >> 3;
                                a(i2VarZ1113, eVar6, function9, eVarO, function5, function6, mVarA, i21111115 | (57344 & i21111116) | (i21111116 & 458752), 0);
                                if (w.P()) {
                                    w.X();
                                }
                                str2 = str3;
                                eVar4 = eVar6;
                                function7 = function9;
                                eVar5 = eVarO;
                            } else {
                                mVarA.n();
                                eVar4 = eVar;
                                str2 = str;
                                function7 = function3;
                                eVar5 = eVar3;
                            }
                            function8 = function5;
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 1572864;
                        function6 = function4;
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ1114 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i21111117 = i8 & 8176;
                            int i21111118 = i8 >> 3;
                            a(i2VarZ1114, eVar6, function9, eVarO, function5, function6, mVarA, i21111117 | (57344 & i21111118) | (i21111118 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (mVarA.P(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ1115 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i21111119 = i8 & 8176;
                            int i211111110 = i8 >> 3;
                            a(i2VarZ1115, eVar6, function9, eVarO, function5, function6, mVarA, i21111119 | (57344 & i211111110) | (i211111110 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ1116 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i211111111 = i8 & 8176;
                        int i211111112 = i8 >> 3;
                        a(i2VarZ1116, eVar6, function9, eVarO, function5, function6, mVarA, i211111111 | (57344 & i211111112) | (i211111112 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA.P(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (mVarA.P(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ1117 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i211111113 = i8 & 8176;
                            int i211111114 = i8 >> 3;
                            a(i2VarZ1117, eVar6, function9, eVarO, function5, function6, mVarA, i211111113 | (57344 & i211111114) | (i211111114 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ1118 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i211111115 = i8 & 8176;
                        int i211111116 = i8 >> 3;
                        a(i2VarZ1118, eVar6, function9, eVarO, function5, function6, mVarA, i211111115 | (57344 & i211111116) | (i211111116 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ1119 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i211111117 = i8 & 8176;
                        int i211111118 = i8 >> 3;
                        a(i2VarZ1119, eVar6, function9, eVarO, function5, function6, mVarA, i211111117 | (57344 & i211111118) | (i211111118 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ11110 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i211111119 = i8 & 8176;
                    int i2111111110 = i8 >> 3;
                    a(i2VarZ11110, eVar6, function9, eVarO, function5, function6, mVarA, i211111119 | (57344 & i2111111110) | (i2111111110 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 3072;
            eVar3 = eVar2;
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
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA.P(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (mVarA.P(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ11111 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i2111111111 = i8 & 8176;
                            int i2111111112 = i8 >> 3;
                            a(i2VarZ11111, eVar6, function9, eVarO, function5, function6, mVarA, i2111111111 | (57344 & i2111111112) | (i2111111112 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ11112 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i2111111113 = i8 & 8176;
                        int i2111111114 = i8 >> 3;
                        a(i2VarZ11112, eVar6, function9, eVarO, function5, function6, mVarA, i2111111113 | (57344 & i2111111114) | (i2111111114 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ11113 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i2111111115 = i8 & 8176;
                        int i2111111116 = i8 >> 3;
                        a(i2VarZ11113, eVar6, function9, eVarO, function5, function6, mVarA, i2111111115 | (57344 & i2111111116) | (i2111111116 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ11114 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i2111111117 = i8 & 8176;
                    int i2111111118 = i8 >> 3;
                    a(i2VarZ11114, eVar6, function9, eVarO, function5, function6, mVarA, i2111111117 | (57344 & i2111111118) | (i2111111118 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            i15 = i7 & 32;
            if (i15 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (mVarA.P(function5)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ11115 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i2111111119 = i8 & 8176;
                        int i21111111110 = i8 >> 3;
                        a(i2VarZ11115, eVar6, function9, eVarO, function5, function6, mVarA, i2111111119 | (57344 & i21111111110) | (i21111111110 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ11116 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i21111111111 = i8 & 8176;
                    int i21111111112 = i8 >> 3;
                    a(i2VarZ11116, eVar6, function9, eVarO, function5, function6, mVarA, i21111111111 | (57344 & i21111111112) | (i21111111112 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    function6 = function4;
                    if (mVarA.P(function6)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ11117 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i21111111113 = i8 & 8176;
                    int i21111111114 = i8 >> 3;
                    a(i2VarZ11117, eVar6, function9, eVarO, function5, function6, mVarA, i21111111113 | (57344 & i21111111114) | (i21111111114 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 1572864;
            function6 = function4;
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i20 != 0) {
                    eVar6 = androidx.compose.ui.e.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    eVar6 = eVar;
                }
                if (i9 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = C0021a.f2775l;
                        mVarA.G(objN2);
                    }
                    function9 = (Function1) objN2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar3;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = b.f2776l;
                        mVarA.G(objN);
                    }
                    function5 = (Function1) objN;
                }
                if (w.P()) {
                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                i2 i2VarZ11118 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                int i21111111115 = i8 & 8176;
                int i21111111116 = i8 >> 3;
                a(i2VarZ11118, eVar6, function9, eVarO, function5, function6, mVarA, i21111111115 | (57344 & i21111111116) | (i21111111116 & 458752), 0);
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar4 = eVar6;
                function7 = function9;
                eVar5 = eVarO;
            } else {
                mVarA.n();
                eVar4 = eVar;
                str2 = str;
                function7 = function3;
                eVar5 = eVar3;
            }
            function8 = function5;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 384;
        function3 = function1;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                eVar3 = eVar2;
                if (mVarA.changed(eVar3)) {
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
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (mVarA.P(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (mVarA.P(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i20 != 0) {
                                eVar6 = androidx.compose.ui.e.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                eVar6 = eVar;
                            }
                            if (i9 != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = C0021a.f2775l;
                                    mVarA.G(objN2);
                                }
                                function9 = (Function1) objN2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = b2.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar3;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = b.f2776l;
                                    mVarA.G(objN);
                                }
                                function5 = (Function1) objN;
                            }
                            if (w.P()) {
                                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            i2 i2VarZ11119 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                            int i21111111117 = i8 & 8176;
                            int i21111111118 = i8 >> 3;
                            a(i2VarZ11119, eVar6, function9, eVarO, function5, function6, mVarA, i21111111117 | (57344 & i21111111118) | (i21111111118 & 458752), 0);
                            if (w.P()) {
                                w.X();
                            }
                            str2 = str3;
                            eVar4 = eVar6;
                            function7 = function9;
                            eVar5 = eVarO;
                        } else {
                            mVarA.n();
                            eVar4 = eVar;
                            str2 = str;
                            function7 = function3;
                            eVar5 = eVar3;
                        }
                        function8 = function5;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ111110 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i21111111119 = i8 & 8176;
                        int i211111111110 = i8 >> 3;
                        a(i2VarZ111110, eVar6, function9, eVarO, function5, function6, mVarA, i21111111119 | (57344 & i211111111110) | (i211111111110 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ111111 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i211111111111 = i8 & 8176;
                        int i211111111112 = i8 >> 3;
                        a(i2VarZ111111, eVar6, function9, eVarO, function5, function6, mVarA, i211111111111 | (57344 & i211111111112) | (i211111111112 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ111112 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i211111111113 = i8 & 8176;
                    int i211111111114 = i8 >> 3;
                    a(i2VarZ111112, eVar6, function9, eVarO, function5, function6, mVarA, i211111111113 | (57344 & i211111111114) | (i211111111114 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            i15 = i7 & 32;
            if (i15 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (mVarA.P(function5)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ111113 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i211111111115 = i8 & 8176;
                        int i211111111116 = i8 >> 3;
                        a(i2VarZ111113, eVar6, function9, eVarO, function5, function6, mVarA, i211111111115 | (57344 & i211111111116) | (i211111111116 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ111114 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i211111111117 = i8 & 8176;
                    int i211111111118 = i8 >> 3;
                    a(i2VarZ111114, eVar6, function9, eVarO, function5, function6, mVarA, i211111111117 | (57344 & i211111111118) | (i211111111118 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    function6 = function4;
                    if (mVarA.P(function6)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ111115 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i211111111119 = i8 & 8176;
                    int i2111111111110 = i8 >> 3;
                    a(i2VarZ111115, eVar6, function9, eVarO, function5, function6, mVarA, i211111111119 | (57344 & i2111111111110) | (i2111111111110 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 1572864;
            function6 = function4;
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i20 != 0) {
                    eVar6 = androidx.compose.ui.e.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    eVar6 = eVar;
                }
                if (i9 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = C0021a.f2775l;
                        mVarA.G(objN2);
                    }
                    function9 = (Function1) objN2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar3;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = b.f2776l;
                        mVarA.G(objN);
                    }
                    function5 = (Function1) objN;
                }
                if (w.P()) {
                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                i2 i2VarZ111116 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                int i2111111111111 = i8 & 8176;
                int i2111111111112 = i8 >> 3;
                a(i2VarZ111116, eVar6, function9, eVarO, function5, function6, mVarA, i2111111111111 | (57344 & i2111111111112) | (i2111111111112 & 458752), 0);
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar4 = eVar6;
                function7 = function9;
                eVar5 = eVarO;
            } else {
                mVarA.n();
                eVar4 = eVar;
                str2 = str;
                function7 = function3;
                eVar5 = eVar3;
            }
            function8 = function5;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 3072;
        eVar3 = eVar2;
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
            i15 = i7 & 32;
            if (i15 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (mVarA.P(function5)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i20 != 0) {
                            eVar6 = androidx.compose.ui.e.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            eVar6 = eVar;
                        }
                        if (i9 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = C0021a.f2775l;
                                mVarA.G(objN2);
                            }
                            function9 = (Function1) objN2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = b2.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar3;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f2776l;
                                mVarA.G(objN);
                            }
                            function5 = (Function1) objN;
                        }
                        if (w.P()) {
                            w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        i2 i2VarZ111117 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        int i2111111111113 = i8 & 8176;
                        int i2111111111114 = i8 >> 3;
                        a(i2VarZ111117, eVar6, function9, eVarO, function5, function6, mVarA, i2111111111113 | (57344 & i2111111111114) | (i2111111111114 & 458752), 0);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar4 = eVar6;
                        function7 = function9;
                        eVar5 = eVarO;
                    } else {
                        mVarA.n();
                        eVar4 = eVar;
                        str2 = str;
                        function7 = function3;
                        eVar5 = eVar3;
                    }
                    function8 = function5;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ111118 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i2111111111115 = i8 & 8176;
                    int i2111111111116 = i8 >> 3;
                    a(i2VarZ111118, eVar6, function9, eVarO, function5, function6, mVarA, i2111111111115 | (57344 & i2111111111116) | (i2111111111116 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    function6 = function4;
                    if (mVarA.P(function6)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ111119 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i2111111111117 = i8 & 8176;
                    int i2111111111118 = i8 >> 3;
                    a(i2VarZ111119, eVar6, function9, eVarO, function5, function6, mVarA, i2111111111117 | (57344 & i2111111111118) | (i2111111111118 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 1572864;
            function6 = function4;
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i20 != 0) {
                    eVar6 = androidx.compose.ui.e.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    eVar6 = eVar;
                }
                if (i9 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = C0021a.f2775l;
                        mVarA.G(objN2);
                    }
                    function9 = (Function1) objN2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar3;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = b.f2776l;
                        mVarA.G(objN);
                    }
                    function5 = (Function1) objN;
                }
                if (w.P()) {
                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                i2 i2VarZ1111110 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                int i2111111111119 = i8 & 8176;
                int i21111111111110 = i8 >> 3;
                a(i2VarZ1111110, eVar6, function9, eVarO, function5, function6, mVarA, i2111111111119 | (57344 & i21111111111110) | (i21111111111110 & 458752), 0);
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar4 = eVar6;
                function7 = function9;
                eVar5 = eVarO;
            } else {
                mVarA.n();
                eVar4 = eVar;
                str2 = str;
                function7 = function3;
                eVar5 = eVar3;
            }
            function8 = function5;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 24576;
        i15 = i7 & 32;
        if (i15 != 0) {
            if ((196608 & i6) == 0) {
                function5 = function2;
                if (mVarA.P(function5)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i8 |= i16;
            }
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    function6 = function4;
                    if (mVarA.P(function6)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i20 != 0) {
                        eVar6 = androidx.compose.ui.e.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        eVar6 = eVar;
                    }
                    if (i9 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = C0021a.f2775l;
                            mVarA.G(objN2);
                        }
                        function9 = (Function1) objN2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = b2.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar3;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f2776l;
                            mVarA.G(objN);
                        }
                        function5 = (Function1) objN;
                    }
                    if (w.P()) {
                        w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    i2 i2VarZ1111111 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    int i21111111111111 = i8 & 8176;
                    int i21111111111112 = i8 >> 3;
                    a(i2VarZ1111111, eVar6, function9, eVarO, function5, function6, mVarA, i21111111111111 | (57344 & i21111111111112) | (i21111111111112 & 458752), 0);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar4 = eVar6;
                    function7 = function9;
                    eVar5 = eVarO;
                } else {
                    mVarA.n();
                    eVar4 = eVar;
                    str2 = str;
                    function7 = function3;
                    eVar5 = eVar3;
                }
                function8 = function5;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 1572864;
            function6 = function4;
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i20 != 0) {
                    eVar6 = androidx.compose.ui.e.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    eVar6 = eVar;
                }
                if (i9 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = C0021a.f2775l;
                        mVarA.G(objN2);
                    }
                    function9 = (Function1) objN2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar3;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = b.f2776l;
                        mVarA.G(objN);
                    }
                    function5 = (Function1) objN;
                }
                if (w.P()) {
                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                i2 i2VarZ1111112 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                int i21111111111113 = i8 & 8176;
                int i21111111111114 = i8 >> 3;
                a(i2VarZ1111112, eVar6, function9, eVarO, function5, function6, mVarA, i21111111111113 | (57344 & i21111111111114) | (i21111111111114 & 458752), 0);
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar4 = eVar6;
                function7 = function9;
                eVar5 = eVarO;
            } else {
                mVarA.n();
                eVar4 = eVar;
                str2 = str;
                function7 = function3;
                eVar5 = eVar3;
            }
            function8 = function5;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 196608;
        function5 = function2;
        if ((i7 & 64) != 0) {
            if ((i6 & 1572864) == 0) {
                function6 = function4;
                if (mVarA.P(function6)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i8 |= i17;
            }
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i20 != 0) {
                    eVar6 = androidx.compose.ui.e.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    eVar6 = eVar;
                }
                if (i9 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = C0021a.f2775l;
                        mVarA.G(objN2);
                    }
                    function9 = (Function1) objN2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = b2.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar3;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = b.f2776l;
                        mVarA.G(objN);
                    }
                    function5 = (Function1) objN;
                }
                if (w.P()) {
                    w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                i2 i2VarZ1111113 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
                int i21111111111115 = i8 & 8176;
                int i21111111111116 = i8 >> 3;
                a(i2VarZ1111113, eVar6, function9, eVarO, function5, function6, mVarA, i21111111111115 | (57344 & i21111111111116) | (i21111111111116 & 458752), 0);
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar4 = eVar6;
                function7 = function9;
                eVar5 = eVarO;
            } else {
                mVarA.n();
                eVar4 = eVar;
                str2 = str;
                function7 = function3;
                eVar5 = eVar3;
            }
            function8 = function5;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 1572864;
        function6 = function4;
        if ((i8 & 599187) != 599186) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            if (i20 != 0) {
                eVar6 = androidx.compose.ui.e.INSTANCE;
                i18 = i13;
            } else {
                i18 = i13;
                eVar6 = eVar;
            }
            if (i9 != 0) {
                objN2 = mVarA.N();
                if (objN2 == p008n1.m.INSTANCE.a()) {
                    objN2 = C0021a.f2775l;
                    mVarA.G(objN2);
                }
                function9 = (Function1) objN2;
            } else {
                function9 = function3;
            }
            if (i11 != 0) {
                eVarO = b2.e.INSTANCE.o();
                i19 = i15;
            } else {
                i19 = i15;
                eVarO = eVar3;
            }
            if (i18 != 0) {
                str3 = "AnimatedContent";
            } else {
                str3 = str;
            }
            if (i19 != 0) {
                objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = b.f2776l;
                    mVarA.G(objN);
                }
                function5 = (Function1) objN;
            }
            if (w.P()) {
                w.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
            }
            i2 i2VarZ1111114 = t2.z(s5, str3, mVarA, (i8 & 14) | ((i8 >> 9) & 112), 0);
            int i21111111111117 = i8 & 8176;
            int i21111111111118 = i8 >> 3;
            a(i2VarZ1111114, eVar6, function9, eVarO, function5, function6, mVarA, i21111111111117 | (57344 & i21111111111118) | (i21111111111118 & 458752), 0);
            if (w.P()) {
                w.X();
            }
            str2 = str3;
            eVar4 = eVar6;
            function7 = function9;
            eVar5 = eVarO;
        } else {
            mVarA.n();
            eVar4 = eVar;
            str2 = str;
            function7 = function3;
            eVar5 = eVar3;
        }
        function8 = function5;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new c(s5, eVar4, function7, eVar5, str2, function8, function4, i6, i7));
        }
    }

    @NotNull
    public static final u c(boolean z5, @NotNull Function2<? super r, ? super r, ? extends h0<r>> function2) {
        return new m(z5, function2);
    }

    public static /* synthetic */ u d(boolean z5, Function2 function2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = true;
        }
        if ((i6 & 2) != 0) {
            function2 = h.f2817l;
        }
        return c(z5, function2);
    }

    @NotNull
    public static final p010z.i f(@NotNull androidx.compose.animation.h hVar, @NotNull j jVar) {
        return new p010z.i(hVar, jVar, 0.0f, null, 12, null);
    }
}
