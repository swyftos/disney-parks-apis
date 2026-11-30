package androidx.compose.animation;

import androidx.collection.t0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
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
import p008k1.Function0;
import p008k1.d3;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;
import p008k1.q3;
import p010y.u;
import u2.c0;
import u2.e0;
import u3.r;
import u3.t;
import z.d4;
import z.h0;
import z.h2;
import z.n1;
import z.s2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a±\u0001\u0010\u0015\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001f\b\u0002\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2%\b\u0002\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042,\u0010\u0014\u001a(\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aW\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u0018\u001a\u00020\u00172>\b\u0002\u0010\u001d\u001a8\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001c0\u0011¢\u0006\u0004\b\u001f\u0010 \u001a\u001c\u0010$\u001a\u00020\u0006*\u00020!2\u0006\u0010#\u001a\u00020\"H\u0086\u0004¢\u0006\u0004\b$\u0010%\u001a©\u0001\u0010'\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000&2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001f\b\u0002\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2%\b\u0002\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042,\u0010\u0014\u001a(\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b'\u0010(\"\u0014\u0010*\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)¨\u0006+"}, d2 = {"S", "targetState", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/animation/d;", "Ly/i;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Ly1/e;", "contentAlignment", "", "label", "Lkotlin/ParameterName;", "name", "", "contentKey", "Lkotlin/Function2;", "Ly/b;", "", "content", "a", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Ly1/e;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "", "clip", "Lu3/r;", "initialSize", "targetSize", "Lz/h0;", "sizeAnimationSpec", "Ly/u;", "c", "(ZLkotlin/jvm/functions/Function2;)Ly/u;", "Landroidx/compose/animation/h;", "Landroidx/compose/animation/j;", "exit", "f", "(Landroidx/compose/animation/h;Landroidx/compose/animation/j;)Ly/i;", "Lz/h2;", "b", "(Lz/h2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Ly1/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "J", "UnspecifiedSize", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n1282#2,6:960\n1282#2,6:966\n1282#2,6:972\n1282#2,6:978\n1282#2,6:985\n1282#2,6:991\n1282#2,6:997\n1282#2,6:1015\n1282#2,6:1021\n75#3:984\n360#4,7:1003\n35#5,5:1010\n35#5,5:1054\n80#6,6:1027\n87#6,3:1042\n90#6,2:1051\n94#6:1061\n391#7,9:1033\n400#7:1053\n401#7,2:1059\n4360#8,6:1045\n30#9:1062\n80#10:1063\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt\n*L\n132#1:960,6\n139#1:966,6\n766#1:972,6\n772#1:978,6\n777#1:985,6\n781#1:991,6\n782#1:997,6\n868#1:1015,6\n875#1:1021,6\n775#1:984\n808#1:1003,7\n817#1:1010,5\n873#1:1054,5\n870#1:1027,6\n870#1:1042,3\n870#1:1051,2\n870#1:1061\n870#1:1033,9\n870#1:1053\n870#1:1059,2\n870#1:1045,6\n703#1:1062\n703#1:1063\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f2598a;

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: androidx.compose.animation.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C0024a<S> extends Lambda implements Function1<androidx.compose.animation.d<S>, p010y.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0024a f2599a = new C0024a();

        C0024a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p010y.i invoke(androidx.compose.animation.d<S> dVar) {
            return a.f(androidx.compose.animation.f.o(z.l.l(220, 90, null, 4, null), 0.0f, 2, null).c(androidx.compose.animation.f.s(z.l.l(220, 90, null, 4, null), 0.92f, 0L, 4, null)), androidx.compose.animation.f.q(z.l.l(90, 0, null, 6, null), 0.0f, 2, null));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b<S> extends Lambda implements Function1<S, S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f2600a = new b();

        b() {
            super(1);
        }

        public final S invoke(S s6) {
            return s6;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ S f2601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f2602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.animation.d<S>, p010y.i> f2603c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ y1.e f2604d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f2605e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<S, Object> f2606f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function4<p010y.b, S, Composer, Integer, Unit> f2607g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f2608h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f2609i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(S s6, Modifier modifier, Function1<? super androidx.compose.animation.d<S>, p010y.i> function1, y1.e eVar, String str, Function1<? super S, ? extends Object> function2, Function4<? super p010y.b, ? super S, ? super Composer, ? super Integer, Unit> function4, int i6, int i7) {
            super(2);
            this.f2601a = s6;
            this.f2602b = modifier;
            this.f2603c = function1;
            this.f2604d = eVar;
            this.f2605e = str;
            this.f2606f = function2;
            this.f2607g = function4;
            this.f2608h = i6;
            this.f2609i = i7;
        }

        public final void a(Composer composer, int i6) {
            a.a(this.f2601a, this.f2602b, this.f2603c, this.f2604d, this.f2605e, this.f2606f, this.f2607g, composer, k2.a(this.f2608h | 1), this.f2609i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d<S> extends Lambda implements Function1<androidx.compose.animation.d<S>, p010y.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f2610a = new d();

        d() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p010y.i invoke(androidx.compose.animation.d<S> dVar) {
            return a.f(androidx.compose.animation.f.o(z.l.l(220, 90, null, 4, null), 0.0f, 2, null).c(androidx.compose.animation.f.s(z.l.l(220, 90, null, 4, null), 0.92f, 0L, 4, null)), androidx.compose.animation.f.q(z.l.l(90, 0, null, 6, null), 0.0f, 2, null));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e<S> extends Lambda implements Function1<S, S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f2611a = new e();

        e() {
            super(1);
        }

        public final S invoke(S s6) {
            return s6;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1282#2,6:960\n1282#2,6:966\n1282#2,6:972\n1282#2,6:978\n1282#2,6:985\n1282#2,6:991\n1#3:984\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1\n*L\n819#1:960,6\n823#1:966,6\n830#1:972,6\n841#1:978,6\n837#1:985,6\n848#1:991,6\n*E\n"})
    static final class f extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2<S> f2612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ S f2613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.animation.d<S>, p010y.i> f2614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f2615d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<S> f2616e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function4<p010y.b, S, Composer, Integer, Unit> f2617f;

        /* JADX INFO: renamed from: androidx.compose.animation.a$f$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "a", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;"}, k = 3, mv = {2, 0, 0})
        static final class C0025a extends Lambda implements Function3<androidx.compose.ui.layout.m, c0, u3.b, e0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p010y.i f2618a;

            /* JADX INFO: renamed from: androidx.compose.animation.a$f$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0026a extends Lambda implements Function1<v.a, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ v f2619a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ p010y.i f2620b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0026a(v vVar, p010y.i iVar) {
                    super(1);
                    this.f2619a = vVar;
                    this.f2620b = iVar;
                }

                public final void a(v.a aVar) {
                    aVar.F(this.f2619a, 0, 0, this.f2620b.d());
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((v.a) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0025a(p010y.i iVar) {
                super(3);
                this.f2618a = iVar;
            }

            public final e0 a(androidx.compose.ui.layout.m mVar, c0 c0Var, long j6) {
                v vVarN0 = c0Var.n0(j6);
                return androidx.compose.ui.layout.m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new C0026a(vVarN0, this.f2618a), 4, null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((androidx.compose.ui.layout.m) obj, (c0) obj2, ((u3.b) obj3).getValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [S] */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "it", "", "a", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
        static final class b<S> extends Lambda implements Function1<S, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ S f2621a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(S s6) {
                super(1);
                this.f2621a = s6;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(S s6) {
                return Boolean.valueOf(Intrinsics.areEqual(s6, this.f2621a));
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ly/k;", "currentState", "targetState", "", "a", "(Ly/k;Ly/k;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
        static final class c extends Lambda implements Function2<p010y.k, p010y.k, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f2622a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(j jVar) {
                super(2);
                this.f2622a = jVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(p010y.k kVar, p010y.k kVar2) {
                p010y.k kVar3 = p010y.k.PostExit;
                return Boolean.valueOf(kVar == kVar3 && kVar2 == kVar3 && !this.f2622a.getData().getHold());
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ly/e;", "", "a", "(Ly/e;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {2, 0, 0})
        @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1282#2,6:960\n1282#2,6:966\n1#3:972\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5\n*L\n855#1:960,6\n863#1:966,6\n*E\n"})
        static final class d extends Lambda implements Function3<p010y.e, Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<S> f2623a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ S f2624b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f2625c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function4<p010y.b, S, Composer, Integer, Unit> f2626d;

            /* JADX INFO: renamed from: androidx.compose.animation.a$f$d$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lk1/n0;", "Lk1/m0;", "invoke", "(Lk1/n0;)Lk1/m0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
            @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,959:1\n66#2,5:960\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5$1$1\n*L\n856#1:960,5\n*E\n"})
            static final class C0027a extends Lambda implements Function1<n0, m0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ SnapshotStateList<S> f2627a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ S f2628b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f2629c;

                /* JADX INFO: renamed from: androidx.compose.animation.a$f$d$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/animation/a$f$d$a$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentKt$AnimatedContent$6$1$5$1$1\n*L\n1#1,69:1\n857#2,3:70\n*E\n"})
                public static final class C0028a implements m0 {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ SnapshotStateList f2630a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ Object f2631b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ AnimatedContentTransitionScopeImpl f2632c;

                    public C0028a(SnapshotStateList snapshotStateList, Object obj, AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl) {
                        this.f2630a = snapshotStateList;
                        this.f2631b = obj;
                        this.f2632c = animatedContentTransitionScopeImpl;
                    }

                    @Override // p008k1.m0
                    public void dispose() {
                        this.f2630a.remove(this.f2631b);
                        this.f2632c.i().u(this.f2631b);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0027a(SnapshotStateList<S> snapshotStateList, S s6, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl) {
                    super(1);
                    this.f2627a = snapshotStateList;
                    this.f2628b = s6;
                    this.f2629c = animatedContentTransitionScopeImpl;
                }

                public final m0 invoke(n0 n0Var) {
                    return new C0028a(this.f2627a, this.f2628b, this.f2629c);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            d(SnapshotStateList<S> snapshotStateList, S s6, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl, Function4<? super p010y.b, ? super S, ? super Composer, ? super Integer, Unit> function4) {
                super(3);
                this.f2623a = snapshotStateList;
                this.f2624b = s6;
                this.f2625c = animatedContentTransitionScopeImpl;
                this.f2626d = function4;
            }

            public final void a(p010y.e eVar, Composer composer, int i6) {
                if ((i6 & 6) == 0) {
                    i6 |= (i6 & 8) == 0 ? composer.changed(eVar) : composer.R(eVar) ? 4 : 2;
                }
                if (!composer.g((i6 & 19) != 18, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-143346359, i6, -1, "androidx.compose.animation.AnimatedContent.<anonymous>.<anonymous>.<anonymous> (AnimatedContent.kt:854)");
                }
                boolean zChanged = composer.changed(this.f2623a) | composer.R(this.f2624b) | composer.R(this.f2625c);
                SnapshotStateList<S> snapshotStateList = this.f2623a;
                S s6 = this.f2624b;
                AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl = this.f2625c;
                Object objO = composer.O();
                if (zChanged || objO == Composer.INSTANCE.a()) {
                    objO = new C0027a(snapshotStateList, s6, animatedContentTransitionScopeImpl);
                    composer.I(objO);
                }
                Function0.c(eVar, (Function1) objO, composer, i6 & 14);
                t0 t0VarI = this.f2625c.i();
                S s7 = this.f2624b;
                Intrinsics.checkNotNull(eVar, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
                t0VarI.x(s7, ((p010y.f) eVar).a());
                Object objO2 = composer.O();
                if (objO2 == Composer.INSTANCE.a()) {
                    objO2 = new androidx.compose.animation.c(eVar);
                    composer.I(objO2);
                }
                this.f2626d.invoke((androidx.compose.animation.c) objO2, this.f2624b, composer, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((p010y.e) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(h2<S> h2Var, S s6, Function1<? super androidx.compose.animation.d<S>, p010y.i> function1, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl, SnapshotStateList<S> snapshotStateList, Function4<? super p010y.b, ? super S, ? super Composer, ? super Integer, Unit> function4) {
            super(2);
            this.f2612a = h2Var;
            this.f2613b = s6;
            this.f2614c = function1;
            this.f2615d = animatedContentTransitionScopeImpl;
            this.f2616e = snapshotStateList;
            this.f2617f = function4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-23915175, i6, -1, "androidx.compose.animation.AnimatedContent.<anonymous>.<anonymous> (AnimatedContent.kt:818)");
            }
            Function1<androidx.compose.animation.d<S>, p010y.i> function1 = this.f2614c;
            Object obj = this.f2615d;
            Object objO = composer.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = (p010y.i) function1.invoke(obj);
                composer.I(objO);
            }
            p010y.i iVar = (p010y.i) objO;
            boolean zW = composer.w(Intrinsics.areEqual(this.f2612a.u().c(), this.f2613b));
            h2<S> h2Var = this.f2612a;
            S s6 = this.f2613b;
            Function1<androidx.compose.animation.d<S>, p010y.i> function2 = this.f2614c;
            Object obj2 = this.f2615d;
            Object objO2 = composer.O();
            if (zW || objO2 == companion.a()) {
                objO2 = Intrinsics.areEqual(h2Var.u().c(), s6) ? j.INSTANCE.a() : ((p010y.i) function2.invoke(obj2)).getInitialContentExit();
                composer.I(objO2);
            }
            j jVar = (j) objO2;
            S s7 = this.f2613b;
            h2<S> h2Var2 = this.f2612a;
            Object objO3 = composer.O();
            if (objO3 == companion.a()) {
                objO3 = new AnimatedContentTransitionScopeImpl.a(Intrinsics.areEqual(s7, h2Var2.w()));
                composer.I(objO3);
            }
            AnimatedContentTransitionScopeImpl.a aVar = (AnimatedContentTransitionScopeImpl.a) objO3;
            androidx.compose.animation.h targetContentEnter = iVar.getTargetContentEnter();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean zR = composer.R(iVar);
            Object objO4 = composer.O();
            if (zR || objO4 == companion.a()) {
                objO4 = new C0025a(iVar);
                composer.I(objO4);
            }
            Modifier modifierA = androidx.compose.ui.layout.j.a(companion2, (Function3) objO4);
            aVar.g(Intrinsics.areEqual(this.f2613b, this.f2612a.w()));
            Modifier modifierThen = modifierA.then(aVar);
            h2<S> h2Var3 = this.f2612a;
            boolean zR2 = composer.R(this.f2613b);
            S s8 = this.f2613b;
            Object objO5 = composer.O();
            if (zR2 || objO5 == companion.a()) {
                objO5 = new b(s8);
                composer.I(objO5);
            }
            Function1 function3 = (Function1) objO5;
            boolean zChanged = composer.changed(jVar);
            Object objO6 = composer.O();
            if (zChanged || objO6 == companion.a()) {
                objO6 = new c(jVar);
                composer.I(objO6);
            }
            p010y.d.a(h2Var3, function3, modifierThen, targetContentEnter, jVar, (Function2) objO6, null, s1.v.e(-143346359, true, new d(this.f2616e, this.f2613b, this.f2615d, this.f2617f), composer, 54), composer, 12582912, 64);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2<S> f2633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f2634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.animation.d<S>, p010y.i> f2635c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ y1.e f2636d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<S, Object> f2637e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function4<p010y.b, S, Composer, Integer, Unit> f2638f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f2639g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f2640h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(h2<S> h2Var, Modifier modifier, Function1<? super androidx.compose.animation.d<S>, p010y.i> function1, y1.e eVar, Function1<? super S, ? extends Object> function2, Function4<? super p010y.b, ? super S, ? super Composer, ? super Integer, Unit> function4, int i6, int i7) {
            super(2);
            this.f2633a = h2Var;
            this.f2634b = modifier;
            this.f2635c = function1;
            this.f2636d = eVar;
            this.f2637e = function2;
            this.f2638f = function4;
            this.f2639g = i6;
            this.f2640h = i7;
        }

        public final void a(Composer composer, int i6) {
            a.b(this.f2633a, this.f2634b, this.f2635c, this.f2636d, this.f2637e, this.f2638f, composer, k2.a(this.f2639g | 1), this.f2640h);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu3/r;", "<unused var>", "Lz/n1;", "a", "(JJ)Lz/n1;"}, k = 3, mv = {2, 0, 0})
    public static final class h extends Lambda implements Function2<r, r, n1<r>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f2641a = new h();

        h() {
            super(2);
        }

        public final n1<r> a(long j6, long j7) {
            return z.l.j(0.0f, 400.0f, r.b(d4.f(r.INSTANCE)), 1, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((r) obj).getPackedValue(), ((r) obj2).getPackedValue());
        }
    }

    static {
        long j6 = Integer.MIN_VALUE;
        f2598a = r.c((j6 & 4294967295L) | (j6 << 32));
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
    public static final <S> void a(S s6, Modifier modifier, Function1<? super androidx.compose.animation.d<S>, p010y.i> function1, y1.e eVar, String str, Function1<? super S, ? extends Object> function2, Function4<? super p010y.b, ? super S, ? super Composer, ? super Integer, Unit> function4, Composer composer, int i6, int i7) {
        int i8;
        int i9;
        Function1<? super androidx.compose.animation.d<S>, p010y.i> function3;
        int i10;
        int i11;
        y1.e eVar2;
        int i12;
        int i13;
        int i14;
        int i15;
        Function1<? super S, ? extends Object> function5;
        int i16;
        Function4<? super p010y.b, ? super S, ? super Composer, ? super Integer, Unit> function6;
        int i17;
        boolean z6;
        Modifier modifier2;
        String str2;
        Function1<? super androidx.compose.animation.d<S>, p010y.i> function7;
        y1.e eVar3;
        Function1<? super S, ? extends Object> function8;
        d3 d3VarF;
        int i18;
        Modifier modifier3;
        Function1<? super androidx.compose.animation.d<S>, p010y.i> function9;
        int i19;
        y1.e eVarO;
        String str3;
        Object objO;
        Object objO2;
        Composer composerD = composer.D(1501828832);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? composerD.changed(s6) : composerD.R(s6) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i20 = i7 & 2;
        if (i20 == 0) {
            if ((i6 & 48) == 0) {
                i8 |= composerD.changed(modifier) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    function3 = function1;
                    if (composerD.R(function3)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        eVar2 = eVar;
                        if (composerD.changed(eVar2)) {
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
                        i15 = i7 & 32;
                        if (i15 != 0) {
                            if ((196608 & i6) == 0) {
                                function5 = function2;
                                if (composerD.R(function5)) {
                                    i16 = 131072;
                                } else {
                                    i16 = 65536;
                                }
                                i8 |= i16;
                            }
                            if ((i7 & 64) != 0) {
                                if ((i6 & 1572864) == 0) {
                                    function6 = function4;
                                    if (composerD.R(function6)) {
                                        i17 = 1048576;
                                    } else {
                                        i17 = 524288;
                                    }
                                    i8 |= i17;
                                }
                                if ((i8 & 599187) != 599186) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (composerD.g(z6, i8 & 1)) {
                                    if (i20 != 0) {
                                        modifier3 = Modifier.INSTANCE;
                                        i18 = i13;
                                    } else {
                                        i18 = i13;
                                        modifier3 = modifier;
                                    }
                                    if (i9 != 0) {
                                        objO2 = composerD.O();
                                        if (objO2 == Composer.INSTANCE.a()) {
                                            objO2 = C0024a.f2599a;
                                            composerD.I(objO2);
                                        }
                                        function9 = (Function1) objO2;
                                    } else {
                                        function9 = function3;
                                    }
                                    if (i11 != 0) {
                                        eVarO = y1.e.INSTANCE.o();
                                        i19 = i15;
                                    } else {
                                        i19 = i15;
                                        eVarO = eVar2;
                                    }
                                    if (i18 != 0) {
                                        str3 = "AnimatedContent";
                                    } else {
                                        str3 = str;
                                    }
                                    if (i19 != 0) {
                                        objO = composerD.O();
                                        if (objO == Composer.INSTANCE.a()) {
                                            objO = b.f2600a;
                                            composerD.I(objO);
                                        }
                                        function5 = (Function1) objO;
                                    }
                                    if (androidx.compose.runtime.d.P()) {
                                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                    }
                                    h2 h2VarY = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                                    int i21 = i8 & 8176;
                                    int i22 = i8 >> 3;
                                    b(h2VarY, modifier3, function9, eVarO, function5, function6, composerD, i21 | (57344 & i22) | (i22 & 458752), 0);
                                    if (androidx.compose.runtime.d.P()) {
                                        androidx.compose.runtime.d.X();
                                    }
                                    str2 = str3;
                                    modifier2 = modifier3;
                                    function7 = function9;
                                    eVar3 = eVarO;
                                } else {
                                    composerD.r();
                                    modifier2 = modifier;
                                    str2 = str;
                                    function7 = function3;
                                    eVar3 = eVar2;
                                }
                                function8 = function5;
                                d3VarF = composerD.F();
                                if (d3VarF != null) {
                                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                                }
                            }
                            i8 |= 1572864;
                            function6 = function4;
                            if ((i8 & 599187) != 599186) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerD.g(z6, i8 & 1)) {
                                if (i20 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    modifier3 = modifier;
                                }
                                if (i9 != 0) {
                                    objO2 = composerD.O();
                                    if (objO2 == Composer.INSTANCE.a()) {
                                        objO2 = C0024a.f2599a;
                                        composerD.I(objO2);
                                    }
                                    function9 = (Function1) objO2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = y1.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar2;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.INSTANCE.a()) {
                                        objO = b.f2600a;
                                        composerD.I(objO);
                                    }
                                    function5 = (Function1) objO;
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                h2 h2VarY2 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                                int i23 = i8 & 8176;
                                int i24 = i8 >> 3;
                                b(h2VarY2, modifier3, function9, eVarO, function5, function6, composerD, i23 | (57344 & i24) | (i24 & 458752), 0);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                str2 = str3;
                                modifier2 = modifier3;
                                function7 = function9;
                                eVar3 = eVarO;
                            } else {
                                composerD.r();
                                modifier2 = modifier;
                                str2 = str;
                                function7 = function3;
                                eVar3 = eVar2;
                            }
                            function8 = function5;
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 196608;
                        function5 = function2;
                        if ((i7 & 64) != 0) {
                            if ((i6 & 1572864) == 0) {
                                function6 = function4;
                                if (composerD.R(function6)) {
                                    i17 = 1048576;
                                } else {
                                    i17 = 524288;
                                }
                                i8 |= i17;
                            }
                            if ((i8 & 599187) != 599186) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerD.g(z6, i8 & 1)) {
                                if (i20 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    modifier3 = modifier;
                                }
                                if (i9 != 0) {
                                    objO2 = composerD.O();
                                    if (objO2 == Composer.INSTANCE.a()) {
                                        objO2 = C0024a.f2599a;
                                        composerD.I(objO2);
                                    }
                                    function9 = (Function1) objO2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = y1.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar2;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.INSTANCE.a()) {
                                        objO = b.f2600a;
                                        composerD.I(objO);
                                    }
                                    function5 = (Function1) objO;
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                h2 h2VarY3 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                                int i25 = i8 & 8176;
                                int i26 = i8 >> 3;
                                b(h2VarY3, modifier3, function9, eVarO, function5, function6, composerD, i25 | (57344 & i26) | (i26 & 458752), 0);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                str2 = str3;
                                modifier2 = modifier3;
                                function7 = function9;
                                eVar3 = eVarO;
                            } else {
                                composerD.r();
                                modifier2 = modifier;
                                str2 = str;
                                function7 = function3;
                                eVar3 = eVar2;
                            }
                            function8 = function5;
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 1572864;
                        function6 = function4;
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY4 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i27 = i8 & 8176;
                            int i28 = i8 >> 3;
                            b(h2VarY4, modifier3, function9, eVarO, function5, function6, composerD, i27 | (57344 & i28) | (i28 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 24576;
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (composerD.R(function5)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 64) != 0) {
                            if ((i6 & 1572864) == 0) {
                                function6 = function4;
                                if (composerD.R(function6)) {
                                    i17 = 1048576;
                                } else {
                                    i17 = 524288;
                                }
                                i8 |= i17;
                            }
                            if ((i8 & 599187) != 599186) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerD.g(z6, i8 & 1)) {
                                if (i20 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    modifier3 = modifier;
                                }
                                if (i9 != 0) {
                                    objO2 = composerD.O();
                                    if (objO2 == Composer.INSTANCE.a()) {
                                        objO2 = C0024a.f2599a;
                                        composerD.I(objO2);
                                    }
                                    function9 = (Function1) objO2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = y1.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar2;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.INSTANCE.a()) {
                                        objO = b.f2600a;
                                        composerD.I(objO);
                                    }
                                    function5 = (Function1) objO;
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                h2 h2VarY5 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                                int i29 = i8 & 8176;
                                int i210 = i8 >> 3;
                                b(h2VarY5, modifier3, function9, eVarO, function5, function6, composerD, i29 | (57344 & i210) | (i210 & 458752), 0);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                str2 = str3;
                                modifier2 = modifier3;
                                function7 = function9;
                                eVar3 = eVarO;
                            } else {
                                composerD.r();
                                modifier2 = modifier;
                                str2 = str;
                                function7 = function3;
                                eVar3 = eVar2;
                            }
                            function8 = function5;
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 1572864;
                        function6 = function4;
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY6 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i211 = i8 & 8176;
                            int i212 = i8 >> 3;
                            b(h2VarY6, modifier3, function9, eVarO, function5, function6, composerD, i211 | (57344 & i212) | (i212 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY7 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i213 = i8 & 8176;
                            int i214 = i8 >> 3;
                            b(h2VarY7, modifier3, function9, eVarO, function5, function6, composerD, i213 | (57344 & i214) | (i214 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY8 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i215 = i8 & 8176;
                        int i216 = i8 >> 3;
                        b(h2VarY8, modifier3, function9, eVarO, function5, function6, composerD, i215 | (57344 & i216) | (i216 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 3072;
                eVar2 = eVar;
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
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (composerD.R(function5)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 64) != 0) {
                            if ((i6 & 1572864) == 0) {
                                function6 = function4;
                                if (composerD.R(function6)) {
                                    i17 = 1048576;
                                } else {
                                    i17 = 524288;
                                }
                                i8 |= i17;
                            }
                            if ((i8 & 599187) != 599186) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerD.g(z6, i8 & 1)) {
                                if (i20 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    modifier3 = modifier;
                                }
                                if (i9 != 0) {
                                    objO2 = composerD.O();
                                    if (objO2 == Composer.INSTANCE.a()) {
                                        objO2 = C0024a.f2599a;
                                        composerD.I(objO2);
                                    }
                                    function9 = (Function1) objO2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = y1.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar2;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.INSTANCE.a()) {
                                        objO = b.f2600a;
                                        composerD.I(objO);
                                    }
                                    function5 = (Function1) objO;
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                h2 h2VarY9 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                                int i217 = i8 & 8176;
                                int i218 = i8 >> 3;
                                b(h2VarY9, modifier3, function9, eVarO, function5, function6, composerD, i217 | (57344 & i218) | (i218 & 458752), 0);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                str2 = str3;
                                modifier2 = modifier3;
                                function7 = function9;
                                eVar3 = eVarO;
                            } else {
                                composerD.r();
                                modifier2 = modifier;
                                str2 = str;
                                function7 = function3;
                                eVar3 = eVar2;
                            }
                            function8 = function5;
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 1572864;
                        function6 = function4;
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY10 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i219 = i8 & 8176;
                            int i2110 = i8 >> 3;
                            b(h2VarY10, modifier3, function9, eVarO, function5, function6, composerD, i219 | (57344 & i2110) | (i2110 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY11 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i2111 = i8 & 8176;
                            int i2112 = i8 >> 3;
                            b(h2VarY11, modifier3, function9, eVarO, function5, function6, composerD, i2111 | (57344 & i2112) | (i2112 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY12 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i2113 = i8 & 8176;
                        int i2114 = i8 >> 3;
                        b(h2VarY12, modifier3, function9, eVarO, function5, function6, composerD, i2113 | (57344 & i2114) | (i2114 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (composerD.R(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY13 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i2115 = i8 & 8176;
                            int i2116 = i8 >> 3;
                            b(h2VarY13, modifier3, function9, eVarO, function5, function6, composerD, i2115 | (57344 & i2116) | (i2116 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY14 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i2117 = i8 & 8176;
                        int i2118 = i8 >> 3;
                        b(h2VarY14, modifier3, function9, eVarO, function5, function6, composerD, i2117 | (57344 & i2118) | (i2118 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY15 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i2119 = i8 & 8176;
                        int i21110 = i8 >> 3;
                        b(h2VarY15, modifier3, function9, eVarO, function5, function6, composerD, i2119 | (57344 & i21110) | (i21110 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY16 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i21111 = i8 & 8176;
                    int i21112 = i8 >> 3;
                    b(h2VarY16, modifier3, function9, eVarO, function5, function6, composerD, i21111 | (57344 & i21112) | (i21112 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 384;
            function3 = function1;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    eVar2 = eVar;
                    if (composerD.changed(eVar2)) {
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
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (composerD.R(function5)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 64) != 0) {
                            if ((i6 & 1572864) == 0) {
                                function6 = function4;
                                if (composerD.R(function6)) {
                                    i17 = 1048576;
                                } else {
                                    i17 = 524288;
                                }
                                i8 |= i17;
                            }
                            if ((i8 & 599187) != 599186) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerD.g(z6, i8 & 1)) {
                                if (i20 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    modifier3 = modifier;
                                }
                                if (i9 != 0) {
                                    objO2 = composerD.O();
                                    if (objO2 == Composer.INSTANCE.a()) {
                                        objO2 = C0024a.f2599a;
                                        composerD.I(objO2);
                                    }
                                    function9 = (Function1) objO2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = y1.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar2;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.INSTANCE.a()) {
                                        objO = b.f2600a;
                                        composerD.I(objO);
                                    }
                                    function5 = (Function1) objO;
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                h2 h2VarY17 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                                int i21113 = i8 & 8176;
                                int i21114 = i8 >> 3;
                                b(h2VarY17, modifier3, function9, eVarO, function5, function6, composerD, i21113 | (57344 & i21114) | (i21114 & 458752), 0);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                str2 = str3;
                                modifier2 = modifier3;
                                function7 = function9;
                                eVar3 = eVarO;
                            } else {
                                composerD.r();
                                modifier2 = modifier;
                                str2 = str;
                                function7 = function3;
                                eVar3 = eVar2;
                            }
                            function8 = function5;
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 1572864;
                        function6 = function4;
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY18 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i21115 = i8 & 8176;
                            int i21116 = i8 >> 3;
                            b(h2VarY18, modifier3, function9, eVarO, function5, function6, composerD, i21115 | (57344 & i21116) | (i21116 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY19 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i21117 = i8 & 8176;
                            int i21118 = i8 >> 3;
                            b(h2VarY19, modifier3, function9, eVarO, function5, function6, composerD, i21117 | (57344 & i21118) | (i21118 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY110 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i21119 = i8 & 8176;
                        int i211110 = i8 >> 3;
                        b(h2VarY110, modifier3, function9, eVarO, function5, function6, composerD, i21119 | (57344 & i211110) | (i211110 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (composerD.R(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY111 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i211111 = i8 & 8176;
                            int i211112 = i8 >> 3;
                            b(h2VarY111, modifier3, function9, eVarO, function5, function6, composerD, i211111 | (57344 & i211112) | (i211112 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY112 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i211113 = i8 & 8176;
                        int i211114 = i8 >> 3;
                        b(h2VarY112, modifier3, function9, eVarO, function5, function6, composerD, i211113 | (57344 & i211114) | (i211114 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY113 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i211115 = i8 & 8176;
                        int i211116 = i8 >> 3;
                        b(h2VarY113, modifier3, function9, eVarO, function5, function6, composerD, i211115 | (57344 & i211116) | (i211116 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY114 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i211117 = i8 & 8176;
                    int i211118 = i8 >> 3;
                    b(h2VarY114, modifier3, function9, eVarO, function5, function6, composerD, i211117 | (57344 & i211118) | (i211118 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 3072;
            eVar2 = eVar;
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
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (composerD.R(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY115 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i211119 = i8 & 8176;
                            int i2111110 = i8 >> 3;
                            b(h2VarY115, modifier3, function9, eVarO, function5, function6, composerD, i211119 | (57344 & i2111110) | (i2111110 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY116 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i2111111 = i8 & 8176;
                        int i2111112 = i8 >> 3;
                        b(h2VarY116, modifier3, function9, eVarO, function5, function6, composerD, i2111111 | (57344 & i2111112) | (i2111112 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY117 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i2111113 = i8 & 8176;
                        int i2111114 = i8 >> 3;
                        b(h2VarY117, modifier3, function9, eVarO, function5, function6, composerD, i2111113 | (57344 & i2111114) | (i2111114 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY118 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i2111115 = i8 & 8176;
                    int i2111116 = i8 >> 3;
                    b(h2VarY118, modifier3, function9, eVarO, function5, function6, composerD, i2111115 | (57344 & i2111116) | (i2111116 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            i15 = i7 & 32;
            if (i15 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY119 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i2111117 = i8 & 8176;
                        int i2111118 = i8 >> 3;
                        b(h2VarY119, modifier3, function9, eVarO, function5, function6, composerD, i2111117 | (57344 & i2111118) | (i2111118 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY1110 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i2111119 = i8 & 8176;
                    int i21111110 = i8 >> 3;
                    b(h2VarY1110, modifier3, function9, eVarO, function5, function6, composerD, i2111119 | (57344 & i21111110) | (i21111110 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    function6 = function4;
                    if (composerD.R(function6)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY1111 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i21111111 = i8 & 8176;
                    int i21111112 = i8 >> 3;
                    b(h2VarY1111, modifier3, function9, eVarO, function5, function6, composerD, i21111111 | (57344 & i21111112) | (i21111112 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 1572864;
            function6 = function4;
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i20 != 0) {
                    modifier3 = Modifier.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = C0024a.f2599a;
                        composerD.I(objO2);
                    }
                    function9 = (Function1) objO2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar2;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = b.f2600a;
                        composerD.I(objO);
                    }
                    function5 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                h2 h2VarY1112 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                int i21111113 = i8 & 8176;
                int i21111114 = i8 >> 3;
                b(h2VarY1112, modifier3, function9, eVarO, function5, function6, composerD, i21111113 | (57344 & i21111114) | (i21111114 & 458752), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier2 = modifier3;
                function7 = function9;
                eVar3 = eVarO;
            } else {
                composerD.r();
                modifier2 = modifier;
                str2 = str;
                function7 = function3;
                eVar3 = eVar2;
            }
            function8 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 48;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                function3 = function1;
                if (composerD.R(function3)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    eVar2 = eVar;
                    if (composerD.changed(eVar2)) {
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
                    i15 = i7 & 32;
                    if (i15 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function2;
                            if (composerD.R(function5)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 64) != 0) {
                            if ((i6 & 1572864) == 0) {
                                function6 = function4;
                                if (composerD.R(function6)) {
                                    i17 = 1048576;
                                } else {
                                    i17 = 524288;
                                }
                                i8 |= i17;
                            }
                            if ((i8 & 599187) != 599186) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerD.g(z6, i8 & 1)) {
                                if (i20 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                    i18 = i13;
                                } else {
                                    i18 = i13;
                                    modifier3 = modifier;
                                }
                                if (i9 != 0) {
                                    objO2 = composerD.O();
                                    if (objO2 == Composer.INSTANCE.a()) {
                                        objO2 = C0024a.f2599a;
                                        composerD.I(objO2);
                                    }
                                    function9 = (Function1) objO2;
                                } else {
                                    function9 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = y1.e.INSTANCE.o();
                                    i19 = i15;
                                } else {
                                    i19 = i15;
                                    eVarO = eVar2;
                                }
                                if (i18 != 0) {
                                    str3 = "AnimatedContent";
                                } else {
                                    str3 = str;
                                }
                                if (i19 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.INSTANCE.a()) {
                                        objO = b.f2600a;
                                        composerD.I(objO);
                                    }
                                    function5 = (Function1) objO;
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                                }
                                h2 h2VarY1113 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                                int i21111115 = i8 & 8176;
                                int i21111116 = i8 >> 3;
                                b(h2VarY1113, modifier3, function9, eVarO, function5, function6, composerD, i21111115 | (57344 & i21111116) | (i21111116 & 458752), 0);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                str2 = str3;
                                modifier2 = modifier3;
                                function7 = function9;
                                eVar3 = eVarO;
                            } else {
                                composerD.r();
                                modifier2 = modifier;
                                str2 = str;
                                function7 = function3;
                                eVar3 = eVar2;
                            }
                            function8 = function5;
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 1572864;
                        function6 = function4;
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY1114 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i21111117 = i8 & 8176;
                            int i21111118 = i8 >> 3;
                            b(h2VarY1114, modifier3, function9, eVarO, function5, function6, composerD, i21111117 | (57344 & i21111118) | (i21111118 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function5 = function2;
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY1115 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i21111119 = i8 & 8176;
                            int i211111110 = i8 >> 3;
                            b(h2VarY1115, modifier3, function9, eVarO, function5, function6, composerD, i21111119 | (57344 & i211111110) | (i211111110 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY1116 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i211111111 = i8 & 8176;
                        int i211111112 = i8 >> 3;
                        b(h2VarY1116, modifier3, function9, eVarO, function5, function6, composerD, i211111111 | (57344 & i211111112) | (i211111112 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (composerD.R(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY1117 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i211111113 = i8 & 8176;
                            int i211111114 = i8 >> 3;
                            b(h2VarY1117, modifier3, function9, eVarO, function5, function6, composerD, i211111113 | (57344 & i211111114) | (i211111114 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY1118 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i211111115 = i8 & 8176;
                        int i211111116 = i8 >> 3;
                        b(h2VarY1118, modifier3, function9, eVarO, function5, function6, composerD, i211111115 | (57344 & i211111116) | (i211111116 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY1119 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i211111117 = i8 & 8176;
                        int i211111118 = i8 >> 3;
                        b(h2VarY1119, modifier3, function9, eVarO, function5, function6, composerD, i211111117 | (57344 & i211111118) | (i211111118 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY11110 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i211111119 = i8 & 8176;
                    int i2111111110 = i8 >> 3;
                    b(h2VarY11110, modifier3, function9, eVarO, function5, function6, composerD, i211111119 | (57344 & i2111111110) | (i2111111110 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 3072;
            eVar2 = eVar;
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
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (composerD.R(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY11111 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i2111111111 = i8 & 8176;
                            int i2111111112 = i8 >> 3;
                            b(h2VarY11111, modifier3, function9, eVarO, function5, function6, composerD, i2111111111 | (57344 & i2111111112) | (i2111111112 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY11112 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i2111111113 = i8 & 8176;
                        int i2111111114 = i8 >> 3;
                        b(h2VarY11112, modifier3, function9, eVarO, function5, function6, composerD, i2111111113 | (57344 & i2111111114) | (i2111111114 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY11113 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i2111111115 = i8 & 8176;
                        int i2111111116 = i8 >> 3;
                        b(h2VarY11113, modifier3, function9, eVarO, function5, function6, composerD, i2111111115 | (57344 & i2111111116) | (i2111111116 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY11114 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i2111111117 = i8 & 8176;
                    int i2111111118 = i8 >> 3;
                    b(h2VarY11114, modifier3, function9, eVarO, function5, function6, composerD, i2111111117 | (57344 & i2111111118) | (i2111111118 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            i15 = i7 & 32;
            if (i15 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY11115 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i2111111119 = i8 & 8176;
                        int i21111111110 = i8 >> 3;
                        b(h2VarY11115, modifier3, function9, eVarO, function5, function6, composerD, i2111111119 | (57344 & i21111111110) | (i21111111110 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY11116 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i21111111111 = i8 & 8176;
                    int i21111111112 = i8 >> 3;
                    b(h2VarY11116, modifier3, function9, eVarO, function5, function6, composerD, i21111111111 | (57344 & i21111111112) | (i21111111112 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    function6 = function4;
                    if (composerD.R(function6)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY11117 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i21111111113 = i8 & 8176;
                    int i21111111114 = i8 >> 3;
                    b(h2VarY11117, modifier3, function9, eVarO, function5, function6, composerD, i21111111113 | (57344 & i21111111114) | (i21111111114 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 1572864;
            function6 = function4;
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i20 != 0) {
                    modifier3 = Modifier.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = C0024a.f2599a;
                        composerD.I(objO2);
                    }
                    function9 = (Function1) objO2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar2;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = b.f2600a;
                        composerD.I(objO);
                    }
                    function5 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                h2 h2VarY11118 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                int i21111111115 = i8 & 8176;
                int i21111111116 = i8 >> 3;
                b(h2VarY11118, modifier3, function9, eVarO, function5, function6, composerD, i21111111115 | (57344 & i21111111116) | (i21111111116 & 458752), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier2 = modifier3;
                function7 = function9;
                eVar3 = eVarO;
            } else {
                composerD.r();
                modifier2 = modifier;
                str2 = str;
                function7 = function3;
                eVar3 = eVar2;
            }
            function8 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 384;
        function3 = function1;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                eVar2 = eVar;
                if (composerD.changed(eVar2)) {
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
                i15 = i7 & 32;
                if (i15 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function2;
                        if (composerD.R(function5)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 64) != 0) {
                        if ((i6 & 1572864) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i8 |= i17;
                        }
                        if ((i8 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i20 != 0) {
                                modifier3 = Modifier.INSTANCE;
                                i18 = i13;
                            } else {
                                i18 = i13;
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = C0024a.f2599a;
                                    composerD.I(objO2);
                                }
                                function9 = (Function1) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                                i19 = i15;
                            } else {
                                i19 = i15;
                                eVarO = eVar2;
                            }
                            if (i18 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            if (i19 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = b.f2600a;
                                    composerD.I(objO);
                                }
                                function5 = (Function1) objO;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                            }
                            h2 h2VarY11119 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                            int i21111111117 = i8 & 8176;
                            int i21111111118 = i8 >> 3;
                            b(h2VarY11119, modifier3, function9, eVarO, function5, function6, composerD, i21111111117 | (57344 & i21111111118) | (i21111111118 & 458752), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str2 = str3;
                            modifier2 = modifier3;
                            function7 = function9;
                            eVar3 = eVarO;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            str2 = str;
                            function7 = function3;
                            eVar3 = eVar2;
                        }
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 1572864;
                    function6 = function4;
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY111110 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i21111111119 = i8 & 8176;
                        int i211111111110 = i8 >> 3;
                        b(h2VarY111110, modifier3, function9, eVarO, function5, function6, composerD, i21111111119 | (57344 & i211111111110) | (i211111111110 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function5 = function2;
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY111111 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i211111111111 = i8 & 8176;
                        int i211111111112 = i8 >> 3;
                        b(h2VarY111111, modifier3, function9, eVarO, function5, function6, composerD, i211111111111 | (57344 & i211111111112) | (i211111111112 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY111112 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i211111111113 = i8 & 8176;
                    int i211111111114 = i8 >> 3;
                    b(h2VarY111112, modifier3, function9, eVarO, function5, function6, composerD, i211111111113 | (57344 & i211111111114) | (i211111111114 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            i15 = i7 & 32;
            if (i15 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY111113 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i211111111115 = i8 & 8176;
                        int i211111111116 = i8 >> 3;
                        b(h2VarY111113, modifier3, function9, eVarO, function5, function6, composerD, i211111111115 | (57344 & i211111111116) | (i211111111116 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY111114 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i211111111117 = i8 & 8176;
                    int i211111111118 = i8 >> 3;
                    b(h2VarY111114, modifier3, function9, eVarO, function5, function6, composerD, i211111111117 | (57344 & i211111111118) | (i211111111118 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    function6 = function4;
                    if (composerD.R(function6)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY111115 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i211111111119 = i8 & 8176;
                    int i2111111111110 = i8 >> 3;
                    b(h2VarY111115, modifier3, function9, eVarO, function5, function6, composerD, i211111111119 | (57344 & i2111111111110) | (i2111111111110 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 1572864;
            function6 = function4;
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i20 != 0) {
                    modifier3 = Modifier.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = C0024a.f2599a;
                        composerD.I(objO2);
                    }
                    function9 = (Function1) objO2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar2;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = b.f2600a;
                        composerD.I(objO);
                    }
                    function5 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                h2 h2VarY111116 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                int i2111111111111 = i8 & 8176;
                int i2111111111112 = i8 >> 3;
                b(h2VarY111116, modifier3, function9, eVarO, function5, function6, composerD, i2111111111111 | (57344 & i2111111111112) | (i2111111111112 & 458752), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier2 = modifier3;
                function7 = function9;
                eVar3 = eVarO;
            } else {
                composerD.r();
                modifier2 = modifier;
                str2 = str;
                function7 = function3;
                eVar3 = eVar2;
            }
            function8 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 3072;
        eVar2 = eVar;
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
            i15 = i7 & 32;
            if (i15 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i8 |= i17;
                    }
                    if ((i8 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i20 != 0) {
                            modifier3 = Modifier.INSTANCE;
                            i18 = i13;
                        } else {
                            i18 = i13;
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = C0024a.f2599a;
                                composerD.I(objO2);
                            }
                            function9 = (Function1) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                            i19 = i15;
                        } else {
                            i19 = i15;
                            eVarO = eVar2;
                        }
                        if (i18 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        if (i19 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = b.f2600a;
                                composerD.I(objO);
                            }
                            function5 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                        }
                        h2 h2VarY111117 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                        int i2111111111113 = i8 & 8176;
                        int i2111111111114 = i8 >> 3;
                        b(h2VarY111117, modifier3, function9, eVarO, function5, function6, composerD, i2111111111113 | (57344 & i2111111111114) | (i2111111111114 & 458752), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier2 = modifier3;
                        function7 = function9;
                        eVar3 = eVarO;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        str2 = str;
                        function7 = function3;
                        eVar3 = eVar2;
                    }
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                    }
                }
                i8 |= 1572864;
                function6 = function4;
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY111118 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i2111111111115 = i8 & 8176;
                    int i2111111111116 = i8 >> 3;
                    b(h2VarY111118, modifier3, function9, eVarO, function5, function6, composerD, i2111111111115 | (57344 & i2111111111116) | (i2111111111116 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function5 = function2;
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    function6 = function4;
                    if (composerD.R(function6)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY111119 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i2111111111117 = i8 & 8176;
                    int i2111111111118 = i8 >> 3;
                    b(h2VarY111119, modifier3, function9, eVarO, function5, function6, composerD, i2111111111117 | (57344 & i2111111111118) | (i2111111111118 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 1572864;
            function6 = function4;
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i20 != 0) {
                    modifier3 = Modifier.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = C0024a.f2599a;
                        composerD.I(objO2);
                    }
                    function9 = (Function1) objO2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar2;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = b.f2600a;
                        composerD.I(objO);
                    }
                    function5 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                h2 h2VarY1111110 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                int i2111111111119 = i8 & 8176;
                int i21111111111110 = i8 >> 3;
                b(h2VarY1111110, modifier3, function9, eVarO, function5, function6, composerD, i2111111111119 | (57344 & i21111111111110) | (i21111111111110 & 458752), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier2 = modifier3;
                function7 = function9;
                eVar3 = eVarO;
            } else {
                composerD.r();
                modifier2 = modifier;
                str2 = str;
                function7 = function3;
                eVar3 = eVar2;
            }
            function8 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 24576;
        i15 = i7 & 32;
        if (i15 != 0) {
            if ((196608 & i6) == 0) {
                function5 = function2;
                if (composerD.R(function5)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i8 |= i16;
            }
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    function6 = function4;
                    if (composerD.R(function6)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i8 |= i17;
                }
                if ((i8 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i20 != 0) {
                        modifier3 = Modifier.INSTANCE;
                        i18 = i13;
                    } else {
                        i18 = i13;
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = C0024a.f2599a;
                            composerD.I(objO2);
                        }
                        function9 = (Function1) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                        i19 = i15;
                    } else {
                        i19 = i15;
                        eVarO = eVar2;
                    }
                    if (i18 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    if (i19 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = b.f2600a;
                            composerD.I(objO);
                        }
                        function5 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                    }
                    h2 h2VarY1111111 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                    int i21111111111111 = i8 & 8176;
                    int i21111111111112 = i8 >> 3;
                    b(h2VarY1111111, modifier3, function9, eVarO, function5, function6, composerD, i21111111111111 | (57344 & i21111111111112) | (i21111111111112 & 458752), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier2 = modifier3;
                    function7 = function9;
                    eVar3 = eVarO;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    str2 = str;
                    function7 = function3;
                    eVar3 = eVar2;
                }
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
                }
            }
            i8 |= 1572864;
            function6 = function4;
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i20 != 0) {
                    modifier3 = Modifier.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = C0024a.f2599a;
                        composerD.I(objO2);
                    }
                    function9 = (Function1) objO2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar2;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = b.f2600a;
                        composerD.I(objO);
                    }
                    function5 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                h2 h2VarY1111112 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                int i21111111111113 = i8 & 8176;
                int i21111111111114 = i8 >> 3;
                b(h2VarY1111112, modifier3, function9, eVarO, function5, function6, composerD, i21111111111113 | (57344 & i21111111111114) | (i21111111111114 & 458752), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier2 = modifier3;
                function7 = function9;
                eVar3 = eVarO;
            } else {
                composerD.r();
                modifier2 = modifier;
                str2 = str;
                function7 = function3;
                eVar3 = eVar2;
            }
            function8 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 196608;
        function5 = function2;
        if ((i7 & 64) != 0) {
            if ((i6 & 1572864) == 0) {
                function6 = function4;
                if (composerD.R(function6)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i8 |= i17;
            }
            if ((i8 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i20 != 0) {
                    modifier3 = Modifier.INSTANCE;
                    i18 = i13;
                } else {
                    i18 = i13;
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = C0024a.f2599a;
                        composerD.I(objO2);
                    }
                    function9 = (Function1) objO2;
                } else {
                    function9 = function3;
                }
                if (i11 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                    i19 = i15;
                } else {
                    i19 = i15;
                    eVarO = eVar2;
                }
                if (i18 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                if (i19 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = b.f2600a;
                        composerD.I(objO);
                    }
                    function5 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
                }
                h2 h2VarY1111113 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                int i21111111111115 = i8 & 8176;
                int i21111111111116 = i8 >> 3;
                b(h2VarY1111113, modifier3, function9, eVarO, function5, function6, composerD, i21111111111115 | (57344 & i21111111111116) | (i21111111111116 & 458752), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier2 = modifier3;
                function7 = function9;
                eVar3 = eVarO;
            } else {
                composerD.r();
                modifier2 = modifier;
                str2 = str;
                function7 = function3;
                eVar3 = eVar2;
            }
            function8 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
            }
        }
        i8 |= 1572864;
        function6 = function4;
        if ((i8 & 599187) != 599186) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i20 != 0) {
                modifier3 = Modifier.INSTANCE;
                i18 = i13;
            } else {
                i18 = i13;
                modifier3 = modifier;
            }
            if (i9 != 0) {
                objO2 = composerD.O();
                if (objO2 == Composer.INSTANCE.a()) {
                    objO2 = C0024a.f2599a;
                    composerD.I(objO2);
                }
                function9 = (Function1) objO2;
            } else {
                function9 = function3;
            }
            if (i11 != 0) {
                eVarO = y1.e.INSTANCE.o();
                i19 = i15;
            } else {
                i19 = i15;
                eVarO = eVar2;
            }
            if (i18 != 0) {
                str3 = "AnimatedContent";
            } else {
                str3 = str;
            }
            if (i19 != 0) {
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = b.f2600a;
                    composerD.I(objO);
                }
                function5 = (Function1) objO;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1501828832, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
            }
            h2 h2VarY1111114 = s2.y(s6, str3, composerD, (i8 & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
            int i21111111111117 = i8 & 8176;
            int i21111111111118 = i8 >> 3;
            b(h2VarY1111114, modifier3, function9, eVarO, function5, function6, composerD, i21111111111117 | (57344 & i21111111111118) | (i21111111111118 & 458752), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str2 = str3;
            modifier2 = modifier3;
            function7 = function9;
            eVar3 = eVarO;
        } else {
            composerD.r();
            modifier2 = modifier;
            str2 = str;
            function7 = function3;
            eVar3 = eVar2;
        }
        function8 = function5;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new c(s6, modifier2, function7, eVar3, str2, function8, function4, i6, i7));
        }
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
    public static final <S> void b(h2<S> h2Var, Modifier modifier, Function1<? super androidx.compose.animation.d<S>, p010y.i> function1, y1.e eVar, Function1<? super S, ? extends Object> function2, Function4<? super p010y.b, ? super S, ? super Composer, ? super Integer, Unit> function4, Composer composer, int i6, int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        Function1<? super androidx.compose.animation.d<S>, p010y.i> function3;
        int i10;
        int i11;
        y1.e eVarO;
        int i12;
        int i13;
        Function1<? super S, ? extends Object> function5;
        int i14;
        Function4<? super p010y.b, ? super S, ? super Composer, ? super Integer, Unit> function6;
        int i15;
        boolean z6;
        Modifier modifier3;
        Function1<? super androidx.compose.animation.d<S>, p010y.i> function7;
        y1.e eVar2;
        Function1<? super S, ? extends Object> function8;
        d3 d3VarF;
        Modifier modifier4;
        t tVar;
        int i16;
        boolean z7;
        Object objO;
        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl;
        boolean z8;
        Object objO2;
        SnapshotStateList snapshotStateList;
        boolean z9;
        Object objO3;
        t0 t0Var;
        int size;
        int i17;
        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl2;
        SnapshotStateList snapshotStateList2;
        int i18;
        boolean zChanged;
        Object objO4;
        Object objO5;
        int iHashCode;
        kotlin.jvm.functions.Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        int size2;
        int i19;
        Function2 function9;
        Iterator<T> it;
        int i20;
        Object objO6;
        Object objO7;
        h2<S> h2Var2 = h2Var;
        Composer composerD = composer.D(511725103);
        if ((i7 & Integer.MIN_VALUE) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(h2Var2) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i21 = i7 & 1;
        if (i21 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 2;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    function3 = function1;
                    if (composerD.R(function3)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 4;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        eVarO = eVar;
                        if (composerD.changed(eVarO)) {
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
                            if (composerD.R(function5)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i8 |= i14;
                        }
                        if ((i7 & 16) != 0) {
                            if ((i6 & 196608) == 0) {
                                function6 = function4;
                                if (composerD.R(function6)) {
                                    i15 = 131072;
                                } else {
                                    i15 = 65536;
                                }
                                i8 |= i15;
                            }
                            if ((74899 & i8) != 74898) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerD.g(z6, i8 & 1)) {
                                if (i21 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (i9 != 0) {
                                    objO7 = composerD.O();
                                    if (objO7 == Composer.INSTANCE.a()) {
                                        objO7 = d.f2610a;
                                        composerD.I(objO7);
                                    }
                                    function7 = (Function1) objO7;
                                } else {
                                    function7 = function3;
                                }
                                if (i11 != 0) {
                                    eVarO = y1.e.INSTANCE.o();
                                }
                                if (i13 != 0) {
                                    objO6 = composerD.O();
                                    if (objO6 == Composer.INSTANCE.a()) {
                                        objO6 = e.f2611a;
                                        composerD.I(objO6);
                                    }
                                    function5 = (Function1) objO6;
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                                }
                                tVar = (t) composerD.p(g1.l());
                                i16 = i8 & 14;
                                if (i16 == 4) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                objO = composerD.O();
                                if (z7 || objO == Composer.INSTANCE.a()) {
                                    objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                                    composerD.I(objO);
                                }
                                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                                if (i16 == 4) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                objO2 = composerD.O();
                                if (z8 || objO2 == Composer.INSTANCE.a()) {
                                    objO2 = d0.g(h2Var2.p());
                                    composerD.I(objO2);
                                }
                                snapshotStateList = (SnapshotStateList) objO2;
                                if (i16 == 4) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                objO3 = composerD.O();
                                if (z9 || objO3 == Composer.INSTANCE.a()) {
                                    objO3 = androidx.collection.g1.c();
                                    composerD.I(objO3);
                                }
                                t0Var = (t0) objO3;
                                if (!snapshotStateList.contains(h2Var2.p())) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(h2Var2.p());
                                }
                                if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                                    if (snapshotStateList.size() == 1 || !Intrinsics.areEqual(snapshotStateList.get(0), h2Var2.p())) {
                                        snapshotStateList.clear();
                                        snapshotStateList.add(h2Var2.p());
                                    }
                                    if (t0Var.get_size() == 1 || t0Var.c(h2Var2.p())) {
                                        t0Var.k();
                                    }
                                    animatedContentTransitionScopeImpl.k(eVarO);
                                    animatedContentTransitionScopeImpl.l(tVar);
                                }
                                if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w()) && !snapshotStateList.contains(h2Var2.w())) {
                                    it = snapshotStateList.iterator();
                                    i20 = 0;
                                    while (true) {
                                        if (it.hasNext()) {
                                            i20 = -1;
                                            break;
                                        } else if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                            break;
                                        } else {
                                            i20++;
                                        }
                                    }
                                    if (i20 == -1) {
                                        snapshotStateList.add(h2Var2.w());
                                    } else {
                                        snapshotStateList.set(i20, h2Var2.w());
                                        Unit unit = Unit.INSTANCE;
                                    }
                                }
                                if (t0Var.c(h2Var2.w()) || !t0Var.c(h2Var2.p())) {
                                    composerD.v(1966468977);
                                    t0Var.k();
                                    size = snapshotStateList.size();
                                    i17 = 0;
                                    while (i17 < size) {
                                        int i22 = i17;
                                        T t6 = snapshotStateList.get(i22);
                                        SnapshotStateList snapshotStateList3 = snapshotStateList;
                                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl3 = animatedContentTransitionScopeImpl;
                                        t0Var.x(t6, s1.v.e(-23915175, true, new f(h2Var2, t6, function7, animatedContentTransitionScopeImpl3, snapshotStateList3, function6), composerD, 54));
                                        i17 = i22 + 1;
                                        h2Var2 = h2Var;
                                        function6 = function4;
                                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl3;
                                        size = size;
                                        snapshotStateList = snapshotStateList3;
                                    }
                                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                    snapshotStateList2 = snapshotStateList;
                                    i18 = 0;
                                    composerD.t();
                                } else {
                                    composerD.v(1969054067);
                                    composerD.t();
                                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                    snapshotStateList2 = snapshotStateList;
                                    i18 = 0;
                                }
                                zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                                objO4 = composerD.O();
                                if (zChanged || objO4 == Composer.INSTANCE.a()) {
                                    objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                    composerD.I(objO4);
                                }
                                Modifier modifierThen = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                                objO5 = composerD.O();
                                if (objO5 == Composer.INSTANCE.a()) {
                                    objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                    composerD.I(objO5);
                                }
                                androidx.compose.animation.b bVar = (androidx.compose.animation.b) objO5;
                                iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                                p008k1.c0 c0VarI = composerD.i();
                                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierThen);
                                w2.g.Companion aVar = w2.g.INSTANCE;
                                function0A = aVar.a();
                                if (composerD.E() == null) {
                                    p008k1.g.d();
                                }
                                composerD.n();
                                if (composerD.getInserting()) {
                                    composerD.V(function0A);
                                } else {
                                    composerD.j();
                                }
                                composerA = q3.a(composerD);
                                q3.b(composerA, bVar, aVar.e());
                                q3.b(composerA, c0VarI, aVar.g());
                                function2B = aVar.b();
                                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                                    composerA.I(Integer.valueOf(iHashCode));
                                    composerA.e(Integer.valueOf(iHashCode), function2B);
                                }
                                q3.b(composerA, modifierE, aVar.f());
                                composerD.v(-860173498);
                                size2 = snapshotStateList2.size();
                                for (i19 = i18; i19 < size2; i19++) {
                                    T t7 = snapshotStateList2.get(i19);
                                    composerD.T(-2026002954, function5.invoke(t7));
                                    function9 = (Function2) t0Var.e(t7);
                                    if (function9 == null) {
                                        composerD.v(1618454323);
                                        composerD.t();
                                    } else {
                                        composerD.v(-2026001778);
                                        function9.invoke(composerD, Integer.valueOf(i18));
                                        composerD.t();
                                        Unit unit2 = Unit.INSTANCE;
                                    }
                                    composerD.Y();
                                }
                                composerD.t();
                                composerD.l();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                modifier3 = modifier4;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                                function7 = function3;
                            }
                            eVar2 = eVarO;
                            function8 = function5;
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                            }
                        }
                        i8 |= 196608;
                        function6 = function4;
                        if ((74899 & i8) != 74898) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                objO7 = composerD.O();
                                if (objO7 == Composer.INSTANCE.a()) {
                                    objO7 = d.f2610a;
                                    composerD.I(objO7);
                                }
                                function7 = (Function1) objO7;
                            } else {
                                function7 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                            }
                            if (i13 != 0) {
                                objO6 = composerD.O();
                                if (objO6 == Composer.INSTANCE.a()) {
                                    objO6 = e.f2611a;
                                    composerD.I(objO6);
                                }
                                function5 = (Function1) objO6;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                            }
                            tVar = (t) composerD.p(g1.l());
                            i16 = i8 & 14;
                            if (i16 == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO = composerD.O();
                            if (z7) {
                                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                                composerD.I(objO);
                            } else {
                                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                                composerD.I(objO);
                            }
                            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                            if (i16 == 4) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objO2 = composerD.O();
                            if (z8) {
                                objO2 = d0.g(h2Var2.p());
                                composerD.I(objO2);
                            } else {
                                objO2 = d0.g(h2Var2.p());
                                composerD.I(objO2);
                            }
                            snapshotStateList = (SnapshotStateList) objO2;
                            if (i16 == 4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            objO3 = composerD.O();
                            if (z9) {
                                objO3 = androidx.collection.g1.c();
                                composerD.I(objO3);
                            } else {
                                objO3 = androidx.collection.g1.c();
                                composerD.I(objO3);
                            }
                            t0Var = (t0) objO3;
                            if (!snapshotStateList.contains(h2Var2.p())) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                                if (snapshotStateList.size() == 1) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(h2Var2.p());
                                } else {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(h2Var2.p());
                                }
                                if (t0Var.get_size() == 1) {
                                    t0Var.k();
                                } else {
                                    t0Var.k();
                                }
                                animatedContentTransitionScopeImpl.k(eVarO);
                                animatedContentTransitionScopeImpl.l(tVar);
                            }
                            if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                                it = snapshotStateList.iterator();
                                i20 = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        i20 = -1;
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                            break;
                                            break;
                                        }
                                        i20++;
                                    }
                                }
                                if (i20 == -1) {
                                    snapshotStateList.add(h2Var2.w());
                                } else {
                                    snapshotStateList.set(i20, h2Var2.w());
                                    Unit unit3 = Unit.INSTANCE;
                                }
                            }
                            if (t0Var.c(h2Var2.w())) {
                                composerD.v(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i23 = i17;
                                    T t8 = snapshotStateList.get(i23);
                                    SnapshotStateList snapshotStateList4 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl4 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t8, s1.v.e(-23915175, true, new f(h2Var2, t8, function7, animatedContentTransitionScopeImpl4, snapshotStateList4, function6), composerD, 54));
                                    i17 = i23 + 1;
                                    h2Var2 = h2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl4;
                                    size = size;
                                    snapshotStateList = snapshotStateList4;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                composerD.t();
                            } else {
                                composerD.v(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i24 = i17;
                                    T t9 = snapshotStateList.get(i24);
                                    SnapshotStateList snapshotStateList5 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl5 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t9, s1.v.e(-23915175, true, new f(h2Var2, t9, function7, animatedContentTransitionScopeImpl5, snapshotStateList5, function6), composerD, 54));
                                    i17 = i24 + 1;
                                    h2Var2 = h2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl5;
                                    size = size;
                                    snapshotStateList = snapshotStateList5;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                composerD.t();
                            }
                            zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                composerD.I(objO4);
                            } else {
                                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                composerD.I(objO4);
                            }
                            Modifier modifierThen2 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                            objO5 = composerD.O();
                            if (objO5 == Composer.INSTANCE.a()) {
                                objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                composerD.I(objO5);
                            }
                            androidx.compose.animation.b bVar2 = (androidx.compose.animation.b) objO5;
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                            p008k1.c0 c0VarI2 = composerD.i();
                            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierThen2);
                            w2.g.Companion aVar2 = w2.g.INSTANCE;
                            function0A = aVar2.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, bVar2, aVar2.e());
                            q3.b(composerA, c0VarI2, aVar2.g());
                            function2B = aVar2.b();
                            if (composerA.getInserting()) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            } else {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE2, aVar2.f());
                            composerD.v(-860173498);
                            size2 = snapshotStateList2.size();
                            while (i19 < size2) {
                                T t10 = snapshotStateList2.get(i19);
                                composerD.T(-2026002954, function5.invoke(t10));
                                function9 = (Function2) t0Var.e(t10);
                                if (function9 == null) {
                                    composerD.v(1618454323);
                                    composerD.t();
                                } else {
                                    composerD.v(-2026001778);
                                    function9.invoke(composerD, Integer.valueOf(i18));
                                    composerD.t();
                                    Unit unit4 = Unit.INSTANCE;
                                }
                                composerD.Y();
                            }
                            composerD.t();
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            function7 = function3;
                        }
                        eVar2 = eVarO;
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 24576;
                    function5 = function2;
                    if ((i7 & 16) != 0) {
                        if ((i6 & 196608) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((74899 & i8) != 74898) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                objO7 = composerD.O();
                                if (objO7 == Composer.INSTANCE.a()) {
                                    objO7 = d.f2610a;
                                    composerD.I(objO7);
                                }
                                function7 = (Function1) objO7;
                            } else {
                                function7 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                            }
                            if (i13 != 0) {
                                objO6 = composerD.O();
                                if (objO6 == Composer.INSTANCE.a()) {
                                    objO6 = e.f2611a;
                                    composerD.I(objO6);
                                }
                                function5 = (Function1) objO6;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                            }
                            tVar = (t) composerD.p(g1.l());
                            i16 = i8 & 14;
                            if (i16 == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO = composerD.O();
                            if (z7) {
                                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                                composerD.I(objO);
                            } else {
                                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                                composerD.I(objO);
                            }
                            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                            if (i16 == 4) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objO2 = composerD.O();
                            if (z8) {
                                objO2 = d0.g(h2Var2.p());
                                composerD.I(objO2);
                            } else {
                                objO2 = d0.g(h2Var2.p());
                                composerD.I(objO2);
                            }
                            snapshotStateList = (SnapshotStateList) objO2;
                            if (i16 == 4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            objO3 = composerD.O();
                            if (z9) {
                                objO3 = androidx.collection.g1.c();
                                composerD.I(objO3);
                            } else {
                                objO3 = androidx.collection.g1.c();
                                composerD.I(objO3);
                            }
                            t0Var = (t0) objO3;
                            if (!snapshotStateList.contains(h2Var2.p())) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                                if (snapshotStateList.size() == 1) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(h2Var2.p());
                                } else {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(h2Var2.p());
                                }
                                if (t0Var.get_size() == 1) {
                                    t0Var.k();
                                } else {
                                    t0Var.k();
                                }
                                animatedContentTransitionScopeImpl.k(eVarO);
                                animatedContentTransitionScopeImpl.l(tVar);
                            }
                            if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                                it = snapshotStateList.iterator();
                                i20 = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        i20 = -1;
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                            break;
                                            break;
                                        }
                                        i20++;
                                    }
                                }
                                if (i20 == -1) {
                                    snapshotStateList.add(h2Var2.w());
                                } else {
                                    snapshotStateList.set(i20, h2Var2.w());
                                    Unit unit5 = Unit.INSTANCE;
                                }
                            }
                            if (t0Var.c(h2Var2.w())) {
                                composerD.v(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i25 = i17;
                                    T t11 = snapshotStateList.get(i25);
                                    SnapshotStateList snapshotStateList6 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl6 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t11, s1.v.e(-23915175, true, new f(h2Var2, t11, function7, animatedContentTransitionScopeImpl6, snapshotStateList6, function6), composerD, 54));
                                    i17 = i25 + 1;
                                    h2Var2 = h2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl6;
                                    size = size;
                                    snapshotStateList = snapshotStateList6;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                composerD.t();
                            } else {
                                composerD.v(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i26 = i17;
                                    T t12 = snapshotStateList.get(i26);
                                    SnapshotStateList snapshotStateList7 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl7 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t12, s1.v.e(-23915175, true, new f(h2Var2, t12, function7, animatedContentTransitionScopeImpl7, snapshotStateList7, function6), composerD, 54));
                                    i17 = i26 + 1;
                                    h2Var2 = h2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl7;
                                    size = size;
                                    snapshotStateList = snapshotStateList7;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                composerD.t();
                            }
                            zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                composerD.I(objO4);
                            } else {
                                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                composerD.I(objO4);
                            }
                            Modifier modifierThen3 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                            objO5 = composerD.O();
                            if (objO5 == Composer.INSTANCE.a()) {
                                objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                composerD.I(objO5);
                            }
                            androidx.compose.animation.b bVar3 = (androidx.compose.animation.b) objO5;
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                            p008k1.c0 c0VarI3 = composerD.i();
                            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierThen3);
                            w2.g.Companion aVar3 = w2.g.INSTANCE;
                            function0A = aVar3.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, bVar3, aVar3.e());
                            q3.b(composerA, c0VarI3, aVar3.g());
                            function2B = aVar3.b();
                            if (composerA.getInserting()) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            } else {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE3, aVar3.f());
                            composerD.v(-860173498);
                            size2 = snapshotStateList2.size();
                            while (i19 < size2) {
                                T t13 = snapshotStateList2.get(i19);
                                composerD.T(-2026002954, function5.invoke(t13));
                                function9 = (Function2) t0Var.e(t13);
                                if (function9 == null) {
                                    composerD.v(1618454323);
                                    composerD.t();
                                } else {
                                    composerD.v(-2026001778);
                                    function9.invoke(composerD, Integer.valueOf(i18));
                                    composerD.t();
                                    Unit unit6 = Unit.INSTANCE;
                                }
                                composerD.Y();
                            }
                            composerD.t();
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            function7 = function3;
                        }
                        eVar2 = eVarO;
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function6 = function4;
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.INSTANCE.a()) {
                                objO7 = d.f2610a;
                                composerD.I(objO7);
                            }
                            function7 = (Function1) objO7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = e.f2611a;
                                composerD.I(objO6);
                            }
                            function5 = (Function1) objO6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) composerD.p(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        } else {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO2 = composerD.O();
                        if (z8) {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        } else {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        }
                        snapshotStateList = (SnapshotStateList) objO2;
                        if (i16 == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        } else {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        }
                        t0Var = (t0) objO3;
                        if (!snapshotStateList.contains(h2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(h2Var2.w());
                            } else {
                                snapshotStateList.set(i20, h2Var2.w());
                                Unit unit7 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(h2Var2.w())) {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i27 = i17;
                                T t14 = snapshotStateList.get(i27);
                                SnapshotStateList snapshotStateList8 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl8 = animatedContentTransitionScopeImpl;
                                t0Var.x(t14, s1.v.e(-23915175, true, new f(h2Var2, t14, function7, animatedContentTransitionScopeImpl8, snapshotStateList8, function6), composerD, 54));
                                i17 = i27 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl8;
                                size = size;
                                snapshotStateList = snapshotStateList8;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        } else {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i28 = i17;
                                T t15 = snapshotStateList.get(i28);
                                SnapshotStateList snapshotStateList9 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl9 = animatedContentTransitionScopeImpl;
                                t0Var.x(t15, s1.v.e(-23915175, true, new f(h2Var2, t15, function7, animatedContentTransitionScopeImpl9, snapshotStateList9, function6), composerD, 54));
                                i17 = i28 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl9;
                                size = size;
                                snapshotStateList = snapshotStateList9;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        }
                        zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        } else {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        }
                        Modifier modifierThen4 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                        objO5 = composerD.O();
                        if (objO5 == Composer.INSTANCE.a()) {
                            objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            composerD.I(objO5);
                        }
                        androidx.compose.animation.b bVar4 = (androidx.compose.animation.b) objO5;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        p008k1.c0 c0VarI4 = composerD.i();
                        Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierThen4);
                        w2.g.Companion aVar4 = w2.g.INSTANCE;
                        function0A = aVar4.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, bVar4, aVar4.e());
                        q3.b(composerA, c0VarI4, aVar4.g());
                        function2B = aVar4.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE4, aVar4.f());
                        composerD.v(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t16 = snapshotStateList2.get(i19);
                            composerD.T(-2026002954, function5.invoke(t16));
                            function9 = (Function2) t0Var.e(t16);
                            if (function9 == null) {
                                composerD.v(1618454323);
                                composerD.t();
                            } else {
                                composerD.v(-2026001778);
                                function9.invoke(composerD, Integer.valueOf(i18));
                                composerD.t();
                                Unit unit8 = Unit.INSTANCE;
                            }
                            composerD.Y();
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        function7 = function3;
                    }
                    eVar2 = eVarO;
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                    }
                }
                i8 |= 3072;
                eVarO = eVar;
                i13 = i7 & 8;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        function5 = function2;
                        if (composerD.R(function5)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 16) != 0) {
                        if ((i6 & 196608) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((74899 & i8) != 74898) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                objO7 = composerD.O();
                                if (objO7 == Composer.INSTANCE.a()) {
                                    objO7 = d.f2610a;
                                    composerD.I(objO7);
                                }
                                function7 = (Function1) objO7;
                            } else {
                                function7 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                            }
                            if (i13 != 0) {
                                objO6 = composerD.O();
                                if (objO6 == Composer.INSTANCE.a()) {
                                    objO6 = e.f2611a;
                                    composerD.I(objO6);
                                }
                                function5 = (Function1) objO6;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                            }
                            tVar = (t) composerD.p(g1.l());
                            i16 = i8 & 14;
                            if (i16 == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO = composerD.O();
                            if (z7) {
                                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                                composerD.I(objO);
                            } else {
                                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                                composerD.I(objO);
                            }
                            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                            if (i16 == 4) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objO2 = composerD.O();
                            if (z8) {
                                objO2 = d0.g(h2Var2.p());
                                composerD.I(objO2);
                            } else {
                                objO2 = d0.g(h2Var2.p());
                                composerD.I(objO2);
                            }
                            snapshotStateList = (SnapshotStateList) objO2;
                            if (i16 == 4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            objO3 = composerD.O();
                            if (z9) {
                                objO3 = androidx.collection.g1.c();
                                composerD.I(objO3);
                            } else {
                                objO3 = androidx.collection.g1.c();
                                composerD.I(objO3);
                            }
                            t0Var = (t0) objO3;
                            if (!snapshotStateList.contains(h2Var2.p())) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                                if (snapshotStateList.size() == 1) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(h2Var2.p());
                                } else {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(h2Var2.p());
                                }
                                if (t0Var.get_size() == 1) {
                                    t0Var.k();
                                } else {
                                    t0Var.k();
                                }
                                animatedContentTransitionScopeImpl.k(eVarO);
                                animatedContentTransitionScopeImpl.l(tVar);
                            }
                            if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                                it = snapshotStateList.iterator();
                                i20 = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        i20 = -1;
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                            break;
                                            break;
                                        }
                                        i20++;
                                    }
                                }
                                if (i20 == -1) {
                                    snapshotStateList.add(h2Var2.w());
                                } else {
                                    snapshotStateList.set(i20, h2Var2.w());
                                    Unit unit9 = Unit.INSTANCE;
                                }
                            }
                            if (t0Var.c(h2Var2.w())) {
                                composerD.v(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i29 = i17;
                                    T t17 = snapshotStateList.get(i29);
                                    SnapshotStateList snapshotStateList10 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl10 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t17, s1.v.e(-23915175, true, new f(h2Var2, t17, function7, animatedContentTransitionScopeImpl10, snapshotStateList10, function6), composerD, 54));
                                    i17 = i29 + 1;
                                    h2Var2 = h2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl10;
                                    size = size;
                                    snapshotStateList = snapshotStateList10;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                composerD.t();
                            } else {
                                composerD.v(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i210 = i17;
                                    T t18 = snapshotStateList.get(i210);
                                    SnapshotStateList snapshotStateList11 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t18, s1.v.e(-23915175, true, new f(h2Var2, t18, function7, animatedContentTransitionScopeImpl11, snapshotStateList11, function6), composerD, 54));
                                    i17 = i210 + 1;
                                    h2Var2 = h2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11;
                                    size = size;
                                    snapshotStateList = snapshotStateList11;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                composerD.t();
                            }
                            zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                composerD.I(objO4);
                            } else {
                                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                composerD.I(objO4);
                            }
                            Modifier modifierThen5 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                            objO5 = composerD.O();
                            if (objO5 == Composer.INSTANCE.a()) {
                                objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                composerD.I(objO5);
                            }
                            androidx.compose.animation.b bVar5 = (androidx.compose.animation.b) objO5;
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                            p008k1.c0 c0VarI5 = composerD.i();
                            Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierThen5);
                            w2.g.Companion aVar5 = w2.g.INSTANCE;
                            function0A = aVar5.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, bVar5, aVar5.e());
                            q3.b(composerA, c0VarI5, aVar5.g());
                            function2B = aVar5.b();
                            if (composerA.getInserting()) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            } else {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE5, aVar5.f());
                            composerD.v(-860173498);
                            size2 = snapshotStateList2.size();
                            while (i19 < size2) {
                                T t19 = snapshotStateList2.get(i19);
                                composerD.T(-2026002954, function5.invoke(t19));
                                function9 = (Function2) t0Var.e(t19);
                                if (function9 == null) {
                                    composerD.v(1618454323);
                                    composerD.t();
                                } else {
                                    composerD.v(-2026001778);
                                    function9.invoke(composerD, Integer.valueOf(i18));
                                    composerD.t();
                                    Unit unit10 = Unit.INSTANCE;
                                }
                                composerD.Y();
                            }
                            composerD.t();
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            function7 = function3;
                        }
                        eVar2 = eVarO;
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function6 = function4;
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.INSTANCE.a()) {
                                objO7 = d.f2610a;
                                composerD.I(objO7);
                            }
                            function7 = (Function1) objO7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = e.f2611a;
                                composerD.I(objO6);
                            }
                            function5 = (Function1) objO6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) composerD.p(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        } else {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO2 = composerD.O();
                        if (z8) {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        } else {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        }
                        snapshotStateList = (SnapshotStateList) objO2;
                        if (i16 == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        } else {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        }
                        t0Var = (t0) objO3;
                        if (!snapshotStateList.contains(h2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(h2Var2.w());
                            } else {
                                snapshotStateList.set(i20, h2Var2.w());
                                Unit unit11 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(h2Var2.w())) {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i211 = i17;
                                T t110 = snapshotStateList.get(i211);
                                SnapshotStateList snapshotStateList12 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl12 = animatedContentTransitionScopeImpl;
                                t0Var.x(t110, s1.v.e(-23915175, true, new f(h2Var2, t110, function7, animatedContentTransitionScopeImpl12, snapshotStateList12, function6), composerD, 54));
                                i17 = i211 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl12;
                                size = size;
                                snapshotStateList = snapshotStateList12;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        } else {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i212 = i17;
                                T t111 = snapshotStateList.get(i212);
                                SnapshotStateList snapshotStateList13 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl13 = animatedContentTransitionScopeImpl;
                                t0Var.x(t111, s1.v.e(-23915175, true, new f(h2Var2, t111, function7, animatedContentTransitionScopeImpl13, snapshotStateList13, function6), composerD, 54));
                                i17 = i212 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl13;
                                size = size;
                                snapshotStateList = snapshotStateList13;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        }
                        zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        } else {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        }
                        Modifier modifierThen6 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                        objO5 = composerD.O();
                        if (objO5 == Composer.INSTANCE.a()) {
                            objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            composerD.I(objO5);
                        }
                        androidx.compose.animation.b bVar6 = (androidx.compose.animation.b) objO5;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        p008k1.c0 c0VarI6 = composerD.i();
                        Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierThen6);
                        w2.g.Companion aVar6 = w2.g.INSTANCE;
                        function0A = aVar6.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, bVar6, aVar6.e());
                        q3.b(composerA, c0VarI6, aVar6.g());
                        function2B = aVar6.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE6, aVar6.f());
                        composerD.v(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t112 = snapshotStateList2.get(i19);
                            composerD.T(-2026002954, function5.invoke(t112));
                            function9 = (Function2) t0Var.e(t112);
                            if (function9 == null) {
                                composerD.v(1618454323);
                                composerD.t();
                            } else {
                                composerD.v(-2026001778);
                                function9.invoke(composerD, Integer.valueOf(i18));
                                composerD.t();
                                Unit unit12 = Unit.INSTANCE;
                            }
                            composerD.Y();
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        function7 = function3;
                    }
                    eVar2 = eVarO;
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                function5 = function2;
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.INSTANCE.a()) {
                                objO7 = d.f2610a;
                                composerD.I(objO7);
                            }
                            function7 = (Function1) objO7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = e.f2611a;
                                composerD.I(objO6);
                            }
                            function5 = (Function1) objO6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) composerD.p(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        } else {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO2 = composerD.O();
                        if (z8) {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        } else {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        }
                        snapshotStateList = (SnapshotStateList) objO2;
                        if (i16 == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        } else {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        }
                        t0Var = (t0) objO3;
                        if (!snapshotStateList.contains(h2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(h2Var2.w());
                            } else {
                                snapshotStateList.set(i20, h2Var2.w());
                                Unit unit13 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(h2Var2.w())) {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i213 = i17;
                                T t113 = snapshotStateList.get(i213);
                                SnapshotStateList snapshotStateList14 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl14 = animatedContentTransitionScopeImpl;
                                t0Var.x(t113, s1.v.e(-23915175, true, new f(h2Var2, t113, function7, animatedContentTransitionScopeImpl14, snapshotStateList14, function6), composerD, 54));
                                i17 = i213 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl14;
                                size = size;
                                snapshotStateList = snapshotStateList14;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        } else {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i214 = i17;
                                T t114 = snapshotStateList.get(i214);
                                SnapshotStateList snapshotStateList15 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl15 = animatedContentTransitionScopeImpl;
                                t0Var.x(t114, s1.v.e(-23915175, true, new f(h2Var2, t114, function7, animatedContentTransitionScopeImpl15, snapshotStateList15, function6), composerD, 54));
                                i17 = i214 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl15;
                                size = size;
                                snapshotStateList = snapshotStateList15;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        }
                        zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        } else {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        }
                        Modifier modifierThen7 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                        objO5 = composerD.O();
                        if (objO5 == Composer.INSTANCE.a()) {
                            objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            composerD.I(objO5);
                        }
                        androidx.compose.animation.b bVar7 = (androidx.compose.animation.b) objO5;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        p008k1.c0 c0VarI7 = composerD.i();
                        Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierThen7);
                        w2.g.Companion aVar7 = w2.g.INSTANCE;
                        function0A = aVar7.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, bVar7, aVar7.e());
                        q3.b(composerA, c0VarI7, aVar7.g());
                        function2B = aVar7.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE7, aVar7.f());
                        composerD.v(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t115 = snapshotStateList2.get(i19);
                            composerD.T(-2026002954, function5.invoke(t115));
                            function9 = (Function2) t0Var.e(t115);
                            if (function9 == null) {
                                composerD.v(1618454323);
                                composerD.t();
                            } else {
                                composerD.v(-2026001778);
                                function9.invoke(composerD, Integer.valueOf(i18));
                                composerD.t();
                                Unit unit14 = Unit.INSTANCE;
                            }
                            composerD.Y();
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        function7 = function3;
                    }
                    eVar2 = eVarO;
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.INSTANCE.a()) {
                            objO7 = d.f2610a;
                            composerD.I(objO7);
                        }
                        function7 = (Function1) objO7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = e.f2611a;
                            composerD.I(objO6);
                        }
                        function5 = (Function1) objO6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) composerD.p(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    } else {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = composerD.O();
                    if (z8) {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    } else {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    }
                    snapshotStateList = (SnapshotStateList) objO2;
                    if (i16 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    } else {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    }
                    t0Var = (t0) objO3;
                    if (!snapshotStateList.contains(h2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(h2Var2.w());
                        } else {
                            snapshotStateList.set(i20, h2Var2.w());
                            Unit unit15 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(h2Var2.w())) {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i215 = i17;
                            T t116 = snapshotStateList.get(i215);
                            SnapshotStateList snapshotStateList16 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl16 = animatedContentTransitionScopeImpl;
                            t0Var.x(t116, s1.v.e(-23915175, true, new f(h2Var2, t116, function7, animatedContentTransitionScopeImpl16, snapshotStateList16, function6), composerD, 54));
                            i17 = i215 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl16;
                            size = size;
                            snapshotStateList = snapshotStateList16;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    } else {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i216 = i17;
                            T t117 = snapshotStateList.get(i216);
                            SnapshotStateList snapshotStateList17 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl17 = animatedContentTransitionScopeImpl;
                            t0Var.x(t117, s1.v.e(-23915175, true, new f(h2Var2, t117, function7, animatedContentTransitionScopeImpl17, snapshotStateList17, function6), composerD, 54));
                            i17 = i216 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl17;
                            size = size;
                            snapshotStateList = snapshotStateList17;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    }
                    zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    } else {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    }
                    Modifier modifierThen8 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                    objO5 = composerD.O();
                    if (objO5 == Composer.INSTANCE.a()) {
                        objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        composerD.I(objO5);
                    }
                    androidx.compose.animation.b bVar8 = (androidx.compose.animation.b) objO5;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    p008k1.c0 c0VarI8 = composerD.i();
                    Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierThen8);
                    w2.g.Companion aVar8 = w2.g.INSTANCE;
                    function0A = aVar8.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, bVar8, aVar8.e());
                    q3.b(composerA, c0VarI8, aVar8.g());
                    function2B = aVar8.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE8, aVar8.f());
                    composerD.v(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t118 = snapshotStateList2.get(i19);
                        composerD.T(-2026002954, function5.invoke(t118));
                        function9 = (Function2) t0Var.e(t118);
                        if (function9 == null) {
                            composerD.v(1618454323);
                            composerD.t();
                        } else {
                            composerD.v(-2026001778);
                            function9.invoke(composerD, Integer.valueOf(i18));
                            composerD.t();
                            Unit unit16 = Unit.INSTANCE;
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    function7 = function3;
                }
                eVar2 = eVarO;
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                }
            }
            i8 |= 384;
            function3 = function1;
            i11 = i7 & 4;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    eVarO = eVar;
                    if (composerD.changed(eVarO)) {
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
                        if (composerD.R(function5)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 16) != 0) {
                        if ((i6 & 196608) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((74899 & i8) != 74898) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                objO7 = composerD.O();
                                if (objO7 == Composer.INSTANCE.a()) {
                                    objO7 = d.f2610a;
                                    composerD.I(objO7);
                                }
                                function7 = (Function1) objO7;
                            } else {
                                function7 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                            }
                            if (i13 != 0) {
                                objO6 = composerD.O();
                                if (objO6 == Composer.INSTANCE.a()) {
                                    objO6 = e.f2611a;
                                    composerD.I(objO6);
                                }
                                function5 = (Function1) objO6;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                            }
                            tVar = (t) composerD.p(g1.l());
                            i16 = i8 & 14;
                            if (i16 == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO = composerD.O();
                            if (z7) {
                                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                                composerD.I(objO);
                            } else {
                                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                                composerD.I(objO);
                            }
                            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                            if (i16 == 4) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objO2 = composerD.O();
                            if (z8) {
                                objO2 = d0.g(h2Var2.p());
                                composerD.I(objO2);
                            } else {
                                objO2 = d0.g(h2Var2.p());
                                composerD.I(objO2);
                            }
                            snapshotStateList = (SnapshotStateList) objO2;
                            if (i16 == 4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            objO3 = composerD.O();
                            if (z9) {
                                objO3 = androidx.collection.g1.c();
                                composerD.I(objO3);
                            } else {
                                objO3 = androidx.collection.g1.c();
                                composerD.I(objO3);
                            }
                            t0Var = (t0) objO3;
                            if (!snapshotStateList.contains(h2Var2.p())) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                                if (snapshotStateList.size() == 1) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(h2Var2.p());
                                } else {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(h2Var2.p());
                                }
                                if (t0Var.get_size() == 1) {
                                    t0Var.k();
                                } else {
                                    t0Var.k();
                                }
                                animatedContentTransitionScopeImpl.k(eVarO);
                                animatedContentTransitionScopeImpl.l(tVar);
                            }
                            if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                                it = snapshotStateList.iterator();
                                i20 = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        i20 = -1;
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                            break;
                                            break;
                                        }
                                        i20++;
                                    }
                                }
                                if (i20 == -1) {
                                    snapshotStateList.add(h2Var2.w());
                                } else {
                                    snapshotStateList.set(i20, h2Var2.w());
                                    Unit unit17 = Unit.INSTANCE;
                                }
                            }
                            if (t0Var.c(h2Var2.w())) {
                                composerD.v(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i217 = i17;
                                    T t119 = snapshotStateList.get(i217);
                                    SnapshotStateList snapshotStateList18 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl18 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t119, s1.v.e(-23915175, true, new f(h2Var2, t119, function7, animatedContentTransitionScopeImpl18, snapshotStateList18, function6), composerD, 54));
                                    i17 = i217 + 1;
                                    h2Var2 = h2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl18;
                                    size = size;
                                    snapshotStateList = snapshotStateList18;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                composerD.t();
                            } else {
                                composerD.v(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i218 = i17;
                                    T t1110 = snapshotStateList.get(i218);
                                    SnapshotStateList snapshotStateList19 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl19 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t1110, s1.v.e(-23915175, true, new f(h2Var2, t1110, function7, animatedContentTransitionScopeImpl19, snapshotStateList19, function6), composerD, 54));
                                    i17 = i218 + 1;
                                    h2Var2 = h2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl19;
                                    size = size;
                                    snapshotStateList = snapshotStateList19;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                composerD.t();
                            }
                            zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                composerD.I(objO4);
                            } else {
                                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                composerD.I(objO4);
                            }
                            Modifier modifierThen9 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                            objO5 = composerD.O();
                            if (objO5 == Composer.INSTANCE.a()) {
                                objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                composerD.I(objO5);
                            }
                            androidx.compose.animation.b bVar9 = (androidx.compose.animation.b) objO5;
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                            p008k1.c0 c0VarI9 = composerD.i();
                            Modifier modifierE9 = androidx.compose.ui.c.e(composerD, modifierThen9);
                            w2.g.Companion aVar9 = w2.g.INSTANCE;
                            function0A = aVar9.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, bVar9, aVar9.e());
                            q3.b(composerA, c0VarI9, aVar9.g());
                            function2B = aVar9.b();
                            if (composerA.getInserting()) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            } else {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE9, aVar9.f());
                            composerD.v(-860173498);
                            size2 = snapshotStateList2.size();
                            while (i19 < size2) {
                                T t1111 = snapshotStateList2.get(i19);
                                composerD.T(-2026002954, function5.invoke(t1111));
                                function9 = (Function2) t0Var.e(t1111);
                                if (function9 == null) {
                                    composerD.v(1618454323);
                                    composerD.t();
                                } else {
                                    composerD.v(-2026001778);
                                    function9.invoke(composerD, Integer.valueOf(i18));
                                    composerD.t();
                                    Unit unit18 = Unit.INSTANCE;
                                }
                                composerD.Y();
                            }
                            composerD.t();
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            function7 = function3;
                        }
                        eVar2 = eVarO;
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function6 = function4;
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.INSTANCE.a()) {
                                objO7 = d.f2610a;
                                composerD.I(objO7);
                            }
                            function7 = (Function1) objO7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = e.f2611a;
                                composerD.I(objO6);
                            }
                            function5 = (Function1) objO6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) composerD.p(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        } else {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO2 = composerD.O();
                        if (z8) {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        } else {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        }
                        snapshotStateList = (SnapshotStateList) objO2;
                        if (i16 == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        } else {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        }
                        t0Var = (t0) objO3;
                        if (!snapshotStateList.contains(h2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(h2Var2.w());
                            } else {
                                snapshotStateList.set(i20, h2Var2.w());
                                Unit unit19 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(h2Var2.w())) {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i219 = i17;
                                T t1112 = snapshotStateList.get(i219);
                                SnapshotStateList snapshotStateList110 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl110 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1112, s1.v.e(-23915175, true, new f(h2Var2, t1112, function7, animatedContentTransitionScopeImpl110, snapshotStateList110, function6), composerD, 54));
                                i17 = i219 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl110;
                                size = size;
                                snapshotStateList = snapshotStateList110;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        } else {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2110 = i17;
                                T t1113 = snapshotStateList.get(i2110);
                                SnapshotStateList snapshotStateList111 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1113, s1.v.e(-23915175, true, new f(h2Var2, t1113, function7, animatedContentTransitionScopeImpl111, snapshotStateList111, function6), composerD, 54));
                                i17 = i2110 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111;
                                size = size;
                                snapshotStateList = snapshotStateList111;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        }
                        zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        } else {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        }
                        Modifier modifierThen10 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                        objO5 = composerD.O();
                        if (objO5 == Composer.INSTANCE.a()) {
                            objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            composerD.I(objO5);
                        }
                        androidx.compose.animation.b bVar10 = (androidx.compose.animation.b) objO5;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        p008k1.c0 c0VarI10 = composerD.i();
                        Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifierThen10);
                        w2.g.Companion aVar10 = w2.g.INSTANCE;
                        function0A = aVar10.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, bVar10, aVar10.e());
                        q3.b(composerA, c0VarI10, aVar10.g());
                        function2B = aVar10.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE10, aVar10.f());
                        composerD.v(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t1114 = snapshotStateList2.get(i19);
                            composerD.T(-2026002954, function5.invoke(t1114));
                            function9 = (Function2) t0Var.e(t1114);
                            if (function9 == null) {
                                composerD.v(1618454323);
                                composerD.t();
                            } else {
                                composerD.v(-2026001778);
                                function9.invoke(composerD, Integer.valueOf(i18));
                                composerD.t();
                                Unit unit110 = Unit.INSTANCE;
                            }
                            composerD.Y();
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        function7 = function3;
                    }
                    eVar2 = eVarO;
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                function5 = function2;
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.INSTANCE.a()) {
                                objO7 = d.f2610a;
                                composerD.I(objO7);
                            }
                            function7 = (Function1) objO7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = e.f2611a;
                                composerD.I(objO6);
                            }
                            function5 = (Function1) objO6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) composerD.p(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        } else {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO2 = composerD.O();
                        if (z8) {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        } else {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        }
                        snapshotStateList = (SnapshotStateList) objO2;
                        if (i16 == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        } else {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        }
                        t0Var = (t0) objO3;
                        if (!snapshotStateList.contains(h2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(h2Var2.w());
                            } else {
                                snapshotStateList.set(i20, h2Var2.w());
                                Unit unit111 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(h2Var2.w())) {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2111 = i17;
                                T t1115 = snapshotStateList.get(i2111);
                                SnapshotStateList snapshotStateList112 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl112 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1115, s1.v.e(-23915175, true, new f(h2Var2, t1115, function7, animatedContentTransitionScopeImpl112, snapshotStateList112, function6), composerD, 54));
                                i17 = i2111 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl112;
                                size = size;
                                snapshotStateList = snapshotStateList112;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        } else {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2112 = i17;
                                T t1116 = snapshotStateList.get(i2112);
                                SnapshotStateList snapshotStateList113 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl113 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1116, s1.v.e(-23915175, true, new f(h2Var2, t1116, function7, animatedContentTransitionScopeImpl113, snapshotStateList113, function6), composerD, 54));
                                i17 = i2112 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl113;
                                size = size;
                                snapshotStateList = snapshotStateList113;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        }
                        zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        } else {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        }
                        Modifier modifierThen11 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                        objO5 = composerD.O();
                        if (objO5 == Composer.INSTANCE.a()) {
                            objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            composerD.I(objO5);
                        }
                        androidx.compose.animation.b bVar11 = (androidx.compose.animation.b) objO5;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        p008k1.c0 c0VarI11 = composerD.i();
                        Modifier modifierE11 = androidx.compose.ui.c.e(composerD, modifierThen11);
                        w2.g.Companion aVar11 = w2.g.INSTANCE;
                        function0A = aVar11.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, bVar11, aVar11.e());
                        q3.b(composerA, c0VarI11, aVar11.g());
                        function2B = aVar11.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE11, aVar11.f());
                        composerD.v(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t1117 = snapshotStateList2.get(i19);
                            composerD.T(-2026002954, function5.invoke(t1117));
                            function9 = (Function2) t0Var.e(t1117);
                            if (function9 == null) {
                                composerD.v(1618454323);
                                composerD.t();
                            } else {
                                composerD.v(-2026001778);
                                function9.invoke(composerD, Integer.valueOf(i18));
                                composerD.t();
                                Unit unit112 = Unit.INSTANCE;
                            }
                            composerD.Y();
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        function7 = function3;
                    }
                    eVar2 = eVarO;
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.INSTANCE.a()) {
                            objO7 = d.f2610a;
                            composerD.I(objO7);
                        }
                        function7 = (Function1) objO7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = e.f2611a;
                            composerD.I(objO6);
                        }
                        function5 = (Function1) objO6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) composerD.p(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    } else {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = composerD.O();
                    if (z8) {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    } else {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    }
                    snapshotStateList = (SnapshotStateList) objO2;
                    if (i16 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    } else {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    }
                    t0Var = (t0) objO3;
                    if (!snapshotStateList.contains(h2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(h2Var2.w());
                        } else {
                            snapshotStateList.set(i20, h2Var2.w());
                            Unit unit113 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(h2Var2.w())) {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2113 = i17;
                            T t1118 = snapshotStateList.get(i2113);
                            SnapshotStateList snapshotStateList114 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl114 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1118, s1.v.e(-23915175, true, new f(h2Var2, t1118, function7, animatedContentTransitionScopeImpl114, snapshotStateList114, function6), composerD, 54));
                            i17 = i2113 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl114;
                            size = size;
                            snapshotStateList = snapshotStateList114;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    } else {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2114 = i17;
                            T t1119 = snapshotStateList.get(i2114);
                            SnapshotStateList snapshotStateList115 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl115 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1119, s1.v.e(-23915175, true, new f(h2Var2, t1119, function7, animatedContentTransitionScopeImpl115, snapshotStateList115, function6), composerD, 54));
                            i17 = i2114 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl115;
                            size = size;
                            snapshotStateList = snapshotStateList115;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    }
                    zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    } else {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    }
                    Modifier modifierThen12 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                    objO5 = composerD.O();
                    if (objO5 == Composer.INSTANCE.a()) {
                        objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        composerD.I(objO5);
                    }
                    androidx.compose.animation.b bVar12 = (androidx.compose.animation.b) objO5;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    p008k1.c0 c0VarI12 = composerD.i();
                    Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifierThen12);
                    w2.g.Companion aVar12 = w2.g.INSTANCE;
                    function0A = aVar12.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, bVar12, aVar12.e());
                    q3.b(composerA, c0VarI12, aVar12.g());
                    function2B = aVar12.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE12, aVar12.f());
                    composerD.v(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t11110 = snapshotStateList2.get(i19);
                        composerD.T(-2026002954, function5.invoke(t11110));
                        function9 = (Function2) t0Var.e(t11110);
                        if (function9 == null) {
                            composerD.v(1618454323);
                            composerD.t();
                        } else {
                            composerD.v(-2026001778);
                            function9.invoke(composerD, Integer.valueOf(i18));
                            composerD.t();
                            Unit unit114 = Unit.INSTANCE;
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    function7 = function3;
                }
                eVar2 = eVarO;
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                }
            }
            i8 |= 3072;
            eVarO = eVar;
            i13 = i7 & 8;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.INSTANCE.a()) {
                                objO7 = d.f2610a;
                                composerD.I(objO7);
                            }
                            function7 = (Function1) objO7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = e.f2611a;
                                composerD.I(objO6);
                            }
                            function5 = (Function1) objO6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) composerD.p(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        } else {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO2 = composerD.O();
                        if (z8) {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        } else {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        }
                        snapshotStateList = (SnapshotStateList) objO2;
                        if (i16 == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        } else {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        }
                        t0Var = (t0) objO3;
                        if (!snapshotStateList.contains(h2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(h2Var2.w());
                            } else {
                                snapshotStateList.set(i20, h2Var2.w());
                                Unit unit115 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(h2Var2.w())) {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2115 = i17;
                                T t11111 = snapshotStateList.get(i2115);
                                SnapshotStateList snapshotStateList116 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl116 = animatedContentTransitionScopeImpl;
                                t0Var.x(t11111, s1.v.e(-23915175, true, new f(h2Var2, t11111, function7, animatedContentTransitionScopeImpl116, snapshotStateList116, function6), composerD, 54));
                                i17 = i2115 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl116;
                                size = size;
                                snapshotStateList = snapshotStateList116;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        } else {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2116 = i17;
                                T t11112 = snapshotStateList.get(i2116);
                                SnapshotStateList snapshotStateList117 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl117 = animatedContentTransitionScopeImpl;
                                t0Var.x(t11112, s1.v.e(-23915175, true, new f(h2Var2, t11112, function7, animatedContentTransitionScopeImpl117, snapshotStateList117, function6), composerD, 54));
                                i17 = i2116 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl117;
                                size = size;
                                snapshotStateList = snapshotStateList117;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        }
                        zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        } else {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        }
                        Modifier modifierThen13 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                        objO5 = composerD.O();
                        if (objO5 == Composer.INSTANCE.a()) {
                            objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            composerD.I(objO5);
                        }
                        androidx.compose.animation.b bVar13 = (androidx.compose.animation.b) objO5;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        p008k1.c0 c0VarI13 = composerD.i();
                        Modifier modifierE13 = androidx.compose.ui.c.e(composerD, modifierThen13);
                        w2.g.Companion aVar13 = w2.g.INSTANCE;
                        function0A = aVar13.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, bVar13, aVar13.e());
                        q3.b(composerA, c0VarI13, aVar13.g());
                        function2B = aVar13.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE13, aVar13.f());
                        composerD.v(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t11113 = snapshotStateList2.get(i19);
                            composerD.T(-2026002954, function5.invoke(t11113));
                            function9 = (Function2) t0Var.e(t11113);
                            if (function9 == null) {
                                composerD.v(1618454323);
                                composerD.t();
                            } else {
                                composerD.v(-2026001778);
                                function9.invoke(composerD, Integer.valueOf(i18));
                                composerD.t();
                                Unit unit116 = Unit.INSTANCE;
                            }
                            composerD.Y();
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        function7 = function3;
                    }
                    eVar2 = eVarO;
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.INSTANCE.a()) {
                            objO7 = d.f2610a;
                            composerD.I(objO7);
                        }
                        function7 = (Function1) objO7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = e.f2611a;
                            composerD.I(objO6);
                        }
                        function5 = (Function1) objO6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) composerD.p(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    } else {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = composerD.O();
                    if (z8) {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    } else {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    }
                    snapshotStateList = (SnapshotStateList) objO2;
                    if (i16 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    } else {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    }
                    t0Var = (t0) objO3;
                    if (!snapshotStateList.contains(h2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(h2Var2.w());
                        } else {
                            snapshotStateList.set(i20, h2Var2.w());
                            Unit unit117 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(h2Var2.w())) {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2117 = i17;
                            T t11114 = snapshotStateList.get(i2117);
                            SnapshotStateList snapshotStateList118 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl118 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11114, s1.v.e(-23915175, true, new f(h2Var2, t11114, function7, animatedContentTransitionScopeImpl118, snapshotStateList118, function6), composerD, 54));
                            i17 = i2117 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl118;
                            size = size;
                            snapshotStateList = snapshotStateList118;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    } else {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2118 = i17;
                            T t11115 = snapshotStateList.get(i2118);
                            SnapshotStateList snapshotStateList119 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl119 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11115, s1.v.e(-23915175, true, new f(h2Var2, t11115, function7, animatedContentTransitionScopeImpl119, snapshotStateList119, function6), composerD, 54));
                            i17 = i2118 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl119;
                            size = size;
                            snapshotStateList = snapshotStateList119;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    }
                    zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    } else {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    }
                    Modifier modifierThen14 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                    objO5 = composerD.O();
                    if (objO5 == Composer.INSTANCE.a()) {
                        objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        composerD.I(objO5);
                    }
                    androidx.compose.animation.b bVar14 = (androidx.compose.animation.b) objO5;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    p008k1.c0 c0VarI14 = composerD.i();
                    Modifier modifierE14 = androidx.compose.ui.c.e(composerD, modifierThen14);
                    w2.g.Companion aVar14 = w2.g.INSTANCE;
                    function0A = aVar14.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, bVar14, aVar14.e());
                    q3.b(composerA, c0VarI14, aVar14.g());
                    function2B = aVar14.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE14, aVar14.f());
                    composerD.v(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t11116 = snapshotStateList2.get(i19);
                        composerD.T(-2026002954, function5.invoke(t11116));
                        function9 = (Function2) t0Var.e(t11116);
                        if (function9 == null) {
                            composerD.v(1618454323);
                            composerD.t();
                        } else {
                            composerD.v(-2026001778);
                            function9.invoke(composerD, Integer.valueOf(i18));
                            composerD.t();
                            Unit unit118 = Unit.INSTANCE;
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    function7 = function3;
                }
                eVar2 = eVarO;
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            function5 = function2;
            if ((i7 & 16) != 0) {
                if ((i6 & 196608) == 0) {
                    function6 = function4;
                    if (composerD.R(function6)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.INSTANCE.a()) {
                            objO7 = d.f2610a;
                            composerD.I(objO7);
                        }
                        function7 = (Function1) objO7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = e.f2611a;
                            composerD.I(objO6);
                        }
                        function5 = (Function1) objO6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) composerD.p(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    } else {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = composerD.O();
                    if (z8) {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    } else {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    }
                    snapshotStateList = (SnapshotStateList) objO2;
                    if (i16 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    } else {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    }
                    t0Var = (t0) objO3;
                    if (!snapshotStateList.contains(h2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(h2Var2.w());
                        } else {
                            snapshotStateList.set(i20, h2Var2.w());
                            Unit unit119 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(h2Var2.w())) {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2119 = i17;
                            T t11117 = snapshotStateList.get(i2119);
                            SnapshotStateList snapshotStateList1110 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1110 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11117, s1.v.e(-23915175, true, new f(h2Var2, t11117, function7, animatedContentTransitionScopeImpl1110, snapshotStateList1110, function6), composerD, 54));
                            i17 = i2119 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1110;
                            size = size;
                            snapshotStateList = snapshotStateList1110;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    } else {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i21110 = i17;
                            T t11118 = snapshotStateList.get(i21110);
                            SnapshotStateList snapshotStateList1111 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11118, s1.v.e(-23915175, true, new f(h2Var2, t11118, function7, animatedContentTransitionScopeImpl1111, snapshotStateList1111, function6), composerD, 54));
                            i17 = i21110 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111;
                            size = size;
                            snapshotStateList = snapshotStateList1111;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    }
                    zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    } else {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    }
                    Modifier modifierThen15 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                    objO5 = composerD.O();
                    if (objO5 == Composer.INSTANCE.a()) {
                        objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        composerD.I(objO5);
                    }
                    androidx.compose.animation.b bVar15 = (androidx.compose.animation.b) objO5;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    p008k1.c0 c0VarI15 = composerD.i();
                    Modifier modifierE15 = androidx.compose.ui.c.e(composerD, modifierThen15);
                    w2.g.Companion aVar15 = w2.g.INSTANCE;
                    function0A = aVar15.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, bVar15, aVar15.e());
                    q3.b(composerA, c0VarI15, aVar15.g());
                    function2B = aVar15.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE15, aVar15.f());
                    composerD.v(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t11119 = snapshotStateList2.get(i19);
                        composerD.T(-2026002954, function5.invoke(t11119));
                        function9 = (Function2) t0Var.e(t11119);
                        if (function9 == null) {
                            composerD.v(1618454323);
                            composerD.t();
                        } else {
                            composerD.v(-2026001778);
                            function9.invoke(composerD, Integer.valueOf(i18));
                            composerD.t();
                            Unit unit1110 = Unit.INSTANCE;
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    function7 = function3;
                }
                eVar2 = eVarO;
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function6 = function4;
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i21 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    objO7 = composerD.O();
                    if (objO7 == Composer.INSTANCE.a()) {
                        objO7 = d.f2610a;
                        composerD.I(objO7);
                    }
                    function7 = (Function1) objO7;
                } else {
                    function7 = function3;
                }
                if (i11 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                }
                if (i13 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.INSTANCE.a()) {
                        objO6 = e.f2611a;
                        composerD.I(objO6);
                    }
                    function5 = (Function1) objO6;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                }
                tVar = (t) composerD.p(g1.l());
                i16 = i8 & 14;
                if (i16 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO = composerD.O();
                if (z7) {
                    objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                    composerD.I(objO);
                } else {
                    objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                    composerD.I(objO);
                }
                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                if (i16 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO2 = composerD.O();
                if (z8) {
                    objO2 = d0.g(h2Var2.p());
                    composerD.I(objO2);
                } else {
                    objO2 = d0.g(h2Var2.p());
                    composerD.I(objO2);
                }
                snapshotStateList = (SnapshotStateList) objO2;
                if (i16 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO3 = composerD.O();
                if (z9) {
                    objO3 = androidx.collection.g1.c();
                    composerD.I(objO3);
                } else {
                    objO3 = androidx.collection.g1.c();
                    composerD.I(objO3);
                }
                t0Var = (t0) objO3;
                if (!snapshotStateList.contains(h2Var2.p())) {
                    snapshotStateList.clear();
                    snapshotStateList.add(h2Var2.p());
                }
                if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                    if (snapshotStateList.size() == 1) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    } else {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (t0Var.get_size() == 1) {
                        t0Var.k();
                    } else {
                        t0Var.k();
                    }
                    animatedContentTransitionScopeImpl.k(eVarO);
                    animatedContentTransitionScopeImpl.l(tVar);
                }
                if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                    it = snapshotStateList.iterator();
                    i20 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        snapshotStateList.add(h2Var2.w());
                    } else {
                        snapshotStateList.set(i20, h2Var2.w());
                        Unit unit1111 = Unit.INSTANCE;
                    }
                }
                if (t0Var.c(h2Var2.w())) {
                    composerD.v(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i21111 = i17;
                        T t111110 = snapshotStateList.get(i21111);
                        SnapshotStateList snapshotStateList1112 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1112 = animatedContentTransitionScopeImpl;
                        t0Var.x(t111110, s1.v.e(-23915175, true, new f(h2Var2, t111110, function7, animatedContentTransitionScopeImpl1112, snapshotStateList1112, function6), composerD, 54));
                        i17 = i21111 + 1;
                        h2Var2 = h2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1112;
                        size = size;
                        snapshotStateList = snapshotStateList1112;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    composerD.t();
                } else {
                    composerD.v(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i21112 = i17;
                        T t111111 = snapshotStateList.get(i21112);
                        SnapshotStateList snapshotStateList1113 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1113 = animatedContentTransitionScopeImpl;
                        t0Var.x(t111111, s1.v.e(-23915175, true, new f(h2Var2, t111111, function7, animatedContentTransitionScopeImpl1113, snapshotStateList1113, function6), composerD, 54));
                        i17 = i21112 + 1;
                        h2Var2 = h2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1113;
                        size = size;
                        snapshotStateList = snapshotStateList1113;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    composerD.t();
                }
                zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    composerD.I(objO4);
                } else {
                    objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    composerD.I(objO4);
                }
                Modifier modifierThen16 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                objO5 = composerD.O();
                if (objO5 == Composer.INSTANCE.a()) {
                    objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                    composerD.I(objO5);
                }
                androidx.compose.animation.b bVar16 = (androidx.compose.animation.b) objO5;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                p008k1.c0 c0VarI16 = composerD.i();
                Modifier modifierE16 = androidx.compose.ui.c.e(composerD, modifierThen16);
                w2.g.Companion aVar16 = w2.g.INSTANCE;
                function0A = aVar16.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, bVar16, aVar16.e());
                q3.b(composerA, c0VarI16, aVar16.g());
                function2B = aVar16.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE16, aVar16.f());
                composerD.v(-860173498);
                size2 = snapshotStateList2.size();
                while (i19 < size2) {
                    T t111112 = snapshotStateList2.get(i19);
                    composerD.T(-2026002954, function5.invoke(t111112));
                    function9 = (Function2) t0Var.e(t111112);
                    if (function9 == null) {
                        composerD.v(1618454323);
                        composerD.t();
                    } else {
                        composerD.v(-2026001778);
                        function9.invoke(composerD, Integer.valueOf(i18));
                        composerD.t();
                        Unit unit1112 = Unit.INSTANCE;
                    }
                    composerD.Y();
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                function7 = function3;
            }
            eVar2 = eVarO;
            function8 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 2;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                function3 = function1;
                if (composerD.R(function3)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 4;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    eVarO = eVar;
                    if (composerD.changed(eVarO)) {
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
                        if (composerD.R(function5)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 16) != 0) {
                        if ((i6 & 196608) == 0) {
                            function6 = function4;
                            if (composerD.R(function6)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i8 |= i15;
                        }
                        if ((74899 & i8) != 74898) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i8 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i9 != 0) {
                                objO7 = composerD.O();
                                if (objO7 == Composer.INSTANCE.a()) {
                                    objO7 = d.f2610a;
                                    composerD.I(objO7);
                                }
                                function7 = (Function1) objO7;
                            } else {
                                function7 = function3;
                            }
                            if (i11 != 0) {
                                eVarO = y1.e.INSTANCE.o();
                            }
                            if (i13 != 0) {
                                objO6 = composerD.O();
                                if (objO6 == Composer.INSTANCE.a()) {
                                    objO6 = e.f2611a;
                                    composerD.I(objO6);
                                }
                                function5 = (Function1) objO6;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                            }
                            tVar = (t) composerD.p(g1.l());
                            i16 = i8 & 14;
                            if (i16 == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO = composerD.O();
                            if (z7) {
                                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                                composerD.I(objO);
                            } else {
                                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                                composerD.I(objO);
                            }
                            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                            if (i16 == 4) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objO2 = composerD.O();
                            if (z8) {
                                objO2 = d0.g(h2Var2.p());
                                composerD.I(objO2);
                            } else {
                                objO2 = d0.g(h2Var2.p());
                                composerD.I(objO2);
                            }
                            snapshotStateList = (SnapshotStateList) objO2;
                            if (i16 == 4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            objO3 = composerD.O();
                            if (z9) {
                                objO3 = androidx.collection.g1.c();
                                composerD.I(objO3);
                            } else {
                                objO3 = androidx.collection.g1.c();
                                composerD.I(objO3);
                            }
                            t0Var = (t0) objO3;
                            if (!snapshotStateList.contains(h2Var2.p())) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                                if (snapshotStateList.size() == 1) {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(h2Var2.p());
                                } else {
                                    snapshotStateList.clear();
                                    snapshotStateList.add(h2Var2.p());
                                }
                                if (t0Var.get_size() == 1) {
                                    t0Var.k();
                                } else {
                                    t0Var.k();
                                }
                                animatedContentTransitionScopeImpl.k(eVarO);
                                animatedContentTransitionScopeImpl.l(tVar);
                            }
                            if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                                it = snapshotStateList.iterator();
                                i20 = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        i20 = -1;
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                            break;
                                            break;
                                        }
                                        i20++;
                                    }
                                }
                                if (i20 == -1) {
                                    snapshotStateList.add(h2Var2.w());
                                } else {
                                    snapshotStateList.set(i20, h2Var2.w());
                                    Unit unit1113 = Unit.INSTANCE;
                                }
                            }
                            if (t0Var.c(h2Var2.w())) {
                                composerD.v(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i21113 = i17;
                                    T t111113 = snapshotStateList.get(i21113);
                                    SnapshotStateList snapshotStateList1114 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1114 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t111113, s1.v.e(-23915175, true, new f(h2Var2, t111113, function7, animatedContentTransitionScopeImpl1114, snapshotStateList1114, function6), composerD, 54));
                                    i17 = i21113 + 1;
                                    h2Var2 = h2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1114;
                                    size = size;
                                    snapshotStateList = snapshotStateList1114;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                composerD.t();
                            } else {
                                composerD.v(1966468977);
                                t0Var.k();
                                size = snapshotStateList.size();
                                i17 = 0;
                                while (i17 < size) {
                                    int i21114 = i17;
                                    T t111114 = snapshotStateList.get(i21114);
                                    SnapshotStateList snapshotStateList1115 = snapshotStateList;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1115 = animatedContentTransitionScopeImpl;
                                    t0Var.x(t111114, s1.v.e(-23915175, true, new f(h2Var2, t111114, function7, animatedContentTransitionScopeImpl1115, snapshotStateList1115, function6), composerD, 54));
                                    i17 = i21114 + 1;
                                    h2Var2 = h2Var;
                                    function6 = function4;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1115;
                                    size = size;
                                    snapshotStateList = snapshotStateList1115;
                                }
                                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                                snapshotStateList2 = snapshotStateList;
                                i18 = 0;
                                composerD.t();
                            }
                            zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                composerD.I(objO4);
                            } else {
                                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                                composerD.I(objO4);
                            }
                            Modifier modifierThen17 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                            objO5 = composerD.O();
                            if (objO5 == Composer.INSTANCE.a()) {
                                objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                                composerD.I(objO5);
                            }
                            androidx.compose.animation.b bVar17 = (androidx.compose.animation.b) objO5;
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                            p008k1.c0 c0VarI17 = composerD.i();
                            Modifier modifierE17 = androidx.compose.ui.c.e(composerD, modifierThen17);
                            w2.g.Companion aVar17 = w2.g.INSTANCE;
                            function0A = aVar17.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, bVar17, aVar17.e());
                            q3.b(composerA, c0VarI17, aVar17.g());
                            function2B = aVar17.b();
                            if (composerA.getInserting()) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            } else {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE17, aVar17.f());
                            composerD.v(-860173498);
                            size2 = snapshotStateList2.size();
                            while (i19 < size2) {
                                T t111115 = snapshotStateList2.get(i19);
                                composerD.T(-2026002954, function5.invoke(t111115));
                                function9 = (Function2) t0Var.e(t111115);
                                if (function9 == null) {
                                    composerD.v(1618454323);
                                    composerD.t();
                                } else {
                                    composerD.v(-2026001778);
                                    function9.invoke(composerD, Integer.valueOf(i18));
                                    composerD.t();
                                    Unit unit1114 = Unit.INSTANCE;
                                }
                                composerD.Y();
                            }
                            composerD.t();
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            function7 = function3;
                        }
                        eVar2 = eVarO;
                        function8 = function5;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                        }
                    }
                    i8 |= 196608;
                    function6 = function4;
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.INSTANCE.a()) {
                                objO7 = d.f2610a;
                                composerD.I(objO7);
                            }
                            function7 = (Function1) objO7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = e.f2611a;
                                composerD.I(objO6);
                            }
                            function5 = (Function1) objO6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) composerD.p(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        } else {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO2 = composerD.O();
                        if (z8) {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        } else {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        }
                        snapshotStateList = (SnapshotStateList) objO2;
                        if (i16 == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        } else {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        }
                        t0Var = (t0) objO3;
                        if (!snapshotStateList.contains(h2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(h2Var2.w());
                            } else {
                                snapshotStateList.set(i20, h2Var2.w());
                                Unit unit1115 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(h2Var2.w())) {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i21115 = i17;
                                T t111116 = snapshotStateList.get(i21115);
                                SnapshotStateList snapshotStateList1116 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1116 = animatedContentTransitionScopeImpl;
                                t0Var.x(t111116, s1.v.e(-23915175, true, new f(h2Var2, t111116, function7, animatedContentTransitionScopeImpl1116, snapshotStateList1116, function6), composerD, 54));
                                i17 = i21115 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1116;
                                size = size;
                                snapshotStateList = snapshotStateList1116;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        } else {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i21116 = i17;
                                T t111117 = snapshotStateList.get(i21116);
                                SnapshotStateList snapshotStateList1117 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1117 = animatedContentTransitionScopeImpl;
                                t0Var.x(t111117, s1.v.e(-23915175, true, new f(h2Var2, t111117, function7, animatedContentTransitionScopeImpl1117, snapshotStateList1117, function6), composerD, 54));
                                i17 = i21116 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1117;
                                size = size;
                                snapshotStateList = snapshotStateList1117;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        }
                        zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        } else {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        }
                        Modifier modifierThen18 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                        objO5 = composerD.O();
                        if (objO5 == Composer.INSTANCE.a()) {
                            objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            composerD.I(objO5);
                        }
                        androidx.compose.animation.b bVar18 = (androidx.compose.animation.b) objO5;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        p008k1.c0 c0VarI18 = composerD.i();
                        Modifier modifierE18 = androidx.compose.ui.c.e(composerD, modifierThen18);
                        w2.g.Companion aVar18 = w2.g.INSTANCE;
                        function0A = aVar18.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, bVar18, aVar18.e());
                        q3.b(composerA, c0VarI18, aVar18.g());
                        function2B = aVar18.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE18, aVar18.f());
                        composerD.v(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t111118 = snapshotStateList2.get(i19);
                            composerD.T(-2026002954, function5.invoke(t111118));
                            function9 = (Function2) t0Var.e(t111118);
                            if (function9 == null) {
                                composerD.v(1618454323);
                                composerD.t();
                            } else {
                                composerD.v(-2026001778);
                                function9.invoke(composerD, Integer.valueOf(i18));
                                composerD.t();
                                Unit unit1116 = Unit.INSTANCE;
                            }
                            composerD.Y();
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        function7 = function3;
                    }
                    eVar2 = eVarO;
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                    }
                }
                i8 |= 24576;
                function5 = function2;
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.INSTANCE.a()) {
                                objO7 = d.f2610a;
                                composerD.I(objO7);
                            }
                            function7 = (Function1) objO7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = e.f2611a;
                                composerD.I(objO6);
                            }
                            function5 = (Function1) objO6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) composerD.p(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        } else {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO2 = composerD.O();
                        if (z8) {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        } else {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        }
                        snapshotStateList = (SnapshotStateList) objO2;
                        if (i16 == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        } else {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        }
                        t0Var = (t0) objO3;
                        if (!snapshotStateList.contains(h2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(h2Var2.w());
                            } else {
                                snapshotStateList.set(i20, h2Var2.w());
                                Unit unit1117 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(h2Var2.w())) {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i21117 = i17;
                                T t111119 = snapshotStateList.get(i21117);
                                SnapshotStateList snapshotStateList1118 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1118 = animatedContentTransitionScopeImpl;
                                t0Var.x(t111119, s1.v.e(-23915175, true, new f(h2Var2, t111119, function7, animatedContentTransitionScopeImpl1118, snapshotStateList1118, function6), composerD, 54));
                                i17 = i21117 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1118;
                                size = size;
                                snapshotStateList = snapshotStateList1118;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        } else {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i21118 = i17;
                                T t1111110 = snapshotStateList.get(i21118);
                                SnapshotStateList snapshotStateList1119 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1119 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1111110, s1.v.e(-23915175, true, new f(h2Var2, t1111110, function7, animatedContentTransitionScopeImpl1119, snapshotStateList1119, function6), composerD, 54));
                                i17 = i21118 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1119;
                                size = size;
                                snapshotStateList = snapshotStateList1119;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        }
                        zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        } else {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        }
                        Modifier modifierThen19 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                        objO5 = composerD.O();
                        if (objO5 == Composer.INSTANCE.a()) {
                            objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            composerD.I(objO5);
                        }
                        androidx.compose.animation.b bVar19 = (androidx.compose.animation.b) objO5;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        p008k1.c0 c0VarI19 = composerD.i();
                        Modifier modifierE19 = androidx.compose.ui.c.e(composerD, modifierThen19);
                        w2.g.Companion aVar19 = w2.g.INSTANCE;
                        function0A = aVar19.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, bVar19, aVar19.e());
                        q3.b(composerA, c0VarI19, aVar19.g());
                        function2B = aVar19.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE19, aVar19.f());
                        composerD.v(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t1111111 = snapshotStateList2.get(i19);
                            composerD.T(-2026002954, function5.invoke(t1111111));
                            function9 = (Function2) t0Var.e(t1111111);
                            if (function9 == null) {
                                composerD.v(1618454323);
                                composerD.t();
                            } else {
                                composerD.v(-2026001778);
                                function9.invoke(composerD, Integer.valueOf(i18));
                                composerD.t();
                                Unit unit1118 = Unit.INSTANCE;
                            }
                            composerD.Y();
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        function7 = function3;
                    }
                    eVar2 = eVarO;
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.INSTANCE.a()) {
                            objO7 = d.f2610a;
                            composerD.I(objO7);
                        }
                        function7 = (Function1) objO7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = e.f2611a;
                            composerD.I(objO6);
                        }
                        function5 = (Function1) objO6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) composerD.p(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    } else {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = composerD.O();
                    if (z8) {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    } else {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    }
                    snapshotStateList = (SnapshotStateList) objO2;
                    if (i16 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    } else {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    }
                    t0Var = (t0) objO3;
                    if (!snapshotStateList.contains(h2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(h2Var2.w());
                        } else {
                            snapshotStateList.set(i20, h2Var2.w());
                            Unit unit1119 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(h2Var2.w())) {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i21119 = i17;
                            T t1111112 = snapshotStateList.get(i21119);
                            SnapshotStateList snapshotStateList11110 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11110 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1111112, s1.v.e(-23915175, true, new f(h2Var2, t1111112, function7, animatedContentTransitionScopeImpl11110, snapshotStateList11110, function6), composerD, 54));
                            i17 = i21119 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11110;
                            size = size;
                            snapshotStateList = snapshotStateList11110;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    } else {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i211110 = i17;
                            T t1111113 = snapshotStateList.get(i211110);
                            SnapshotStateList snapshotStateList11111 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11111 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1111113, s1.v.e(-23915175, true, new f(h2Var2, t1111113, function7, animatedContentTransitionScopeImpl11111, snapshotStateList11111, function6), composerD, 54));
                            i17 = i211110 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11111;
                            size = size;
                            snapshotStateList = snapshotStateList11111;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    }
                    zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    } else {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    }
                    Modifier modifierThen110 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                    objO5 = composerD.O();
                    if (objO5 == Composer.INSTANCE.a()) {
                        objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        composerD.I(objO5);
                    }
                    androidx.compose.animation.b bVar110 = (androidx.compose.animation.b) objO5;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    p008k1.c0 c0VarI110 = composerD.i();
                    Modifier modifierE110 = androidx.compose.ui.c.e(composerD, modifierThen110);
                    w2.g.Companion aVar110 = w2.g.INSTANCE;
                    function0A = aVar110.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, bVar110, aVar110.e());
                    q3.b(composerA, c0VarI110, aVar110.g());
                    function2B = aVar110.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE110, aVar110.f());
                    composerD.v(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t1111114 = snapshotStateList2.get(i19);
                        composerD.T(-2026002954, function5.invoke(t1111114));
                        function9 = (Function2) t0Var.e(t1111114);
                        if (function9 == null) {
                            composerD.v(1618454323);
                            composerD.t();
                        } else {
                            composerD.v(-2026001778);
                            function9.invoke(composerD, Integer.valueOf(i18));
                            composerD.t();
                            Unit unit11110 = Unit.INSTANCE;
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    function7 = function3;
                }
                eVar2 = eVarO;
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                }
            }
            i8 |= 3072;
            eVarO = eVar;
            i13 = i7 & 8;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.INSTANCE.a()) {
                                objO7 = d.f2610a;
                                composerD.I(objO7);
                            }
                            function7 = (Function1) objO7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = e.f2611a;
                                composerD.I(objO6);
                            }
                            function5 = (Function1) objO6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) composerD.p(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        } else {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO2 = composerD.O();
                        if (z8) {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        } else {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        }
                        snapshotStateList = (SnapshotStateList) objO2;
                        if (i16 == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        } else {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        }
                        t0Var = (t0) objO3;
                        if (!snapshotStateList.contains(h2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(h2Var2.w());
                            } else {
                                snapshotStateList.set(i20, h2Var2.w());
                                Unit unit11111 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(h2Var2.w())) {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i211111 = i17;
                                T t1111115 = snapshotStateList.get(i211111);
                                SnapshotStateList snapshotStateList11112 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11112 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1111115, s1.v.e(-23915175, true, new f(h2Var2, t1111115, function7, animatedContentTransitionScopeImpl11112, snapshotStateList11112, function6), composerD, 54));
                                i17 = i211111 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11112;
                                size = size;
                                snapshotStateList = snapshotStateList11112;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        } else {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i211112 = i17;
                                T t1111116 = snapshotStateList.get(i211112);
                                SnapshotStateList snapshotStateList11113 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11113 = animatedContentTransitionScopeImpl;
                                t0Var.x(t1111116, s1.v.e(-23915175, true, new f(h2Var2, t1111116, function7, animatedContentTransitionScopeImpl11113, snapshotStateList11113, function6), composerD, 54));
                                i17 = i211112 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11113;
                                size = size;
                                snapshotStateList = snapshotStateList11113;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        }
                        zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        } else {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        }
                        Modifier modifierThen111 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                        objO5 = composerD.O();
                        if (objO5 == Composer.INSTANCE.a()) {
                            objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            composerD.I(objO5);
                        }
                        androidx.compose.animation.b bVar111 = (androidx.compose.animation.b) objO5;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        p008k1.c0 c0VarI111 = composerD.i();
                        Modifier modifierE111 = androidx.compose.ui.c.e(composerD, modifierThen111);
                        w2.g.Companion aVar111 = w2.g.INSTANCE;
                        function0A = aVar111.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, bVar111, aVar111.e());
                        q3.b(composerA, c0VarI111, aVar111.g());
                        function2B = aVar111.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE111, aVar111.f());
                        composerD.v(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t1111117 = snapshotStateList2.get(i19);
                            composerD.T(-2026002954, function5.invoke(t1111117));
                            function9 = (Function2) t0Var.e(t1111117);
                            if (function9 == null) {
                                composerD.v(1618454323);
                                composerD.t();
                            } else {
                                composerD.v(-2026001778);
                                function9.invoke(composerD, Integer.valueOf(i18));
                                composerD.t();
                                Unit unit11112 = Unit.INSTANCE;
                            }
                            composerD.Y();
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        function7 = function3;
                    }
                    eVar2 = eVarO;
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.INSTANCE.a()) {
                            objO7 = d.f2610a;
                            composerD.I(objO7);
                        }
                        function7 = (Function1) objO7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = e.f2611a;
                            composerD.I(objO6);
                        }
                        function5 = (Function1) objO6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) composerD.p(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    } else {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = composerD.O();
                    if (z8) {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    } else {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    }
                    snapshotStateList = (SnapshotStateList) objO2;
                    if (i16 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    } else {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    }
                    t0Var = (t0) objO3;
                    if (!snapshotStateList.contains(h2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(h2Var2.w());
                        } else {
                            snapshotStateList.set(i20, h2Var2.w());
                            Unit unit11113 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(h2Var2.w())) {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i211113 = i17;
                            T t1111118 = snapshotStateList.get(i211113);
                            SnapshotStateList snapshotStateList11114 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11114 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1111118, s1.v.e(-23915175, true, new f(h2Var2, t1111118, function7, animatedContentTransitionScopeImpl11114, snapshotStateList11114, function6), composerD, 54));
                            i17 = i211113 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11114;
                            size = size;
                            snapshotStateList = snapshotStateList11114;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    } else {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i211114 = i17;
                            T t1111119 = snapshotStateList.get(i211114);
                            SnapshotStateList snapshotStateList11115 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11115 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1111119, s1.v.e(-23915175, true, new f(h2Var2, t1111119, function7, animatedContentTransitionScopeImpl11115, snapshotStateList11115, function6), composerD, 54));
                            i17 = i211114 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11115;
                            size = size;
                            snapshotStateList = snapshotStateList11115;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    }
                    zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    } else {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    }
                    Modifier modifierThen112 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                    objO5 = composerD.O();
                    if (objO5 == Composer.INSTANCE.a()) {
                        objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        composerD.I(objO5);
                    }
                    androidx.compose.animation.b bVar112 = (androidx.compose.animation.b) objO5;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    p008k1.c0 c0VarI112 = composerD.i();
                    Modifier modifierE112 = androidx.compose.ui.c.e(composerD, modifierThen112);
                    w2.g.Companion aVar112 = w2.g.INSTANCE;
                    function0A = aVar112.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, bVar112, aVar112.e());
                    q3.b(composerA, c0VarI112, aVar112.g());
                    function2B = aVar112.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE112, aVar112.f());
                    composerD.v(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t11111110 = snapshotStateList2.get(i19);
                        composerD.T(-2026002954, function5.invoke(t11111110));
                        function9 = (Function2) t0Var.e(t11111110);
                        if (function9 == null) {
                            composerD.v(1618454323);
                            composerD.t();
                        } else {
                            composerD.v(-2026001778);
                            function9.invoke(composerD, Integer.valueOf(i18));
                            composerD.t();
                            Unit unit11114 = Unit.INSTANCE;
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    function7 = function3;
                }
                eVar2 = eVarO;
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            function5 = function2;
            if ((i7 & 16) != 0) {
                if ((i6 & 196608) == 0) {
                    function6 = function4;
                    if (composerD.R(function6)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.INSTANCE.a()) {
                            objO7 = d.f2610a;
                            composerD.I(objO7);
                        }
                        function7 = (Function1) objO7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = e.f2611a;
                            composerD.I(objO6);
                        }
                        function5 = (Function1) objO6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) composerD.p(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    } else {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = composerD.O();
                    if (z8) {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    } else {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    }
                    snapshotStateList = (SnapshotStateList) objO2;
                    if (i16 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    } else {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    }
                    t0Var = (t0) objO3;
                    if (!snapshotStateList.contains(h2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(h2Var2.w());
                        } else {
                            snapshotStateList.set(i20, h2Var2.w());
                            Unit unit11115 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(h2Var2.w())) {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i211115 = i17;
                            T t11111111 = snapshotStateList.get(i211115);
                            SnapshotStateList snapshotStateList11116 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11116 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11111111, s1.v.e(-23915175, true, new f(h2Var2, t11111111, function7, animatedContentTransitionScopeImpl11116, snapshotStateList11116, function6), composerD, 54));
                            i17 = i211115 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11116;
                            size = size;
                            snapshotStateList = snapshotStateList11116;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    } else {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i211116 = i17;
                            T t11111112 = snapshotStateList.get(i211116);
                            SnapshotStateList snapshotStateList11117 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11117 = animatedContentTransitionScopeImpl;
                            t0Var.x(t11111112, s1.v.e(-23915175, true, new f(h2Var2, t11111112, function7, animatedContentTransitionScopeImpl11117, snapshotStateList11117, function6), composerD, 54));
                            i17 = i211116 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11117;
                            size = size;
                            snapshotStateList = snapshotStateList11117;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    }
                    zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    } else {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    }
                    Modifier modifierThen113 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                    objO5 = composerD.O();
                    if (objO5 == Composer.INSTANCE.a()) {
                        objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        composerD.I(objO5);
                    }
                    androidx.compose.animation.b bVar113 = (androidx.compose.animation.b) objO5;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    p008k1.c0 c0VarI113 = composerD.i();
                    Modifier modifierE113 = androidx.compose.ui.c.e(composerD, modifierThen113);
                    w2.g.Companion aVar113 = w2.g.INSTANCE;
                    function0A = aVar113.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, bVar113, aVar113.e());
                    q3.b(composerA, c0VarI113, aVar113.g());
                    function2B = aVar113.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE113, aVar113.f());
                    composerD.v(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t11111113 = snapshotStateList2.get(i19);
                        composerD.T(-2026002954, function5.invoke(t11111113));
                        function9 = (Function2) t0Var.e(t11111113);
                        if (function9 == null) {
                            composerD.v(1618454323);
                            composerD.t();
                        } else {
                            composerD.v(-2026001778);
                            function9.invoke(composerD, Integer.valueOf(i18));
                            composerD.t();
                            Unit unit11116 = Unit.INSTANCE;
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    function7 = function3;
                }
                eVar2 = eVarO;
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function6 = function4;
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i21 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    objO7 = composerD.O();
                    if (objO7 == Composer.INSTANCE.a()) {
                        objO7 = d.f2610a;
                        composerD.I(objO7);
                    }
                    function7 = (Function1) objO7;
                } else {
                    function7 = function3;
                }
                if (i11 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                }
                if (i13 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.INSTANCE.a()) {
                        objO6 = e.f2611a;
                        composerD.I(objO6);
                    }
                    function5 = (Function1) objO6;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                }
                tVar = (t) composerD.p(g1.l());
                i16 = i8 & 14;
                if (i16 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO = composerD.O();
                if (z7) {
                    objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                    composerD.I(objO);
                } else {
                    objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                    composerD.I(objO);
                }
                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                if (i16 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO2 = composerD.O();
                if (z8) {
                    objO2 = d0.g(h2Var2.p());
                    composerD.I(objO2);
                } else {
                    objO2 = d0.g(h2Var2.p());
                    composerD.I(objO2);
                }
                snapshotStateList = (SnapshotStateList) objO2;
                if (i16 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO3 = composerD.O();
                if (z9) {
                    objO3 = androidx.collection.g1.c();
                    composerD.I(objO3);
                } else {
                    objO3 = androidx.collection.g1.c();
                    composerD.I(objO3);
                }
                t0Var = (t0) objO3;
                if (!snapshotStateList.contains(h2Var2.p())) {
                    snapshotStateList.clear();
                    snapshotStateList.add(h2Var2.p());
                }
                if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                    if (snapshotStateList.size() == 1) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    } else {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (t0Var.get_size() == 1) {
                        t0Var.k();
                    } else {
                        t0Var.k();
                    }
                    animatedContentTransitionScopeImpl.k(eVarO);
                    animatedContentTransitionScopeImpl.l(tVar);
                }
                if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                    it = snapshotStateList.iterator();
                    i20 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        snapshotStateList.add(h2Var2.w());
                    } else {
                        snapshotStateList.set(i20, h2Var2.w());
                        Unit unit11117 = Unit.INSTANCE;
                    }
                }
                if (t0Var.c(h2Var2.w())) {
                    composerD.v(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i211117 = i17;
                        T t11111114 = snapshotStateList.get(i211117);
                        SnapshotStateList snapshotStateList11118 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11118 = animatedContentTransitionScopeImpl;
                        t0Var.x(t11111114, s1.v.e(-23915175, true, new f(h2Var2, t11111114, function7, animatedContentTransitionScopeImpl11118, snapshotStateList11118, function6), composerD, 54));
                        i17 = i211117 + 1;
                        h2Var2 = h2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11118;
                        size = size;
                        snapshotStateList = snapshotStateList11118;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    composerD.t();
                } else {
                    composerD.v(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i211118 = i17;
                        T t11111115 = snapshotStateList.get(i211118);
                        SnapshotStateList snapshotStateList11119 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl11119 = animatedContentTransitionScopeImpl;
                        t0Var.x(t11111115, s1.v.e(-23915175, true, new f(h2Var2, t11111115, function7, animatedContentTransitionScopeImpl11119, snapshotStateList11119, function6), composerD, 54));
                        i17 = i211118 + 1;
                        h2Var2 = h2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl11119;
                        size = size;
                        snapshotStateList = snapshotStateList11119;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    composerD.t();
                }
                zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    composerD.I(objO4);
                } else {
                    objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    composerD.I(objO4);
                }
                Modifier modifierThen114 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                objO5 = composerD.O();
                if (objO5 == Composer.INSTANCE.a()) {
                    objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                    composerD.I(objO5);
                }
                androidx.compose.animation.b bVar114 = (androidx.compose.animation.b) objO5;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                p008k1.c0 c0VarI114 = composerD.i();
                Modifier modifierE114 = androidx.compose.ui.c.e(composerD, modifierThen114);
                w2.g.Companion aVar114 = w2.g.INSTANCE;
                function0A = aVar114.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, bVar114, aVar114.e());
                q3.b(composerA, c0VarI114, aVar114.g());
                function2B = aVar114.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE114, aVar114.f());
                composerD.v(-860173498);
                size2 = snapshotStateList2.size();
                while (i19 < size2) {
                    T t11111116 = snapshotStateList2.get(i19);
                    composerD.T(-2026002954, function5.invoke(t11111116));
                    function9 = (Function2) t0Var.e(t11111116);
                    if (function9 == null) {
                        composerD.v(1618454323);
                        composerD.t();
                    } else {
                        composerD.v(-2026001778);
                        function9.invoke(composerD, Integer.valueOf(i18));
                        composerD.t();
                        Unit unit11118 = Unit.INSTANCE;
                    }
                    composerD.Y();
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                function7 = function3;
            }
            eVar2 = eVarO;
            function8 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
            }
        }
        i8 |= 384;
        function3 = function1;
        i11 = i7 & 4;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                eVarO = eVar;
                if (composerD.changed(eVarO)) {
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
                    if (composerD.R(function5)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i7 & 16) != 0) {
                    if ((i6 & 196608) == 0) {
                        function6 = function4;
                        if (composerD.R(function6)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i8 |= i15;
                    }
                    if ((74899 & i8) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.INSTANCE.a()) {
                                objO7 = d.f2610a;
                                composerD.I(objO7);
                            }
                            function7 = (Function1) objO7;
                        } else {
                            function7 = function3;
                        }
                        if (i11 != 0) {
                            eVarO = y1.e.INSTANCE.o();
                        }
                        if (i13 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = e.f2611a;
                                composerD.I(objO6);
                            }
                            function5 = (Function1) objO6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                        }
                        tVar = (t) composerD.p(g1.l());
                        i16 = i8 & 14;
                        if (i16 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        } else {
                            objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                            composerD.I(objO);
                        }
                        animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                        if (i16 == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO2 = composerD.O();
                        if (z8) {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        } else {
                            objO2 = d0.g(h2Var2.p());
                            composerD.I(objO2);
                        }
                        snapshotStateList = (SnapshotStateList) objO2;
                        if (i16 == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        } else {
                            objO3 = androidx.collection.g1.c();
                            composerD.I(objO3);
                        }
                        t0Var = (t0) objO3;
                        if (!snapshotStateList.contains(h2Var2.p())) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            if (snapshotStateList.size() == 1) {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            } else {
                                snapshotStateList.clear();
                                snapshotStateList.add(h2Var2.p());
                            }
                            if (t0Var.get_size() == 1) {
                                t0Var.k();
                            } else {
                                t0Var.k();
                            }
                            animatedContentTransitionScopeImpl.k(eVarO);
                            animatedContentTransitionScopeImpl.l(tVar);
                        }
                        if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                            it = snapshotStateList.iterator();
                            i20 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i20 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                        break;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (i20 == -1) {
                                snapshotStateList.add(h2Var2.w());
                            } else {
                                snapshotStateList.set(i20, h2Var2.w());
                                Unit unit11119 = Unit.INSTANCE;
                            }
                        }
                        if (t0Var.c(h2Var2.w())) {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i211119 = i17;
                                T t11111117 = snapshotStateList.get(i211119);
                                SnapshotStateList snapshotStateList111110 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111110 = animatedContentTransitionScopeImpl;
                                t0Var.x(t11111117, s1.v.e(-23915175, true, new f(h2Var2, t11111117, function7, animatedContentTransitionScopeImpl111110, snapshotStateList111110, function6), composerD, 54));
                                i17 = i211119 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111110;
                                size = size;
                                snapshotStateList = snapshotStateList111110;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        } else {
                            composerD.v(1966468977);
                            t0Var.k();
                            size = snapshotStateList.size();
                            i17 = 0;
                            while (i17 < size) {
                                int i2111110 = i17;
                                T t11111118 = snapshotStateList.get(i2111110);
                                SnapshotStateList snapshotStateList111111 = snapshotStateList;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111111 = animatedContentTransitionScopeImpl;
                                t0Var.x(t11111118, s1.v.e(-23915175, true, new f(h2Var2, t11111118, function7, animatedContentTransitionScopeImpl111111, snapshotStateList111111, function6), composerD, 54));
                                i17 = i2111110 + 1;
                                h2Var2 = h2Var;
                                function6 = function4;
                                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111111;
                                size = size;
                                snapshotStateList = snapshotStateList111111;
                            }
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                            snapshotStateList2 = snapshotStateList;
                            i18 = 0;
                            composerD.t();
                        }
                        zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        } else {
                            objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                            composerD.I(objO4);
                        }
                        Modifier modifierThen115 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                        objO5 = composerD.O();
                        if (objO5 == Composer.INSTANCE.a()) {
                            objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                            composerD.I(objO5);
                        }
                        androidx.compose.animation.b bVar115 = (androidx.compose.animation.b) objO5;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                        p008k1.c0 c0VarI115 = composerD.i();
                        Modifier modifierE115 = androidx.compose.ui.c.e(composerD, modifierThen115);
                        w2.g.Companion aVar115 = w2.g.INSTANCE;
                        function0A = aVar115.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, bVar115, aVar115.e());
                        q3.b(composerA, c0VarI115, aVar115.g());
                        function2B = aVar115.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE115, aVar115.f());
                        composerD.v(-860173498);
                        size2 = snapshotStateList2.size();
                        while (i19 < size2) {
                            T t11111119 = snapshotStateList2.get(i19);
                            composerD.T(-2026002954, function5.invoke(t11111119));
                            function9 = (Function2) t0Var.e(t11111119);
                            if (function9 == null) {
                                composerD.v(1618454323);
                                composerD.t();
                            } else {
                                composerD.v(-2026001778);
                                function9.invoke(composerD, Integer.valueOf(i18));
                                composerD.t();
                                Unit unit111110 = Unit.INSTANCE;
                            }
                            composerD.Y();
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        function7 = function3;
                    }
                    eVar2 = eVarO;
                    function8 = function5;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                    }
                }
                i8 |= 196608;
                function6 = function4;
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.INSTANCE.a()) {
                            objO7 = d.f2610a;
                            composerD.I(objO7);
                        }
                        function7 = (Function1) objO7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = e.f2611a;
                            composerD.I(objO6);
                        }
                        function5 = (Function1) objO6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) composerD.p(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    } else {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = composerD.O();
                    if (z8) {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    } else {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    }
                    snapshotStateList = (SnapshotStateList) objO2;
                    if (i16 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    } else {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    }
                    t0Var = (t0) objO3;
                    if (!snapshotStateList.contains(h2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(h2Var2.w());
                        } else {
                            snapshotStateList.set(i20, h2Var2.w());
                            Unit unit111111 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(h2Var2.w())) {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111111 = i17;
                            T t111111110 = snapshotStateList.get(i2111111);
                            SnapshotStateList snapshotStateList111112 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111112 = animatedContentTransitionScopeImpl;
                            t0Var.x(t111111110, s1.v.e(-23915175, true, new f(h2Var2, t111111110, function7, animatedContentTransitionScopeImpl111112, snapshotStateList111112, function6), composerD, 54));
                            i17 = i2111111 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111112;
                            size = size;
                            snapshotStateList = snapshotStateList111112;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    } else {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111112 = i17;
                            T t111111111 = snapshotStateList.get(i2111112);
                            SnapshotStateList snapshotStateList111113 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111113 = animatedContentTransitionScopeImpl;
                            t0Var.x(t111111111, s1.v.e(-23915175, true, new f(h2Var2, t111111111, function7, animatedContentTransitionScopeImpl111113, snapshotStateList111113, function6), composerD, 54));
                            i17 = i2111112 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111113;
                            size = size;
                            snapshotStateList = snapshotStateList111113;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    }
                    zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    } else {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    }
                    Modifier modifierThen116 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                    objO5 = composerD.O();
                    if (objO5 == Composer.INSTANCE.a()) {
                        objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        composerD.I(objO5);
                    }
                    androidx.compose.animation.b bVar116 = (androidx.compose.animation.b) objO5;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    p008k1.c0 c0VarI116 = composerD.i();
                    Modifier modifierE116 = androidx.compose.ui.c.e(composerD, modifierThen116);
                    w2.g.Companion aVar116 = w2.g.INSTANCE;
                    function0A = aVar116.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, bVar116, aVar116.e());
                    q3.b(composerA, c0VarI116, aVar116.g());
                    function2B = aVar116.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE116, aVar116.f());
                    composerD.v(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t111111112 = snapshotStateList2.get(i19);
                        composerD.T(-2026002954, function5.invoke(t111111112));
                        function9 = (Function2) t0Var.e(t111111112);
                        if (function9 == null) {
                            composerD.v(1618454323);
                            composerD.t();
                        } else {
                            composerD.v(-2026001778);
                            function9.invoke(composerD, Integer.valueOf(i18));
                            composerD.t();
                            Unit unit111112 = Unit.INSTANCE;
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    function7 = function3;
                }
                eVar2 = eVarO;
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                }
            }
            i8 |= 24576;
            function5 = function2;
            if ((i7 & 16) != 0) {
                if ((i6 & 196608) == 0) {
                    function6 = function4;
                    if (composerD.R(function6)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.INSTANCE.a()) {
                            objO7 = d.f2610a;
                            composerD.I(objO7);
                        }
                        function7 = (Function1) objO7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = e.f2611a;
                            composerD.I(objO6);
                        }
                        function5 = (Function1) objO6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) composerD.p(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    } else {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = composerD.O();
                    if (z8) {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    } else {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    }
                    snapshotStateList = (SnapshotStateList) objO2;
                    if (i16 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    } else {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    }
                    t0Var = (t0) objO3;
                    if (!snapshotStateList.contains(h2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(h2Var2.w());
                        } else {
                            snapshotStateList.set(i20, h2Var2.w());
                            Unit unit111113 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(h2Var2.w())) {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111113 = i17;
                            T t111111113 = snapshotStateList.get(i2111113);
                            SnapshotStateList snapshotStateList111114 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111114 = animatedContentTransitionScopeImpl;
                            t0Var.x(t111111113, s1.v.e(-23915175, true, new f(h2Var2, t111111113, function7, animatedContentTransitionScopeImpl111114, snapshotStateList111114, function6), composerD, 54));
                            i17 = i2111113 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111114;
                            size = size;
                            snapshotStateList = snapshotStateList111114;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    } else {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111114 = i17;
                            T t111111114 = snapshotStateList.get(i2111114);
                            SnapshotStateList snapshotStateList111115 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111115 = animatedContentTransitionScopeImpl;
                            t0Var.x(t111111114, s1.v.e(-23915175, true, new f(h2Var2, t111111114, function7, animatedContentTransitionScopeImpl111115, snapshotStateList111115, function6), composerD, 54));
                            i17 = i2111114 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111115;
                            size = size;
                            snapshotStateList = snapshotStateList111115;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    }
                    zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    } else {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    }
                    Modifier modifierThen117 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                    objO5 = composerD.O();
                    if (objO5 == Composer.INSTANCE.a()) {
                        objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        composerD.I(objO5);
                    }
                    androidx.compose.animation.b bVar117 = (androidx.compose.animation.b) objO5;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    p008k1.c0 c0VarI117 = composerD.i();
                    Modifier modifierE117 = androidx.compose.ui.c.e(composerD, modifierThen117);
                    w2.g.Companion aVar117 = w2.g.INSTANCE;
                    function0A = aVar117.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, bVar117, aVar117.e());
                    q3.b(composerA, c0VarI117, aVar117.g());
                    function2B = aVar117.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE117, aVar117.f());
                    composerD.v(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t111111115 = snapshotStateList2.get(i19);
                        composerD.T(-2026002954, function5.invoke(t111111115));
                        function9 = (Function2) t0Var.e(t111111115);
                        if (function9 == null) {
                            composerD.v(1618454323);
                            composerD.t();
                        } else {
                            composerD.v(-2026001778);
                            function9.invoke(composerD, Integer.valueOf(i18));
                            composerD.t();
                            Unit unit111114 = Unit.INSTANCE;
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    function7 = function3;
                }
                eVar2 = eVarO;
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function6 = function4;
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i21 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    objO7 = composerD.O();
                    if (objO7 == Composer.INSTANCE.a()) {
                        objO7 = d.f2610a;
                        composerD.I(objO7);
                    }
                    function7 = (Function1) objO7;
                } else {
                    function7 = function3;
                }
                if (i11 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                }
                if (i13 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.INSTANCE.a()) {
                        objO6 = e.f2611a;
                        composerD.I(objO6);
                    }
                    function5 = (Function1) objO6;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                }
                tVar = (t) composerD.p(g1.l());
                i16 = i8 & 14;
                if (i16 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO = composerD.O();
                if (z7) {
                    objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                    composerD.I(objO);
                } else {
                    objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                    composerD.I(objO);
                }
                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                if (i16 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO2 = composerD.O();
                if (z8) {
                    objO2 = d0.g(h2Var2.p());
                    composerD.I(objO2);
                } else {
                    objO2 = d0.g(h2Var2.p());
                    composerD.I(objO2);
                }
                snapshotStateList = (SnapshotStateList) objO2;
                if (i16 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO3 = composerD.O();
                if (z9) {
                    objO3 = androidx.collection.g1.c();
                    composerD.I(objO3);
                } else {
                    objO3 = androidx.collection.g1.c();
                    composerD.I(objO3);
                }
                t0Var = (t0) objO3;
                if (!snapshotStateList.contains(h2Var2.p())) {
                    snapshotStateList.clear();
                    snapshotStateList.add(h2Var2.p());
                }
                if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                    if (snapshotStateList.size() == 1) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    } else {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (t0Var.get_size() == 1) {
                        t0Var.k();
                    } else {
                        t0Var.k();
                    }
                    animatedContentTransitionScopeImpl.k(eVarO);
                    animatedContentTransitionScopeImpl.l(tVar);
                }
                if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                    it = snapshotStateList.iterator();
                    i20 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        snapshotStateList.add(h2Var2.w());
                    } else {
                        snapshotStateList.set(i20, h2Var2.w());
                        Unit unit111115 = Unit.INSTANCE;
                    }
                }
                if (t0Var.c(h2Var2.w())) {
                    composerD.v(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i2111115 = i17;
                        T t111111116 = snapshotStateList.get(i2111115);
                        SnapshotStateList snapshotStateList111116 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111116 = animatedContentTransitionScopeImpl;
                        t0Var.x(t111111116, s1.v.e(-23915175, true, new f(h2Var2, t111111116, function7, animatedContentTransitionScopeImpl111116, snapshotStateList111116, function6), composerD, 54));
                        i17 = i2111115 + 1;
                        h2Var2 = h2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111116;
                        size = size;
                        snapshotStateList = snapshotStateList111116;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    composerD.t();
                } else {
                    composerD.v(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i2111116 = i17;
                        T t111111117 = snapshotStateList.get(i2111116);
                        SnapshotStateList snapshotStateList111117 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111117 = animatedContentTransitionScopeImpl;
                        t0Var.x(t111111117, s1.v.e(-23915175, true, new f(h2Var2, t111111117, function7, animatedContentTransitionScopeImpl111117, snapshotStateList111117, function6), composerD, 54));
                        i17 = i2111116 + 1;
                        h2Var2 = h2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111117;
                        size = size;
                        snapshotStateList = snapshotStateList111117;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    composerD.t();
                }
                zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    composerD.I(objO4);
                } else {
                    objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    composerD.I(objO4);
                }
                Modifier modifierThen118 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                objO5 = composerD.O();
                if (objO5 == Composer.INSTANCE.a()) {
                    objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                    composerD.I(objO5);
                }
                androidx.compose.animation.b bVar118 = (androidx.compose.animation.b) objO5;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                p008k1.c0 c0VarI118 = composerD.i();
                Modifier modifierE118 = androidx.compose.ui.c.e(composerD, modifierThen118);
                w2.g.Companion aVar118 = w2.g.INSTANCE;
                function0A = aVar118.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, bVar118, aVar118.e());
                q3.b(composerA, c0VarI118, aVar118.g());
                function2B = aVar118.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE118, aVar118.f());
                composerD.v(-860173498);
                size2 = snapshotStateList2.size();
                while (i19 < size2) {
                    T t111111118 = snapshotStateList2.get(i19);
                    composerD.T(-2026002954, function5.invoke(t111111118));
                    function9 = (Function2) t0Var.e(t111111118);
                    if (function9 == null) {
                        composerD.v(1618454323);
                        composerD.t();
                    } else {
                        composerD.v(-2026001778);
                        function9.invoke(composerD, Integer.valueOf(i18));
                        composerD.t();
                        Unit unit111116 = Unit.INSTANCE;
                    }
                    composerD.Y();
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                function7 = function3;
            }
            eVar2 = eVarO;
            function8 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
            }
        }
        i8 |= 3072;
        eVarO = eVar;
        i13 = i7 & 8;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                function5 = function2;
                if (composerD.R(function5)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i8 |= i14;
            }
            if ((i7 & 16) != 0) {
                if ((i6 & 196608) == 0) {
                    function6 = function4;
                    if (composerD.R(function6)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i8 |= i15;
                }
                if ((74899 & i8) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.INSTANCE.a()) {
                            objO7 = d.f2610a;
                            composerD.I(objO7);
                        }
                        function7 = (Function1) objO7;
                    } else {
                        function7 = function3;
                    }
                    if (i11 != 0) {
                        eVarO = y1.e.INSTANCE.o();
                    }
                    if (i13 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = e.f2611a;
                            composerD.I(objO6);
                        }
                        function5 = (Function1) objO6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                    }
                    tVar = (t) composerD.p(g1.l());
                    i16 = i8 & 14;
                    if (i16 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    } else {
                        objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                        composerD.I(objO);
                    }
                    animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                    if (i16 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = composerD.O();
                    if (z8) {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    } else {
                        objO2 = d0.g(h2Var2.p());
                        composerD.I(objO2);
                    }
                    snapshotStateList = (SnapshotStateList) objO2;
                    if (i16 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    } else {
                        objO3 = androidx.collection.g1.c();
                        composerD.I(objO3);
                    }
                    t0Var = (t0) objO3;
                    if (!snapshotStateList.contains(h2Var2.p())) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        if (snapshotStateList.size() == 1) {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        } else {
                            snapshotStateList.clear();
                            snapshotStateList.add(h2Var2.p());
                        }
                        if (t0Var.get_size() == 1) {
                            t0Var.k();
                        } else {
                            t0Var.k();
                        }
                        animatedContentTransitionScopeImpl.k(eVarO);
                        animatedContentTransitionScopeImpl.l(tVar);
                    }
                    if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                        it = snapshotStateList.iterator();
                        i20 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i20 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            snapshotStateList.add(h2Var2.w());
                        } else {
                            snapshotStateList.set(i20, h2Var2.w());
                            Unit unit111117 = Unit.INSTANCE;
                        }
                    }
                    if (t0Var.c(h2Var2.w())) {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111117 = i17;
                            T t111111119 = snapshotStateList.get(i2111117);
                            SnapshotStateList snapshotStateList111118 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111118 = animatedContentTransitionScopeImpl;
                            t0Var.x(t111111119, s1.v.e(-23915175, true, new f(h2Var2, t111111119, function7, animatedContentTransitionScopeImpl111118, snapshotStateList111118, function6), composerD, 54));
                            i17 = i2111117 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111118;
                            size = size;
                            snapshotStateList = snapshotStateList111118;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    } else {
                        composerD.v(1966468977);
                        t0Var.k();
                        size = snapshotStateList.size();
                        i17 = 0;
                        while (i17 < size) {
                            int i2111118 = i17;
                            T t1111111110 = snapshotStateList.get(i2111118);
                            SnapshotStateList snapshotStateList111119 = snapshotStateList;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl111119 = animatedContentTransitionScopeImpl;
                            t0Var.x(t1111111110, s1.v.e(-23915175, true, new f(h2Var2, t1111111110, function7, animatedContentTransitionScopeImpl111119, snapshotStateList111119, function6), composerD, 54));
                            i17 = i2111118 + 1;
                            h2Var2 = h2Var;
                            function6 = function4;
                            animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl111119;
                            size = size;
                            snapshotStateList = snapshotStateList111119;
                        }
                        animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                        snapshotStateList2 = snapshotStateList;
                        i18 = 0;
                        composerD.t();
                    }
                    zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    } else {
                        objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                        composerD.I(objO4);
                    }
                    Modifier modifierThen119 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                    objO5 = composerD.O();
                    if (objO5 == Composer.INSTANCE.a()) {
                        objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                        composerD.I(objO5);
                    }
                    androidx.compose.animation.b bVar119 = (androidx.compose.animation.b) objO5;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                    p008k1.c0 c0VarI119 = composerD.i();
                    Modifier modifierE119 = androidx.compose.ui.c.e(composerD, modifierThen119);
                    w2.g.Companion aVar119 = w2.g.INSTANCE;
                    function0A = aVar119.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, bVar119, aVar119.e());
                    q3.b(composerA, c0VarI119, aVar119.g());
                    function2B = aVar119.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE119, aVar119.f());
                    composerD.v(-860173498);
                    size2 = snapshotStateList2.size();
                    while (i19 < size2) {
                        T t1111111111 = snapshotStateList2.get(i19);
                        composerD.T(-2026002954, function5.invoke(t1111111111));
                        function9 = (Function2) t0Var.e(t1111111111);
                        if (function9 == null) {
                            composerD.v(1618454323);
                            composerD.t();
                        } else {
                            composerD.v(-2026001778);
                            function9.invoke(composerD, Integer.valueOf(i18));
                            composerD.t();
                            Unit unit111118 = Unit.INSTANCE;
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    function7 = function3;
                }
                eVar2 = eVarO;
                function8 = function5;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
                }
            }
            i8 |= 196608;
            function6 = function4;
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i21 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    objO7 = composerD.O();
                    if (objO7 == Composer.INSTANCE.a()) {
                        objO7 = d.f2610a;
                        composerD.I(objO7);
                    }
                    function7 = (Function1) objO7;
                } else {
                    function7 = function3;
                }
                if (i11 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                }
                if (i13 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.INSTANCE.a()) {
                        objO6 = e.f2611a;
                        composerD.I(objO6);
                    }
                    function5 = (Function1) objO6;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                }
                tVar = (t) composerD.p(g1.l());
                i16 = i8 & 14;
                if (i16 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO = composerD.O();
                if (z7) {
                    objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                    composerD.I(objO);
                } else {
                    objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                    composerD.I(objO);
                }
                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                if (i16 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO2 = composerD.O();
                if (z8) {
                    objO2 = d0.g(h2Var2.p());
                    composerD.I(objO2);
                } else {
                    objO2 = d0.g(h2Var2.p());
                    composerD.I(objO2);
                }
                snapshotStateList = (SnapshotStateList) objO2;
                if (i16 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO3 = composerD.O();
                if (z9) {
                    objO3 = androidx.collection.g1.c();
                    composerD.I(objO3);
                } else {
                    objO3 = androidx.collection.g1.c();
                    composerD.I(objO3);
                }
                t0Var = (t0) objO3;
                if (!snapshotStateList.contains(h2Var2.p())) {
                    snapshotStateList.clear();
                    snapshotStateList.add(h2Var2.p());
                }
                if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                    if (snapshotStateList.size() == 1) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    } else {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (t0Var.get_size() == 1) {
                        t0Var.k();
                    } else {
                        t0Var.k();
                    }
                    animatedContentTransitionScopeImpl.k(eVarO);
                    animatedContentTransitionScopeImpl.l(tVar);
                }
                if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                    it = snapshotStateList.iterator();
                    i20 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        snapshotStateList.add(h2Var2.w());
                    } else {
                        snapshotStateList.set(i20, h2Var2.w());
                        Unit unit111119 = Unit.INSTANCE;
                    }
                }
                if (t0Var.c(h2Var2.w())) {
                    composerD.v(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i2111119 = i17;
                        T t1111111112 = snapshotStateList.get(i2111119);
                        SnapshotStateList snapshotStateList1111110 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111110 = animatedContentTransitionScopeImpl;
                        t0Var.x(t1111111112, s1.v.e(-23915175, true, new f(h2Var2, t1111111112, function7, animatedContentTransitionScopeImpl1111110, snapshotStateList1111110, function6), composerD, 54));
                        i17 = i2111119 + 1;
                        h2Var2 = h2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111110;
                        size = size;
                        snapshotStateList = snapshotStateList1111110;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    composerD.t();
                } else {
                    composerD.v(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i21111110 = i17;
                        T t1111111113 = snapshotStateList.get(i21111110);
                        SnapshotStateList snapshotStateList1111111 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111111 = animatedContentTransitionScopeImpl;
                        t0Var.x(t1111111113, s1.v.e(-23915175, true, new f(h2Var2, t1111111113, function7, animatedContentTransitionScopeImpl1111111, snapshotStateList1111111, function6), composerD, 54));
                        i17 = i21111110 + 1;
                        h2Var2 = h2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111111;
                        size = size;
                        snapshotStateList = snapshotStateList1111111;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    composerD.t();
                }
                zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    composerD.I(objO4);
                } else {
                    objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    composerD.I(objO4);
                }
                Modifier modifierThen1110 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                objO5 = composerD.O();
                if (objO5 == Composer.INSTANCE.a()) {
                    objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                    composerD.I(objO5);
                }
                androidx.compose.animation.b bVar1110 = (androidx.compose.animation.b) objO5;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                p008k1.c0 c0VarI1110 = composerD.i();
                Modifier modifierE1110 = androidx.compose.ui.c.e(composerD, modifierThen1110);
                w2.g.Companion aVar1110 = w2.g.INSTANCE;
                function0A = aVar1110.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, bVar1110, aVar1110.e());
                q3.b(composerA, c0VarI1110, aVar1110.g());
                function2B = aVar1110.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE1110, aVar1110.f());
                composerD.v(-860173498);
                size2 = snapshotStateList2.size();
                while (i19 < size2) {
                    T t1111111114 = snapshotStateList2.get(i19);
                    composerD.T(-2026002954, function5.invoke(t1111111114));
                    function9 = (Function2) t0Var.e(t1111111114);
                    if (function9 == null) {
                        composerD.v(1618454323);
                        composerD.t();
                    } else {
                        composerD.v(-2026001778);
                        function9.invoke(composerD, Integer.valueOf(i18));
                        composerD.t();
                        Unit unit1111110 = Unit.INSTANCE;
                    }
                    composerD.Y();
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                function7 = function3;
            }
            eVar2 = eVarO;
            function8 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
            }
        }
        i8 |= 24576;
        function5 = function2;
        if ((i7 & 16) != 0) {
            if ((i6 & 196608) == 0) {
                function6 = function4;
                if (composerD.R(function6)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i8 |= i15;
            }
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i21 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    objO7 = composerD.O();
                    if (objO7 == Composer.INSTANCE.a()) {
                        objO7 = d.f2610a;
                        composerD.I(objO7);
                    }
                    function7 = (Function1) objO7;
                } else {
                    function7 = function3;
                }
                if (i11 != 0) {
                    eVarO = y1.e.INSTANCE.o();
                }
                if (i13 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.INSTANCE.a()) {
                        objO6 = e.f2611a;
                        composerD.I(objO6);
                    }
                    function5 = (Function1) objO6;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
                }
                tVar = (t) composerD.p(g1.l());
                i16 = i8 & 14;
                if (i16 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO = composerD.O();
                if (z7) {
                    objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                    composerD.I(objO);
                } else {
                    objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                    composerD.I(objO);
                }
                animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
                if (i16 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO2 = composerD.O();
                if (z8) {
                    objO2 = d0.g(h2Var2.p());
                    composerD.I(objO2);
                } else {
                    objO2 = d0.g(h2Var2.p());
                    composerD.I(objO2);
                }
                snapshotStateList = (SnapshotStateList) objO2;
                if (i16 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO3 = composerD.O();
                if (z9) {
                    objO3 = androidx.collection.g1.c();
                    composerD.I(objO3);
                } else {
                    objO3 = androidx.collection.g1.c();
                    composerD.I(objO3);
                }
                t0Var = (t0) objO3;
                if (!snapshotStateList.contains(h2Var2.p())) {
                    snapshotStateList.clear();
                    snapshotStateList.add(h2Var2.p());
                }
                if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                    if (snapshotStateList.size() == 1) {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    } else {
                        snapshotStateList.clear();
                        snapshotStateList.add(h2Var2.p());
                    }
                    if (t0Var.get_size() == 1) {
                        t0Var.k();
                    } else {
                        t0Var.k();
                    }
                    animatedContentTransitionScopeImpl.k(eVarO);
                    animatedContentTransitionScopeImpl.l(tVar);
                }
                if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                    it = snapshotStateList.iterator();
                    i20 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        snapshotStateList.add(h2Var2.w());
                    } else {
                        snapshotStateList.set(i20, h2Var2.w());
                        Unit unit1111111 = Unit.INSTANCE;
                    }
                }
                if (t0Var.c(h2Var2.w())) {
                    composerD.v(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i21111111 = i17;
                        T t1111111115 = snapshotStateList.get(i21111111);
                        SnapshotStateList snapshotStateList1111112 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111112 = animatedContentTransitionScopeImpl;
                        t0Var.x(t1111111115, s1.v.e(-23915175, true, new f(h2Var2, t1111111115, function7, animatedContentTransitionScopeImpl1111112, snapshotStateList1111112, function6), composerD, 54));
                        i17 = i21111111 + 1;
                        h2Var2 = h2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111112;
                        size = size;
                        snapshotStateList = snapshotStateList1111112;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    composerD.t();
                } else {
                    composerD.v(1966468977);
                    t0Var.k();
                    size = snapshotStateList.size();
                    i17 = 0;
                    while (i17 < size) {
                        int i21111112 = i17;
                        T t1111111116 = snapshotStateList.get(i21111112);
                        SnapshotStateList snapshotStateList1111113 = snapshotStateList;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111113 = animatedContentTransitionScopeImpl;
                        t0Var.x(t1111111116, s1.v.e(-23915175, true, new f(h2Var2, t1111111116, function7, animatedContentTransitionScopeImpl1111113, snapshotStateList1111113, function6), composerD, 54));
                        i17 = i21111112 + 1;
                        h2Var2 = h2Var;
                        function6 = function4;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111113;
                        size = size;
                        snapshotStateList = snapshotStateList1111113;
                    }
                    animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                    snapshotStateList2 = snapshotStateList;
                    i18 = 0;
                    composerD.t();
                }
                zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    composerD.I(objO4);
                } else {
                    objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                    composerD.I(objO4);
                }
                Modifier modifierThen1111 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
                objO5 = composerD.O();
                if (objO5 == Composer.INSTANCE.a()) {
                    objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                    composerD.I(objO5);
                }
                androidx.compose.animation.b bVar1111 = (androidx.compose.animation.b) objO5;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
                p008k1.c0 c0VarI1111 = composerD.i();
                Modifier modifierE1111 = androidx.compose.ui.c.e(composerD, modifierThen1111);
                w2.g.Companion aVar1111 = w2.g.INSTANCE;
                function0A = aVar1111.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, bVar1111, aVar1111.e());
                q3.b(composerA, c0VarI1111, aVar1111.g());
                function2B = aVar1111.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE1111, aVar1111.f());
                composerD.v(-860173498);
                size2 = snapshotStateList2.size();
                while (i19 < size2) {
                    T t1111111117 = snapshotStateList2.get(i19);
                    composerD.T(-2026002954, function5.invoke(t1111111117));
                    function9 = (Function2) t0Var.e(t1111111117);
                    if (function9 == null) {
                        composerD.v(1618454323);
                        composerD.t();
                    } else {
                        composerD.v(-2026001778);
                        function9.invoke(composerD, Integer.valueOf(i18));
                        composerD.t();
                        Unit unit1111112 = Unit.INSTANCE;
                    }
                    composerD.Y();
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                function7 = function3;
            }
            eVar2 = eVarO;
            function8 = function5;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
            }
        }
        i8 |= 196608;
        function6 = function4;
        if ((74899 & i8) != 74898) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i21 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (i9 != 0) {
                objO7 = composerD.O();
                if (objO7 == Composer.INSTANCE.a()) {
                    objO7 = d.f2610a;
                    composerD.I(objO7);
                }
                function7 = (Function1) objO7;
            } else {
                function7 = function3;
            }
            if (i11 != 0) {
                eVarO = y1.e.INSTANCE.o();
            }
            if (i13 != 0) {
                objO6 = composerD.O();
                if (objO6 == Composer.INSTANCE.a()) {
                    objO6 = e.f2611a;
                    composerD.I(objO6);
                }
                function5 = (Function1) objO6;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(511725103, i8, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
            }
            tVar = (t) composerD.p(g1.l());
            i16 = i8 & 14;
            if (i16 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            objO = composerD.O();
            if (z7) {
                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                composerD.I(objO);
            } else {
                objO = new AnimatedContentTransitionScopeImpl(h2Var2, eVarO, tVar);
                composerD.I(objO);
            }
            animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) objO;
            if (i16 == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            objO2 = composerD.O();
            if (z8) {
                objO2 = d0.g(h2Var2.p());
                composerD.I(objO2);
            } else {
                objO2 = d0.g(h2Var2.p());
                composerD.I(objO2);
            }
            snapshotStateList = (SnapshotStateList) objO2;
            if (i16 == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            objO3 = composerD.O();
            if (z9) {
                objO3 = androidx.collection.g1.c();
                composerD.I(objO3);
            } else {
                objO3 = androidx.collection.g1.c();
                composerD.I(objO3);
            }
            t0Var = (t0) objO3;
            if (!snapshotStateList.contains(h2Var2.p())) {
                snapshotStateList.clear();
                snapshotStateList.add(h2Var2.p());
            }
            if (Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                if (snapshotStateList.size() == 1) {
                    snapshotStateList.clear();
                    snapshotStateList.add(h2Var2.p());
                } else {
                    snapshotStateList.clear();
                    snapshotStateList.add(h2Var2.p());
                }
                if (t0Var.get_size() == 1) {
                    t0Var.k();
                } else {
                    t0Var.k();
                }
                animatedContentTransitionScopeImpl.k(eVarO);
                animatedContentTransitionScopeImpl.l(tVar);
            }
            if (!Intrinsics.areEqual(h2Var2.p(), h2Var2.w())) {
                it = snapshotStateList.iterator();
                i20 = 0;
                while (true) {
                    if (it.hasNext()) {
                        i20 = -1;
                        break;
                    } else {
                        if (Intrinsics.areEqual(function5.invoke(it.next()), function5.invoke(h2Var2.w()))) {
                            break;
                            break;
                        }
                        i20++;
                    }
                }
                if (i20 == -1) {
                    snapshotStateList.add(h2Var2.w());
                } else {
                    snapshotStateList.set(i20, h2Var2.w());
                    Unit unit1111113 = Unit.INSTANCE;
                }
            }
            if (t0Var.c(h2Var2.w())) {
                composerD.v(1966468977);
                t0Var.k();
                size = snapshotStateList.size();
                i17 = 0;
                while (i17 < size) {
                    int i21111113 = i17;
                    T t1111111118 = snapshotStateList.get(i21111113);
                    SnapshotStateList snapshotStateList1111114 = snapshotStateList;
                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111114 = animatedContentTransitionScopeImpl;
                    t0Var.x(t1111111118, s1.v.e(-23915175, true, new f(h2Var2, t1111111118, function7, animatedContentTransitionScopeImpl1111114, snapshotStateList1111114, function6), composerD, 54));
                    i17 = i21111113 + 1;
                    h2Var2 = h2Var;
                    function6 = function4;
                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111114;
                    size = size;
                    snapshotStateList = snapshotStateList1111114;
                }
                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                snapshotStateList2 = snapshotStateList;
                i18 = 0;
                composerD.t();
            } else {
                composerD.v(1966468977);
                t0Var.k();
                size = snapshotStateList.size();
                i17 = 0;
                while (i17 < size) {
                    int i21111114 = i17;
                    T t1111111119 = snapshotStateList.get(i21111114);
                    SnapshotStateList snapshotStateList1111115 = snapshotStateList;
                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1111115 = animatedContentTransitionScopeImpl;
                    t0Var.x(t1111111119, s1.v.e(-23915175, true, new f(h2Var2, t1111111119, function7, animatedContentTransitionScopeImpl1111115, snapshotStateList1111115, function6), composerD, 54));
                    i17 = i21111114 + 1;
                    h2Var2 = h2Var;
                    function6 = function4;
                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl1111115;
                    size = size;
                    snapshotStateList = snapshotStateList1111115;
                }
                animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl;
                snapshotStateList2 = snapshotStateList;
                i18 = 0;
                composerD.t();
            }
            zChanged = composerD.changed(h2Var.u()) | composerD.changed(animatedContentTransitionScopeImpl2);
            objO4 = composerD.O();
            if (zChanged) {
                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                composerD.I(objO4);
            } else {
                objO4 = (p010y.i) function7.invoke(animatedContentTransitionScopeImpl2);
                composerD.I(objO4);
            }
            Modifier modifierThen1112 = modifier4.then(animatedContentTransitionScopeImpl2.e((p010y.i) objO4, composerD, i18));
            objO5 = composerD.O();
            if (objO5 == Composer.INSTANCE.a()) {
                objO5 = new androidx.compose.animation.b(animatedContentTransitionScopeImpl2);
                composerD.I(objO5);
            }
            androidx.compose.animation.b bVar1112 = (androidx.compose.animation.b) objO5;
            iHashCode = Long.hashCode(p008k1.g.b(composerD, i18));
            p008k1.c0 c0VarI1112 = composerD.i();
            Modifier modifierE1112 = androidx.compose.ui.c.e(composerD, modifierThen1112);
            w2.g.Companion aVar1112 = w2.g.INSTANCE;
            function0A = aVar1112.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, bVar1112, aVar1112.e());
            q3.b(composerA, c0VarI1112, aVar1112.g());
            function2B = aVar1112.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE1112, aVar1112.f());
            composerD.v(-860173498);
            size2 = snapshotStateList2.size();
            while (i19 < size2) {
                T t11111111110 = snapshotStateList2.get(i19);
                composerD.T(-2026002954, function5.invoke(t11111111110));
                function9 = (Function2) t0Var.e(t11111111110);
                if (function9 == null) {
                    composerD.v(1618454323);
                    composerD.t();
                } else {
                    composerD.v(-2026001778);
                    function9.invoke(composerD, Integer.valueOf(i18));
                    composerD.t();
                    Unit unit1111114 = Unit.INSTANCE;
                }
                composerD.Y();
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier4;
        } else {
            composerD.r();
            modifier3 = modifier2;
            function7 = function3;
        }
        eVar2 = eVarO;
        function8 = function5;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new g(h2Var, modifier3, function7, eVar2, function8, function4, i6, i7));
        }
    }

    public static final u c(boolean z6, Function2<? super r, ? super r, ? extends h0<r>> function2) {
        return new m(z6, function2);
    }

    public static /* synthetic */ u d(boolean z6, Function2 function2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        if ((i6 & 2) != 0) {
            function2 = h.f2641a;
        }
        return c(z6, function2);
    }

    public static final p010y.i f(androidx.compose.animation.h hVar, j jVar) {
        return new p010y.i(hVar, jVar, 0.0f, null, 12, null);
    }
}
