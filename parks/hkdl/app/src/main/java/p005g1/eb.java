package p005g1;

import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.v3;
import androidx.compose.foundation.layout.x3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.m;
import com.baidu.location.LocationConst;
import h1.s1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.c0;
import p008k1.d3;
import p008k1.k2;
import p008k1.o1;
import p008k1.q3;
import u2.d0;
import u2.e0;
import u2.w0;
import u3.b;
import u3.h;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0095\u0001\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001ak\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "topBar", "bottomBar", "snackbarHost", "floatingActionButton", "Lg1/z6;", "floatingActionButtonPosition", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/s3;", "contentWindowInsets", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/r2;", "content", "f", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IJJLandroidx/compose/foundation/layout/s3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "fabPosition", "snackbar", "fab", "g", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/s3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Lu3/h;", "a", "F", "FabSpacing", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,364:1\n1282#2,6:365\n1282#2,6:371\n1282#2,6:377\n1282#2,6:383\n1282#2,6:389\n1282#2,6:395\n1282#2,6:401\n1282#2,6:407\n1282#2,6:413\n1#3:419\n113#4:420\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt\n*L\n95#1:365,6\n98#1:371,6\n143#1:377,6\n159#1:383,6\n160#1:389,6\n161#1:395,6\n163#1:401,6\n164#1:407,6\n165#1:413,6\n355#1:420\n*E\n"})
public final class eb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13129a = h.h(16);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<r2, Composer, Integer, Unit> f13132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13133d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13134e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ s1 f13135f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13136g;

        /* JADX WARN: Multi-variable type inference failed */
        a(int i6, Function2<? super Composer, ? super Integer, Unit> function2, Function3<? super r2, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, s1 s1Var, Function2<? super Composer, ? super Integer, Unit> function6) {
            this.f13130a = i6;
            this.f13131b = function2;
            this.f13132c = function3;
            this.f13133d = function4;
            this.f13134e = function5;
            this.f13135f = s1Var;
            this.f13136g = function6;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(848889571, i6, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:104)");
            }
            eb.g(this.f13130a, this.f13131b, this.f13132c, this.f13133d, this.f13134e, this.f13135f, this.f13136g, composer, 0);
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
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bodyContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bodyContent$1$1\n*L\n163#1:365\n163#1:366,10\n163#1:406\n163#1:376,6\n163#1:391,3\n163#1:400,2\n163#1:405\n163#1:382,9\n163#1:402,3\n163#1:394,6\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<r2, Composer, Integer, Unit> f13137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f13138b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super r2, ? super Composer, ? super Integer, Unit> function3, d dVar) {
            this.f13137a = function3;
            this.f13138b = dVar;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1776388365, i6, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:162)");
            }
            Function3<r2, Composer, Integer, Unit> function3 = this.f13137a;
            d dVar = this.f13138b;
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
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
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            v vVar = v.f3649a;
            function3.invoke(dVar, composer, 6);
            composer.l();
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
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bottomBarContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bottomBarContent$1$1\n*L\n164#1:365\n164#1:366,10\n164#1:406\n164#1:376,6\n164#1:391,3\n164#1:400,2\n164#1:405\n164#1:382,9\n164#1:402,3\n164#1:394,6\n*E\n"})
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13139a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f13139a = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1731662488, i6, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:163)");
            }
            Function2<Composer, Integer, Unit> function2 = this.f13139a;
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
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
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            v vVar = v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bR+\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"g1/eb$d", "Landroidx/compose/foundation/layout/r2;", "Lu3/t;", "layoutDirection", "Lu3/h;", "c", "(Lu3/t;)F", "d", "()F", "b", "a", "<set-?>", "Lk1/o1;", "e", "()Landroidx/compose/foundation/layout/r2;", "f", "(Landroidx/compose/foundation/layout/r2;)V", "paddingHolder", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$contentPadding$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,364:1\n113#2:365\n85#3:366\n117#3,2:367\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$contentPadding$1$1\n*L\n145#1:365\n145#1:366\n145#1:367,2\n*E\n"})
    public static final class d implements r2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final o1 paddingHolder = k0.d(o2.e(h.h(0)), null, 2, null);

        d() {
        }

        @Override // androidx.compose.foundation.layout.r2
        /* JADX INFO: renamed from: a */
        public float getBottom() {
            return e().getBottom();
        }

        @Override // androidx.compose.foundation.layout.r2
        public float b(t layoutDirection) {
            return e().b(layoutDirection);
        }

        @Override // androidx.compose.foundation.layout.r2
        public float c(t layoutDirection) {
            return e().c(layoutDirection);
        }

        @Override // androidx.compose.foundation.layout.r2
        /* JADX INFO: renamed from: d */
        public float getTop() {
            return e().getTop();
        }

        public final r2 e() {
            return (r2) this.paddingHolder.getValue();
        }

        public final void f(r2 r2Var) {
            this.paddingHolder.setValue(r2Var);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$fabContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$fabContent$1$1\n*L\n161#1:365\n161#1:366,10\n161#1:406\n161#1:376,6\n161#1:391,3\n161#1:400,2\n161#1:405\n161#1:382,9\n161#1:402,3\n161#1:394,6\n*E\n"})
    static final class e implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13141a;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f13141a = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(338600263, i6, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:160)");
            }
            Function2<Composer, Integer, Unit> function2 = this.f13141a;
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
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
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            v vVar = v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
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
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$snackbarContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$snackbarContent$1$1\n*L\n160#1:365\n160#1:366,10\n160#1:406\n160#1:376,6\n160#1:391,3\n160#1:400,2\n160#1:405\n160#1:382,9\n160#1:402,3\n160#1:394,6\n*E\n"})
    static final class f implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13142a;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f13142a = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(418899191, i6, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:159)");
            }
            Function2<Composer, Integer, Unit> function2 = this.f13142a;
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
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
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            v vVar = v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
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
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$topBarContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$topBarContent$1$1\n*L\n159#1:365\n159#1:366,10\n159#1:406\n159#1:376,6\n159#1:391,3\n159#1:400,2\n159#1:405\n159#1:382,9\n159#1:402,3\n159#1:394,6\n*E\n"})
    static final class g implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13143a;

        /* JADX WARN: Multi-variable type inference failed */
        g(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f13143a = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(605195056, i6, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:158)");
            }
            Function2<Composer, Integer, Unit> function2 = this.f13143a;
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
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
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            v vVar = v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0116  */
    /* JADX WARN: Code duplicated, block: B:102:0x011b  */
    /* JADX WARN: Code duplicated, block: B:104:0x011f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0127  */
    /* JADX WARN: Code duplicated, block: B:107:0x012a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0138  */
    /* JADX WARN: Code duplicated, block: B:112:0x013a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0143  */
    /* JADX WARN: Code duplicated, block: B:117:0x0150  */
    /* JADX WARN: Code duplicated, block: B:130:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0182  */
    /* JADX WARN: Code duplicated, block: B:132:0x0185  */
    /* JADX WARN: Code duplicated, block: B:134:0x0189  */
    /* JADX WARN: Code duplicated, block: B:135:0x0190  */
    /* JADX WARN: Code duplicated, block: B:137:0x0193  */
    /* JADX WARN: Code duplicated, block: B:138:0x019a  */
    /* JADX WARN: Code duplicated, block: B:140:0x019d  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:147:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:163:0x0202  */
    /* JADX WARN: Code duplicated, block: B:164:0x020e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0219  */
    /* JADX WARN: Code duplicated, block: B:169:0x021f  */
    /* JADX WARN: Code duplicated, block: B:175:0x022c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0234  */
    /* JADX WARN: Code duplicated, block: B:180:0x0248  */
    /* JADX WARN: Code duplicated, block: B:182:0x024e  */
    /* JADX WARN: Code duplicated, block: B:188:0x025d  */
    /* JADX WARN: Code duplicated, block: B:190:0x0265  */
    /* JADX WARN: Code duplicated, block: B:193:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:195:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:198:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x010e  */
    public static final void f(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, int i6, long j6, long j7, s3 s3Var, final Function3<? super r2, ? super Composer, ? super Integer, Unit> function6, Composer composer, final int i7, final int i8) {
        int i9;
        Function2<? super Composer, ? super Integer, Unit> function7;
        int i10;
        Function2<? super Composer, ? super Integer, Unit> function8;
        int i11;
        int i12;
        Function2<? super Composer, ? super Integer, Unit> function9;
        int i13;
        int i14;
        Function2<? super Composer, ? super Integer, Unit> function10;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z6;
        Composer composer2;
        final Modifier modifier2;
        final s3 s3Var2;
        final Function2<? super Composer, ? super Integer, Unit> function11;
        final Function2<? super Composer, ? super Integer, Unit> function12;
        final Function2<? super Composer, ? super Integer, Unit> function13;
        final Function2<? super Composer, ? super Integer, Unit> function14;
        final int i19;
        final long j8;
        final long j9;
        d3 d3VarF;
        Modifier modifier3;
        Function2<? super Composer, ? super Integer, Unit> function2B;
        Function2<? super Composer, ? super Integer, Unit> function2C;
        Function2<? super Composer, ? super Integer, Unit> function2D;
        Function2<? super Composer, ? super Integer, Unit> function2A;
        int iA;
        long background;
        long jG;
        final s3 s3VarA;
        long j10;
        boolean z7;
        Object objO;
        final s1 s1Var;
        boolean zChanged;
        Object objO2;
        int i20;
        int i21;
        Composer composerD = composer.D(-1211482744);
        int i22 = i8 & 1;
        if (i22 != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = (composerD.changed(modifier) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        int i23 = i8 & 2;
        if (i23 == 0) {
            if ((i7 & 48) == 0) {
                function7 = function2;
                i9 |= composerD.R(function7) ? 32 : 16;
            }
            i10 = i8 & 4;
            if (i10 != 0) {
                if ((i7 & 384) == 0) {
                    function8 = function3;
                    if (composerD.R(function8)) {
                        i11 = 256;
                    } else {
                        i11 = 128;
                    }
                    i9 |= i11;
                }
                i12 = i8 & 8;
                if (i12 != 0) {
                    if ((i7 & 3072) == 0) {
                        function9 = function4;
                        if (composerD.R(function9)) {
                            i13 = 2048;
                        } else {
                            i13 = 1024;
                        }
                        i9 |= i13;
                    }
                    i14 = i8 & 16;
                    if (i14 != 0) {
                        if ((i7 & 24576) == 0) {
                            function10 = function5;
                            if (composerD.R(function10)) {
                                i15 = 16384;
                            } else {
                                i15 = 8192;
                            }
                            i9 |= i15;
                        }
                        i16 = i8 & 32;
                        if (i16 != 0) {
                            i9 |= 196608;
                        } else if ((i7 & 196608) == 0) {
                            if (composerD.z(i6)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i9 |= i17;
                        }
                        if ((i7 & 1572864) != 0) {
                            if ((i8 & 64) == 0 || !composerD.A(j6)) {
                                i21 = 524288;
                            } else {
                                i21 = 1048576;
                            }
                            i9 |= i21;
                        }
                        if ((i7 & 12582912) != 0) {
                            if ((i8 & 128) == 0 || !composerD.A(j7)) {
                                i20 = 4194304;
                            } else {
                                i20 = 8388608;
                            }
                            i9 |= i20;
                        }
                        if ((i7 & 100663296) != 0) {
                            i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
                        }
                        if ((i8 & 512) != 0) {
                            if ((i7 & 805306368) == 0) {
                                if (composerD.R(function6)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i9 |= i18;
                            }
                            if ((i9 & 306783379) != 306783378) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                composerD.S();
                                if ((i7 & 1) != 0 || composerD.s()) {
                                    if (i22 != 0) {
                                        modifier3 = Modifier.INSTANCE;
                                    } else {
                                        modifier3 = modifier;
                                    }
                                    if (i23 != 0) {
                                        function2B = h2.f13445a.b();
                                    } else {
                                        function2B = function7;
                                    }
                                    if (i10 != 0) {
                                        function2C = h2.f13445a.c();
                                    } else {
                                        function2C = function8;
                                    }
                                    if (i12 != 0) {
                                        function2D = h2.f13445a.d();
                                    } else {
                                        function2D = function9;
                                    }
                                    if (i14 != 0) {
                                        function2A = h2.f13445a.a();
                                    } else {
                                        function2A = function10;
                                    }
                                    if (i16 != 0) {
                                        iA = z6.INSTANCE.a();
                                    } else {
                                        iA = i6;
                                    }
                                    if ((i8 & 64) != 0) {
                                        i9 &= -3670017;
                                        background = u7.f14993a.a(composerD, 6).getBackground();
                                    } else {
                                        background = j6;
                                    }
                                    if ((i8 & 128) != 0) {
                                        jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                        i9 &= -29360129;
                                    } else {
                                        jG = j7;
                                    }
                                    if ((i8 & 256) != 0) {
                                        s3VarA = ya.f15464a.a(composerD, 6);
                                        i9 &= -234881025;
                                    } else {
                                        s3VarA = s3Var;
                                    }
                                    j10 = jG;
                                } else {
                                    composerD.r();
                                    if ((i8 & 64) != 0) {
                                        i9 &= -3670017;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                    }
                                    if ((i8 & 256) != 0) {
                                        i9 &= -234881025;
                                    }
                                    modifier3 = modifier;
                                    iA = i6;
                                    background = j6;
                                    function2B = function7;
                                    function2C = function8;
                                    function2D = function9;
                                    function2A = function10;
                                    j10 = j7;
                                    s3VarA = s3Var;
                                }
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                                }
                                int i24 = (234881024 & i9) ^ r19;
                                z7 = (i24 <= 67108864 && composerD.changed(s3VarA)) || (i9 & r19) == 67108864;
                                objO = composerD.O();
                                if (z7 || objO == Composer.INSTANCE.a()) {
                                    objO = new s1(s3VarA);
                                    composerD.I(objO);
                                }
                                s1Var = (s1) objO;
                                long j11 = background;
                                zChanged = composerD.changed(s1Var) | ((i24 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                                objO2 = composerD.O();
                                if (zChanged || objO2 == Composer.INSTANCE.a()) {
                                    objO2 = new Function1() { // from class: g1.za
                                        public final Object invoke(Object obj) {
                                            return eb.k(s1Var, s3VarA, (s3) obj);
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                int i25 = i9 >> 12;
                                composer2 = composerD;
                                pd.c(x3.f(modifier3, (Function1) objO2), null, j11, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i25 & 896) | 12582912 | (i25 & 7168), 114);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                modifier2 = modifier3;
                                function11 = function2B;
                                function12 = function2C;
                                function13 = function2D;
                                function14 = function2A;
                                i19 = iA;
                                s3Var2 = s3VarA;
                                j8 = j11;
                                j9 = j10;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                modifier2 = modifier;
                                s3Var2 = s3Var;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                function14 = function10;
                                i19 = i6;
                                j8 = j6;
                                j9 = j7;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.ab
                                    public final Object invoke(Object obj, Object obj2) {
                                        return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i9 |= 805306368;
                        if ((i9 & 306783379) != 306783378) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i7 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i23 != 0) {
                                    function2B = h2.f13445a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = h2.f13445a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = h2.f13445a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = h2.f13445a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = z6.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = u7.f14993a.a(composerD, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    s3VarA = ya.f15464a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    s3VarA = s3Var;
                                }
                                j10 = jG;
                            } else {
                                if (i22 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i23 != 0) {
                                    function2B = h2.f13445a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = h2.f13445a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = h2.f13445a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = h2.f13445a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = z6.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = u7.f14993a.a(composerD, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    s3VarA = ya.f15464a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    s3VarA = s3Var;
                                }
                                j10 = jG;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                            }
                            int i26 = (234881024 & i9) ^ r19;
                            if (i26 <= 67108864) {
                            }
                            objO = composerD.O();
                            if (z7) {
                                objO = new s1(s3VarA);
                                composerD.I(objO);
                            } else {
                                objO = new s1(s3VarA);
                                composerD.I(objO);
                            }
                            s1Var = (s1) objO;
                            long j12 = background;
                            zChanged = composerD.changed(s1Var) | ((i26 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                            objO2 = composerD.O();
                            if (zChanged) {
                                objO2 = new Function1() { // from class: g1.za
                                    public final Object invoke(Object obj) {
                                        return eb.k(s1Var, s3VarA, (s3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: g1.za
                                    public final Object invoke(Object obj) {
                                        return eb.k(s1Var, s3VarA, (s3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            int i27 = i9 >> 12;
                            composer2 = composerD;
                            pd.c(x3.f(modifier3, (Function1) objO2), null, j12, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i27 & 896) | 12582912 | (i27 & 7168), 114);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier2 = modifier3;
                            function11 = function2B;
                            function12 = function2C;
                            function13 = function2D;
                            function14 = function2A;
                            i19 = iA;
                            s3Var2 = s3VarA;
                            j8 = j12;
                            j9 = j10;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            modifier2 = modifier;
                            s3Var2 = s3Var;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function10;
                            i19 = i6;
                            j8 = j6;
                            j9 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ab
                                public final Object invoke(Object obj, Object obj2) {
                                    return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 24576;
                    function10 = function5;
                    i16 = i8 & 32;
                    if (i16 != 0) {
                        i9 |= 196608;
                    } else if ((i7 & 196608) == 0) {
                        if (composerD.z(i6)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i9 |= i17;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 64) == 0) {
                            i21 = 524288;
                        } else {
                            i21 = 524288;
                        }
                        i9 |= i21;
                    }
                    if ((i7 & 12582912) != 0) {
                        if ((i8 & 128) == 0) {
                            i20 = 4194304;
                        } else {
                            i20 = 4194304;
                        }
                        i9 |= i20;
                    }
                    if ((i7 & 100663296) != 0) {
                        i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
                    }
                    if ((i8 & 512) != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (composerD.R(function6)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i9 |= i18;
                        }
                        if ((i9 & 306783379) != 306783378) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i7 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i23 != 0) {
                                    function2B = h2.f13445a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = h2.f13445a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = h2.f13445a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = h2.f13445a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = z6.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = u7.f14993a.a(composerD, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    s3VarA = ya.f15464a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    s3VarA = s3Var;
                                }
                                j10 = jG;
                            } else {
                                if (i22 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i23 != 0) {
                                    function2B = h2.f13445a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = h2.f13445a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = h2.f13445a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = h2.f13445a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = z6.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = u7.f14993a.a(composerD, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    s3VarA = ya.f15464a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    s3VarA = s3Var;
                                }
                                j10 = jG;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                            }
                            int i28 = (234881024 & i9) ^ r19;
                            if (i28 <= 67108864) {
                            }
                            objO = composerD.O();
                            if (z7) {
                                objO = new s1(s3VarA);
                                composerD.I(objO);
                            } else {
                                objO = new s1(s3VarA);
                                composerD.I(objO);
                            }
                            s1Var = (s1) objO;
                            long j13 = background;
                            zChanged = composerD.changed(s1Var) | ((i28 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                            objO2 = composerD.O();
                            if (zChanged) {
                                objO2 = new Function1() { // from class: g1.za
                                    public final Object invoke(Object obj) {
                                        return eb.k(s1Var, s3VarA, (s3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: g1.za
                                    public final Object invoke(Object obj) {
                                        return eb.k(s1Var, s3VarA, (s3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            int i29 = i9 >> 12;
                            composer2 = composerD;
                            pd.c(x3.f(modifier3, (Function1) objO2), null, j13, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i29 & 896) | 12582912 | (i29 & 7168), 114);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier2 = modifier3;
                            function11 = function2B;
                            function12 = function2C;
                            function13 = function2D;
                            function14 = function2A;
                            i19 = iA;
                            s3Var2 = s3VarA;
                            j8 = j13;
                            j9 = j10;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            modifier2 = modifier;
                            s3Var2 = s3Var;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function10;
                            i19 = i6;
                            j8 = j6;
                            j9 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ab
                                public final Object invoke(Object obj, Object obj2) {
                                    return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i9 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i210 = (234881024 & i9) ^ r19;
                        if (i210 <= 67108864) {
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        } else {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        }
                        s1Var = (s1) objO;
                        long j14 = background;
                        zChanged = composerD.changed(s1Var) | ((i210 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                        objO2 = composerD.O();
                        if (zChanged) {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i211 = i9 >> 12;
                        composer2 = composerD;
                        pd.c(x3.f(modifier3, (Function1) objO2), null, j14, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i211 & 896) | 12582912 | (i211 & 7168), 114);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        s3Var2 = s3VarA;
                        j8 = j14;
                        j9 = j10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        s3Var2 = s3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ab
                            public final Object invoke(Object obj, Object obj2) {
                                return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 3072;
                function9 = function4;
                i14 = i8 & 16;
                if (i14 != 0) {
                    if ((i7 & 24576) == 0) {
                        function10 = function5;
                        if (composerD.R(function10)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i9 |= i15;
                    }
                    i16 = i8 & 32;
                    if (i16 != 0) {
                        i9 |= 196608;
                    } else if ((i7 & 196608) == 0) {
                        if (composerD.z(i6)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i9 |= i17;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 64) == 0) {
                            i21 = 524288;
                        } else {
                            i21 = 524288;
                        }
                        i9 |= i21;
                    }
                    if ((i7 & 12582912) != 0) {
                        if ((i8 & 128) == 0) {
                            i20 = 4194304;
                        } else {
                            i20 = 4194304;
                        }
                        i9 |= i20;
                    }
                    if ((i7 & 100663296) != 0) {
                        i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
                    }
                    if ((i8 & 512) != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (composerD.R(function6)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i9 |= i18;
                        }
                        if ((i9 & 306783379) != 306783378) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i7 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i23 != 0) {
                                    function2B = h2.f13445a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = h2.f13445a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = h2.f13445a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = h2.f13445a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = z6.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = u7.f14993a.a(composerD, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    s3VarA = ya.f15464a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    s3VarA = s3Var;
                                }
                                j10 = jG;
                            } else {
                                if (i22 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i23 != 0) {
                                    function2B = h2.f13445a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = h2.f13445a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = h2.f13445a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = h2.f13445a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = z6.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = u7.f14993a.a(composerD, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    s3VarA = ya.f15464a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    s3VarA = s3Var;
                                }
                                j10 = jG;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                            }
                            int i212 = (234881024 & i9) ^ r19;
                            if (i212 <= 67108864) {
                            }
                            objO = composerD.O();
                            if (z7) {
                                objO = new s1(s3VarA);
                                composerD.I(objO);
                            } else {
                                objO = new s1(s3VarA);
                                composerD.I(objO);
                            }
                            s1Var = (s1) objO;
                            long j15 = background;
                            zChanged = composerD.changed(s1Var) | ((i212 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                            objO2 = composerD.O();
                            if (zChanged) {
                                objO2 = new Function1() { // from class: g1.za
                                    public final Object invoke(Object obj) {
                                        return eb.k(s1Var, s3VarA, (s3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: g1.za
                                    public final Object invoke(Object obj) {
                                        return eb.k(s1Var, s3VarA, (s3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            int i213 = i9 >> 12;
                            composer2 = composerD;
                            pd.c(x3.f(modifier3, (Function1) objO2), null, j15, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i213 & 896) | 12582912 | (i213 & 7168), 114);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier2 = modifier3;
                            function11 = function2B;
                            function12 = function2C;
                            function13 = function2D;
                            function14 = function2A;
                            i19 = iA;
                            s3Var2 = s3VarA;
                            j8 = j15;
                            j9 = j10;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            modifier2 = modifier;
                            s3Var2 = s3Var;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function10;
                            i19 = i6;
                            j8 = j6;
                            j9 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ab
                                public final Object invoke(Object obj, Object obj2) {
                                    return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i9 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i214 = (234881024 & i9) ^ r19;
                        if (i214 <= 67108864) {
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        } else {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        }
                        s1Var = (s1) objO;
                        long j16 = background;
                        zChanged = composerD.changed(s1Var) | ((i214 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                        objO2 = composerD.O();
                        if (zChanged) {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i215 = i9 >> 12;
                        composer2 = composerD;
                        pd.c(x3.f(modifier3, (Function1) objO2), null, j16, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i215 & 896) | 12582912 | (i215 & 7168), 114);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        s3Var2 = s3VarA;
                        j8 = j16;
                        j9 = j10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        s3Var2 = s3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ab
                            public final Object invoke(Object obj, Object obj2) {
                                return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                function10 = function5;
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                } else if ((i7 & 196608) == 0) {
                    if (composerD.z(i6)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i9 |= i17;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 64) == 0) {
                        i21 = 524288;
                    } else {
                        i21 = 524288;
                    }
                    i9 |= i21;
                }
                if ((i7 & 12582912) != 0) {
                    if ((i8 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i9 |= i20;
                }
                if ((i7 & 100663296) != 0) {
                    i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (composerD.R(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i216 = (234881024 & i9) ^ r19;
                        if (i216 <= 67108864) {
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        } else {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        }
                        s1Var = (s1) objO;
                        long j17 = background;
                        zChanged = composerD.changed(s1Var) | ((i216 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                        objO2 = composerD.O();
                        if (zChanged) {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i217 = i9 >> 12;
                        composer2 = composerD;
                        pd.c(x3.f(modifier3, (Function1) objO2), null, j17, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i217 & 896) | 12582912 | (i217 & 7168), 114);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        s3Var2 = s3VarA;
                        j8 = j17;
                        j9 = j10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        s3Var2 = s3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ab
                            public final Object invoke(Object obj, Object obj2) {
                                return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i218 = (234881024 & i9) ^ r19;
                    if (i218 <= 67108864) {
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    } else {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    }
                    s1Var = (s1) objO;
                    long j18 = background;
                    zChanged = composerD.changed(s1Var) | ((i218 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i219 = i9 >> 12;
                    composer2 = composerD;
                    pd.c(x3.f(modifier3, (Function1) objO2), null, j18, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i219 & 896) | 12582912 | (i219 & 7168), 114);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    s3Var2 = s3VarA;
                    j8 = j18;
                    j9 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    s3Var2 = s3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ab
                        public final Object invoke(Object obj, Object obj2) {
                            return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 384;
            function8 = function3;
            i12 = i8 & 8;
            if (i12 != 0) {
                if ((i7 & 3072) == 0) {
                    function9 = function4;
                    if (composerD.R(function9)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i9 |= i13;
                }
                i14 = i8 & 16;
                if (i14 != 0) {
                    if ((i7 & 24576) == 0) {
                        function10 = function5;
                        if (composerD.R(function10)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i9 |= i15;
                    }
                    i16 = i8 & 32;
                    if (i16 != 0) {
                        i9 |= 196608;
                    } else if ((i7 & 196608) == 0) {
                        if (composerD.z(i6)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i9 |= i17;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 64) == 0) {
                            i21 = 524288;
                        } else {
                            i21 = 524288;
                        }
                        i9 |= i21;
                    }
                    if ((i7 & 12582912) != 0) {
                        if ((i8 & 128) == 0) {
                            i20 = 4194304;
                        } else {
                            i20 = 4194304;
                        }
                        i9 |= i20;
                    }
                    if ((i7 & 100663296) != 0) {
                        i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
                    }
                    if ((i8 & 512) != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (composerD.R(function6)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i9 |= i18;
                        }
                        if ((i9 & 306783379) != 306783378) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i7 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i23 != 0) {
                                    function2B = h2.f13445a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = h2.f13445a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = h2.f13445a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = h2.f13445a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = z6.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = u7.f14993a.a(composerD, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    s3VarA = ya.f15464a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    s3VarA = s3Var;
                                }
                                j10 = jG;
                            } else {
                                if (i22 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i23 != 0) {
                                    function2B = h2.f13445a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = h2.f13445a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = h2.f13445a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = h2.f13445a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = z6.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = u7.f14993a.a(composerD, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    s3VarA = ya.f15464a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    s3VarA = s3Var;
                                }
                                j10 = jG;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                            }
                            int i2110 = (234881024 & i9) ^ r19;
                            if (i2110 <= 67108864) {
                            }
                            objO = composerD.O();
                            if (z7) {
                                objO = new s1(s3VarA);
                                composerD.I(objO);
                            } else {
                                objO = new s1(s3VarA);
                                composerD.I(objO);
                            }
                            s1Var = (s1) objO;
                            long j19 = background;
                            zChanged = composerD.changed(s1Var) | ((i2110 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                            objO2 = composerD.O();
                            if (zChanged) {
                                objO2 = new Function1() { // from class: g1.za
                                    public final Object invoke(Object obj) {
                                        return eb.k(s1Var, s3VarA, (s3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: g1.za
                                    public final Object invoke(Object obj) {
                                        return eb.k(s1Var, s3VarA, (s3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            int i2111 = i9 >> 12;
                            composer2 = composerD;
                            pd.c(x3.f(modifier3, (Function1) objO2), null, j19, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i2111 & 896) | 12582912 | (i2111 & 7168), 114);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier2 = modifier3;
                            function11 = function2B;
                            function12 = function2C;
                            function13 = function2D;
                            function14 = function2A;
                            i19 = iA;
                            s3Var2 = s3VarA;
                            j8 = j19;
                            j9 = j10;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            modifier2 = modifier;
                            s3Var2 = s3Var;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function10;
                            i19 = i6;
                            j8 = j6;
                            j9 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ab
                                public final Object invoke(Object obj, Object obj2) {
                                    return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i9 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i2112 = (234881024 & i9) ^ r19;
                        if (i2112 <= 67108864) {
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        } else {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        }
                        s1Var = (s1) objO;
                        long j110 = background;
                        zChanged = composerD.changed(s1Var) | ((i2112 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                        objO2 = composerD.O();
                        if (zChanged) {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i2113 = i9 >> 12;
                        composer2 = composerD;
                        pd.c(x3.f(modifier3, (Function1) objO2), null, j110, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i2113 & 896) | 12582912 | (i2113 & 7168), 114);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        s3Var2 = s3VarA;
                        j8 = j110;
                        j9 = j10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        s3Var2 = s3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ab
                            public final Object invoke(Object obj, Object obj2) {
                                return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                function10 = function5;
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                } else if ((i7 & 196608) == 0) {
                    if (composerD.z(i6)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i9 |= i17;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 64) == 0) {
                        i21 = 524288;
                    } else {
                        i21 = 524288;
                    }
                    i9 |= i21;
                }
                if ((i7 & 12582912) != 0) {
                    if ((i8 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i9 |= i20;
                }
                if ((i7 & 100663296) != 0) {
                    i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (composerD.R(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i2114 = (234881024 & i9) ^ r19;
                        if (i2114 <= 67108864) {
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        } else {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        }
                        s1Var = (s1) objO;
                        long j111 = background;
                        zChanged = composerD.changed(s1Var) | ((i2114 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                        objO2 = composerD.O();
                        if (zChanged) {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i2115 = i9 >> 12;
                        composer2 = composerD;
                        pd.c(x3.f(modifier3, (Function1) objO2), null, j111, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i2115 & 896) | 12582912 | (i2115 & 7168), 114);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        s3Var2 = s3VarA;
                        j8 = j111;
                        j9 = j10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        s3Var2 = s3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ab
                            public final Object invoke(Object obj, Object obj2) {
                                return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i2116 = (234881024 & i9) ^ r19;
                    if (i2116 <= 67108864) {
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    } else {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    }
                    s1Var = (s1) objO;
                    long j112 = background;
                    zChanged = composerD.changed(s1Var) | ((i2116 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i2117 = i9 >> 12;
                    composer2 = composerD;
                    pd.c(x3.f(modifier3, (Function1) objO2), null, j112, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i2117 & 896) | 12582912 | (i2117 & 7168), 114);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    s3Var2 = s3VarA;
                    j8 = j112;
                    j9 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    s3Var2 = s3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ab
                        public final Object invoke(Object obj, Object obj2) {
                            return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            function9 = function4;
            i14 = i8 & 16;
            if (i14 != 0) {
                if ((i7 & 24576) == 0) {
                    function10 = function5;
                    if (composerD.R(function10)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                } else if ((i7 & 196608) == 0) {
                    if (composerD.z(i6)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i9 |= i17;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 64) == 0) {
                        i21 = 524288;
                    } else {
                        i21 = 524288;
                    }
                    i9 |= i21;
                }
                if ((i7 & 12582912) != 0) {
                    if ((i8 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i9 |= i20;
                }
                if ((i7 & 100663296) != 0) {
                    i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (composerD.R(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i2118 = (234881024 & i9) ^ r19;
                        if (i2118 <= 67108864) {
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        } else {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        }
                        s1Var = (s1) objO;
                        long j113 = background;
                        zChanged = composerD.changed(s1Var) | ((i2118 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                        objO2 = composerD.O();
                        if (zChanged) {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i2119 = i9 >> 12;
                        composer2 = composerD;
                        pd.c(x3.f(modifier3, (Function1) objO2), null, j113, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i2119 & 896) | 12582912 | (i2119 & 7168), 114);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        s3Var2 = s3VarA;
                        j8 = j113;
                        j9 = j10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        s3Var2 = s3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ab
                            public final Object invoke(Object obj, Object obj2) {
                                return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i21110 = (234881024 & i9) ^ r19;
                    if (i21110 <= 67108864) {
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    } else {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    }
                    s1Var = (s1) objO;
                    long j114 = background;
                    zChanged = composerD.changed(s1Var) | ((i21110 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i21111 = i9 >> 12;
                    composer2 = composerD;
                    pd.c(x3.f(modifier3, (Function1) objO2), null, j114, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i21111 & 896) | 12582912 | (i21111 & 7168), 114);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    s3Var2 = s3VarA;
                    j8 = j114;
                    j9 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    s3Var2 = s3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ab
                        public final Object invoke(Object obj, Object obj2) {
                            return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            function10 = function5;
            i16 = i8 & 32;
            if (i16 != 0) {
                i9 |= 196608;
            } else if ((i7 & 196608) == 0) {
                if (composerD.z(i6)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i9 |= i17;
            }
            if ((i7 & 1572864) != 0) {
                if ((i8 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i9 |= i21;
            }
            if ((i7 & 12582912) != 0) {
                if ((i8 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i9 |= i20;
            }
            if ((i7 & 100663296) != 0) {
                i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
            }
            if ((i8 & 512) != 0) {
                if ((i7 & 805306368) == 0) {
                    if (composerD.R(function6)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i9 |= i18;
                }
                if ((i9 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i21112 = (234881024 & i9) ^ r19;
                    if (i21112 <= 67108864) {
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    } else {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    }
                    s1Var = (s1) objO;
                    long j115 = background;
                    zChanged = composerD.changed(s1Var) | ((i21112 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i21113 = i9 >> 12;
                    composer2 = composerD;
                    pd.c(x3.f(modifier3, (Function1) objO2), null, j115, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i21113 & 896) | 12582912 | (i21113 & 7168), 114);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    s3Var2 = s3VarA;
                    j8 = j115;
                    j9 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    s3Var2 = s3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ab
                        public final Object invoke(Object obj, Object obj2) {
                            return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i9 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i23 != 0) {
                        function2B = h2.f13445a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = h2.f13445a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = h2.f13445a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = h2.f13445a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = z6.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = u7.f14993a.a(composerD, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(background, composerD, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        s3VarA = ya.f15464a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        s3VarA = s3Var;
                    }
                    j10 = jG;
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i23 != 0) {
                        function2B = h2.f13445a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = h2.f13445a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = h2.f13445a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = h2.f13445a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = z6.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = u7.f14993a.a(composerD, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(background, composerD, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        s3VarA = ya.f15464a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        s3VarA = s3Var;
                    }
                    j10 = jG;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                }
                int i21114 = (234881024 & i9) ^ r19;
                if (i21114 <= 67108864) {
                }
                objO = composerD.O();
                if (z7) {
                    objO = new s1(s3VarA);
                    composerD.I(objO);
                } else {
                    objO = new s1(s3VarA);
                    composerD.I(objO);
                }
                s1Var = (s1) objO;
                long j116 = background;
                zChanged = composerD.changed(s1Var) | ((i21114 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: g1.za
                        public final Object invoke(Object obj) {
                            return eb.k(s1Var, s3VarA, (s3) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: g1.za
                        public final Object invoke(Object obj) {
                            return eb.k(s1Var, s3VarA, (s3) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i21115 = i9 >> 12;
                composer2 = composerD;
                pd.c(x3.f(modifier3, (Function1) objO2), null, j116, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i21115 & 896) | 12582912 | (i21115 & 7168), 114);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                function11 = function2B;
                function12 = function2C;
                function13 = function2D;
                function14 = function2A;
                i19 = iA;
                s3Var2 = s3VarA;
                j8 = j116;
                j9 = j10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                s3Var2 = s3Var;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                i19 = i6;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ab
                    public final Object invoke(Object obj, Object obj2) {
                        return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        function7 = function2;
        i10 = i8 & 4;
        if (i10 != 0) {
            if ((i7 & 384) == 0) {
                function8 = function3;
                if (composerD.R(function8)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i9 |= i11;
            }
            i12 = i8 & 8;
            if (i12 != 0) {
                if ((i7 & 3072) == 0) {
                    function9 = function4;
                    if (composerD.R(function9)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i9 |= i13;
                }
                i14 = i8 & 16;
                if (i14 != 0) {
                    if ((i7 & 24576) == 0) {
                        function10 = function5;
                        if (composerD.R(function10)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i9 |= i15;
                    }
                    i16 = i8 & 32;
                    if (i16 != 0) {
                        i9 |= 196608;
                    } else if ((i7 & 196608) == 0) {
                        if (composerD.z(i6)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i9 |= i17;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 64) == 0) {
                            i21 = 524288;
                        } else {
                            i21 = 524288;
                        }
                        i9 |= i21;
                    }
                    if ((i7 & 12582912) != 0) {
                        if ((i8 & 128) == 0) {
                            i20 = 4194304;
                        } else {
                            i20 = 4194304;
                        }
                        i9 |= i20;
                    }
                    if ((i7 & 100663296) != 0) {
                        i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
                    }
                    if ((i8 & 512) != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (composerD.R(function6)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i9 |= i18;
                        }
                        if ((i9 & 306783379) != 306783378) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i7 & 1) != 0) {
                                if (i22 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i23 != 0) {
                                    function2B = h2.f13445a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = h2.f13445a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = h2.f13445a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = h2.f13445a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = z6.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = u7.f14993a.a(composerD, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    s3VarA = ya.f15464a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    s3VarA = s3Var;
                                }
                                j10 = jG;
                            } else {
                                if (i22 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i23 != 0) {
                                    function2B = h2.f13445a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = h2.f13445a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = h2.f13445a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = h2.f13445a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = z6.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = u7.f14993a.a(composerD, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    s3VarA = ya.f15464a.a(composerD, 6);
                                    i9 &= -234881025;
                                } else {
                                    s3VarA = s3Var;
                                }
                                j10 = jG;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                            }
                            int i21116 = (234881024 & i9) ^ r19;
                            if (i21116 <= 67108864) {
                            }
                            objO = composerD.O();
                            if (z7) {
                                objO = new s1(s3VarA);
                                composerD.I(objO);
                            } else {
                                objO = new s1(s3VarA);
                                composerD.I(objO);
                            }
                            s1Var = (s1) objO;
                            long j117 = background;
                            zChanged = composerD.changed(s1Var) | ((i21116 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                            objO2 = composerD.O();
                            if (zChanged) {
                                objO2 = new Function1() { // from class: g1.za
                                    public final Object invoke(Object obj) {
                                        return eb.k(s1Var, s3VarA, (s3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: g1.za
                                    public final Object invoke(Object obj) {
                                        return eb.k(s1Var, s3VarA, (s3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            int i21117 = i9 >> 12;
                            composer2 = composerD;
                            pd.c(x3.f(modifier3, (Function1) objO2), null, j117, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i21117 & 896) | 12582912 | (i21117 & 7168), 114);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier2 = modifier3;
                            function11 = function2B;
                            function12 = function2C;
                            function13 = function2D;
                            function14 = function2A;
                            i19 = iA;
                            s3Var2 = s3VarA;
                            j8 = j117;
                            j9 = j10;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            modifier2 = modifier;
                            s3Var2 = s3Var;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function10;
                            i19 = i6;
                            j8 = j6;
                            j9 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ab
                                public final Object invoke(Object obj, Object obj2) {
                                    return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i9 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i21118 = (234881024 & i9) ^ r19;
                        if (i21118 <= 67108864) {
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        } else {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        }
                        s1Var = (s1) objO;
                        long j118 = background;
                        zChanged = composerD.changed(s1Var) | ((i21118 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                        objO2 = composerD.O();
                        if (zChanged) {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i21119 = i9 >> 12;
                        composer2 = composerD;
                        pd.c(x3.f(modifier3, (Function1) objO2), null, j118, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i21119 & 896) | 12582912 | (i21119 & 7168), 114);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        s3Var2 = s3VarA;
                        j8 = j118;
                        j9 = j10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        s3Var2 = s3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ab
                            public final Object invoke(Object obj, Object obj2) {
                                return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                function10 = function5;
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                } else if ((i7 & 196608) == 0) {
                    if (composerD.z(i6)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i9 |= i17;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 64) == 0) {
                        i21 = 524288;
                    } else {
                        i21 = 524288;
                    }
                    i9 |= i21;
                }
                if ((i7 & 12582912) != 0) {
                    if ((i8 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i9 |= i20;
                }
                if ((i7 & 100663296) != 0) {
                    i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (composerD.R(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i211110 = (234881024 & i9) ^ r19;
                        if (i211110 <= 67108864) {
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        } else {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        }
                        s1Var = (s1) objO;
                        long j119 = background;
                        zChanged = composerD.changed(s1Var) | ((i211110 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                        objO2 = composerD.O();
                        if (zChanged) {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i211111 = i9 >> 12;
                        composer2 = composerD;
                        pd.c(x3.f(modifier3, (Function1) objO2), null, j119, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i211111 & 896) | 12582912 | (i211111 & 7168), 114);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        s3Var2 = s3VarA;
                        j8 = j119;
                        j9 = j10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        s3Var2 = s3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ab
                            public final Object invoke(Object obj, Object obj2) {
                                return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i211112 = (234881024 & i9) ^ r19;
                    if (i211112 <= 67108864) {
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    } else {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    }
                    s1Var = (s1) objO;
                    long j1110 = background;
                    zChanged = composerD.changed(s1Var) | ((i211112 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i211113 = i9 >> 12;
                    composer2 = composerD;
                    pd.c(x3.f(modifier3, (Function1) objO2), null, j1110, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i211113 & 896) | 12582912 | (i211113 & 7168), 114);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    s3Var2 = s3VarA;
                    j8 = j1110;
                    j9 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    s3Var2 = s3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ab
                        public final Object invoke(Object obj, Object obj2) {
                            return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            function9 = function4;
            i14 = i8 & 16;
            if (i14 != 0) {
                if ((i7 & 24576) == 0) {
                    function10 = function5;
                    if (composerD.R(function10)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                } else if ((i7 & 196608) == 0) {
                    if (composerD.z(i6)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i9 |= i17;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 64) == 0) {
                        i21 = 524288;
                    } else {
                        i21 = 524288;
                    }
                    i9 |= i21;
                }
                if ((i7 & 12582912) != 0) {
                    if ((i8 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i9 |= i20;
                }
                if ((i7 & 100663296) != 0) {
                    i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (composerD.R(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i211114 = (234881024 & i9) ^ r19;
                        if (i211114 <= 67108864) {
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        } else {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        }
                        s1Var = (s1) objO;
                        long j1111 = background;
                        zChanged = composerD.changed(s1Var) | ((i211114 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                        objO2 = composerD.O();
                        if (zChanged) {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i211115 = i9 >> 12;
                        composer2 = composerD;
                        pd.c(x3.f(modifier3, (Function1) objO2), null, j1111, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i211115 & 896) | 12582912 | (i211115 & 7168), 114);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        s3Var2 = s3VarA;
                        j8 = j1111;
                        j9 = j10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        s3Var2 = s3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ab
                            public final Object invoke(Object obj, Object obj2) {
                                return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i211116 = (234881024 & i9) ^ r19;
                    if (i211116 <= 67108864) {
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    } else {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    }
                    s1Var = (s1) objO;
                    long j1112 = background;
                    zChanged = composerD.changed(s1Var) | ((i211116 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i211117 = i9 >> 12;
                    composer2 = composerD;
                    pd.c(x3.f(modifier3, (Function1) objO2), null, j1112, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i211117 & 896) | 12582912 | (i211117 & 7168), 114);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    s3Var2 = s3VarA;
                    j8 = j1112;
                    j9 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    s3Var2 = s3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ab
                        public final Object invoke(Object obj, Object obj2) {
                            return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            function10 = function5;
            i16 = i8 & 32;
            if (i16 != 0) {
                i9 |= 196608;
            } else if ((i7 & 196608) == 0) {
                if (composerD.z(i6)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i9 |= i17;
            }
            if ((i7 & 1572864) != 0) {
                if ((i8 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i9 |= i21;
            }
            if ((i7 & 12582912) != 0) {
                if ((i8 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i9 |= i20;
            }
            if ((i7 & 100663296) != 0) {
                i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
            }
            if ((i8 & 512) != 0) {
                if ((i7 & 805306368) == 0) {
                    if (composerD.R(function6)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i9 |= i18;
                }
                if ((i9 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i211118 = (234881024 & i9) ^ r19;
                    if (i211118 <= 67108864) {
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    } else {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    }
                    s1Var = (s1) objO;
                    long j1113 = background;
                    zChanged = composerD.changed(s1Var) | ((i211118 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i211119 = i9 >> 12;
                    composer2 = composerD;
                    pd.c(x3.f(modifier3, (Function1) objO2), null, j1113, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i211119 & 896) | 12582912 | (i211119 & 7168), 114);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    s3Var2 = s3VarA;
                    j8 = j1113;
                    j9 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    s3Var2 = s3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ab
                        public final Object invoke(Object obj, Object obj2) {
                            return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i9 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i23 != 0) {
                        function2B = h2.f13445a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = h2.f13445a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = h2.f13445a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = h2.f13445a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = z6.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = u7.f14993a.a(composerD, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(background, composerD, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        s3VarA = ya.f15464a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        s3VarA = s3Var;
                    }
                    j10 = jG;
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i23 != 0) {
                        function2B = h2.f13445a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = h2.f13445a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = h2.f13445a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = h2.f13445a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = z6.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = u7.f14993a.a(composerD, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(background, composerD, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        s3VarA = ya.f15464a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        s3VarA = s3Var;
                    }
                    j10 = jG;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                }
                int i2111110 = (234881024 & i9) ^ r19;
                if (i2111110 <= 67108864) {
                }
                objO = composerD.O();
                if (z7) {
                    objO = new s1(s3VarA);
                    composerD.I(objO);
                } else {
                    objO = new s1(s3VarA);
                    composerD.I(objO);
                }
                s1Var = (s1) objO;
                long j1114 = background;
                zChanged = composerD.changed(s1Var) | ((i2111110 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: g1.za
                        public final Object invoke(Object obj) {
                            return eb.k(s1Var, s3VarA, (s3) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: g1.za
                        public final Object invoke(Object obj) {
                            return eb.k(s1Var, s3VarA, (s3) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i2111111 = i9 >> 12;
                composer2 = composerD;
                pd.c(x3.f(modifier3, (Function1) objO2), null, j1114, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i2111111 & 896) | 12582912 | (i2111111 & 7168), 114);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                function11 = function2B;
                function12 = function2C;
                function13 = function2D;
                function14 = function2A;
                i19 = iA;
                s3Var2 = s3VarA;
                j8 = j1114;
                j9 = j10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                s3Var2 = s3Var;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                i19 = i6;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ab
                    public final Object invoke(Object obj, Object obj2) {
                        return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        function8 = function3;
        i12 = i8 & 8;
        if (i12 != 0) {
            if ((i7 & 3072) == 0) {
                function9 = function4;
                if (composerD.R(function9)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i9 |= i13;
            }
            i14 = i8 & 16;
            if (i14 != 0) {
                if ((i7 & 24576) == 0) {
                    function10 = function5;
                    if (composerD.R(function10)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 32;
                if (i16 != 0) {
                    i9 |= 196608;
                } else if ((i7 & 196608) == 0) {
                    if (composerD.z(i6)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i9 |= i17;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 64) == 0) {
                        i21 = 524288;
                    } else {
                        i21 = 524288;
                    }
                    i9 |= i21;
                }
                if ((i7 & 12582912) != 0) {
                    if ((i8 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i9 |= i20;
                }
                if ((i7 & 100663296) != 0) {
                    i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (composerD.R(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i23 != 0) {
                                function2B = h2.f13445a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = h2.f13445a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = h2.f13445a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = h2.f13445a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = z6.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = u7.f14993a.a(composerD, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = d2.g(background, composerD, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                s3VarA = ya.f15464a.a(composerD, 6);
                                i9 &= -234881025;
                            } else {
                                s3VarA = s3Var;
                            }
                            j10 = jG;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i2111112 = (234881024 & i9) ^ r19;
                        if (i2111112 <= 67108864) {
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        } else {
                            objO = new s1(s3VarA);
                            composerD.I(objO);
                        }
                        s1Var = (s1) objO;
                        long j1115 = background;
                        zChanged = composerD.changed(s1Var) | ((i2111112 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                        objO2 = composerD.O();
                        if (zChanged) {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.za
                                public final Object invoke(Object obj) {
                                    return eb.k(s1Var, s3VarA, (s3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i2111113 = i9 >> 12;
                        composer2 = composerD;
                        pd.c(x3.f(modifier3, (Function1) objO2), null, j1115, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i2111113 & 896) | 12582912 | (i2111113 & 7168), 114);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        s3Var2 = s3VarA;
                        j8 = j1115;
                        j9 = j10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        s3Var2 = s3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ab
                            public final Object invoke(Object obj, Object obj2) {
                                return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i2111114 = (234881024 & i9) ^ r19;
                    if (i2111114 <= 67108864) {
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    } else {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    }
                    s1Var = (s1) objO;
                    long j1116 = background;
                    zChanged = composerD.changed(s1Var) | ((i2111114 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i2111115 = i9 >> 12;
                    composer2 = composerD;
                    pd.c(x3.f(modifier3, (Function1) objO2), null, j1116, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i2111115 & 896) | 12582912 | (i2111115 & 7168), 114);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    s3Var2 = s3VarA;
                    j8 = j1116;
                    j9 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    s3Var2 = s3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ab
                        public final Object invoke(Object obj, Object obj2) {
                            return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            function10 = function5;
            i16 = i8 & 32;
            if (i16 != 0) {
                i9 |= 196608;
            } else if ((i7 & 196608) == 0) {
                if (composerD.z(i6)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i9 |= i17;
            }
            if ((i7 & 1572864) != 0) {
                if ((i8 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i9 |= i21;
            }
            if ((i7 & 12582912) != 0) {
                if ((i8 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i9 |= i20;
            }
            if ((i7 & 100663296) != 0) {
                i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
            }
            if ((i8 & 512) != 0) {
                if ((i7 & 805306368) == 0) {
                    if (composerD.R(function6)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i9 |= i18;
                }
                if ((i9 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i2111116 = (234881024 & i9) ^ r19;
                    if (i2111116 <= 67108864) {
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    } else {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    }
                    s1Var = (s1) objO;
                    long j1117 = background;
                    zChanged = composerD.changed(s1Var) | ((i2111116 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i2111117 = i9 >> 12;
                    composer2 = composerD;
                    pd.c(x3.f(modifier3, (Function1) objO2), null, j1117, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i2111117 & 896) | 12582912 | (i2111117 & 7168), 114);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    s3Var2 = s3VarA;
                    j8 = j1117;
                    j9 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    s3Var2 = s3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ab
                        public final Object invoke(Object obj, Object obj2) {
                            return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i9 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i23 != 0) {
                        function2B = h2.f13445a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = h2.f13445a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = h2.f13445a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = h2.f13445a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = z6.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = u7.f14993a.a(composerD, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(background, composerD, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        s3VarA = ya.f15464a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        s3VarA = s3Var;
                    }
                    j10 = jG;
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i23 != 0) {
                        function2B = h2.f13445a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = h2.f13445a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = h2.f13445a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = h2.f13445a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = z6.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = u7.f14993a.a(composerD, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(background, composerD, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        s3VarA = ya.f15464a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        s3VarA = s3Var;
                    }
                    j10 = jG;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                }
                int i2111118 = (234881024 & i9) ^ r19;
                if (i2111118 <= 67108864) {
                }
                objO = composerD.O();
                if (z7) {
                    objO = new s1(s3VarA);
                    composerD.I(objO);
                } else {
                    objO = new s1(s3VarA);
                    composerD.I(objO);
                }
                s1Var = (s1) objO;
                long j1118 = background;
                zChanged = composerD.changed(s1Var) | ((i2111118 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: g1.za
                        public final Object invoke(Object obj) {
                            return eb.k(s1Var, s3VarA, (s3) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: g1.za
                        public final Object invoke(Object obj) {
                            return eb.k(s1Var, s3VarA, (s3) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i2111119 = i9 >> 12;
                composer2 = composerD;
                pd.c(x3.f(modifier3, (Function1) objO2), null, j1118, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i2111119 & 896) | 12582912 | (i2111119 & 7168), 114);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                function11 = function2B;
                function12 = function2C;
                function13 = function2D;
                function14 = function2A;
                i19 = iA;
                s3Var2 = s3VarA;
                j8 = j1118;
                j9 = j10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                s3Var2 = s3Var;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                i19 = i6;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ab
                    public final Object invoke(Object obj, Object obj2) {
                        return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        function9 = function4;
        i14 = i8 & 16;
        if (i14 != 0) {
            if ((i7 & 24576) == 0) {
                function10 = function5;
                if (composerD.R(function10)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i9 |= i15;
            }
            i16 = i8 & 32;
            if (i16 != 0) {
                i9 |= 196608;
            } else if ((i7 & 196608) == 0) {
                if (composerD.z(i6)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i9 |= i17;
            }
            if ((i7 & 1572864) != 0) {
                if ((i8 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i9 |= i21;
            }
            if ((i7 & 12582912) != 0) {
                if ((i8 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i9 |= i20;
            }
            if ((i7 & 100663296) != 0) {
                i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
            }
            if ((i8 & 512) != 0) {
                if ((i7 & 805306368) == 0) {
                    if (composerD.R(function6)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i9 |= i18;
                }
                if ((i9 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i23 != 0) {
                            function2B = h2.f13445a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = h2.f13445a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = h2.f13445a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = h2.f13445a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = z6.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = u7.f14993a.a(composerD, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = d2.g(background, composerD, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            s3VarA = ya.f15464a.a(composerD, 6);
                            i9 &= -234881025;
                        } else {
                            s3VarA = s3Var;
                        }
                        j10 = jG;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i21111110 = (234881024 & i9) ^ r19;
                    if (i21111110 <= 67108864) {
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    } else {
                        objO = new s1(s3VarA);
                        composerD.I(objO);
                    }
                    s1Var = (s1) objO;
                    long j1119 = background;
                    zChanged = composerD.changed(s1Var) | ((i21111110 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.za
                            public final Object invoke(Object obj) {
                                return eb.k(s1Var, s3VarA, (s3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i21111111 = i9 >> 12;
                    composer2 = composerD;
                    pd.c(x3.f(modifier3, (Function1) objO2), null, j1119, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i21111111 & 896) | 12582912 | (i21111111 & 7168), 114);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    s3Var2 = s3VarA;
                    j8 = j1119;
                    j9 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    s3Var2 = s3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ab
                        public final Object invoke(Object obj, Object obj2) {
                            return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i9 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i23 != 0) {
                        function2B = h2.f13445a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = h2.f13445a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = h2.f13445a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = h2.f13445a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = z6.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = u7.f14993a.a(composerD, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(background, composerD, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        s3VarA = ya.f15464a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        s3VarA = s3Var;
                    }
                    j10 = jG;
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i23 != 0) {
                        function2B = h2.f13445a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = h2.f13445a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = h2.f13445a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = h2.f13445a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = z6.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = u7.f14993a.a(composerD, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(background, composerD, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        s3VarA = ya.f15464a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        s3VarA = s3Var;
                    }
                    j10 = jG;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                }
                int i21111112 = (234881024 & i9) ^ r19;
                if (i21111112 <= 67108864) {
                }
                objO = composerD.O();
                if (z7) {
                    objO = new s1(s3VarA);
                    composerD.I(objO);
                } else {
                    objO = new s1(s3VarA);
                    composerD.I(objO);
                }
                s1Var = (s1) objO;
                long j11110 = background;
                zChanged = composerD.changed(s1Var) | ((i21111112 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: g1.za
                        public final Object invoke(Object obj) {
                            return eb.k(s1Var, s3VarA, (s3) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: g1.za
                        public final Object invoke(Object obj) {
                            return eb.k(s1Var, s3VarA, (s3) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i21111113 = i9 >> 12;
                composer2 = composerD;
                pd.c(x3.f(modifier3, (Function1) objO2), null, j11110, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i21111113 & 896) | 12582912 | (i21111113 & 7168), 114);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                function11 = function2B;
                function12 = function2C;
                function13 = function2D;
                function14 = function2A;
                i19 = iA;
                s3Var2 = s3VarA;
                j8 = j11110;
                j9 = j10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                s3Var2 = s3Var;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                i19 = i6;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ab
                    public final Object invoke(Object obj, Object obj2) {
                        return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        function10 = function5;
        i16 = i8 & 32;
        if (i16 != 0) {
            i9 |= 196608;
        } else if ((i7 & 196608) == 0) {
            if (composerD.z(i6)) {
                i17 = 131072;
            } else {
                i17 = 65536;
            }
            i9 |= i17;
        }
        if ((i7 & 1572864) != 0) {
            if ((i8 & 64) == 0) {
                i21 = 524288;
            } else {
                i21 = 524288;
            }
            i9 |= i21;
        }
        if ((i7 & 12582912) != 0) {
            if ((i8 & 128) == 0) {
                i20 = 4194304;
            } else {
                i20 = 4194304;
            }
            i9 |= i20;
        }
        if ((i7 & 100663296) != 0) {
            i9 |= ((i8 & 256) == 0 || !composerD.changed(s3Var)) ? 33554432 : 67108864;
        }
        if ((i8 & 512) != 0) {
            if ((i7 & 805306368) == 0) {
                if (composerD.R(function6)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i9 |= i18;
            }
            if ((i9 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i23 != 0) {
                        function2B = h2.f13445a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = h2.f13445a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = h2.f13445a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = h2.f13445a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = z6.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = u7.f14993a.a(composerD, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(background, composerD, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        s3VarA = ya.f15464a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        s3VarA = s3Var;
                    }
                    j10 = jG;
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i23 != 0) {
                        function2B = h2.f13445a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = h2.f13445a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = h2.f13445a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = h2.f13445a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = z6.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = u7.f14993a.a(composerD, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = d2.g(background, composerD, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        s3VarA = ya.f15464a.a(composerD, 6);
                        i9 &= -234881025;
                    } else {
                        s3VarA = s3Var;
                    }
                    j10 = jG;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                }
                int i21111114 = (234881024 & i9) ^ r19;
                if (i21111114 <= 67108864) {
                }
                objO = composerD.O();
                if (z7) {
                    objO = new s1(s3VarA);
                    composerD.I(objO);
                } else {
                    objO = new s1(s3VarA);
                    composerD.I(objO);
                }
                s1Var = (s1) objO;
                long j11111 = background;
                zChanged = composerD.changed(s1Var) | ((i21111114 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: g1.za
                        public final Object invoke(Object obj) {
                            return eb.k(s1Var, s3VarA, (s3) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: g1.za
                        public final Object invoke(Object obj) {
                            return eb.k(s1Var, s3VarA, (s3) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i21111115 = i9 >> 12;
                composer2 = composerD;
                pd.c(x3.f(modifier3, (Function1) objO2), null, j11111, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i21111115 & 896) | 12582912 | (i21111115 & 7168), 114);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                function11 = function2B;
                function12 = function2C;
                function13 = function2D;
                function14 = function2A;
                i19 = iA;
                s3Var2 = s3VarA;
                j8 = j11111;
                j9 = j10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                s3Var2 = s3Var;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                i19 = i6;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ab
                    public final Object invoke(Object obj, Object obj2) {
                        return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        if ((i9 & 306783379) != 306783378) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i9 & 1)) {
            composerD.S();
            if ((i7 & 1) != 0) {
                if (i22 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i23 != 0) {
                    function2B = h2.f13445a.b();
                } else {
                    function2B = function7;
                }
                if (i10 != 0) {
                    function2C = h2.f13445a.c();
                } else {
                    function2C = function8;
                }
                if (i12 != 0) {
                    function2D = h2.f13445a.d();
                } else {
                    function2D = function9;
                }
                if (i14 != 0) {
                    function2A = h2.f13445a.a();
                } else {
                    function2A = function10;
                }
                if (i16 != 0) {
                    iA = z6.INSTANCE.a();
                } else {
                    iA = i6;
                }
                if ((i8 & 64) != 0) {
                    i9 &= -3670017;
                    background = u7.f14993a.a(composerD, 6).getBackground();
                } else {
                    background = j6;
                }
                if ((i8 & 128) != 0) {
                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                    i9 &= -29360129;
                } else {
                    jG = j7;
                }
                if ((i8 & 256) != 0) {
                    s3VarA = ya.f15464a.a(composerD, 6);
                    i9 &= -234881025;
                } else {
                    s3VarA = s3Var;
                }
                j10 = jG;
            } else {
                if (i22 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i23 != 0) {
                    function2B = h2.f13445a.b();
                } else {
                    function2B = function7;
                }
                if (i10 != 0) {
                    function2C = h2.f13445a.c();
                } else {
                    function2C = function8;
                }
                if (i12 != 0) {
                    function2D = h2.f13445a.d();
                } else {
                    function2D = function9;
                }
                if (i14 != 0) {
                    function2A = h2.f13445a.a();
                } else {
                    function2A = function10;
                }
                if (i16 != 0) {
                    iA = z6.INSTANCE.a();
                } else {
                    iA = i6;
                }
                if ((i8 & 64) != 0) {
                    i9 &= -3670017;
                    background = u7.f14993a.a(composerD, 6).getBackground();
                } else {
                    background = j6;
                }
                if ((i8 & 128) != 0) {
                    jG = d2.g(background, composerD, (i9 >> 18) & 14);
                    i9 &= -29360129;
                } else {
                    jG = j7;
                }
                if ((i8 & 256) != 0) {
                    s3VarA = ya.f15464a.a(composerD, 6);
                    i9 &= -234881025;
                } else {
                    s3VarA = s3Var;
                }
                j10 = jG;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
            }
            int i21111116 = (234881024 & i9) ^ r19;
            if (i21111116 <= 67108864) {
            }
            objO = composerD.O();
            if (z7) {
                objO = new s1(s3VarA);
                composerD.I(objO);
            } else {
                objO = new s1(s3VarA);
                composerD.I(objO);
            }
            s1Var = (s1) objO;
            long j11112 = background;
            zChanged = composerD.changed(s1Var) | ((i21111116 <= 67108864 && composerD.changed(s3VarA)) || (i9 & 100663296) == 67108864);
            objO2 = composerD.O();
            if (zChanged) {
                objO2 = new Function1() { // from class: g1.za
                    public final Object invoke(Object obj) {
                        return eb.k(s1Var, s3VarA, (s3) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: g1.za
                    public final Object invoke(Object obj) {
                        return eb.k(s1Var, s3VarA, (s3) obj);
                    }
                };
                composerD.I(objO2);
            }
            int i21111117 = i9 >> 12;
            composer2 = composerD;
            pd.c(x3.f(modifier3, (Function1) objO2), null, j11112, j10, 0.0f, 0.0f, null, s1.v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), composerD, 54), composer2, (i21111117 & 896) | 12582912 | (i21111117 & 7168), 114);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier3;
            function11 = function2B;
            function12 = function2C;
            function13 = function2D;
            function14 = function2A;
            i19 = iA;
            s3Var2 = s3VarA;
            j8 = j11112;
            j9 = j10;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier2 = modifier;
            s3Var2 = s3Var;
            function11 = function7;
            function12 = function8;
            function13 = function9;
            function14 = function10;
            i19 = i6;
            j8 = j6;
            j9 = j7;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.ab
                public final Object invoke(Object obj, Object obj2) {
                    return eb.l(modifier2, function11, function12, function13, function14, i19, j8, j9, s3Var2, function6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final int i6, final Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super r2, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final Function2<? super Composer, ? super Integer, Unit> function5, final s3 s3Var, final Function2<? super Composer, ? super Integer, Unit> function6, Composer composer, final int i7) {
        int i8;
        int i9;
        int i10;
        Composer composerD = composer.D(-280287501);
        if ((i7 & 6) == 0) {
            i8 = (composerD.z(i6) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= composerD.R(function2) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= composerD.R(function3) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i8 |= composerD.R(function4) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i8 |= composerD.R(function5) ? 16384 : 8192;
        }
        if ((196608 & i7) == 0) {
            i8 |= composerD.changed(s3Var) ? 131072 : 65536;
        }
        if ((i7 & 1572864) == 0) {
            i8 |= composerD.R(function6) ? 1048576 : 524288;
        }
        if (composerD.g((i8 & 599187) != 599186, i8 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-280287501, i8, -1, "androidx.compose.material3.ScaffoldLayout (Scaffold.kt:137)");
            }
            Object objO = composerD.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = new d();
                composerD.I(objO);
            }
            final d dVar = (d) objO;
            boolean z6 = (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32;
            Object objO2 = composerD.O();
            if (z6 || objO2 == companion.a()) {
                objO2 = s1.v.c(605195056, true, new g(function2));
                composerD.I(objO2);
            }
            final Function2 function7 = (Function2) objO2;
            boolean z7 = (i8 & 7168) == 2048;
            Object objO3 = composerD.O();
            if (z7 || objO3 == companion.a()) {
                objO3 = s1.v.c(418899191, true, new f(function4));
                composerD.I(objO3);
            }
            final Function2 function8 = (Function2) objO3;
            boolean z8 = (57344 & i8) == 16384;
            Object objO4 = composerD.O();
            if (z8 || objO4 == companion.a()) {
                objO4 = s1.v.c(338600263, true, new e(function5));
                composerD.I(objO4);
            }
            final Function2 function9 = (Function2) objO4;
            boolean z9 = (i8 & 896) == 256;
            Object objO5 = composerD.O();
            if (z9 || objO5 == companion.a()) {
                objO5 = s1.v.c(-1776388365, true, new b(function3, dVar));
                composerD.I(objO5);
            }
            final Function2 function10 = (Function2) objO5;
            boolean z10 = (3670016 & i8) == 1048576;
            Object objO6 = composerD.O();
            if (z10 || objO6 == companion.a()) {
                objO6 = s1.v.c(-1731662488, true, new c(function6));
                composerD.I(objO6);
            }
            final Function2 function11 = (Function2) objO6;
            boolean zChanged = ((458752 & i8) == 131072) | composerD.changed(function7) | composerD.changed(function8) | composerD.changed(function9) | ((i8 & 14) == 4) | composerD.changed(function11) | composerD.changed(function10);
            Object objO7 = composerD.O();
            if (zChanged || objO7 == companion.a()) {
                i9 = 1;
                i10 = 0;
                Function2 function12 = new Function2() { // from class: g1.bb
                    public final Object invoke(Object obj, Object obj2) {
                        return eb.h(s3Var, function7, function8, function9, i6, function11, dVar, function10, (w0) obj, (b) obj2);
                    }
                };
                composerD.I(function12);
                objO7 = function12;
            } else {
                i10 = 0;
                i9 = 1;
            }
            f0.a(null, (Function2) objO7, composerD, i10, i9);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.cb
                public final Object invoke(Object obj, Object obj2) {
                    return eb.j(i6, function2, function3, function4, function5, s3Var, function6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 h(final s3 s3Var, Function2 function2, Function2 function3, Function2 function4, int i6, Function2 function5, d dVar, Function2 function6, final w0 w0Var, u3.b bVar) {
        int iO1;
        int iO2;
        int i7;
        y6 y6Var;
        Integer numValueOf;
        int iIntValue;
        int height;
        int iD;
        final int iL = u3.b.l(bVar.getValue());
        final int iK = u3.b.k(bVar.getValue());
        long jD = u3.b.d(bVar.getValue(), 0, 0, 0, 0, 10, null);
        int iA = s3Var.a(w0Var, w0Var.getLayoutDirection());
        int iC = s3Var.c(w0Var, w0Var.getLayoutDirection());
        int iD2 = s3Var.d(w0Var);
        final androidx.compose.ui.layout.v vVarN0 = ((u2.c0) CollectionsKt.first(w0Var.U0(fb.TopBar, function2))).n0(jD);
        int i8 = (-iA) - iC;
        int i9 = -iD2;
        final androidx.compose.ui.layout.v vVarN1 = ((u2.c0) CollectionsKt.first(w0Var.U0(fb.Snackbar, function3))).n0(u3.c.i(jD, i8, i9));
        final androidx.compose.ui.layout.v vVarN2 = ((u2.c0) CollectionsKt.first(w0Var.U0(fb.Fab, function4))).n0(u3.c.i(jD, i8, i9));
        if (vVarN2.getWidth() == 0 && vVarN2.getHeight() == 0) {
            y6Var = null;
        } else {
            int width = vVarN2.getWidth();
            int height2 = vVarN2.getHeight();
            z6.Companion companion = z6.INSTANCE;
            if (z6.e(i6, companion.c())) {
                if (w0Var.getLayoutDirection() == t.Ltr) {
                    iO1 = w0Var.o1(f13129a);
                    i7 = iO1 + iA;
                } else {
                    iO2 = w0Var.o1(f13129a);
                    i7 = ((iL - iO2) - width) - iC;
                }
            } else if (!z6.e(i6, companion.a()) && !z6.e(i6, companion.b())) {
                i7 = (((iL - width) + iA) - iC) / 2;
            } else if (w0Var.getLayoutDirection() == t.Ltr) {
                iO2 = w0Var.o1(f13129a);
                i7 = ((iL - iO2) - width) - iC;
            } else {
                iO1 = w0Var.o1(f13129a);
                i7 = iO1 + iA;
            }
            y6Var = new y6(i7, width, height2);
        }
        final androidx.compose.ui.layout.v vVarN3 = ((u2.c0) CollectionsKt.first(w0Var.U0(fb.BottomBar, function5))).n0(jD);
        int i10 = 0;
        boolean z6 = vVarN3.getWidth() == 0 && vVarN3.getHeight() == 0;
        if (y6Var != null) {
            if (z6 || z6.e(i6, z6.INSTANCE.b())) {
                height = y6Var.getHeight() + w0Var.o1(f13129a);
                iD = s3Var.d(w0Var);
            } else {
                height = vVarN3.getHeight() + y6Var.getHeight();
                iD = w0Var.o1(f13129a);
            }
            numValueOf = Integer.valueOf(height + iD);
        } else {
            numValueOf = null;
        }
        int height3 = vVarN1.getHeight();
        if (height3 != 0) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Integer numValueOf2 = Integer.valueOf(vVarN3.getHeight());
                if (z6) {
                    numValueOf2 = null;
                }
                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : s3Var.d(w0Var);
            }
            i10 = iIntValue + height3;
        }
        r2 r2VarH = v3.h(s3Var, w0Var);
        final Integer num = numValueOf;
        final y6 y6Var2 = y6Var;
        dVar.f(o2.h(o2.k(r2VarH, w0Var.getLayoutDirection()), (vVarN0.getWidth() == 0 && vVarN0.getHeight() == 0) ? r2VarH.getTop() : w0Var.z0(vVarN0.getHeight()), o2.j(r2VarH, w0Var.getLayoutDirection()), z6 ? r2VarH.getBottom() : w0Var.z0(vVarN3.getHeight())));
        final androidx.compose.ui.layout.v vVarN4 = ((u2.c0) CollectionsKt.first(w0Var.U0(fb.MainContent, function6))).n0(jD);
        final int i11 = i10;
        return m.q1(w0Var, iL, iK, null, new Function1() { // from class: g1.db
            public final Object invoke(Object obj) {
                return eb.i(vVarN4, vVarN0, vVarN1, iL, s3Var, w0Var, iK, i11, vVarN3, y6Var2, vVarN2, num, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v vVar2, androidx.compose.ui.layout.v vVar3, int i6, s3 s3Var, w0 w0Var, int i7, int i8, androidx.compose.ui.layout.v vVar4, y6 y6Var, androidx.compose.ui.layout.v vVar5, Integer num, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.J(aVar, vVar, 0, 0, 0.0f, 4, null);
        androidx.compose.ui.layout.v.a.J(aVar, vVar2, 0, 0, 0.0f, 4, null);
        androidx.compose.ui.layout.v.a.J(aVar, vVar3, (((i6 - vVar3.getWidth()) + s3Var.a(w0Var, w0Var.getLayoutDirection())) - s3Var.c(w0Var, w0Var.getLayoutDirection())) / 2, i7 - i8, 0.0f, 4, null);
        androidx.compose.ui.layout.v.a.J(aVar, vVar4, 0, i7 - vVar4.getHeight(), 0.0f, 4, null);
        if (y6Var != null) {
            int left = y6Var.getLeft();
            Intrinsics.checkNotNull(num);
            androidx.compose.ui.layout.v.a.J(aVar, vVar5, left, i7 - num.intValue(), 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(int i6, Function2 function2, Function3 function3, Function2 function4, Function2 function5, s3 s3Var, Function2 function6, int i7, Composer composer, int i8) {
        g(i6, function2, function3, function4, function5, s3Var, function6, composer, k2.a(i7 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(s1 s1Var, s3 s3Var, s3 s3Var2) {
        s1Var.f(v3.i(s3Var, s3Var2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Modifier modifier, Function2 function2, Function2 function3, Function2 function4, Function2 function5, int i6, long j6, long j7, s3 s3Var, Function3 function6, int i7, int i8, Composer composer, int i9) {
        f(modifier, function2, function3, function4, function5, i6, j6, j7, s3Var, function6, composer, k2.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }
}
