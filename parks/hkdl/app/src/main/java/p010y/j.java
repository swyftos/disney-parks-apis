package p010y;

import androidx.collection.g1;
import androidx.collection.t0;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.g;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import com.baidu.location.LocationConst;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.c0;
import p008k1.d3;
import p008k1.k2;
import p008k1.n3;
import p008k1.q3;
import z.h0;
import z.h2;
import z.l;
import z.o;
import z.p3;
import z.s2;
import z.v2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aU\u0010\f\u001a\u00020\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0083\u0001\u0010\u0013\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00110\t2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016²\u0006\f\u0010\u0015\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"T", "targetState", "Landroidx/compose/ui/Modifier;", "modifier", "Lz/h0;", "", "animationSpec", "", "label", "Lkotlin/Function1;", "", "content", "a", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Lz/h0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lz/h2;", "Lkotlin/ParameterName;", "name", "", "contentKey", "b", "(Lz/h2;Landroidx/compose/ui/Modifier;Lz/h0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "alpha", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrossfade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,139:1\n1282#2,6:140\n1282#2,3:146\n1285#2,3:150\n1282#2,6:153\n1282#2,6:159\n1#3:149\n360#4,7:165\n35#5,5:172\n35#5,5:214\n70#6:177\n67#6,9:178\n77#6:222\n80#7,6:187\n87#7,3:202\n90#7,2:211\n94#7:221\n391#8,9:193\n400#8:213\n401#8,2:219\n4360#9,6:205\n*S KotlinDebug\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt\n*L\n101#1:140,6\n104#1:146,3\n104#1:150,3\n105#1:153,6\n110#1:159,6\n117#1:165,7\n124#1:172,5\n136#1:214,5\n135#1:177\n135#1:178,9\n135#1:222\n135#1:187,6\n135#1:202,3\n135#1:211,2\n135#1:221\n135#1:193,9\n135#1:213\n135#1:219,2\n135#1:205,6\n*E\n"})
public final class j {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ T f23536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f23537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h0<Float> f23538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f23539d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<T, Composer, Integer, Unit> f23540e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f23541f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f23542g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(T t6, Modifier modifier, h0<Float> h0Var, String str, Function3<? super T, ? super Composer, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f23536a = t6;
            this.f23537b = modifier;
            this.f23538c = h0Var;
            this.f23539d = str;
            this.f23540e = function3;
            this.f23541f = i6;
            this.f23542g = i7;
        }

        public final void a(Composer composer, int i6) {
            j.a(this.f23536a, this.f23537b, this.f23538c, this.f23539d, this.f23540e, composer, k2.a(this.f23541f | 1), this.f23542g);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b<T> extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f23543a = new b();

        b() {
            super(1);
        }

        public final T invoke(T t6) {
            return t6;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "", "a", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class c<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2<T> f23544a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(h2<T> h2Var) {
            super(1);
            this.f23544a = h2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(T t6) {
            return Boolean.valueOf(!Intrinsics.areEqual(t6, this.f23544a.w()));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nCrossfade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt$Crossfade$5$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,139:1\n1952#2:140\n1950#2:141\n1839#2,7:142\n1846#2,2:162\n1841#2,19:164\n1282#3,3:149\n1285#3,3:159\n1282#3,6:183\n604#4,7:152\n70#5:189\n67#5,9:190\n77#5:229\n80#6,6:199\n87#6,3:214\n90#6,2:223\n94#6:228\n391#7,9:205\n400#7,3:225\n4360#8,6:217\n85#9:230\n*S KotlinDebug\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt$Crossfade$5$1\n*L\n127#1:140\n127#1:141\n127#1:142,7\n127#1:162,2\n127#1:164,19\n127#1:149,3\n127#1:159,3\n130#1:183,6\n127#1:152,7\n130#1:189\n130#1:190,9\n130#1:229\n130#1:199,6\n130#1:214,3\n130#1:223,2\n130#1:228\n130#1:205,9\n130#1:225,3\n130#1:217,6\n127#1:230\n*E\n"})
    static final class d extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2<T> f23545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h0<Float> f23546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f23547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<T, Composer, Integer, Unit> f23548d;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "", "a", "(Landroidx/compose/ui/graphics/x0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<x0, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n3<Float> f23549a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n3<Float> n3Var) {
                super(1);
                this.f23549a = n3Var;
            }

            public final void a(x0 x0Var) {
                x0Var.c(d.c(this.f23549a));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((x0) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lz/h2$b;", "Lz/h0;", "", "a", "(Lz/h2$b;Landroidx/compose/runtime/Composer;I)Lz/h0;"}, k = 3, mv = {2, 0, 0})
        static final class b<T> extends Lambda implements Function3<h2.b<T>, Composer, Integer, h0<Float>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0<Float> f23550a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(h0<Float> h0Var) {
                super(3);
                this.f23550a = h0Var;
            }

            public final h0<Float> a(h2.b<T> bVar, Composer composer, int i6) {
                composer.v(955869654);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(955869654, i6, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:126)");
                }
                h0<Float> h0Var = this.f23550a;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer.t();
                return h0Var;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((h2.b) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class c<T> implements Function0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h2 f23551a;

            public c(h2 h2Var) {
                this.f23551a = h2Var;
            }

            public final T invoke() {
                return (T) this.f23551a.w();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: y.j$d$d, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class C0306d<T> implements Function0<h2.b<T>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h2 f23552a;

            public C0306d(h2 h2Var) {
                this.f23552a = h2Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final h2.b<T> invoke() {
                return this.f23552a.u();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(h2<T> h2Var, h0<Float> h0Var, T t6, Function3<? super T, ? super Composer, ? super Integer, Unit> function3) {
            super(2);
            this.f23545a = h2Var;
            this.f23546b = h0Var;
            this.f23547c = t6;
            this.f23548d = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float c(n3<Float> n3Var) {
            return n3Var.getValue().floatValue();
        }

        public final void b(Composer composer, int i6) {
            Object objP;
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-934471669, i6, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous> (Crossfade.kt:125)");
            }
            h2<T> h2Var = this.f23545a;
            b bVar = new b(this.f23546b);
            T t6 = this.f23547c;
            v2<Float, o> v2VarO = p3.O(FloatCompanionObject.INSTANCE);
            if (h2Var.B()) {
                composer.v(1666853325);
                composer.t();
                objP = h2Var.p();
            } else {
                composer.v(1666599280);
                boolean zChanged = composer.changed(h2Var);
                objP = composer.O();
                if (zChanged || objP == Composer.INSTANCE.a()) {
                    g.Companion companion = g.INSTANCE;
                    g gVarD = companion.d();
                    Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
                    g gVarE = companion.e(gVarD);
                    try {
                        Object objP2 = h2Var.p();
                        companion.l(gVarD, gVarE, function1G);
                        composer.I(objP2);
                        objP = objP2;
                    } catch (Throwable th) {
                        companion.l(gVarD, gVarE, function1G);
                        throw th;
                    }
                }
                composer.t();
            }
            composer.v(1378811975);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1378811975, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:127)");
            }
            float f6 = Intrinsics.areEqual(objP, t6) ? 1.0f : 0.0f;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            Float fValueOf = Float.valueOf(f6);
            boolean zChanged2 = composer.changed(h2Var);
            Object objO = composer.O();
            if (zChanged2 || objO == Composer.INSTANCE.a()) {
                objO = d0.e(new c(h2Var));
                composer.I(objO);
            }
            Object value = ((n3) objO).getValue();
            composer.v(1378811975);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1378811975, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:127)");
            }
            float f7 = Intrinsics.areEqual(value, t6) ? 1.0f : 0.0f;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            Float fValueOf2 = Float.valueOf(f7);
            boolean zChanged3 = composer.changed(h2Var);
            Object objO2 = composer.O();
            if (zChanged3 || objO2 == Composer.INSTANCE.a()) {
                objO2 = d0.e(new C0306d(h2Var));
                composer.I(objO2);
            }
            n3 n3VarT = s2.t(h2Var, fValueOf, fValueOf2, (h0) bVar.invoke(((n3) objO2).getValue(), composer, 0), v2VarO, "FloatAnimation", composer, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean zChanged4 = composer.changed(n3VarT);
            Object objO3 = composer.O();
            if (zChanged4 || objO3 == Composer.INSTANCE.a()) {
                objO3 = new a(n3VarT);
                composer.I(objO3);
            }
            Modifier modifierA = w0.a(companion2, (Function1) objO3);
            Function3<T, Composer, Integer, Unit> function3 = this.f23548d;
            T t7 = this.f23547c;
            u2.d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(p008k1.g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierA);
            w2.g.Companion companion3 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion3.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion3.e());
            q3.b(composerA, c0VarI, companion3.g());
            Function2<w2.g, Integer, Unit> function2B = companion3.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, companion3.f());
            v vVar = v.f3649a;
            function3.invoke(t7, composer, 0);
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2<T> f23553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f23554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h0<Float> f23555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f23556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<T, Composer, Integer, Unit> f23557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f23558f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f23559g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(h2<T> h2Var, Modifier modifier, h0<Float> h0Var, Function1<? super T, ? extends Object> function1, Function3<? super T, ? super Composer, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f23553a = h2Var;
            this.f23554b = modifier;
            this.f23555c = h0Var;
            this.f23556d = function1;
            this.f23557e = function3;
            this.f23558f = i6;
            this.f23559g = i7;
        }

        public final void a(Composer composer, int i6) {
            j.b(this.f23553a, this.f23554b, this.f23555c, this.f23556d, this.f23557e, composer, k2.a(this.f23558f | 1), this.f23559g);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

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
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final <T> void a(T t6, Modifier modifier, h0<Float> h0Var, String str, Function3<? super T, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i6, int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        h0<Float> h0Var2;
        int i10;
        int i11;
        int i12;
        Function3<? super T, ? super Composer, ? super Integer, Unit> function4;
        int i13;
        boolean z6;
        Modifier modifier3;
        h0<Float> h0Var3;
        String str2;
        d3 d3VarF;
        int i14;
        Modifier modifier4;
        h0<Float> h0VarL;
        String str3;
        Composer composerD = composer.D(-513216493);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? composerD.changed(t6) : composerD.R(t6) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i15 = i7 & 2;
        if (i15 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    h0Var2 = h0Var;
                    if (composerD.R(h0Var2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        if (composerD.changed(str)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i7 & 16) != 0) {
                        i8 |= 24576;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i6 & 24576) == 0) {
                            if (composerD.R(function4)) {
                                i13 = 16384;
                            } else {
                                i13 = 8192;
                            }
                            i8 |= i13;
                        }
                    }
                    if ((i8 & 9363) != 9362) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i15 != 0) {
                            modifier4 = Modifier.INSTANCE;
                            i14 = i11;
                        } else {
                            i14 = i11;
                            modifier4 = modifier2;
                        }
                        if (i9 != 0) {
                            h0VarL = l.l(0, 0, null, 7, null);
                        } else {
                            h0VarL = h0Var2;
                        }
                        if (i14 != 0) {
                            str3 = "Crossfade";
                        } else {
                            str3 = str;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                        }
                        b(s2.y(t6, str3, composerD, (i8 & 14) | ((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0), modifier4, h0VarL, null, function4, composerD, i8 & 58352, 4);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str2 = str3;
                        modifier3 = modifier4;
                        h0Var3 = h0VarL;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        h0Var3 = h0Var2;
                        str2 = str;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new a(t6, modifier3, h0Var3, str2, function3, i6, i7));
                    }
                }
                i8 |= 3072;
                if ((i7 & 16) != 0) {
                    i8 |= 24576;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 24576) == 0) {
                        if (composerD.R(function4)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                }
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i15 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i14 = i11;
                    } else {
                        i14 = i11;
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        h0VarL = l.l(0, 0, null, 7, null);
                    } else {
                        h0VarL = h0Var2;
                    }
                    if (i14 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    b(s2.y(t6, str3, composerD, (i8 & 14) | ((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0), modifier4, h0VarL, null, function4, composerD, i8 & 58352, 4);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    h0Var3 = h0VarL;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    h0Var3 = h0Var2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new a(t6, modifier3, h0Var3, str2, function3, i6, i7));
                }
            }
            i8 |= 384;
            h0Var2 = h0Var;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    if (composerD.changed(str)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i7 & 16) != 0) {
                    i8 |= 24576;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 24576) == 0) {
                        if (composerD.R(function4)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                }
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i15 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i14 = i11;
                    } else {
                        i14 = i11;
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        h0VarL = l.l(0, 0, null, 7, null);
                    } else {
                        h0VarL = h0Var2;
                    }
                    if (i14 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    b(s2.y(t6, str3, composerD, (i8 & 14) | ((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0), modifier4, h0VarL, null, function4, composerD, i8 & 58352, 4);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    h0Var3 = h0VarL;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    h0Var3 = h0Var2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new a(t6, modifier3, h0Var3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            if ((i7 & 16) != 0) {
                i8 |= 24576;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 24576) == 0) {
                    if (composerD.R(function4)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
            }
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i15 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    i14 = i11;
                } else {
                    i14 = i11;
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    h0VarL = l.l(0, 0, null, 7, null);
                } else {
                    h0VarL = h0Var2;
                }
                if (i14 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                b(s2.y(t6, str3, composerD, (i8 & 14) | ((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0), modifier4, h0VarL, null, function4, composerD, i8 & 58352, 4);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                h0Var3 = h0VarL;
            } else {
                composerD.r();
                modifier3 = modifier2;
                h0Var3 = h0Var2;
                str2 = str;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new a(t6, modifier3, h0Var3, str2, function3, i6, i7));
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                h0Var2 = h0Var;
                if (composerD.R(h0Var2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    if (composerD.changed(str)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i7 & 16) != 0) {
                    i8 |= 24576;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 24576) == 0) {
                        if (composerD.R(function4)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                }
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i15 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i14 = i11;
                    } else {
                        i14 = i11;
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        h0VarL = l.l(0, 0, null, 7, null);
                    } else {
                        h0VarL = h0Var2;
                    }
                    if (i14 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    b(s2.y(t6, str3, composerD, (i8 & 14) | ((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0), modifier4, h0VarL, null, function4, composerD, i8 & 58352, 4);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str2 = str3;
                    modifier3 = modifier4;
                    h0Var3 = h0VarL;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    h0Var3 = h0Var2;
                    str2 = str;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new a(t6, modifier3, h0Var3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            if ((i7 & 16) != 0) {
                i8 |= 24576;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 24576) == 0) {
                    if (composerD.R(function4)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
            }
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i15 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    i14 = i11;
                } else {
                    i14 = i11;
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    h0VarL = l.l(0, 0, null, 7, null);
                } else {
                    h0VarL = h0Var2;
                }
                if (i14 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                b(s2.y(t6, str3, composerD, (i8 & 14) | ((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0), modifier4, h0VarL, null, function4, composerD, i8 & 58352, 4);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                h0Var3 = h0VarL;
            } else {
                composerD.r();
                modifier3 = modifier2;
                h0Var3 = h0Var2;
                str2 = str;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new a(t6, modifier3, h0Var3, str2, function3, i6, i7));
            }
        }
        i8 |= 384;
        h0Var2 = h0Var;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                if (composerD.changed(str)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i7 & 16) != 0) {
                i8 |= 24576;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 24576) == 0) {
                    if (composerD.R(function4)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
            }
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i15 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    i14 = i11;
                } else {
                    i14 = i11;
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    h0VarL = l.l(0, 0, null, 7, null);
                } else {
                    h0VarL = h0Var2;
                }
                if (i14 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                b(s2.y(t6, str3, composerD, (i8 & 14) | ((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0), modifier4, h0VarL, null, function4, composerD, i8 & 58352, 4);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str2 = str3;
                modifier3 = modifier4;
                h0Var3 = h0VarL;
            } else {
                composerD.r();
                modifier3 = modifier2;
                h0Var3 = h0Var2;
                str2 = str;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new a(t6, modifier3, h0Var3, str2, function3, i6, i7));
            }
        }
        i8 |= 3072;
        if ((i7 & 16) != 0) {
            i8 |= 24576;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i6 & 24576) == 0) {
                if (composerD.R(function4)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
        }
        if ((i8 & 9363) != 9362) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i15 != 0) {
                modifier4 = Modifier.INSTANCE;
                i14 = i11;
            } else {
                i14 = i11;
                modifier4 = modifier2;
            }
            if (i9 != 0) {
                h0VarL = l.l(0, 0, null, 7, null);
            } else {
                h0VarL = h0Var2;
            }
            if (i14 != 0) {
                str3 = "Crossfade";
            } else {
                str3 = str;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
            }
            b(s2.y(t6, str3, composerD, (i8 & 14) | ((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0), modifier4, h0VarL, null, function4, composerD, i8 & 58352, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str2 = str3;
            modifier3 = modifier4;
            h0Var3 = h0VarL;
        } else {
            composerD.r();
            modifier3 = modifier2;
            h0Var3 = h0Var2;
            str2 = str;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new a(t6, modifier3, h0Var3, str2, function3, i6, i7));
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0179  */
    /* JADX WARN: Code duplicated, block: B:105:0x018a  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a1 A[LOOP:0: B:103:0x0184->B:108:0x01a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:112:0x01af  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c0 A[LOOP:1: B:114:0x01be->B:115:0x01c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:120:0x020d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0219  */
    /* JADX WARN: Code duplicated, block: B:124:0x021d  */
    /* JADX WARN: Code duplicated, block: B:127:0x023c  */
    /* JADX WARN: Code duplicated, block: B:129:0x024a  */
    /* JADX WARN: Code duplicated, block: B:132:0x026e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0284  */
    /* JADX WARN: Code duplicated, block: B:135:0x028f  */
    /* JADX WARN: Code duplicated, block: B:139:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01a5 A[EDGE_INSN: B:147:0x01a5->B:110:0x01a5 BREAK  A[LOOP:0: B:103:0x0184->B:108:0x01a1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110  */
    /* JADX WARN: Code duplicated, block: B:84:0x011c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0135  */
    /* JADX WARN: Code duplicated, block: B:90:0x0140  */
    /* JADX WARN: Code duplicated, block: B:91:0x0142  */
    /* JADX WARN: Code duplicated, block: B:94:0x0149  */
    /* JADX WARN: Code duplicated, block: B:96:0x014f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0166  */
    public static final <T> void b(h2<T> h2Var, Modifier modifier, h0<Float> h0Var, Function1<? super T, ? extends Object> function1, Function3<? super T, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i6, int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        h0<Float> h0VarL;
        int i10;
        int i11;
        Function1<? super T, ? extends Object> function2;
        int i12;
        int i13;
        boolean z6;
        h0<Float> h0Var2;
        Function1<? super T, ? extends Object> function4;
        d3 d3VarF;
        Object objO;
        Composer.Companion companion;
        Object obj;
        SnapshotStateList snapshotStateList;
        Object objO2;
        t0 t0Var;
        int iHashCode;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        int size;
        int i14;
        Function2 function5;
        Iterator<T> it;
        int i15;
        int size2;
        int i16;
        boolean z7;
        Object objO3;
        Object objO4;
        Composer composerD = composer.D(-1877370462);
        if ((i7 & Integer.MIN_VALUE) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(h2Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i17 = i7 & 1;
        if (i17 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 2;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    h0VarL = h0Var;
                    if (composerD.R(h0VarL)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 4;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        function2 = function1;
                        if (composerD.R(function2)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i7 & 8) != 0) {
                        i8 |= 24576;
                    } else if ((i6 & 24576) == 0) {
                        if (composerD.R(function3)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 9363) != 9362) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i8 & 1)) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            h0VarL = l.l(0, 0, null, 7, null);
                        }
                        if (i11 != 0) {
                            objO4 = composerD.O();
                            if (objO4 == Composer.INSTANCE.a()) {
                                objO4 = b.f23543a;
                                composerD.I(objO4);
                            }
                            function2 = (Function1) objO4;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        obj = objO;
                        if (objO == companion.a()) {
                            SnapshotStateList snapshotStateListF = d0.f();
                            snapshotStateListF.add(h2Var.p());
                            composerD.I(snapshotStateListF);
                            obj = snapshotStateListF;
                        }
                        snapshotStateList = (SnapshotStateList) obj;
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = g1.c();
                            composerD.I(objO2);
                        }
                        t0Var = (t0) objO2;
                        if (Intrinsics.areEqual(h2Var.p(), h2Var.w())) {
                            composerD.v(321189832);
                            if (snapshotStateList.size() == 1 || !Intrinsics.areEqual(snapshotStateList.get(0), h2Var.w())) {
                                composerD.v(321324186);
                                if ((i8 & 14) == 4) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                objO3 = composerD.O();
                                if (z7 || objO3 == companion.a()) {
                                    objO3 = new c(h2Var);
                                    composerD.I(objO3);
                                }
                                CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                                t0Var.k();
                                composerD.t();
                            } else {
                                composerD.v(321514464);
                                composerD.t();
                            }
                            composerD.t();
                        } else {
                            composerD.v(321520416);
                            composerD.t();
                        }
                        if (t0Var.b(h2Var.w())) {
                            composerD.v(322323936);
                            composerD.t();
                        } else {
                            composerD.v(321581083);
                            it = snapshotStateList.iterator();
                            i15 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i15 = -1;
                                    break;
                                } else if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(h2Var.w()))) {
                                    break;
                                } else {
                                    i15++;
                                }
                            }
                            if (i15 == -1) {
                                snapshotStateList.add(h2Var.w());
                            } else {
                                snapshotStateList.set(i15, h2Var.w());
                            }
                            t0Var.k();
                            size2 = snapshotStateList.size();
                            for (i16 = 0; i16 < size2; i16++) {
                                T t6 = snapshotStateList.get(i16);
                                t0Var.x(t6, s1.v.e(-934471669, true, new d(h2Var, h0VarL, t6, function3), composerD, 54));
                            }
                            composerD.t();
                        }
                        u2.d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI = composerD.i();
                        Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier2);
                        w2.g.Companion companion2 = w2.g.INSTANCE;
                        function0A = companion2.a();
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
                        q3.b(composerA, d0VarI, companion2.e());
                        q3.b(composerA, c0VarI, companion2.g());
                        function2B = companion2.b();
                        if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE, companion2.f());
                        v vVar = v.f3649a;
                        composerD.v(-1312707512);
                        size = snapshotStateList.size();
                        for (i14 = 0; i14 < size; i14++) {
                            T t7 = snapshotStateList.get(i14);
                            composerD.T(1171574969, function2.invoke(t7));
                            function5 = (Function2) t0Var.e(t7);
                            if (function5 == null) {
                                composerD.v(1959122128);
                                composerD.t();
                            } else {
                                composerD.v(1171576145);
                                function5.invoke(composerD, 0);
                                composerD.t();
                            }
                            composerD.Y();
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    } else {
                        composerD.r();
                    }
                    h0Var2 = h0VarL;
                    function4 = function2;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new e(h2Var, modifier2, h0Var2, function4, function3, i6, i7));
                    }
                }
                i8 |= 3072;
                function2 = function1;
                if ((i7 & 8) != 0) {
                    i8 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        h0VarL = l.l(0, 0, null, 7, null);
                    }
                    if (i11 != 0) {
                        objO4 = composerD.O();
                        if (objO4 == Composer.INSTANCE.a()) {
                            objO4 = b.f23543a;
                            composerD.I(objO4);
                        }
                        function2 = (Function1) objO4;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    obj = objO;
                    if (objO == companion.a()) {
                        SnapshotStateList snapshotStateListF2 = d0.f();
                        snapshotStateListF2.add(h2Var.p());
                        composerD.I(snapshotStateListF2);
                        obj = snapshotStateListF2;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = g1.c();
                        composerD.I(objO2);
                    }
                    t0Var = (t0) objO2;
                    if (Intrinsics.areEqual(h2Var.p(), h2Var.w())) {
                        composerD.v(321189832);
                        if (snapshotStateList.size() == 1) {
                            composerD.v(321324186);
                            if ((i8 & 14) == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO3 = composerD.O();
                            if (z7) {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            } else {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                            t0Var.k();
                            composerD.t();
                        } else {
                            composerD.v(321324186);
                            if ((i8 & 14) == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO3 = composerD.O();
                            if (z7) {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            } else {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                            t0Var.k();
                            composerD.t();
                        }
                        composerD.t();
                    } else {
                        composerD.v(321520416);
                        composerD.t();
                    }
                    if (t0Var.b(h2Var.w())) {
                        composerD.v(321581083);
                        it = snapshotStateList.iterator();
                        i15 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i15 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(h2Var.w()))) {
                                    break;
                                    break;
                                }
                                i15++;
                            }
                        }
                        if (i15 == -1) {
                            snapshotStateList.add(h2Var.w());
                        } else {
                            snapshotStateList.set(i15, h2Var.w());
                        }
                        t0Var.k();
                        size2 = snapshotStateList.size();
                        while (i16 < size2) {
                            T t8 = snapshotStateList.get(i16);
                            t0Var.x(t8, s1.v.e(-934471669, true, new d(h2Var, h0VarL, t8, function3), composerD, 54));
                        }
                        composerD.t();
                    } else {
                        composerD.v(322323936);
                        composerD.t();
                    }
                    u2.d0 d0VarI2 = p.i(y1.e.INSTANCE.o(), false);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifier2);
                    w2.g.Companion companion3 = w2.g.INSTANCE;
                    function0A = companion3.a();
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
                    q3.b(composerA, d0VarI2, companion3.e());
                    q3.b(composerA, c0VarI2, companion3.g());
                    function2B = companion3.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE2, companion3.f());
                    v vVar2 = v.f3649a;
                    composerD.v(-1312707512);
                    size = snapshotStateList.size();
                    while (i14 < size) {
                        T t9 = snapshotStateList.get(i14);
                        composerD.T(1171574969, function2.invoke(t9));
                        function5 = (Function2) t0Var.e(t9);
                        if (function5 == null) {
                            composerD.v(1959122128);
                            composerD.t();
                        } else {
                            composerD.v(1171576145);
                            function5.invoke(composerD, 0);
                            composerD.t();
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                h0Var2 = h0VarL;
                function4 = function2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new e(h2Var, modifier2, h0Var2, function4, function3, i6, i7));
                }
            }
            i8 |= 384;
            h0VarL = h0Var;
            i11 = i7 & 4;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    function2 = function1;
                    if (composerD.R(function2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i7 & 8) != 0) {
                    i8 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        h0VarL = l.l(0, 0, null, 7, null);
                    }
                    if (i11 != 0) {
                        objO4 = composerD.O();
                        if (objO4 == Composer.INSTANCE.a()) {
                            objO4 = b.f23543a;
                            composerD.I(objO4);
                        }
                        function2 = (Function1) objO4;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    obj = objO;
                    if (objO == companion.a()) {
                        SnapshotStateList snapshotStateListF3 = d0.f();
                        snapshotStateListF3.add(h2Var.p());
                        composerD.I(snapshotStateListF3);
                        obj = snapshotStateListF3;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = g1.c();
                        composerD.I(objO2);
                    }
                    t0Var = (t0) objO2;
                    if (Intrinsics.areEqual(h2Var.p(), h2Var.w())) {
                        composerD.v(321189832);
                        if (snapshotStateList.size() == 1) {
                            composerD.v(321324186);
                            if ((i8 & 14) == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO3 = composerD.O();
                            if (z7) {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            } else {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                            t0Var.k();
                            composerD.t();
                        } else {
                            composerD.v(321324186);
                            if ((i8 & 14) == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO3 = composerD.O();
                            if (z7) {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            } else {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                            t0Var.k();
                            composerD.t();
                        }
                        composerD.t();
                    } else {
                        composerD.v(321520416);
                        composerD.t();
                    }
                    if (t0Var.b(h2Var.w())) {
                        composerD.v(321581083);
                        it = snapshotStateList.iterator();
                        i15 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i15 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(h2Var.w()))) {
                                    break;
                                    break;
                                }
                                i15++;
                            }
                        }
                        if (i15 == -1) {
                            snapshotStateList.add(h2Var.w());
                        } else {
                            snapshotStateList.set(i15, h2Var.w());
                        }
                        t0Var.k();
                        size2 = snapshotStateList.size();
                        while (i16 < size2) {
                            T t10 = snapshotStateList.get(i16);
                            t0Var.x(t10, s1.v.e(-934471669, true, new d(h2Var, h0VarL, t10, function3), composerD, 54));
                        }
                        composerD.t();
                    } else {
                        composerD.v(322323936);
                        composerD.t();
                    }
                    u2.d0 d0VarI3 = p.i(y1.e.INSTANCE.o(), false);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifier2);
                    w2.g.Companion companion4 = w2.g.INSTANCE;
                    function0A = companion4.a();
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
                    q3.b(composerA, d0VarI3, companion4.e());
                    q3.b(composerA, c0VarI3, companion4.g());
                    function2B = companion4.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE3, companion4.f());
                    v vVar3 = v.f3649a;
                    composerD.v(-1312707512);
                    size = snapshotStateList.size();
                    while (i14 < size) {
                        T t11 = snapshotStateList.get(i14);
                        composerD.T(1171574969, function2.invoke(t11));
                        function5 = (Function2) t0Var.e(t11);
                        if (function5 == null) {
                            composerD.v(1959122128);
                            composerD.t();
                        } else {
                            composerD.v(1171576145);
                            function5.invoke(composerD, 0);
                            composerD.t();
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                h0Var2 = h0VarL;
                function4 = function2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new e(h2Var, modifier2, h0Var2, function4, function3, i6, i7));
                }
            }
            i8 |= 3072;
            function2 = function1;
            if ((i7 & 8) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (composerD.R(function3)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    h0VarL = l.l(0, 0, null, 7, null);
                }
                if (i11 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.INSTANCE.a()) {
                        objO4 = b.f23543a;
                        composerD.I(objO4);
                    }
                    function2 = (Function1) objO4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                obj = objO;
                if (objO == companion.a()) {
                    SnapshotStateList snapshotStateListF4 = d0.f();
                    snapshotStateListF4.add(h2Var.p());
                    composerD.I(snapshotStateListF4);
                    obj = snapshotStateListF4;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = g1.c();
                    composerD.I(objO2);
                }
                t0Var = (t0) objO2;
                if (Intrinsics.areEqual(h2Var.p(), h2Var.w())) {
                    composerD.v(321189832);
                    if (snapshotStateList.size() == 1) {
                        composerD.v(321324186);
                        if ((i8 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO3 = composerD.O();
                        if (z7) {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        } else {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                        t0Var.k();
                        composerD.t();
                    } else {
                        composerD.v(321324186);
                        if ((i8 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO3 = composerD.O();
                        if (z7) {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        } else {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                        t0Var.k();
                        composerD.t();
                    }
                    composerD.t();
                } else {
                    composerD.v(321520416);
                    composerD.t();
                }
                if (t0Var.b(h2Var.w())) {
                    composerD.v(321581083);
                    it = snapshotStateList.iterator();
                    i15 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i15 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(h2Var.w()))) {
                                break;
                                break;
                            }
                            i15++;
                        }
                    }
                    if (i15 == -1) {
                        snapshotStateList.add(h2Var.w());
                    } else {
                        snapshotStateList.set(i15, h2Var.w());
                    }
                    t0Var.k();
                    size2 = snapshotStateList.size();
                    while (i16 < size2) {
                        T t12 = snapshotStateList.get(i16);
                        t0Var.x(t12, s1.v.e(-934471669, true, new d(h2Var, h0VarL, t12, function3), composerD, 54));
                    }
                    composerD.t();
                } else {
                    composerD.v(322323936);
                    composerD.t();
                }
                u2.d0 d0VarI4 = p.i(y1.e.INSTANCE.o(), false);
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifier2);
                w2.g.Companion companion5 = w2.g.INSTANCE;
                function0A = companion5.a();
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
                q3.b(composerA, d0VarI4, companion5.e());
                q3.b(composerA, c0VarI4, companion5.g());
                function2B = companion5.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE4, companion5.f());
                v vVar4 = v.f3649a;
                composerD.v(-1312707512);
                size = snapshotStateList.size();
                while (i14 < size) {
                    T t13 = snapshotStateList.get(i14);
                    composerD.T(1171574969, function2.invoke(t13));
                    function5 = (Function2) t0Var.e(t13);
                    if (function5 == null) {
                        composerD.v(1959122128);
                        composerD.t();
                    } else {
                        composerD.v(1171576145);
                        function5.invoke(composerD, 0);
                        composerD.t();
                    }
                    composerD.Y();
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            h0Var2 = h0VarL;
            function4 = function2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new e(h2Var, modifier2, h0Var2, function4, function3, i6, i7));
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 2;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                h0VarL = h0Var;
                if (composerD.R(h0VarL)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 4;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    function2 = function1;
                    if (composerD.R(function2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i7 & 8) != 0) {
                    i8 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        h0VarL = l.l(0, 0, null, 7, null);
                    }
                    if (i11 != 0) {
                        objO4 = composerD.O();
                        if (objO4 == Composer.INSTANCE.a()) {
                            objO4 = b.f23543a;
                            composerD.I(objO4);
                        }
                        function2 = (Function1) objO4;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    obj = objO;
                    if (objO == companion.a()) {
                        SnapshotStateList snapshotStateListF5 = d0.f();
                        snapshotStateListF5.add(h2Var.p());
                        composerD.I(snapshotStateListF5);
                        obj = snapshotStateListF5;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = g1.c();
                        composerD.I(objO2);
                    }
                    t0Var = (t0) objO2;
                    if (Intrinsics.areEqual(h2Var.p(), h2Var.w())) {
                        composerD.v(321189832);
                        if (snapshotStateList.size() == 1) {
                            composerD.v(321324186);
                            if ((i8 & 14) == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO3 = composerD.O();
                            if (z7) {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            } else {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                            t0Var.k();
                            composerD.t();
                        } else {
                            composerD.v(321324186);
                            if ((i8 & 14) == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO3 = composerD.O();
                            if (z7) {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            } else {
                                objO3 = new c(h2Var);
                                composerD.I(objO3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                            t0Var.k();
                            composerD.t();
                        }
                        composerD.t();
                    } else {
                        composerD.v(321520416);
                        composerD.t();
                    }
                    if (t0Var.b(h2Var.w())) {
                        composerD.v(321581083);
                        it = snapshotStateList.iterator();
                        i15 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i15 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(h2Var.w()))) {
                                    break;
                                    break;
                                }
                                i15++;
                            }
                        }
                        if (i15 == -1) {
                            snapshotStateList.add(h2Var.w());
                        } else {
                            snapshotStateList.set(i15, h2Var.w());
                        }
                        t0Var.k();
                        size2 = snapshotStateList.size();
                        while (i16 < size2) {
                            T t14 = snapshotStateList.get(i16);
                            t0Var.x(t14, s1.v.e(-934471669, true, new d(h2Var, h0VarL, t14, function3), composerD, 54));
                        }
                        composerD.t();
                    } else {
                        composerD.v(322323936);
                        composerD.t();
                    }
                    u2.d0 d0VarI5 = p.i(y1.e.INSTANCE.o(), false);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI5 = composerD.i();
                    Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifier2);
                    w2.g.Companion companion6 = w2.g.INSTANCE;
                    function0A = companion6.a();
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
                    q3.b(composerA, d0VarI5, companion6.e());
                    q3.b(composerA, c0VarI5, companion6.g());
                    function2B = companion6.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE5, companion6.f());
                    v vVar5 = v.f3649a;
                    composerD.v(-1312707512);
                    size = snapshotStateList.size();
                    while (i14 < size) {
                        T t15 = snapshotStateList.get(i14);
                        composerD.T(1171574969, function2.invoke(t15));
                        function5 = (Function2) t0Var.e(t15);
                        if (function5 == null) {
                            composerD.v(1959122128);
                            composerD.t();
                        } else {
                            composerD.v(1171576145);
                            function5.invoke(composerD, 0);
                            composerD.t();
                        }
                        composerD.Y();
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                h0Var2 = h0VarL;
                function4 = function2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new e(h2Var, modifier2, h0Var2, function4, function3, i6, i7));
                }
            }
            i8 |= 3072;
            function2 = function1;
            if ((i7 & 8) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (composerD.R(function3)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    h0VarL = l.l(0, 0, null, 7, null);
                }
                if (i11 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.INSTANCE.a()) {
                        objO4 = b.f23543a;
                        composerD.I(objO4);
                    }
                    function2 = (Function1) objO4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                obj = objO;
                if (objO == companion.a()) {
                    SnapshotStateList snapshotStateListF6 = d0.f();
                    snapshotStateListF6.add(h2Var.p());
                    composerD.I(snapshotStateListF6);
                    obj = snapshotStateListF6;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = g1.c();
                    composerD.I(objO2);
                }
                t0Var = (t0) objO2;
                if (Intrinsics.areEqual(h2Var.p(), h2Var.w())) {
                    composerD.v(321189832);
                    if (snapshotStateList.size() == 1) {
                        composerD.v(321324186);
                        if ((i8 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO3 = composerD.O();
                        if (z7) {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        } else {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                        t0Var.k();
                        composerD.t();
                    } else {
                        composerD.v(321324186);
                        if ((i8 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO3 = composerD.O();
                        if (z7) {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        } else {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                        t0Var.k();
                        composerD.t();
                    }
                    composerD.t();
                } else {
                    composerD.v(321520416);
                    composerD.t();
                }
                if (t0Var.b(h2Var.w())) {
                    composerD.v(321581083);
                    it = snapshotStateList.iterator();
                    i15 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i15 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(h2Var.w()))) {
                                break;
                                break;
                            }
                            i15++;
                        }
                    }
                    if (i15 == -1) {
                        snapshotStateList.add(h2Var.w());
                    } else {
                        snapshotStateList.set(i15, h2Var.w());
                    }
                    t0Var.k();
                    size2 = snapshotStateList.size();
                    while (i16 < size2) {
                        T t16 = snapshotStateList.get(i16);
                        t0Var.x(t16, s1.v.e(-934471669, true, new d(h2Var, h0VarL, t16, function3), composerD, 54));
                    }
                    composerD.t();
                } else {
                    composerD.v(322323936);
                    composerD.t();
                }
                u2.d0 d0VarI6 = p.i(y1.e.INSTANCE.o(), false);
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI6 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifier2);
                w2.g.Companion companion7 = w2.g.INSTANCE;
                function0A = companion7.a();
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
                q3.b(composerA, d0VarI6, companion7.e());
                q3.b(composerA, c0VarI6, companion7.g());
                function2B = companion7.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE6, companion7.f());
                v vVar6 = v.f3649a;
                composerD.v(-1312707512);
                size = snapshotStateList.size();
                while (i14 < size) {
                    T t17 = snapshotStateList.get(i14);
                    composerD.T(1171574969, function2.invoke(t17));
                    function5 = (Function2) t0Var.e(t17);
                    if (function5 == null) {
                        composerD.v(1959122128);
                        composerD.t();
                    } else {
                        composerD.v(1171576145);
                        function5.invoke(composerD, 0);
                        composerD.t();
                    }
                    composerD.Y();
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            h0Var2 = h0VarL;
            function4 = function2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new e(h2Var, modifier2, h0Var2, function4, function3, i6, i7));
            }
        }
        i8 |= 384;
        h0VarL = h0Var;
        i11 = i7 & 4;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                function2 = function1;
                if (composerD.R(function2)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i7 & 8) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (composerD.R(function3)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    h0VarL = l.l(0, 0, null, 7, null);
                }
                if (i11 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.INSTANCE.a()) {
                        objO4 = b.f23543a;
                        composerD.I(objO4);
                    }
                    function2 = (Function1) objO4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                obj = objO;
                if (objO == companion.a()) {
                    SnapshotStateList snapshotStateListF7 = d0.f();
                    snapshotStateListF7.add(h2Var.p());
                    composerD.I(snapshotStateListF7);
                    obj = snapshotStateListF7;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = g1.c();
                    composerD.I(objO2);
                }
                t0Var = (t0) objO2;
                if (Intrinsics.areEqual(h2Var.p(), h2Var.w())) {
                    composerD.v(321189832);
                    if (snapshotStateList.size() == 1) {
                        composerD.v(321324186);
                        if ((i8 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO3 = composerD.O();
                        if (z7) {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        } else {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                        t0Var.k();
                        composerD.t();
                    } else {
                        composerD.v(321324186);
                        if ((i8 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO3 = composerD.O();
                        if (z7) {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        } else {
                            objO3 = new c(h2Var);
                            composerD.I(objO3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                        t0Var.k();
                        composerD.t();
                    }
                    composerD.t();
                } else {
                    composerD.v(321520416);
                    composerD.t();
                }
                if (t0Var.b(h2Var.w())) {
                    composerD.v(321581083);
                    it = snapshotStateList.iterator();
                    i15 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i15 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(h2Var.w()))) {
                                break;
                                break;
                            }
                            i15++;
                        }
                    }
                    if (i15 == -1) {
                        snapshotStateList.add(h2Var.w());
                    } else {
                        snapshotStateList.set(i15, h2Var.w());
                    }
                    t0Var.k();
                    size2 = snapshotStateList.size();
                    while (i16 < size2) {
                        T t18 = snapshotStateList.get(i16);
                        t0Var.x(t18, s1.v.e(-934471669, true, new d(h2Var, h0VarL, t18, function3), composerD, 54));
                    }
                    composerD.t();
                } else {
                    composerD.v(322323936);
                    composerD.t();
                }
                u2.d0 d0VarI7 = p.i(y1.e.INSTANCE.o(), false);
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI7 = composerD.i();
                Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifier2);
                w2.g.Companion companion8 = w2.g.INSTANCE;
                function0A = companion8.a();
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
                q3.b(composerA, d0VarI7, companion8.e());
                q3.b(composerA, c0VarI7, companion8.g());
                function2B = companion8.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE7, companion8.f());
                v vVar7 = v.f3649a;
                composerD.v(-1312707512);
                size = snapshotStateList.size();
                while (i14 < size) {
                    T t19 = snapshotStateList.get(i14);
                    composerD.T(1171574969, function2.invoke(t19));
                    function5 = (Function2) t0Var.e(t19);
                    if (function5 == null) {
                        composerD.v(1959122128);
                        composerD.t();
                    } else {
                        composerD.v(1171576145);
                        function5.invoke(composerD, 0);
                        composerD.t();
                    }
                    composerD.Y();
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            h0Var2 = h0VarL;
            function4 = function2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new e(h2Var, modifier2, h0Var2, function4, function3, i6, i7));
            }
        }
        i8 |= 3072;
        function2 = function1;
        if ((i7 & 8) != 0) {
            i8 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (composerD.R(function3)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i8 |= i13;
        }
        if ((i8 & 9363) != 9362) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i17 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i9 != 0) {
                h0VarL = l.l(0, 0, null, 7, null);
            }
            if (i11 != 0) {
                objO4 = composerD.O();
                if (objO4 == Composer.INSTANCE.a()) {
                    objO4 = b.f23543a;
                    composerD.I(objO4);
                }
                function2 = (Function1) objO4;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
            }
            objO = composerD.O();
            companion = Composer.INSTANCE;
            obj = objO;
            if (objO == companion.a()) {
                SnapshotStateList snapshotStateListF8 = d0.f();
                snapshotStateListF8.add(h2Var.p());
                composerD.I(snapshotStateListF8);
                obj = snapshotStateListF8;
            }
            snapshotStateList = (SnapshotStateList) obj;
            objO2 = composerD.O();
            if (objO2 == companion.a()) {
                objO2 = g1.c();
                composerD.I(objO2);
            }
            t0Var = (t0) objO2;
            if (Intrinsics.areEqual(h2Var.p(), h2Var.w())) {
                composerD.v(321189832);
                if (snapshotStateList.size() == 1) {
                    composerD.v(321324186);
                    if ((i8 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO3 = composerD.O();
                    if (z7) {
                        objO3 = new c(h2Var);
                        composerD.I(objO3);
                    } else {
                        objO3 = new c(h2Var);
                        composerD.I(objO3);
                    }
                    CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                    t0Var.k();
                    composerD.t();
                } else {
                    composerD.v(321324186);
                    if ((i8 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO3 = composerD.O();
                    if (z7) {
                        objO3 = new c(h2Var);
                        composerD.I(objO3);
                    } else {
                        objO3 = new c(h2Var);
                        composerD.I(objO3);
                    }
                    CollectionsKt.removeAll(snapshotStateList, (Function1) objO3);
                    t0Var.k();
                    composerD.t();
                }
                composerD.t();
            } else {
                composerD.v(321520416);
                composerD.t();
            }
            if (t0Var.b(h2Var.w())) {
                composerD.v(321581083);
                it = snapshotStateList.iterator();
                i15 = 0;
                while (true) {
                    if (it.hasNext()) {
                        i15 = -1;
                        break;
                    } else {
                        if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(h2Var.w()))) {
                            break;
                            break;
                        }
                        i15++;
                    }
                }
                if (i15 == -1) {
                    snapshotStateList.add(h2Var.w());
                } else {
                    snapshotStateList.set(i15, h2Var.w());
                }
                t0Var.k();
                size2 = snapshotStateList.size();
                while (i16 < size2) {
                    T t110 = snapshotStateList.get(i16);
                    t0Var.x(t110, s1.v.e(-934471669, true, new d(h2Var, h0VarL, t110, function3), composerD, 54));
                }
                composerD.t();
            } else {
                composerD.v(322323936);
                composerD.t();
            }
            u2.d0 d0VarI8 = p.i(y1.e.INSTANCE.o(), false);
            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
            c0 c0VarI8 = composerD.i();
            Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifier2);
            w2.g.Companion companion9 = w2.g.INSTANCE;
            function0A = companion9.a();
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
            q3.b(composerA, d0VarI8, companion9.e());
            q3.b(composerA, c0VarI8, companion9.g());
            function2B = companion9.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE8, companion9.f());
            v vVar8 = v.f3649a;
            composerD.v(-1312707512);
            size = snapshotStateList.size();
            while (i14 < size) {
                T t111 = snapshotStateList.get(i14);
                composerD.T(1171574969, function2.invoke(t111));
                function5 = (Function2) t0Var.e(t111);
                if (function5 == null) {
                    composerD.v(1959122128);
                    composerD.t();
                } else {
                    composerD.v(1171576145);
                    function5.invoke(composerD, 0);
                    composerD.t();
                }
                composerD.Y();
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        h0Var2 = h0VarL;
        function4 = function2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new e(h2Var, modifier2, h0Var2, function4, function3, i6, i7));
        }
    }
}
