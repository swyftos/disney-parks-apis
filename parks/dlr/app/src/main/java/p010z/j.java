package p010z;

import a0.h0;
import a0.i2;
import a0.l;
import a0.o;
import a0.q3;
import a0.t2;
import a0.w2;
import androidx.collection.g1;
import androidx.collection.t0;
import androidx.compose.foundation.layout.q;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.g;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.h;
import p008n1.i0;
import p008n1.j4;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aU\u0010\f\u001a\u00020\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0083\u0001\u0010\u0013\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00110\t2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016²\u0006\f\u0010\u0015\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"T", "targetState", "Landroidx/compose/ui/e;", "modifier", "La0/h0;", "", "animationSpec", "", "label", "Lkotlin/Function1;", "", "content", "b", "(Ljava/lang/Object;Landroidx/compose/ui/e;La0/h0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "La0/i2;", "Lkotlin/ParameterName;", "name", "", "contentKey", "a", "(La0/i2;Landroidx/compose/ui/e;La0/h0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "alpha", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrossfade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,139:1\n1282#2,6:140\n1282#2,3:146\n1285#2,3:150\n1282#2,6:153\n1282#2,6:159\n1#3:149\n360#4,7:165\n35#5,5:172\n35#5,5:214\n70#6:177\n67#6,9:178\n77#6:222\n80#7,6:187\n87#7,3:202\n90#7,2:211\n94#7:221\n391#8,9:193\n400#8:213\n401#8,2:219\n4360#9,6:205\n*S KotlinDebug\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt\n*L\n101#1:140,6\n104#1:146,3\n104#1:150,3\n105#1:153,6\n110#1:159,6\n117#1:165,7\n124#1:172,5\n136#1:214,5\n135#1:177\n135#1:178,9\n135#1:222\n135#1:187,6\n135#1:202,3\n135#1:211,2\n135#1:221\n135#1:193,9\n135#1:213\n135#1:219,2\n135#1:205,6\n*E\n"})
public final class j {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends Lambda implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ T f23045l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f23046p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h0<Float> f23047q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f23048r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function3<T, m, Integer, Unit> f23049s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f23050t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f23051u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(T t5, androidx.compose.ui.e eVar, h0<Float> h0Var, String str, Function3<? super T, ? super m, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f23045l = t5;
            this.f23046p = eVar;
            this.f23047q = h0Var;
            this.f23048r = str;
            this.f23049s = function3;
            this.f23050t = i6;
            this.f23051u = i7;
        }

        public final void a(m mVar, int i6) {
            j.b(this.f23045l, this.f23046p, this.f23047q, this.f23048r, this.f23049s, mVar, b3.a(this.f23050t | 1), this.f23051u);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b<T> extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f23052l = new b();

        b() {
            super(1);
        }

        public final T invoke(T t5) {
            return t5;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "", "a", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class c<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ i2<T> f23053l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i2<T> i2Var) {
            super(1);
            this.f23053l = i2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(T t5) {
            return Boolean.valueOf(!Intrinsics.areEqual(t5, this.f23053l.w()));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "(Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nCrossfade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt$Crossfade$5$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,139:1\n1952#2:140\n1950#2:141\n1839#2,7:142\n1846#2,2:162\n1841#2,19:164\n1282#3,3:149\n1285#3,3:159\n1282#3,6:183\n604#4,7:152\n70#5:189\n67#5,9:190\n77#5:229\n80#6,6:199\n87#6,3:214\n90#6,2:223\n94#6:228\n391#7,9:205\n400#7,3:225\n4360#8,6:217\n85#9:230\n*S KotlinDebug\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt$Crossfade$5$1\n*L\n127#1:140\n127#1:141\n127#1:142,7\n127#1:162,2\n127#1:164,19\n127#1:149,3\n127#1:159,3\n130#1:183,6\n127#1:152,7\n130#1:189\n130#1:190,9\n130#1:229\n130#1:199,6\n130#1:214,3\n130#1:223,2\n130#1:228\n130#1:205,9\n130#1:225,3\n130#1:217,6\n127#1:230\n*E\n"})
    static final class d extends Lambda implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ i2<T> f23054l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ h0<Float> f23055p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ T f23056q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function3<T, m, Integer, Unit> f23057r;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "", "a", "(Landroidx/compose/ui/graphics/x0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<x0, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ v4<Float> f23058l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(v4<Float> v4Var) {
                super(1);
                this.f23058l = v4Var;
            }

            public final void a(x0 x0Var) {
                x0Var.c(d.c(this.f23058l));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((x0) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "La0/i2$b;", "La0/h0;", "", "a", "(La0/i2$b;Ln1/m;I)La0/h0;"}, k = 3, mv = {2, 0, 0})
        static final class b<T> extends Lambda implements Function3<i2.b<T>, m, Integer, h0<Float>> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ h0<Float> f23059l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(h0<Float> h0Var) {
                super(3);
                this.f23059l = h0Var;
            }

            public final h0<Float> a(i2.b<T> bVar, m mVar, int i6) {
                mVar.s(955869654);
                if (w.P()) {
                    w.Y(955869654, i6, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:126)");
                }
                h0<Float> h0Var = this.f23059l;
                if (w.P()) {
                    w.X();
                }
                mVar.q();
                return h0Var;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class c<T> implements Function0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i2 f23060a;

            public c(i2 i2Var) {
                this.f23060a = i2Var;
            }

            public final T invoke() {
                return (T) this.f23060a.w();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: z.j$d$d, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class C0286d<T> implements Function0<i2.b<T>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i2 f23061a;

            public C0286d(i2 i2Var) {
                this.f23061a = i2Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final i2.b<T> invoke() {
                return this.f23061a.u();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(i2<T> i2Var, h0<Float> h0Var, T t5, Function3<? super T, ? super m, ? super Integer, Unit> function3) {
            super(2);
            this.f23054l = i2Var;
            this.f23055p = h0Var;
            this.f23056q = t5;
            this.f23057r = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float c(v4<Float> v4Var) {
            return v4Var.getValue().floatValue();
        }

        public final void b(m mVar, int i6) {
            Object objP;
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-934471669, i6, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous> (Crossfade.kt:125)");
            }
            i2<T> i2Var = this.f23054l;
            b bVar = new b(this.f23055p);
            T t5 = this.f23056q;
            w2<Float, o> w2VarO = q3.O(FloatCompanionObject.INSTANCE);
            if (i2Var.B()) {
                mVar.s(1666853325);
                mVar.q();
                objP = i2Var.p();
            } else {
                mVar.s(1666599280);
                boolean zChanged = mVar.changed(i2Var);
                objP = mVar.N();
                if (zChanged || objP == m.INSTANCE.a()) {
                    g.Companion companion = g.INSTANCE;
                    g gVarD = companion.d();
                    Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
                    g gVarE = companion.e(gVarD);
                    try {
                        Object objP2 = i2Var.p();
                        companion.l(gVarD, gVarE, function1G);
                        mVar.G(objP2);
                        objP = objP2;
                    } catch (Throwable th) {
                        companion.l(gVarD, gVarE, function1G);
                        throw th;
                    }
                }
                mVar.q();
            }
            mVar.s(1378811975);
            if (w.P()) {
                w.Y(1378811975, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:127)");
            }
            float f6 = Intrinsics.areEqual(objP, t5) ? 1.0f : 0.0f;
            if (w.P()) {
                w.X();
            }
            mVar.q();
            Float fValueOf = Float.valueOf(f6);
            boolean zChanged2 = mVar.changed(i2Var);
            Object objN = mVar.N();
            if (zChanged2 || objN == m.INSTANCE.a()) {
                objN = j4.d(new c(i2Var));
                mVar.G(objN);
            }
            Object value = ((v4) objN).getValue();
            mVar.s(1378811975);
            if (w.P()) {
                w.Y(1378811975, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:127)");
            }
            float f7 = Intrinsics.areEqual(value, t5) ? 1.0f : 0.0f;
            if (w.P()) {
                w.X();
            }
            mVar.q();
            Float fValueOf2 = Float.valueOf(f7);
            boolean zChanged3 = mVar.changed(i2Var);
            Object objN2 = mVar.N();
            if (zChanged3 || objN2 == m.INSTANCE.a()) {
                objN2 = j4.d(new C0286d(i2Var));
                mVar.G(objN2);
            }
            v4 v4VarT = t2.t(i2Var, fValueOf, fValueOf2, (h0) bVar.invoke(((v4) objN2).getValue(), mVar, 0), w2VarO, "FloatAnimation", mVar, 0);
            androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
            boolean zChanged4 = mVar.changed(v4VarT);
            Object objN3 = mVar.N();
            if (zChanged4 || objN3 == m.INSTANCE.a()) {
                objN3 = new a(v4VarT);
                mVar.G(objN3);
            }
            androidx.compose.ui.e eVarA = w0.a(companion2, (Function1) objN3);
            Function3<T, m, Integer, Unit> function3 = this.f23057r;
            T t6 = this.f23056q;
            d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarA);
            z2.g.Companion companion3 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion3.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion3.e());
            z4.b(mVarA, i0VarF, companion3.g());
            Function2<z2.g, Integer, Unit> function2B = companion3.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, companion3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function3.invoke(t6, mVar, 0);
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e extends Lambda implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ i2<T> f23062l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f23063p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h0<Float> f23064q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f23065r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function3<T, m, Integer, Unit> f23066s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f23067t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f23068u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(i2<T> i2Var, androidx.compose.ui.e eVar, h0<Float> h0Var, Function1<? super T, ? extends Object> function1, Function3<? super T, ? super m, ? super Integer, Unit> function3, int i6, int i7) {
            super(2);
            this.f23062l = i2Var;
            this.f23063p = eVar;
            this.f23064q = h0Var;
            this.f23065r = function1;
            this.f23066s = function3;
            this.f23067t = i6;
            this.f23068u = i7;
        }

        public final void a(m mVar, int i6) {
            j.a(this.f23062l, this.f23063p, this.f23064q, this.f23065r, this.f23066s, mVar, b3.a(this.f23067t | 1), this.f23068u);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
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
    public static final <T> void a(@NotNull i2<T> i2Var, @Nullable androidx.compose.ui.e eVar, @Nullable h0<Float> h0Var, @Nullable Function1<? super T, ? extends Object> function1, @NotNull Function3<? super T, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, int i6, int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        h0<Float> h0VarL;
        int i10;
        int i11;
        Function1<? super T, ? extends Object> function2;
        int i12;
        int i13;
        boolean z5;
        h0<Float> h0Var2;
        Function1<? super T, ? extends Object> function4;
        w3 w3VarC;
        Object objN;
        m.Companion companion;
        Object obj;
        SnapshotStateList snapshotStateList;
        Object objN2;
        t0 t0Var;
        int iHashCode;
        Function0<z2.g> function0A;
        m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        int size;
        int i14;
        Function2 function5;
        Iterator<T> it;
        int i15;
        int size2;
        int i16;
        boolean z6;
        Object objN3;
        Object objN4;
        m mVarA2 = mVar.A(-1877370462);
        if ((i7 & androidx.customview.widget.a.INVALID_ID) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.changed(i2Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i17 = i7 & 1;
        if (i17 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 2;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    h0VarL = h0Var;
                    if (mVarA2.P(h0VarL)) {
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
                        if (mVarA2.P(function2)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i7 & 8) != 0) {
                        i8 |= 24576;
                    } else if ((i6 & 24576) == 0) {
                        if (mVarA2.P(function3)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 9363) != 9362) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA2.e(z5, i8 & 1)) {
                        if (i17 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            h0VarL = l.l(0, 0, null, 7, null);
                        }
                        if (i11 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == m.INSTANCE.a()) {
                                objN4 = b.f23052l;
                                mVarA2.G(objN4);
                            }
                            function2 = (Function1) objN4;
                        }
                        if (w.P()) {
                            w.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                        }
                        objN = mVarA2.N();
                        companion = m.INSTANCE;
                        obj = objN;
                        if (objN == companion.a()) {
                            SnapshotStateList snapshotStateListF = j4.f();
                            snapshotStateListF.add(i2Var.p());
                            mVarA2.G(snapshotStateListF);
                            obj = snapshotStateListF;
                        }
                        snapshotStateList = (SnapshotStateList) obj;
                        objN2 = mVarA2.N();
                        if (objN2 == companion.a()) {
                            objN2 = g1.c();
                            mVarA2.G(objN2);
                        }
                        t0Var = (t0) objN2;
                        if (Intrinsics.areEqual(i2Var.p(), i2Var.w())) {
                            mVarA2.s(321189832);
                            if (snapshotStateList.size() == 1 || !Intrinsics.areEqual(snapshotStateList.get(0), i2Var.w())) {
                                mVarA2.s(321324186);
                                if ((i8 & 14) == 4) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                objN3 = mVarA2.N();
                                if (z6 || objN3 == companion.a()) {
                                    objN3 = new c(i2Var);
                                    mVarA2.G(objN3);
                                }
                                CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                                t0Var.k();
                                mVarA2.q();
                            } else {
                                mVarA2.s(321514464);
                                mVarA2.q();
                            }
                            mVarA2.q();
                        } else {
                            mVarA2.s(321520416);
                            mVarA2.q();
                        }
                        if (t0Var.b(i2Var.w())) {
                            mVarA2.s(322323936);
                            mVarA2.q();
                        } else {
                            mVarA2.s(321581083);
                            it = snapshotStateList.iterator();
                            i15 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i15 = -1;
                                    break;
                                } else if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(i2Var.w()))) {
                                    break;
                                } else {
                                    i15++;
                                }
                            }
                            if (i15 == -1) {
                                snapshotStateList.add(i2Var.w());
                            } else {
                                snapshotStateList.set(i15, i2Var.w());
                            }
                            t0Var.k();
                            size2 = snapshotStateList.size();
                            for (i16 = 0; i16 < size2; i16++) {
                                T t5 = snapshotStateList.get(i16);
                                t0Var.x(t5, v.e(-934471669, true, new d(i2Var, h0VarL, t5, function3), mVarA2, 54));
                            }
                            mVarA2.q();
                        }
                        d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                        iHashCode = Long.hashCode(h.b(mVarA2, 0));
                        i0 i0VarF = mVarA2.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVar2);
                        z2.g.Companion companion2 = z2.g.INSTANCE;
                        function0A = companion2.a();
                        if (mVarA2.B() == null) {
                            h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.getInserting()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI, companion2.e());
                        z4.b(mVarA, i0VarF, companion2.g());
                        function2B = companion2.b();
                        if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE, companion2.f());
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                        mVarA2.s(-1312707512);
                        size = snapshotStateList.size();
                        for (i14 = 0; i14 < size; i14++) {
                            T t6 = snapshotStateList.get(i14);
                            mVarA2.R(1171574969, function2.invoke(t6));
                            function5 = (Function2) t0Var.e(t6);
                            if (function5 == null) {
                                mVarA2.s(1959122128);
                                mVarA2.q();
                            } else {
                                mVarA2.s(1171576145);
                                function5.invoke(mVarA2, 0);
                                mVarA2.q();
                            }
                            mVarA2.W();
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                    } else {
                        mVarA2.n();
                    }
                    h0Var2 = h0VarL;
                    function4 = function2;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new e(i2Var, eVar2, h0Var2, function4, function3, i6, i7));
                    }
                }
                i8 |= 3072;
                function2 = function1;
                if ((i7 & 8) != 0) {
                    i8 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (mVarA2.P(function3)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i17 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        h0VarL = l.l(0, 0, null, 7, null);
                    }
                    if (i11 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == m.INSTANCE.a()) {
                            objN4 = b.f23052l;
                            mVarA2.G(objN4);
                        }
                        function2 = (Function1) objN4;
                    }
                    if (w.P()) {
                        w.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                    }
                    objN = mVarA2.N();
                    companion = m.INSTANCE;
                    obj = objN;
                    if (objN == companion.a()) {
                        SnapshotStateList snapshotStateListF2 = j4.f();
                        snapshotStateListF2.add(i2Var.p());
                        mVarA2.G(snapshotStateListF2);
                        obj = snapshotStateListF2;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objN2 = mVarA2.N();
                    if (objN2 == companion.a()) {
                        objN2 = g1.c();
                        mVarA2.G(objN2);
                    }
                    t0Var = (t0) objN2;
                    if (Intrinsics.areEqual(i2Var.p(), i2Var.w())) {
                        mVarA2.s(321189832);
                        if (snapshotStateList.size() == 1) {
                            mVarA2.s(321324186);
                            if ((i8 & 14) == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z6) {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            } else {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                            t0Var.k();
                            mVarA2.q();
                        } else {
                            mVarA2.s(321324186);
                            if ((i8 & 14) == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z6) {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            } else {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                            t0Var.k();
                            mVarA2.q();
                        }
                        mVarA2.q();
                    } else {
                        mVarA2.s(321520416);
                        mVarA2.q();
                    }
                    if (t0Var.b(i2Var.w())) {
                        mVarA2.s(321581083);
                        it = snapshotStateList.iterator();
                        i15 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i15 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(i2Var.w()))) {
                                    break;
                                    break;
                                }
                                i15++;
                            }
                        }
                        if (i15 == -1) {
                            snapshotStateList.add(i2Var.w());
                        } else {
                            snapshotStateList.set(i15, i2Var.w());
                        }
                        t0Var.k();
                        size2 = snapshotStateList.size();
                        while (i16 < size2) {
                            T t7 = snapshotStateList.get(i16);
                            t0Var.x(t7, v.e(-934471669, true, new d(i2Var, h0VarL, t7, function3), mVarA2, 54));
                        }
                        mVarA2.q();
                    } else {
                        mVarA2.s(322323936);
                        mVarA2.q();
                    }
                    d0 d0VarI2 = q.i(b2.e.INSTANCE.o(), false);
                    iHashCode = Long.hashCode(h.b(mVarA2, 0));
                    i0 i0VarF2 = mVarA2.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVar2);
                    z2.g.Companion companion3 = z2.g.INSTANCE;
                    function0A = companion3.a();
                    if (mVarA2.B() == null) {
                        h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI2, companion3.e());
                    z4.b(mVarA, i0VarF2, companion3.g());
                    function2B = companion3.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE2, companion3.f());
                    androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                    mVarA2.s(-1312707512);
                    size = snapshotStateList.size();
                    while (i14 < size) {
                        T t8 = snapshotStateList.get(i14);
                        mVarA2.R(1171574969, function2.invoke(t8));
                        function5 = (Function2) t0Var.e(t8);
                        if (function5 == null) {
                            mVarA2.s(1959122128);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1171576145);
                            function5.invoke(mVarA2, 0);
                            mVarA2.q();
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA2.n();
                }
                h0Var2 = h0VarL;
                function4 = function2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new e(i2Var, eVar2, h0Var2, function4, function3, i6, i7));
                }
            }
            i8 |= 384;
            h0VarL = h0Var;
            i11 = i7 & 4;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    function2 = function1;
                    if (mVarA2.P(function2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i7 & 8) != 0) {
                    i8 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (mVarA2.P(function3)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i17 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        h0VarL = l.l(0, 0, null, 7, null);
                    }
                    if (i11 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == m.INSTANCE.a()) {
                            objN4 = b.f23052l;
                            mVarA2.G(objN4);
                        }
                        function2 = (Function1) objN4;
                    }
                    if (w.P()) {
                        w.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                    }
                    objN = mVarA2.N();
                    companion = m.INSTANCE;
                    obj = objN;
                    if (objN == companion.a()) {
                        SnapshotStateList snapshotStateListF3 = j4.f();
                        snapshotStateListF3.add(i2Var.p());
                        mVarA2.G(snapshotStateListF3);
                        obj = snapshotStateListF3;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objN2 = mVarA2.N();
                    if (objN2 == companion.a()) {
                        objN2 = g1.c();
                        mVarA2.G(objN2);
                    }
                    t0Var = (t0) objN2;
                    if (Intrinsics.areEqual(i2Var.p(), i2Var.w())) {
                        mVarA2.s(321189832);
                        if (snapshotStateList.size() == 1) {
                            mVarA2.s(321324186);
                            if ((i8 & 14) == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z6) {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            } else {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                            t0Var.k();
                            mVarA2.q();
                        } else {
                            mVarA2.s(321324186);
                            if ((i8 & 14) == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z6) {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            } else {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                            t0Var.k();
                            mVarA2.q();
                        }
                        mVarA2.q();
                    } else {
                        mVarA2.s(321520416);
                        mVarA2.q();
                    }
                    if (t0Var.b(i2Var.w())) {
                        mVarA2.s(321581083);
                        it = snapshotStateList.iterator();
                        i15 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i15 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(i2Var.w()))) {
                                    break;
                                    break;
                                }
                                i15++;
                            }
                        }
                        if (i15 == -1) {
                            snapshotStateList.add(i2Var.w());
                        } else {
                            snapshotStateList.set(i15, i2Var.w());
                        }
                        t0Var.k();
                        size2 = snapshotStateList.size();
                        while (i16 < size2) {
                            T t9 = snapshotStateList.get(i16);
                            t0Var.x(t9, v.e(-934471669, true, new d(i2Var, h0VarL, t9, function3), mVarA2, 54));
                        }
                        mVarA2.q();
                    } else {
                        mVarA2.s(322323936);
                        mVarA2.q();
                    }
                    d0 d0VarI3 = q.i(b2.e.INSTANCE.o(), false);
                    iHashCode = Long.hashCode(h.b(mVarA2, 0));
                    i0 i0VarF3 = mVarA2.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVar2);
                    z2.g.Companion companion4 = z2.g.INSTANCE;
                    function0A = companion4.a();
                    if (mVarA2.B() == null) {
                        h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI3, companion4.e());
                    z4.b(mVarA, i0VarF3, companion4.g());
                    function2B = companion4.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE3, companion4.f());
                    androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3820a;
                    mVarA2.s(-1312707512);
                    size = snapshotStateList.size();
                    while (i14 < size) {
                        T t10 = snapshotStateList.get(i14);
                        mVarA2.R(1171574969, function2.invoke(t10));
                        function5 = (Function2) t0Var.e(t10);
                        if (function5 == null) {
                            mVarA2.s(1959122128);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1171576145);
                            function5.invoke(mVarA2, 0);
                            mVarA2.q();
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA2.n();
                }
                h0Var2 = h0VarL;
                function4 = function2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new e(i2Var, eVar2, h0Var2, function4, function3, i6, i7));
                }
            }
            i8 |= 3072;
            function2 = function1;
            if ((i7 & 8) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA2.P(function3)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i17 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    h0VarL = l.l(0, 0, null, 7, null);
                }
                if (i11 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == m.INSTANCE.a()) {
                        objN4 = b.f23052l;
                        mVarA2.G(objN4);
                    }
                    function2 = (Function1) objN4;
                }
                if (w.P()) {
                    w.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                }
                objN = mVarA2.N();
                companion = m.INSTANCE;
                obj = objN;
                if (objN == companion.a()) {
                    SnapshotStateList snapshotStateListF4 = j4.f();
                    snapshotStateListF4.add(i2Var.p());
                    mVarA2.G(snapshotStateListF4);
                    obj = snapshotStateListF4;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objN2 = mVarA2.N();
                if (objN2 == companion.a()) {
                    objN2 = g1.c();
                    mVarA2.G(objN2);
                }
                t0Var = (t0) objN2;
                if (Intrinsics.areEqual(i2Var.p(), i2Var.w())) {
                    mVarA2.s(321189832);
                    if (snapshotStateList.size() == 1) {
                        mVarA2.s(321324186);
                        if ((i8 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z6) {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                        t0Var.k();
                        mVarA2.q();
                    } else {
                        mVarA2.s(321324186);
                        if ((i8 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z6) {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                        t0Var.k();
                        mVarA2.q();
                    }
                    mVarA2.q();
                } else {
                    mVarA2.s(321520416);
                    mVarA2.q();
                }
                if (t0Var.b(i2Var.w())) {
                    mVarA2.s(321581083);
                    it = snapshotStateList.iterator();
                    i15 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i15 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(i2Var.w()))) {
                                break;
                                break;
                            }
                            i15++;
                        }
                    }
                    if (i15 == -1) {
                        snapshotStateList.add(i2Var.w());
                    } else {
                        snapshotStateList.set(i15, i2Var.w());
                    }
                    t0Var.k();
                    size2 = snapshotStateList.size();
                    while (i16 < size2) {
                        T t11 = snapshotStateList.get(i16);
                        t0Var.x(t11, v.e(-934471669, true, new d(i2Var, h0VarL, t11, function3), mVarA2, 54));
                    }
                    mVarA2.q();
                } else {
                    mVarA2.s(322323936);
                    mVarA2.q();
                }
                d0 d0VarI4 = q.i(b2.e.INSTANCE.o(), false);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                i0 i0VarF4 = mVarA2.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVar2);
                z2.g.Companion companion5 = z2.g.INSTANCE;
                function0A = companion5.a();
                if (mVarA2.B() == null) {
                    h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI4, companion5.e());
                z4.b(mVarA, i0VarF4, companion5.g());
                function2B = companion5.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE4, companion5.f());
                androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3820a;
                mVarA2.s(-1312707512);
                size = snapshotStateList.size();
                while (i14 < size) {
                    T t12 = snapshotStateList.get(i14);
                    mVarA2.R(1171574969, function2.invoke(t12));
                    function5 = (Function2) t0Var.e(t12);
                    if (function5 == null) {
                        mVarA2.s(1959122128);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1171576145);
                        function5.invoke(mVarA2, 0);
                        mVarA2.q();
                    }
                    mVarA2.W();
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
            }
            h0Var2 = h0VarL;
            function4 = function2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new e(i2Var, eVar2, h0Var2, function4, function3, i6, i7));
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 2;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                h0VarL = h0Var;
                if (mVarA2.P(h0VarL)) {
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
                    if (mVarA2.P(function2)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i7 & 8) != 0) {
                    i8 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (mVarA2.P(function3)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA2.e(z5, i8 & 1)) {
                    if (i17 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        h0VarL = l.l(0, 0, null, 7, null);
                    }
                    if (i11 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == m.INSTANCE.a()) {
                            objN4 = b.f23052l;
                            mVarA2.G(objN4);
                        }
                        function2 = (Function1) objN4;
                    }
                    if (w.P()) {
                        w.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                    }
                    objN = mVarA2.N();
                    companion = m.INSTANCE;
                    obj = objN;
                    if (objN == companion.a()) {
                        SnapshotStateList snapshotStateListF5 = j4.f();
                        snapshotStateListF5.add(i2Var.p());
                        mVarA2.G(snapshotStateListF5);
                        obj = snapshotStateListF5;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objN2 = mVarA2.N();
                    if (objN2 == companion.a()) {
                        objN2 = g1.c();
                        mVarA2.G(objN2);
                    }
                    t0Var = (t0) objN2;
                    if (Intrinsics.areEqual(i2Var.p(), i2Var.w())) {
                        mVarA2.s(321189832);
                        if (snapshotStateList.size() == 1) {
                            mVarA2.s(321324186);
                            if ((i8 & 14) == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z6) {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            } else {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                            t0Var.k();
                            mVarA2.q();
                        } else {
                            mVarA2.s(321324186);
                            if ((i8 & 14) == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z6) {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            } else {
                                objN3 = new c(i2Var);
                                mVarA2.G(objN3);
                            }
                            CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                            t0Var.k();
                            mVarA2.q();
                        }
                        mVarA2.q();
                    } else {
                        mVarA2.s(321520416);
                        mVarA2.q();
                    }
                    if (t0Var.b(i2Var.w())) {
                        mVarA2.s(321581083);
                        it = snapshotStateList.iterator();
                        i15 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i15 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(i2Var.w()))) {
                                    break;
                                    break;
                                }
                                i15++;
                            }
                        }
                        if (i15 == -1) {
                            snapshotStateList.add(i2Var.w());
                        } else {
                            snapshotStateList.set(i15, i2Var.w());
                        }
                        t0Var.k();
                        size2 = snapshotStateList.size();
                        while (i16 < size2) {
                            T t13 = snapshotStateList.get(i16);
                            t0Var.x(t13, v.e(-934471669, true, new d(i2Var, h0VarL, t13, function3), mVarA2, 54));
                        }
                        mVarA2.q();
                    } else {
                        mVarA2.s(322323936);
                        mVarA2.q();
                    }
                    d0 d0VarI5 = q.i(b2.e.INSTANCE.o(), false);
                    iHashCode = Long.hashCode(h.b(mVarA2, 0));
                    i0 i0VarF5 = mVarA2.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVar2);
                    z2.g.Companion companion6 = z2.g.INSTANCE;
                    function0A = companion6.a();
                    if (mVarA2.B() == null) {
                        h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI5, companion6.e());
                    z4.b(mVarA, i0VarF5, companion6.g());
                    function2B = companion6.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE5, companion6.f());
                    androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.f3820a;
                    mVarA2.s(-1312707512);
                    size = snapshotStateList.size();
                    while (i14 < size) {
                        T t14 = snapshotStateList.get(i14);
                        mVarA2.R(1171574969, function2.invoke(t14));
                        function5 = (Function2) t0Var.e(t14);
                        if (function5 == null) {
                            mVarA2.s(1959122128);
                            mVarA2.q();
                        } else {
                            mVarA2.s(1171576145);
                            function5.invoke(mVarA2, 0);
                            mVarA2.q();
                        }
                        mVarA2.W();
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA2.n();
                }
                h0Var2 = h0VarL;
                function4 = function2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new e(i2Var, eVar2, h0Var2, function4, function3, i6, i7));
                }
            }
            i8 |= 3072;
            function2 = function1;
            if ((i7 & 8) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA2.P(function3)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i17 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    h0VarL = l.l(0, 0, null, 7, null);
                }
                if (i11 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == m.INSTANCE.a()) {
                        objN4 = b.f23052l;
                        mVarA2.G(objN4);
                    }
                    function2 = (Function1) objN4;
                }
                if (w.P()) {
                    w.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                }
                objN = mVarA2.N();
                companion = m.INSTANCE;
                obj = objN;
                if (objN == companion.a()) {
                    SnapshotStateList snapshotStateListF6 = j4.f();
                    snapshotStateListF6.add(i2Var.p());
                    mVarA2.G(snapshotStateListF6);
                    obj = snapshotStateListF6;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objN2 = mVarA2.N();
                if (objN2 == companion.a()) {
                    objN2 = g1.c();
                    mVarA2.G(objN2);
                }
                t0Var = (t0) objN2;
                if (Intrinsics.areEqual(i2Var.p(), i2Var.w())) {
                    mVarA2.s(321189832);
                    if (snapshotStateList.size() == 1) {
                        mVarA2.s(321324186);
                        if ((i8 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z6) {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                        t0Var.k();
                        mVarA2.q();
                    } else {
                        mVarA2.s(321324186);
                        if ((i8 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z6) {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                        t0Var.k();
                        mVarA2.q();
                    }
                    mVarA2.q();
                } else {
                    mVarA2.s(321520416);
                    mVarA2.q();
                }
                if (t0Var.b(i2Var.w())) {
                    mVarA2.s(321581083);
                    it = snapshotStateList.iterator();
                    i15 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i15 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(i2Var.w()))) {
                                break;
                                break;
                            }
                            i15++;
                        }
                    }
                    if (i15 == -1) {
                        snapshotStateList.add(i2Var.w());
                    } else {
                        snapshotStateList.set(i15, i2Var.w());
                    }
                    t0Var.k();
                    size2 = snapshotStateList.size();
                    while (i16 < size2) {
                        T t15 = snapshotStateList.get(i16);
                        t0Var.x(t15, v.e(-934471669, true, new d(i2Var, h0VarL, t15, function3), mVarA2, 54));
                    }
                    mVarA2.q();
                } else {
                    mVarA2.s(322323936);
                    mVarA2.q();
                }
                d0 d0VarI6 = q.i(b2.e.INSTANCE.o(), false);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                i0 i0VarF6 = mVarA2.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVar2);
                z2.g.Companion companion7 = z2.g.INSTANCE;
                function0A = companion7.a();
                if (mVarA2.B() == null) {
                    h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI6, companion7.e());
                z4.b(mVarA, i0VarF6, companion7.g());
                function2B = companion7.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE6, companion7.f());
                androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.f3820a;
                mVarA2.s(-1312707512);
                size = snapshotStateList.size();
                while (i14 < size) {
                    T t16 = snapshotStateList.get(i14);
                    mVarA2.R(1171574969, function2.invoke(t16));
                    function5 = (Function2) t0Var.e(t16);
                    if (function5 == null) {
                        mVarA2.s(1959122128);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1171576145);
                        function5.invoke(mVarA2, 0);
                        mVarA2.q();
                    }
                    mVarA2.W();
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
            }
            h0Var2 = h0VarL;
            function4 = function2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new e(i2Var, eVar2, h0Var2, function4, function3, i6, i7));
            }
        }
        i8 |= 384;
        h0VarL = h0Var;
        i11 = i7 & 4;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                function2 = function1;
                if (mVarA2.P(function2)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i7 & 8) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA2.P(function3)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i17 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    h0VarL = l.l(0, 0, null, 7, null);
                }
                if (i11 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == m.INSTANCE.a()) {
                        objN4 = b.f23052l;
                        mVarA2.G(objN4);
                    }
                    function2 = (Function1) objN4;
                }
                if (w.P()) {
                    w.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                }
                objN = mVarA2.N();
                companion = m.INSTANCE;
                obj = objN;
                if (objN == companion.a()) {
                    SnapshotStateList snapshotStateListF7 = j4.f();
                    snapshotStateListF7.add(i2Var.p());
                    mVarA2.G(snapshotStateListF7);
                    obj = snapshotStateListF7;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objN2 = mVarA2.N();
                if (objN2 == companion.a()) {
                    objN2 = g1.c();
                    mVarA2.G(objN2);
                }
                t0Var = (t0) objN2;
                if (Intrinsics.areEqual(i2Var.p(), i2Var.w())) {
                    mVarA2.s(321189832);
                    if (snapshotStateList.size() == 1) {
                        mVarA2.s(321324186);
                        if ((i8 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z6) {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                        t0Var.k();
                        mVarA2.q();
                    } else {
                        mVarA2.s(321324186);
                        if ((i8 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z6) {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new c(i2Var);
                            mVarA2.G(objN3);
                        }
                        CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                        t0Var.k();
                        mVarA2.q();
                    }
                    mVarA2.q();
                } else {
                    mVarA2.s(321520416);
                    mVarA2.q();
                }
                if (t0Var.b(i2Var.w())) {
                    mVarA2.s(321581083);
                    it = snapshotStateList.iterator();
                    i15 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i15 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(i2Var.w()))) {
                                break;
                                break;
                            }
                            i15++;
                        }
                    }
                    if (i15 == -1) {
                        snapshotStateList.add(i2Var.w());
                    } else {
                        snapshotStateList.set(i15, i2Var.w());
                    }
                    t0Var.k();
                    size2 = snapshotStateList.size();
                    while (i16 < size2) {
                        T t17 = snapshotStateList.get(i16);
                        t0Var.x(t17, v.e(-934471669, true, new d(i2Var, h0VarL, t17, function3), mVarA2, 54));
                    }
                    mVarA2.q();
                } else {
                    mVarA2.s(322323936);
                    mVarA2.q();
                }
                d0 d0VarI7 = q.i(b2.e.INSTANCE.o(), false);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                i0 i0VarF7 = mVarA2.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVar2);
                z2.g.Companion companion8 = z2.g.INSTANCE;
                function0A = companion8.a();
                if (mVarA2.B() == null) {
                    h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI7, companion8.e());
                z4.b(mVarA, i0VarF7, companion8.g());
                function2B = companion8.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE7, companion8.f());
                androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.f3820a;
                mVarA2.s(-1312707512);
                size = snapshotStateList.size();
                while (i14 < size) {
                    T t18 = snapshotStateList.get(i14);
                    mVarA2.R(1171574969, function2.invoke(t18));
                    function5 = (Function2) t0Var.e(t18);
                    if (function5 == null) {
                        mVarA2.s(1959122128);
                        mVarA2.q();
                    } else {
                        mVarA2.s(1171576145);
                        function5.invoke(mVarA2, 0);
                        mVarA2.q();
                    }
                    mVarA2.W();
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
            }
            h0Var2 = h0VarL;
            function4 = function2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new e(i2Var, eVar2, h0Var2, function4, function3, i6, i7));
            }
        }
        i8 |= 3072;
        function2 = function1;
        if ((i7 & 8) != 0) {
            i8 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (mVarA2.P(function3)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i8 |= i13;
        }
        if ((i8 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA2.e(z5, i8 & 1)) {
            if (i17 != 0) {
                eVar2 = androidx.compose.ui.e.INSTANCE;
            }
            if (i9 != 0) {
                h0VarL = l.l(0, 0, null, 7, null);
            }
            if (i11 != 0) {
                objN4 = mVarA2.N();
                if (objN4 == m.INSTANCE.a()) {
                    objN4 = b.f23052l;
                    mVarA2.G(objN4);
                }
                function2 = (Function1) objN4;
            }
            if (w.P()) {
                w.Y(-1877370462, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
            }
            objN = mVarA2.N();
            companion = m.INSTANCE;
            obj = objN;
            if (objN == companion.a()) {
                SnapshotStateList snapshotStateListF8 = j4.f();
                snapshotStateListF8.add(i2Var.p());
                mVarA2.G(snapshotStateListF8);
                obj = snapshotStateListF8;
            }
            snapshotStateList = (SnapshotStateList) obj;
            objN2 = mVarA2.N();
            if (objN2 == companion.a()) {
                objN2 = g1.c();
                mVarA2.G(objN2);
            }
            t0Var = (t0) objN2;
            if (Intrinsics.areEqual(i2Var.p(), i2Var.w())) {
                mVarA2.s(321189832);
                if (snapshotStateList.size() == 1) {
                    mVarA2.s(321324186);
                    if ((i8 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z6) {
                        objN3 = new c(i2Var);
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new c(i2Var);
                        mVarA2.G(objN3);
                    }
                    CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                    t0Var.k();
                    mVarA2.q();
                } else {
                    mVarA2.s(321324186);
                    if ((i8 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z6) {
                        objN3 = new c(i2Var);
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new c(i2Var);
                        mVarA2.G(objN3);
                    }
                    CollectionsKt.removeAll(snapshotStateList, (Function1) objN3);
                    t0Var.k();
                    mVarA2.q();
                }
                mVarA2.q();
            } else {
                mVarA2.s(321520416);
                mVarA2.q();
            }
            if (t0Var.b(i2Var.w())) {
                mVarA2.s(321581083);
                it = snapshotStateList.iterator();
                i15 = 0;
                while (true) {
                    if (it.hasNext()) {
                        i15 = -1;
                        break;
                    } else {
                        if (Intrinsics.areEqual(function2.invoke(it.next()), function2.invoke(i2Var.w()))) {
                            break;
                            break;
                        }
                        i15++;
                    }
                }
                if (i15 == -1) {
                    snapshotStateList.add(i2Var.w());
                } else {
                    snapshotStateList.set(i15, i2Var.w());
                }
                t0Var.k();
                size2 = snapshotStateList.size();
                while (i16 < size2) {
                    T t19 = snapshotStateList.get(i16);
                    t0Var.x(t19, v.e(-934471669, true, new d(i2Var, h0VarL, t19, function3), mVarA2, 54));
                }
                mVarA2.q();
            } else {
                mVarA2.s(322323936);
                mVarA2.q();
            }
            d0 d0VarI8 = q.i(b2.e.INSTANCE.o(), false);
            iHashCode = Long.hashCode(h.b(mVarA2, 0));
            i0 i0VarF8 = mVarA2.f();
            androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVar2);
            z2.g.Companion companion9 = z2.g.INSTANCE;
            function0A = companion9.a();
            if (mVarA2.B() == null) {
                h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarI8, companion9.e());
            z4.b(mVarA, i0VarF8, companion9.g());
            function2B = companion9.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE8, companion9.f());
            androidx.compose.foundation.layout.w wVar8 = androidx.compose.foundation.layout.w.f3820a;
            mVarA2.s(-1312707512);
            size = snapshotStateList.size();
            while (i14 < size) {
                T t110 = snapshotStateList.get(i14);
                mVarA2.R(1171574969, function2.invoke(t110));
                function5 = (Function2) t0Var.e(t110);
                if (function5 == null) {
                    mVarA2.s(1959122128);
                    mVarA2.q();
                } else {
                    mVarA2.s(1171576145);
                    function5.invoke(mVarA2, 0);
                    mVarA2.q();
                }
                mVarA2.W();
            }
            mVarA2.q();
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA2.n();
        }
        h0Var2 = h0VarL;
        function4 = function2;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new e(i2Var, eVar2, h0Var2, function4, function3, i6, i7));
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
    public static final <T> void b(T t5, @Nullable androidx.compose.ui.e eVar, @Nullable h0<Float> h0Var, @Nullable String str, @NotNull Function3<? super T, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, int i6, int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        h0<Float> h0Var2;
        int i10;
        int i11;
        int i12;
        Function3<? super T, ? super m, ? super Integer, Unit> function4;
        int i13;
        boolean z5;
        androidx.compose.ui.e eVar3;
        h0<Float> h0Var3;
        String str2;
        w3 w3VarC;
        int i14;
        androidx.compose.ui.e eVar4;
        h0<Float> h0VarL;
        String str3;
        m mVarA = mVar.A(-513216493);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? mVarA.changed(t5) : mVarA.P(t5) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i15 = i7 & 2;
        if (i15 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    h0Var2 = h0Var;
                    if (mVarA.P(h0Var2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        if (mVarA.changed(str)) {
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
                            if (mVarA.P(function4)) {
                                i13 = 16384;
                            } else {
                                i13 = 8192;
                            }
                            i8 |= i13;
                        }
                    }
                    if ((i8 & 9363) != 9362) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                            i14 = i11;
                        } else {
                            i14 = i11;
                            eVar4 = eVar2;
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
                        if (w.P()) {
                            w.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                        }
                        a(t2.z(t5, str3, mVarA, (i8 & 14) | ((i8 >> 6) & 112), 0), eVar4, h0VarL, null, function4, mVarA, i8 & 58352, 4);
                        if (w.P()) {
                            w.X();
                        }
                        str2 = str3;
                        eVar3 = eVar4;
                        h0Var3 = h0VarL;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        h0Var3 = h0Var2;
                        str2 = str;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new a(t5, eVar3, h0Var3, str2, function3, i6, i7));
                    }
                }
                i8 |= 3072;
                if ((i7 & 16) != 0) {
                    i8 |= 24576;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i6 & 24576) == 0) {
                        if (mVarA.P(function4)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i14 = i11;
                    } else {
                        i14 = i11;
                        eVar4 = eVar2;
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
                    if (w.P()) {
                        w.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    a(t2.z(t5, str3, mVarA, (i8 & 14) | ((i8 >> 6) & 112), 0), eVar4, h0VarL, null, function4, mVarA, i8 & 58352, 4);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    h0Var3 = h0VarL;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    h0Var3 = h0Var2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new a(t5, eVar3, h0Var3, str2, function3, i6, i7));
                }
            }
            i8 |= 384;
            h0Var2 = h0Var;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    if (mVarA.changed(str)) {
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
                        if (mVarA.P(function4)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i14 = i11;
                    } else {
                        i14 = i11;
                        eVar4 = eVar2;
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
                    if (w.P()) {
                        w.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    a(t2.z(t5, str3, mVarA, (i8 & 14) | ((i8 >> 6) & 112), 0), eVar4, h0VarL, null, function4, mVarA, i8 & 58352, 4);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    h0Var3 = h0VarL;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    h0Var3 = h0Var2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new a(t5, eVar3, h0Var3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            if ((i7 & 16) != 0) {
                i8 |= 24576;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 24576) == 0) {
                    if (mVarA.P(function4)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                    i14 = i11;
                } else {
                    i14 = i11;
                    eVar4 = eVar2;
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
                if (w.P()) {
                    w.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                a(t2.z(t5, str3, mVarA, (i8 & 14) | ((i8 >> 6) & 112), 0), eVar4, h0VarL, null, function4, mVarA, i8 & 58352, 4);
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                h0Var3 = h0VarL;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                h0Var3 = h0Var2;
                str2 = str;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new a(t5, eVar3, h0Var3, str2, function3, i6, i7));
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                h0Var2 = h0Var;
                if (mVarA.P(h0Var2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    if (mVarA.changed(str)) {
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
                        if (mVarA.P(function4)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                        i14 = i11;
                    } else {
                        i14 = i11;
                        eVar4 = eVar2;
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
                    if (w.P()) {
                        w.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    a(t2.z(t5, str3, mVarA, (i8 & 14) | ((i8 >> 6) & 112), 0), eVar4, h0VarL, null, function4, mVarA, i8 & 58352, 4);
                    if (w.P()) {
                        w.X();
                    }
                    str2 = str3;
                    eVar3 = eVar4;
                    h0Var3 = h0VarL;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    h0Var3 = h0Var2;
                    str2 = str;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new a(t5, eVar3, h0Var3, str2, function3, i6, i7));
                }
            }
            i8 |= 3072;
            if ((i7 & 16) != 0) {
                i8 |= 24576;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i6 & 24576) == 0) {
                    if (mVarA.P(function4)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                    i14 = i11;
                } else {
                    i14 = i11;
                    eVar4 = eVar2;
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
                if (w.P()) {
                    w.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                a(t2.z(t5, str3, mVarA, (i8 & 14) | ((i8 >> 6) & 112), 0), eVar4, h0VarL, null, function4, mVarA, i8 & 58352, 4);
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                h0Var3 = h0VarL;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                h0Var3 = h0Var2;
                str2 = str;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new a(t5, eVar3, h0Var3, str2, function3, i6, i7));
            }
        }
        i8 |= 384;
        h0Var2 = h0Var;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                if (mVarA.changed(str)) {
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
                    if (mVarA.P(function4)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                    i14 = i11;
                } else {
                    i14 = i11;
                    eVar4 = eVar2;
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
                if (w.P()) {
                    w.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                a(t2.z(t5, str3, mVarA, (i8 & 14) | ((i8 >> 6) & 112), 0), eVar4, h0VarL, null, function4, mVarA, i8 & 58352, 4);
                if (w.P()) {
                    w.X();
                }
                str2 = str3;
                eVar3 = eVar4;
                h0Var3 = h0VarL;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                h0Var3 = h0Var2;
                str2 = str;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new a(t5, eVar3, h0Var3, str2, function3, i6, i7));
            }
        }
        i8 |= 3072;
        if ((i7 & 16) != 0) {
            i8 |= 24576;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i6 & 24576) == 0) {
                if (mVarA.P(function4)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
        }
        if ((i8 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            if (i15 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
                i14 = i11;
            } else {
                i14 = i11;
                eVar4 = eVar2;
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
            if (w.P()) {
                w.Y(-513216493, i8, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
            }
            a(t2.z(t5, str3, mVarA, (i8 & 14) | ((i8 >> 6) & 112), 0), eVar4, h0VarL, null, function4, mVarA, i8 & 58352, 4);
            if (w.P()) {
                w.X();
            }
            str2 = str3;
            eVar3 = eVar4;
            h0Var3 = h0VarL;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            h0Var3 = h0Var2;
            str2 = str;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new a(t5, eVar3, h0Var3, str2, function3, i6, i7));
        }
    }
}
