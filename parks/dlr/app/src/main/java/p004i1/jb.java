package p004i1;

import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.layout.u3;
import androidx.compose.foundation.layout.x3;
import androidx.compose.foundation.layout.z3;
import androidx.compose.ui.layout.f0;
import j1.s1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.b3;
import p008n1.i0;
import p008n1.m;
import p008n1.q4;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import v1.v;
import x2.c0;
import x2.d0;
import x2.e0;
import x2.w0;
import x3.b;
import x3.h;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0095\u0001\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001ak\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "topBar", "bottomBar", "snackbarHost", "floatingActionButton", "Li1/d7;", "floatingActionButtonPosition", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/u3;", "contentWindowInsets", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s2;", "content", "f", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IJJLandroidx/compose/foundation/layout/u3;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "fabPosition", "snackbar", "fab", "g", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/u3;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Lx3/h;", "a", "F", "FabSpacing", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,364:1\n1282#2,6:365\n1282#2,6:371\n1282#2,6:377\n1282#2,6:383\n1282#2,6:389\n1282#2,6:395\n1282#2,6:401\n1282#2,6:407\n1282#2,6:413\n1#3:419\n113#4:420\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt\n*L\n95#1:365,6\n98#1:371,6\n143#1:377,6\n159#1:383,6\n160#1:389,6\n161#1:395,6\n163#1:401,6\n164#1:407,6\n165#1:413,6\n355#1:420\n*E\n"})
public final class jb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13930a = h.h(16);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<s2, m, Integer, Unit> f13933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13934d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13935e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ s1 f13936f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13937g;

        /* JADX WARN: Multi-variable type inference failed */
        a(int i6, Function2<? super m, ? super Integer, Unit> function2, Function3<? super s2, ? super m, ? super Integer, Unit> function3, Function2<? super m, ? super Integer, Unit> function4, Function2<? super m, ? super Integer, Unit> function5, s1 s1Var, Function2<? super m, ? super Integer, Unit> function6) {
            this.f13931a = i6;
            this.f13932b = function2;
            this.f13933c = function3;
            this.f13934d = function4;
            this.f13935e = function5;
            this.f13936f = s1Var;
            this.f13937g = function6;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(848889571, i6, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:104)");
            }
            jb.g(this.f13931a, this.f13932b, this.f13933c, this.f13934d, this.f13935e, this.f13936f, this.f13937g, mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bodyContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bodyContent$1$1\n*L\n163#1:365\n163#1:366,10\n163#1:406\n163#1:376,6\n163#1:391,3\n163#1:400,2\n163#1:405\n163#1:382,9\n163#1:402,3\n163#1:394,6\n*E\n"})
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<s2, m, Integer, Unit> f13938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f13939b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super s2, ? super m, ? super Integer, Unit> function3, d dVar) {
            this.f13938a = function3;
            this.f13939b = dVar;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1776388365, i6, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:162)");
            }
            Function3<s2, m, Integer, Unit> function3 = this.f13938a;
            d dVar = this.f13939b;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, companion);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function3.invoke(dVar, mVar, 6);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bottomBarContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$bottomBarContent$1$1\n*L\n164#1:365\n164#1:366,10\n164#1:406\n164#1:376,6\n164#1:391,3\n164#1:400,2\n164#1:405\n164#1:382,9\n164#1:402,3\n164#1:394,6\n*E\n"})
    static final class c implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13940a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super m, ? super Integer, Unit> function2) {
            this.f13940a = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1731662488, i6, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:163)");
            }
            Function2<m, Integer, Unit> function2 = this.f13940a;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, companion);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bR+\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"i1/jb$d", "Landroidx/compose/foundation/layout/s2;", "Lx3/t;", "layoutDirection", "Lx3/h;", "c", "(Lx3/t;)F", "d", "()F", "b", "a", "<set-?>", "Ln1/b2;", "e", "()Landroidx/compose/foundation/layout/s2;", "f", "(Landroidx/compose/foundation/layout/s2;)V", "paddingHolder", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$contentPadding$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,364:1\n113#2:365\n85#3:366\n117#3,2:367\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$contentPadding$1$1\n*L\n145#1:365\n145#1:366\n145#1:367,2\n*E\n"})
    public static final class d implements s2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final b2 paddingHolder = q4.d(p2.e(h.h(0)), null, 2, null);

        d() {
        }

        @Override // androidx.compose.foundation.layout.s2
        /* JADX INFO: renamed from: a */
        public float getBottom() {
            return e().getBottom();
        }

        @Override // androidx.compose.foundation.layout.s2
        public float b(t layoutDirection) {
            return e().b(layoutDirection);
        }

        @Override // androidx.compose.foundation.layout.s2
        public float c(t layoutDirection) {
            return e().c(layoutDirection);
        }

        @Override // androidx.compose.foundation.layout.s2
        /* JADX INFO: renamed from: d */
        public float getTop() {
            return e().getTop();
        }

        public final s2 e() {
            return (s2) this.paddingHolder.getValue();
        }

        public final void f(s2 s2Var) {
            this.paddingHolder.setValue(s2Var);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$fabContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$fabContent$1$1\n*L\n161#1:365\n161#1:366,10\n161#1:406\n161#1:376,6\n161#1:391,3\n161#1:400,2\n161#1:405\n161#1:382,9\n161#1:402,3\n161#1:394,6\n*E\n"})
    static final class e implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13942a;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super m, ? super Integer, Unit> function2) {
            this.f13942a = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(338600263, i6, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:160)");
            }
            Function2<m, Integer, Unit> function2 = this.f13942a;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, companion);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$snackbarContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$snackbarContent$1$1\n*L\n160#1:365\n160#1:366,10\n160#1:406\n160#1:376,6\n160#1:391,3\n160#1:400,2\n160#1:405\n160#1:382,9\n160#1:402,3\n160#1:394,6\n*E\n"})
    static final class f implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13943a;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function2<? super m, ? super Integer, Unit> function2) {
            this.f13943a = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(418899191, i6, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:159)");
            }
            Function2<m, Integer, Unit> function2 = this.f13943a;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, companion);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$topBarContent$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,364:1\n70#2:365\n66#2,10:366\n77#2:406\n79#3,6:376\n86#3,3:391\n89#3,2:400\n93#3:405\n347#4,9:382\n356#4,3:402\n4206#5,6:394\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material3/ScaffoldKt$ScaffoldLayout$topBarContent$1$1\n*L\n159#1:365\n159#1:366,10\n159#1:406\n159#1:376,6\n159#1:391,3\n159#1:400,2\n159#1:405\n159#1:382,9\n159#1:402,3\n159#1:394,6\n*E\n"})
    static final class g implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13944a;

        /* JADX WARN: Multi-variable type inference failed */
        g(Function2<? super m, ? super Integer, Unit> function2) {
            this.f13944a = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(605195056, i6, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous> (Scaffold.kt:158)");
            }
            Function2<m, Integer, Unit> function2 = this.f13944a;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, companion);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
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
    public static final void f(@Nullable androidx.compose.ui.e eVar, @Nullable Function2<? super m, ? super Integer, Unit> function2, @Nullable Function2<? super m, ? super Integer, Unit> function3, @Nullable Function2<? super m, ? super Integer, Unit> function4, @Nullable Function2<? super m, ? super Integer, Unit> function5, int i6, long j6, long j7, @Nullable u3 u3Var, @NotNull final Function3<? super s2, ? super m, ? super Integer, Unit> function6, @Nullable m mVar, final int i7, final int i8) {
        int i9;
        Function2<? super m, ? super Integer, Unit> function7;
        int i10;
        Function2<? super m, ? super Integer, Unit> function8;
        int i11;
        int i12;
        Function2<? super m, ? super Integer, Unit> function9;
        int i13;
        int i14;
        Function2<? super m, ? super Integer, Unit> function10;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z5;
        m mVar2;
        final androidx.compose.ui.e eVar2;
        final u3 u3Var2;
        final Function2<? super m, ? super Integer, Unit> function11;
        final Function2<? super m, ? super Integer, Unit> function12;
        final Function2<? super m, ? super Integer, Unit> function13;
        final Function2<? super m, ? super Integer, Unit> function14;
        final int i19;
        final long j8;
        final long j9;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        Function2<? super m, ? super Integer, Unit> function2B;
        Function2<? super m, ? super Integer, Unit> function2C;
        Function2<? super m, ? super Integer, Unit> function2D;
        Function2<? super m, ? super Integer, Unit> function2A;
        int iA;
        long background;
        long jG;
        final u3 u3VarA;
        long j10;
        boolean z6;
        Object objN;
        final s1 s1Var;
        boolean zChanged;
        Object objN2;
        int i20;
        int i21;
        m mVarA = mVar.A(-1211482744);
        int i22 = i8 & 1;
        if (i22 != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = (mVarA.changed(eVar) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        int i23 = i8 & 2;
        if (i23 == 0) {
            if ((i7 & 48) == 0) {
                function7 = function2;
                i9 |= mVarA.P(function7) ? 32 : 16;
            }
            i10 = i8 & 4;
            if (i10 != 0) {
                if ((i7 & 384) == 0) {
                    function8 = function3;
                    if (mVarA.P(function8)) {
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
                        if (mVarA.P(function9)) {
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
                            if (mVarA.P(function10)) {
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
                            if (mVarA.w(i6)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i9 |= i17;
                        }
                        if ((i7 & 1572864) != 0) {
                            if ((i8 & 64) == 0 || !mVarA.x(j6)) {
                                i21 = 524288;
                            } else {
                                i21 = 1048576;
                            }
                            i9 |= i21;
                        }
                        if ((i7 & 12582912) != 0) {
                            if ((i8 & 128) == 0 || !mVarA.x(j7)) {
                                i20 = 4194304;
                            } else {
                                i20 = 8388608;
                            }
                            i9 |= i20;
                        }
                        if ((i7 & 100663296) != 0) {
                            i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
                        }
                        if ((i8 & 512) != 0) {
                            if ((i7 & 805306368) == 0) {
                                if (mVarA.P(function6)) {
                                    i18 = 536870912;
                                } else {
                                    i18 = 268435456;
                                }
                                i9 |= i18;
                            }
                            if ((i9 & 306783379) != 306783378) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (mVarA.e(z5, i9 & 1)) {
                                mVarA.Q();
                                if ((i7 & 1) != 0 || mVarA.p()) {
                                    if (i22 != 0) {
                                        eVar3 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar3 = eVar;
                                    }
                                    if (i23 != 0) {
                                        function2B = l2.f14103a.b();
                                    } else {
                                        function2B = function7;
                                    }
                                    if (i10 != 0) {
                                        function2C = l2.f14103a.c();
                                    } else {
                                        function2C = function8;
                                    }
                                    if (i12 != 0) {
                                        function2D = l2.f14103a.d();
                                    } else {
                                        function2D = function9;
                                    }
                                    if (i14 != 0) {
                                        function2A = l2.f14103a.a();
                                    } else {
                                        function2A = function10;
                                    }
                                    if (i16 != 0) {
                                        iA = d7.INSTANCE.a();
                                    } else {
                                        iA = i6;
                                    }
                                    if ((i8 & 64) != 0) {
                                        i9 &= -3670017;
                                        background = z7.f15925a.a(mVarA, 6).getBackground();
                                    } else {
                                        background = j6;
                                    }
                                    if ((i8 & 128) != 0) {
                                        jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                        i9 &= -29360129;
                                    } else {
                                        jG = j7;
                                    }
                                    if ((i8 & 256) != 0) {
                                        u3VarA = db.f13051a.a(mVarA, 6);
                                        i9 &= -234881025;
                                    } else {
                                        u3VarA = u3Var;
                                    }
                                    j10 = jG;
                                } else {
                                    mVarA.n();
                                    if ((i8 & 64) != 0) {
                                        i9 &= -3670017;
                                    }
                                    if ((i8 & 128) != 0) {
                                        i9 &= -29360129;
                                    }
                                    if ((i8 & 256) != 0) {
                                        i9 &= -234881025;
                                    }
                                    eVar3 = eVar;
                                    iA = i6;
                                    background = j6;
                                    function2B = function7;
                                    function2C = function8;
                                    function2D = function9;
                                    function2A = function10;
                                    j10 = j7;
                                    u3VarA = u3Var;
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                                }
                                int i24 = (234881024 & i9) ^ r19;
                                z6 = (i24 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & r19) == 67108864;
                                objN = mVarA.N();
                                if (z6 || objN == m.INSTANCE.a()) {
                                    objN = new s1(u3VarA);
                                    mVarA.G(objN);
                                }
                                s1Var = (s1) objN;
                                long j11 = background;
                                zChanged = mVarA.changed(s1Var) | ((i24 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                                objN2 = mVarA.N();
                                if (zChanged || objN2 == m.INSTANCE.a()) {
                                    objN2 = new Function1() { // from class: i1.eb
                                        public final Object invoke(Object obj) {
                                            return jb.k(s1Var, u3VarA, (u3) obj);
                                        }
                                    };
                                    mVarA.G(objN2);
                                }
                                int i25 = i9 >> 12;
                                mVar2 = mVarA;
                                gf.c(z3.f(eVar3, (Function1) objN2), null, j11, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i25 & 896) | 12582912 | (i25 & 7168), 114);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar2 = eVar3;
                                function11 = function2B;
                                function12 = function2C;
                                function13 = function2D;
                                function14 = function2A;
                                i19 = iA;
                                u3Var2 = u3VarA;
                                j8 = j11;
                                j9 = j10;
                            } else {
                                mVar2 = mVarA;
                                mVar2.n();
                                eVar2 = eVar;
                                u3Var2 = u3Var;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                function14 = function10;
                                i19 = i6;
                                j8 = j6;
                                j9 = j7;
                            }
                            w3VarC = mVar2.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.fb
                                    public final Object invoke(Object obj, Object obj2) {
                                        return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i9 |= 805306368;
                        if ((i9 & 306783379) != 306783378) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            mVarA.Q();
                            if ((i7 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i23 != 0) {
                                    function2B = l2.f14103a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = l2.f14103a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = l2.f14103a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = l2.f14103a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = d7.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = z7.f15925a.a(mVarA, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    u3VarA = db.f13051a.a(mVarA, 6);
                                    i9 &= -234881025;
                                } else {
                                    u3VarA = u3Var;
                                }
                                j10 = jG;
                            } else {
                                if (i22 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i23 != 0) {
                                    function2B = l2.f14103a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = l2.f14103a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = l2.f14103a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = l2.f14103a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = d7.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = z7.f15925a.a(mVarA, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    u3VarA = db.f13051a.a(mVarA, 6);
                                    i9 &= -234881025;
                                } else {
                                    u3VarA = u3Var;
                                }
                                j10 = jG;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                            }
                            int i26 = (234881024 & i9) ^ r19;
                            if (i26 <= 67108864) {
                            }
                            objN = mVarA.N();
                            if (z6) {
                                objN = new s1(u3VarA);
                                mVarA.G(objN);
                            } else {
                                objN = new s1(u3VarA);
                                mVarA.G(objN);
                            }
                            s1Var = (s1) objN;
                            long j12 = background;
                            zChanged = mVarA.changed(s1Var) | ((i26 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                            objN2 = mVarA.N();
                            if (zChanged) {
                                objN2 = new Function1() { // from class: i1.eb
                                    public final Object invoke(Object obj) {
                                        return jb.k(s1Var, u3VarA, (u3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: i1.eb
                                    public final Object invoke(Object obj) {
                                        return jb.k(s1Var, u3VarA, (u3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            int i27 = i9 >> 12;
                            mVar2 = mVarA;
                            gf.c(z3.f(eVar3, (Function1) objN2), null, j12, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i27 & 896) | 12582912 | (i27 & 7168), 114);
                            if (w.P()) {
                                w.X();
                            }
                            eVar2 = eVar3;
                            function11 = function2B;
                            function12 = function2C;
                            function13 = function2D;
                            function14 = function2A;
                            i19 = iA;
                            u3Var2 = u3VarA;
                            j8 = j12;
                            j9 = j10;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar2 = eVar;
                            u3Var2 = u3Var;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function10;
                            i19 = i6;
                            j8 = j6;
                            j9 = j7;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.fb
                                public final Object invoke(Object obj, Object obj2) {
                                    return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                        if (mVarA.w(i6)) {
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
                        i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
                    }
                    if ((i8 & 512) != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (mVarA.P(function6)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i9 |= i18;
                        }
                        if ((i9 & 306783379) != 306783378) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            mVarA.Q();
                            if ((i7 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i23 != 0) {
                                    function2B = l2.f14103a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = l2.f14103a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = l2.f14103a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = l2.f14103a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = d7.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = z7.f15925a.a(mVarA, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    u3VarA = db.f13051a.a(mVarA, 6);
                                    i9 &= -234881025;
                                } else {
                                    u3VarA = u3Var;
                                }
                                j10 = jG;
                            } else {
                                if (i22 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i23 != 0) {
                                    function2B = l2.f14103a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = l2.f14103a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = l2.f14103a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = l2.f14103a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = d7.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = z7.f15925a.a(mVarA, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    u3VarA = db.f13051a.a(mVarA, 6);
                                    i9 &= -234881025;
                                } else {
                                    u3VarA = u3Var;
                                }
                                j10 = jG;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                            }
                            int i28 = (234881024 & i9) ^ r19;
                            if (i28 <= 67108864) {
                            }
                            objN = mVarA.N();
                            if (z6) {
                                objN = new s1(u3VarA);
                                mVarA.G(objN);
                            } else {
                                objN = new s1(u3VarA);
                                mVarA.G(objN);
                            }
                            s1Var = (s1) objN;
                            long j13 = background;
                            zChanged = mVarA.changed(s1Var) | ((i28 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                            objN2 = mVarA.N();
                            if (zChanged) {
                                objN2 = new Function1() { // from class: i1.eb
                                    public final Object invoke(Object obj) {
                                        return jb.k(s1Var, u3VarA, (u3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: i1.eb
                                    public final Object invoke(Object obj) {
                                        return jb.k(s1Var, u3VarA, (u3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            int i29 = i9 >> 12;
                            mVar2 = mVarA;
                            gf.c(z3.f(eVar3, (Function1) objN2), null, j13, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i29 & 896) | 12582912 | (i29 & 7168), 114);
                            if (w.P()) {
                                w.X();
                            }
                            eVar2 = eVar3;
                            function11 = function2B;
                            function12 = function2C;
                            function13 = function2D;
                            function14 = function2A;
                            i19 = iA;
                            u3Var2 = u3VarA;
                            j8 = j13;
                            j9 = j10;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar2 = eVar;
                            u3Var2 = u3Var;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function10;
                            i19 = i6;
                            j8 = j6;
                            j9 = j7;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.fb
                                public final Object invoke(Object obj, Object obj2) {
                                    return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i9 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i210 = (234881024 & i9) ^ r19;
                        if (i210 <= 67108864) {
                        }
                        objN = mVarA.N();
                        if (z6) {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        } else {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        }
                        s1Var = (s1) objN;
                        long j14 = background;
                        zChanged = mVarA.changed(s1Var) | ((i210 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                        objN2 = mVarA.N();
                        if (zChanged) {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        int i211 = i9 >> 12;
                        mVar2 = mVarA;
                        gf.c(z3.f(eVar3, (Function1) objN2), null, j14, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i211 & 896) | 12582912 | (i211 & 7168), 114);
                        if (w.P()) {
                            w.X();
                        }
                        eVar2 = eVar3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        u3Var2 = u3VarA;
                        j8 = j14;
                        j9 = j10;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        u3Var2 = u3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.fb
                            public final Object invoke(Object obj, Object obj2) {
                                return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                        if (mVarA.P(function10)) {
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
                        if (mVarA.w(i6)) {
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
                        i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
                    }
                    if ((i8 & 512) != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (mVarA.P(function6)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i9 |= i18;
                        }
                        if ((i9 & 306783379) != 306783378) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            mVarA.Q();
                            if ((i7 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i23 != 0) {
                                    function2B = l2.f14103a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = l2.f14103a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = l2.f14103a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = l2.f14103a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = d7.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = z7.f15925a.a(mVarA, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    u3VarA = db.f13051a.a(mVarA, 6);
                                    i9 &= -234881025;
                                } else {
                                    u3VarA = u3Var;
                                }
                                j10 = jG;
                            } else {
                                if (i22 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i23 != 0) {
                                    function2B = l2.f14103a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = l2.f14103a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = l2.f14103a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = l2.f14103a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = d7.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = z7.f15925a.a(mVarA, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    u3VarA = db.f13051a.a(mVarA, 6);
                                    i9 &= -234881025;
                                } else {
                                    u3VarA = u3Var;
                                }
                                j10 = jG;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                            }
                            int i212 = (234881024 & i9) ^ r19;
                            if (i212 <= 67108864) {
                            }
                            objN = mVarA.N();
                            if (z6) {
                                objN = new s1(u3VarA);
                                mVarA.G(objN);
                            } else {
                                objN = new s1(u3VarA);
                                mVarA.G(objN);
                            }
                            s1Var = (s1) objN;
                            long j15 = background;
                            zChanged = mVarA.changed(s1Var) | ((i212 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                            objN2 = mVarA.N();
                            if (zChanged) {
                                objN2 = new Function1() { // from class: i1.eb
                                    public final Object invoke(Object obj) {
                                        return jb.k(s1Var, u3VarA, (u3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: i1.eb
                                    public final Object invoke(Object obj) {
                                        return jb.k(s1Var, u3VarA, (u3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            int i213 = i9 >> 12;
                            mVar2 = mVarA;
                            gf.c(z3.f(eVar3, (Function1) objN2), null, j15, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i213 & 896) | 12582912 | (i213 & 7168), 114);
                            if (w.P()) {
                                w.X();
                            }
                            eVar2 = eVar3;
                            function11 = function2B;
                            function12 = function2C;
                            function13 = function2D;
                            function14 = function2A;
                            i19 = iA;
                            u3Var2 = u3VarA;
                            j8 = j15;
                            j9 = j10;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar2 = eVar;
                            u3Var2 = u3Var;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function10;
                            i19 = i6;
                            j8 = j6;
                            j9 = j7;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.fb
                                public final Object invoke(Object obj, Object obj2) {
                                    return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i9 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i214 = (234881024 & i9) ^ r19;
                        if (i214 <= 67108864) {
                        }
                        objN = mVarA.N();
                        if (z6) {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        } else {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        }
                        s1Var = (s1) objN;
                        long j16 = background;
                        zChanged = mVarA.changed(s1Var) | ((i214 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                        objN2 = mVarA.N();
                        if (zChanged) {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        int i215 = i9 >> 12;
                        mVar2 = mVarA;
                        gf.c(z3.f(eVar3, (Function1) objN2), null, j16, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i215 & 896) | 12582912 | (i215 & 7168), 114);
                        if (w.P()) {
                            w.X();
                        }
                        eVar2 = eVar3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        u3Var2 = u3VarA;
                        j8 = j16;
                        j9 = j10;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        u3Var2 = u3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.fb
                            public final Object invoke(Object obj, Object obj2) {
                                return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.w(i6)) {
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
                    i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i216 = (234881024 & i9) ^ r19;
                        if (i216 <= 67108864) {
                        }
                        objN = mVarA.N();
                        if (z6) {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        } else {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        }
                        s1Var = (s1) objN;
                        long j17 = background;
                        zChanged = mVarA.changed(s1Var) | ((i216 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                        objN2 = mVarA.N();
                        if (zChanged) {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        int i217 = i9 >> 12;
                        mVar2 = mVarA;
                        gf.c(z3.f(eVar3, (Function1) objN2), null, j17, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i217 & 896) | 12582912 | (i217 & 7168), 114);
                        if (w.P()) {
                            w.X();
                        }
                        eVar2 = eVar3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        u3Var2 = u3VarA;
                        j8 = j17;
                        j9 = j10;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        u3Var2 = u3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.fb
                            public final Object invoke(Object obj, Object obj2) {
                                return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i218 = (234881024 & i9) ^ r19;
                    if (i218 <= 67108864) {
                    }
                    objN = mVarA.N();
                    if (z6) {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    } else {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    }
                    s1Var = (s1) objN;
                    long j18 = background;
                    zChanged = mVarA.changed(s1Var) | ((i218 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    int i219 = i9 >> 12;
                    mVar2 = mVarA;
                    gf.c(z3.f(eVar3, (Function1) objN2), null, j18, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i219 & 896) | 12582912 | (i219 & 7168), 114);
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    u3Var2 = u3VarA;
                    j8 = j18;
                    j9 = j10;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    u3Var2 = u3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.fb
                        public final Object invoke(Object obj, Object obj2) {
                            return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.P(function9)) {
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
                        if (mVarA.P(function10)) {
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
                        if (mVarA.w(i6)) {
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
                        i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
                    }
                    if ((i8 & 512) != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (mVarA.P(function6)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i9 |= i18;
                        }
                        if ((i9 & 306783379) != 306783378) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            mVarA.Q();
                            if ((i7 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i23 != 0) {
                                    function2B = l2.f14103a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = l2.f14103a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = l2.f14103a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = l2.f14103a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = d7.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = z7.f15925a.a(mVarA, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    u3VarA = db.f13051a.a(mVarA, 6);
                                    i9 &= -234881025;
                                } else {
                                    u3VarA = u3Var;
                                }
                                j10 = jG;
                            } else {
                                if (i22 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i23 != 0) {
                                    function2B = l2.f14103a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = l2.f14103a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = l2.f14103a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = l2.f14103a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = d7.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = z7.f15925a.a(mVarA, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    u3VarA = db.f13051a.a(mVarA, 6);
                                    i9 &= -234881025;
                                } else {
                                    u3VarA = u3Var;
                                }
                                j10 = jG;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                            }
                            int i2110 = (234881024 & i9) ^ r19;
                            if (i2110 <= 67108864) {
                            }
                            objN = mVarA.N();
                            if (z6) {
                                objN = new s1(u3VarA);
                                mVarA.G(objN);
                            } else {
                                objN = new s1(u3VarA);
                                mVarA.G(objN);
                            }
                            s1Var = (s1) objN;
                            long j19 = background;
                            zChanged = mVarA.changed(s1Var) | ((i2110 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                            objN2 = mVarA.N();
                            if (zChanged) {
                                objN2 = new Function1() { // from class: i1.eb
                                    public final Object invoke(Object obj) {
                                        return jb.k(s1Var, u3VarA, (u3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: i1.eb
                                    public final Object invoke(Object obj) {
                                        return jb.k(s1Var, u3VarA, (u3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            int i2111 = i9 >> 12;
                            mVar2 = mVarA;
                            gf.c(z3.f(eVar3, (Function1) objN2), null, j19, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i2111 & 896) | 12582912 | (i2111 & 7168), 114);
                            if (w.P()) {
                                w.X();
                            }
                            eVar2 = eVar3;
                            function11 = function2B;
                            function12 = function2C;
                            function13 = function2D;
                            function14 = function2A;
                            i19 = iA;
                            u3Var2 = u3VarA;
                            j8 = j19;
                            j9 = j10;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar2 = eVar;
                            u3Var2 = u3Var;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function10;
                            i19 = i6;
                            j8 = j6;
                            j9 = j7;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.fb
                                public final Object invoke(Object obj, Object obj2) {
                                    return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i9 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i2112 = (234881024 & i9) ^ r19;
                        if (i2112 <= 67108864) {
                        }
                        objN = mVarA.N();
                        if (z6) {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        } else {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        }
                        s1Var = (s1) objN;
                        long j110 = background;
                        zChanged = mVarA.changed(s1Var) | ((i2112 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                        objN2 = mVarA.N();
                        if (zChanged) {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        int i2113 = i9 >> 12;
                        mVar2 = mVarA;
                        gf.c(z3.f(eVar3, (Function1) objN2), null, j110, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i2113 & 896) | 12582912 | (i2113 & 7168), 114);
                        if (w.P()) {
                            w.X();
                        }
                        eVar2 = eVar3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        u3Var2 = u3VarA;
                        j8 = j110;
                        j9 = j10;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        u3Var2 = u3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.fb
                            public final Object invoke(Object obj, Object obj2) {
                                return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.w(i6)) {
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
                    i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i2114 = (234881024 & i9) ^ r19;
                        if (i2114 <= 67108864) {
                        }
                        objN = mVarA.N();
                        if (z6) {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        } else {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        }
                        s1Var = (s1) objN;
                        long j111 = background;
                        zChanged = mVarA.changed(s1Var) | ((i2114 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                        objN2 = mVarA.N();
                        if (zChanged) {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        int i2115 = i9 >> 12;
                        mVar2 = mVarA;
                        gf.c(z3.f(eVar3, (Function1) objN2), null, j111, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i2115 & 896) | 12582912 | (i2115 & 7168), 114);
                        if (w.P()) {
                            w.X();
                        }
                        eVar2 = eVar3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        u3Var2 = u3VarA;
                        j8 = j111;
                        j9 = j10;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        u3Var2 = u3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.fb
                            public final Object invoke(Object obj, Object obj2) {
                                return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i2116 = (234881024 & i9) ^ r19;
                    if (i2116 <= 67108864) {
                    }
                    objN = mVarA.N();
                    if (z6) {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    } else {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    }
                    s1Var = (s1) objN;
                    long j112 = background;
                    zChanged = mVarA.changed(s1Var) | ((i2116 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    int i2117 = i9 >> 12;
                    mVar2 = mVarA;
                    gf.c(z3.f(eVar3, (Function1) objN2), null, j112, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i2117 & 896) | 12582912 | (i2117 & 7168), 114);
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    u3Var2 = u3VarA;
                    j8 = j112;
                    j9 = j10;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    u3Var2 = u3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.fb
                        public final Object invoke(Object obj, Object obj2) {
                            return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.P(function10)) {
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
                    if (mVarA.w(i6)) {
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
                    i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i2118 = (234881024 & i9) ^ r19;
                        if (i2118 <= 67108864) {
                        }
                        objN = mVarA.N();
                        if (z6) {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        } else {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        }
                        s1Var = (s1) objN;
                        long j113 = background;
                        zChanged = mVarA.changed(s1Var) | ((i2118 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                        objN2 = mVarA.N();
                        if (zChanged) {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        int i2119 = i9 >> 12;
                        mVar2 = mVarA;
                        gf.c(z3.f(eVar3, (Function1) objN2), null, j113, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i2119 & 896) | 12582912 | (i2119 & 7168), 114);
                        if (w.P()) {
                            w.X();
                        }
                        eVar2 = eVar3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        u3Var2 = u3VarA;
                        j8 = j113;
                        j9 = j10;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        u3Var2 = u3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.fb
                            public final Object invoke(Object obj, Object obj2) {
                                return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i21110 = (234881024 & i9) ^ r19;
                    if (i21110 <= 67108864) {
                    }
                    objN = mVarA.N();
                    if (z6) {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    } else {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    }
                    s1Var = (s1) objN;
                    long j114 = background;
                    zChanged = mVarA.changed(s1Var) | ((i21110 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    int i21111 = i9 >> 12;
                    mVar2 = mVarA;
                    gf.c(z3.f(eVar3, (Function1) objN2), null, j114, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i21111 & 896) | 12582912 | (i21111 & 7168), 114);
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    u3Var2 = u3VarA;
                    j8 = j114;
                    j9 = j10;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    u3Var2 = u3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.fb
                        public final Object invoke(Object obj, Object obj2) {
                            return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.w(i6)) {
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
                i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
            }
            if ((i8 & 512) != 0) {
                if ((i7 & 805306368) == 0) {
                    if (mVarA.P(function6)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i9 |= i18;
                }
                if ((i9 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i21112 = (234881024 & i9) ^ r19;
                    if (i21112 <= 67108864) {
                    }
                    objN = mVarA.N();
                    if (z6) {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    } else {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    }
                    s1Var = (s1) objN;
                    long j115 = background;
                    zChanged = mVarA.changed(s1Var) | ((i21112 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    int i21113 = i9 >> 12;
                    mVar2 = mVarA;
                    gf.c(z3.f(eVar3, (Function1) objN2), null, j115, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i21113 & 896) | 12582912 | (i21113 & 7168), 114);
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    u3Var2 = u3VarA;
                    j8 = j115;
                    j9 = j10;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    u3Var2 = u3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.fb
                        public final Object invoke(Object obj, Object obj2) {
                            return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i9 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        function2B = l2.f14103a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = l2.f14103a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = l2.f14103a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = l2.f14103a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = d7.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = z7.f15925a.a(mVarA, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        u3VarA = db.f13051a.a(mVarA, 6);
                        i9 &= -234881025;
                    } else {
                        u3VarA = u3Var;
                    }
                    j10 = jG;
                } else {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        function2B = l2.f14103a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = l2.f14103a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = l2.f14103a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = l2.f14103a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = d7.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = z7.f15925a.a(mVarA, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        u3VarA = db.f13051a.a(mVarA, 6);
                        i9 &= -234881025;
                    } else {
                        u3VarA = u3Var;
                    }
                    j10 = jG;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                }
                int i21114 = (234881024 & i9) ^ r19;
                if (i21114 <= 67108864) {
                }
                objN = mVarA.N();
                if (z6) {
                    objN = new s1(u3VarA);
                    mVarA.G(objN);
                } else {
                    objN = new s1(u3VarA);
                    mVarA.G(objN);
                }
                s1Var = (s1) objN;
                long j116 = background;
                zChanged = mVarA.changed(s1Var) | ((i21114 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: i1.eb
                        public final Object invoke(Object obj) {
                            return jb.k(s1Var, u3VarA, (u3) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: i1.eb
                        public final Object invoke(Object obj) {
                            return jb.k(s1Var, u3VarA, (u3) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                int i21115 = i9 >> 12;
                mVar2 = mVarA;
                gf.c(z3.f(eVar3, (Function1) objN2), null, j116, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i21115 & 896) | 12582912 | (i21115 & 7168), 114);
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar3;
                function11 = function2B;
                function12 = function2C;
                function13 = function2D;
                function14 = function2A;
                i19 = iA;
                u3Var2 = u3VarA;
                j8 = j116;
                j9 = j10;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                u3Var2 = u3Var;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                i19 = i6;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.fb
                    public final Object invoke(Object obj, Object obj2) {
                        return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.P(function8)) {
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
                    if (mVarA.P(function9)) {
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
                        if (mVarA.P(function10)) {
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
                        if (mVarA.w(i6)) {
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
                        i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
                    }
                    if ((i8 & 512) != 0) {
                        if ((i7 & 805306368) == 0) {
                            if (mVarA.P(function6)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i9 |= i18;
                        }
                        if ((i9 & 306783379) != 306783378) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            mVarA.Q();
                            if ((i7 & 1) != 0) {
                                if (i22 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i23 != 0) {
                                    function2B = l2.f14103a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = l2.f14103a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = l2.f14103a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = l2.f14103a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = d7.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = z7.f15925a.a(mVarA, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    u3VarA = db.f13051a.a(mVarA, 6);
                                    i9 &= -234881025;
                                } else {
                                    u3VarA = u3Var;
                                }
                                j10 = jG;
                            } else {
                                if (i22 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i23 != 0) {
                                    function2B = l2.f14103a.b();
                                } else {
                                    function2B = function7;
                                }
                                if (i10 != 0) {
                                    function2C = l2.f14103a.c();
                                } else {
                                    function2C = function8;
                                }
                                if (i12 != 0) {
                                    function2D = l2.f14103a.d();
                                } else {
                                    function2D = function9;
                                }
                                if (i14 != 0) {
                                    function2A = l2.f14103a.a();
                                } else {
                                    function2A = function10;
                                }
                                if (i16 != 0) {
                                    iA = d7.INSTANCE.a();
                                } else {
                                    iA = i6;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    background = z7.f15925a.a(mVarA, 6).getBackground();
                                } else {
                                    background = j6;
                                }
                                if ((i8 & 128) != 0) {
                                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                    i9 &= -29360129;
                                } else {
                                    jG = j7;
                                }
                                if ((i8 & 256) != 0) {
                                    u3VarA = db.f13051a.a(mVarA, 6);
                                    i9 &= -234881025;
                                } else {
                                    u3VarA = u3Var;
                                }
                                j10 = jG;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                            }
                            int i21116 = (234881024 & i9) ^ r19;
                            if (i21116 <= 67108864) {
                            }
                            objN = mVarA.N();
                            if (z6) {
                                objN = new s1(u3VarA);
                                mVarA.G(objN);
                            } else {
                                objN = new s1(u3VarA);
                                mVarA.G(objN);
                            }
                            s1Var = (s1) objN;
                            long j117 = background;
                            zChanged = mVarA.changed(s1Var) | ((i21116 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                            objN2 = mVarA.N();
                            if (zChanged) {
                                objN2 = new Function1() { // from class: i1.eb
                                    public final Object invoke(Object obj) {
                                        return jb.k(s1Var, u3VarA, (u3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: i1.eb
                                    public final Object invoke(Object obj) {
                                        return jb.k(s1Var, u3VarA, (u3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            int i21117 = i9 >> 12;
                            mVar2 = mVarA;
                            gf.c(z3.f(eVar3, (Function1) objN2), null, j117, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i21117 & 896) | 12582912 | (i21117 & 7168), 114);
                            if (w.P()) {
                                w.X();
                            }
                            eVar2 = eVar3;
                            function11 = function2B;
                            function12 = function2C;
                            function13 = function2D;
                            function14 = function2A;
                            i19 = iA;
                            u3Var2 = u3VarA;
                            j8 = j117;
                            j9 = j10;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar2 = eVar;
                            u3Var2 = u3Var;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function10;
                            i19 = i6;
                            j8 = j6;
                            j9 = j7;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.fb
                                public final Object invoke(Object obj, Object obj2) {
                                    return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i9 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i21118 = (234881024 & i9) ^ r19;
                        if (i21118 <= 67108864) {
                        }
                        objN = mVarA.N();
                        if (z6) {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        } else {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        }
                        s1Var = (s1) objN;
                        long j118 = background;
                        zChanged = mVarA.changed(s1Var) | ((i21118 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                        objN2 = mVarA.N();
                        if (zChanged) {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        int i21119 = i9 >> 12;
                        mVar2 = mVarA;
                        gf.c(z3.f(eVar3, (Function1) objN2), null, j118, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i21119 & 896) | 12582912 | (i21119 & 7168), 114);
                        if (w.P()) {
                            w.X();
                        }
                        eVar2 = eVar3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        u3Var2 = u3VarA;
                        j8 = j118;
                        j9 = j10;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        u3Var2 = u3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.fb
                            public final Object invoke(Object obj, Object obj2) {
                                return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.w(i6)) {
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
                    i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i211110 = (234881024 & i9) ^ r19;
                        if (i211110 <= 67108864) {
                        }
                        objN = mVarA.N();
                        if (z6) {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        } else {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        }
                        s1Var = (s1) objN;
                        long j119 = background;
                        zChanged = mVarA.changed(s1Var) | ((i211110 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                        objN2 = mVarA.N();
                        if (zChanged) {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        int i211111 = i9 >> 12;
                        mVar2 = mVarA;
                        gf.c(z3.f(eVar3, (Function1) objN2), null, j119, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i211111 & 896) | 12582912 | (i211111 & 7168), 114);
                        if (w.P()) {
                            w.X();
                        }
                        eVar2 = eVar3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        u3Var2 = u3VarA;
                        j8 = j119;
                        j9 = j10;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        u3Var2 = u3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.fb
                            public final Object invoke(Object obj, Object obj2) {
                                return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i211112 = (234881024 & i9) ^ r19;
                    if (i211112 <= 67108864) {
                    }
                    objN = mVarA.N();
                    if (z6) {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    } else {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    }
                    s1Var = (s1) objN;
                    long j1110 = background;
                    zChanged = mVarA.changed(s1Var) | ((i211112 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    int i211113 = i9 >> 12;
                    mVar2 = mVarA;
                    gf.c(z3.f(eVar3, (Function1) objN2), null, j1110, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i211113 & 896) | 12582912 | (i211113 & 7168), 114);
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    u3Var2 = u3VarA;
                    j8 = j1110;
                    j9 = j10;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    u3Var2 = u3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.fb
                        public final Object invoke(Object obj, Object obj2) {
                            return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.P(function10)) {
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
                    if (mVarA.w(i6)) {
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
                    i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i211114 = (234881024 & i9) ^ r19;
                        if (i211114 <= 67108864) {
                        }
                        objN = mVarA.N();
                        if (z6) {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        } else {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        }
                        s1Var = (s1) objN;
                        long j1111 = background;
                        zChanged = mVarA.changed(s1Var) | ((i211114 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                        objN2 = mVarA.N();
                        if (zChanged) {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        int i211115 = i9 >> 12;
                        mVar2 = mVarA;
                        gf.c(z3.f(eVar3, (Function1) objN2), null, j1111, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i211115 & 896) | 12582912 | (i211115 & 7168), 114);
                        if (w.P()) {
                            w.X();
                        }
                        eVar2 = eVar3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        u3Var2 = u3VarA;
                        j8 = j1111;
                        j9 = j10;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        u3Var2 = u3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.fb
                            public final Object invoke(Object obj, Object obj2) {
                                return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i211116 = (234881024 & i9) ^ r19;
                    if (i211116 <= 67108864) {
                    }
                    objN = mVarA.N();
                    if (z6) {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    } else {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    }
                    s1Var = (s1) objN;
                    long j1112 = background;
                    zChanged = mVarA.changed(s1Var) | ((i211116 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    int i211117 = i9 >> 12;
                    mVar2 = mVarA;
                    gf.c(z3.f(eVar3, (Function1) objN2), null, j1112, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i211117 & 896) | 12582912 | (i211117 & 7168), 114);
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    u3Var2 = u3VarA;
                    j8 = j1112;
                    j9 = j10;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    u3Var2 = u3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.fb
                        public final Object invoke(Object obj, Object obj2) {
                            return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.w(i6)) {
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
                i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
            }
            if ((i8 & 512) != 0) {
                if ((i7 & 805306368) == 0) {
                    if (mVarA.P(function6)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i9 |= i18;
                }
                if ((i9 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i211118 = (234881024 & i9) ^ r19;
                    if (i211118 <= 67108864) {
                    }
                    objN = mVarA.N();
                    if (z6) {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    } else {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    }
                    s1Var = (s1) objN;
                    long j1113 = background;
                    zChanged = mVarA.changed(s1Var) | ((i211118 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    int i211119 = i9 >> 12;
                    mVar2 = mVarA;
                    gf.c(z3.f(eVar3, (Function1) objN2), null, j1113, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i211119 & 896) | 12582912 | (i211119 & 7168), 114);
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    u3Var2 = u3VarA;
                    j8 = j1113;
                    j9 = j10;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    u3Var2 = u3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.fb
                        public final Object invoke(Object obj, Object obj2) {
                            return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i9 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        function2B = l2.f14103a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = l2.f14103a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = l2.f14103a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = l2.f14103a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = d7.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = z7.f15925a.a(mVarA, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        u3VarA = db.f13051a.a(mVarA, 6);
                        i9 &= -234881025;
                    } else {
                        u3VarA = u3Var;
                    }
                    j10 = jG;
                } else {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        function2B = l2.f14103a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = l2.f14103a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = l2.f14103a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = l2.f14103a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = d7.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = z7.f15925a.a(mVarA, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        u3VarA = db.f13051a.a(mVarA, 6);
                        i9 &= -234881025;
                    } else {
                        u3VarA = u3Var;
                    }
                    j10 = jG;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                }
                int i2111110 = (234881024 & i9) ^ r19;
                if (i2111110 <= 67108864) {
                }
                objN = mVarA.N();
                if (z6) {
                    objN = new s1(u3VarA);
                    mVarA.G(objN);
                } else {
                    objN = new s1(u3VarA);
                    mVarA.G(objN);
                }
                s1Var = (s1) objN;
                long j1114 = background;
                zChanged = mVarA.changed(s1Var) | ((i2111110 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: i1.eb
                        public final Object invoke(Object obj) {
                            return jb.k(s1Var, u3VarA, (u3) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: i1.eb
                        public final Object invoke(Object obj) {
                            return jb.k(s1Var, u3VarA, (u3) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                int i2111111 = i9 >> 12;
                mVar2 = mVarA;
                gf.c(z3.f(eVar3, (Function1) objN2), null, j1114, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i2111111 & 896) | 12582912 | (i2111111 & 7168), 114);
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar3;
                function11 = function2B;
                function12 = function2C;
                function13 = function2D;
                function14 = function2A;
                i19 = iA;
                u3Var2 = u3VarA;
                j8 = j1114;
                j9 = j10;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                u3Var2 = u3Var;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                i19 = i6;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.fb
                    public final Object invoke(Object obj, Object obj2) {
                        return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.P(function9)) {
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
                    if (mVarA.P(function10)) {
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
                    if (mVarA.w(i6)) {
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
                    i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
                }
                if ((i8 & 512) != 0) {
                    if ((i7 & 805306368) == 0) {
                        if (mVarA.P(function6)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    if ((i9 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i7 & 1) != 0) {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        } else {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                function2B = l2.f14103a.b();
                            } else {
                                function2B = function7;
                            }
                            if (i10 != 0) {
                                function2C = l2.f14103a.c();
                            } else {
                                function2C = function8;
                            }
                            if (i12 != 0) {
                                function2D = l2.f14103a.d();
                            } else {
                                function2D = function9;
                            }
                            if (i14 != 0) {
                                function2A = l2.f14103a.a();
                            } else {
                                function2A = function10;
                            }
                            if (i16 != 0) {
                                iA = d7.INSTANCE.a();
                            } else {
                                iA = i6;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                background = z7.f15925a.a(mVarA, 6).getBackground();
                            } else {
                                background = j6;
                            }
                            if ((i8 & 128) != 0) {
                                jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                                i9 &= -29360129;
                            } else {
                                jG = j7;
                            }
                            if ((i8 & 256) != 0) {
                                u3VarA = db.f13051a.a(mVarA, 6);
                                i9 &= -234881025;
                            } else {
                                u3VarA = u3Var;
                            }
                            j10 = jG;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                        }
                        int i2111112 = (234881024 & i9) ^ r19;
                        if (i2111112 <= 67108864) {
                        }
                        objN = mVarA.N();
                        if (z6) {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        } else {
                            objN = new s1(u3VarA);
                            mVarA.G(objN);
                        }
                        s1Var = (s1) objN;
                        long j1115 = background;
                        zChanged = mVarA.changed(s1Var) | ((i2111112 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                        objN2 = mVarA.N();
                        if (zChanged) {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.eb
                                public final Object invoke(Object obj) {
                                    return jb.k(s1Var, u3VarA, (u3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        int i2111113 = i9 >> 12;
                        mVar2 = mVarA;
                        gf.c(z3.f(eVar3, (Function1) objN2), null, j1115, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i2111113 & 896) | 12582912 | (i2111113 & 7168), 114);
                        if (w.P()) {
                            w.X();
                        }
                        eVar2 = eVar3;
                        function11 = function2B;
                        function12 = function2C;
                        function13 = function2D;
                        function14 = function2A;
                        i19 = iA;
                        u3Var2 = u3VarA;
                        j8 = j1115;
                        j9 = j10;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        u3Var2 = u3Var;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        i19 = i6;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.fb
                            public final Object invoke(Object obj, Object obj2) {
                                return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i9 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i2111114 = (234881024 & i9) ^ r19;
                    if (i2111114 <= 67108864) {
                    }
                    objN = mVarA.N();
                    if (z6) {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    } else {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    }
                    s1Var = (s1) objN;
                    long j1116 = background;
                    zChanged = mVarA.changed(s1Var) | ((i2111114 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    int i2111115 = i9 >> 12;
                    mVar2 = mVarA;
                    gf.c(z3.f(eVar3, (Function1) objN2), null, j1116, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i2111115 & 896) | 12582912 | (i2111115 & 7168), 114);
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    u3Var2 = u3VarA;
                    j8 = j1116;
                    j9 = j10;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    u3Var2 = u3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.fb
                        public final Object invoke(Object obj, Object obj2) {
                            return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.w(i6)) {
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
                i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
            }
            if ((i8 & 512) != 0) {
                if ((i7 & 805306368) == 0) {
                    if (mVarA.P(function6)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i9 |= i18;
                }
                if ((i9 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i2111116 = (234881024 & i9) ^ r19;
                    if (i2111116 <= 67108864) {
                    }
                    objN = mVarA.N();
                    if (z6) {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    } else {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    }
                    s1Var = (s1) objN;
                    long j1117 = background;
                    zChanged = mVarA.changed(s1Var) | ((i2111116 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    int i2111117 = i9 >> 12;
                    mVar2 = mVarA;
                    gf.c(z3.f(eVar3, (Function1) objN2), null, j1117, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i2111117 & 896) | 12582912 | (i2111117 & 7168), 114);
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    u3Var2 = u3VarA;
                    j8 = j1117;
                    j9 = j10;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    u3Var2 = u3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.fb
                        public final Object invoke(Object obj, Object obj2) {
                            return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i9 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        function2B = l2.f14103a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = l2.f14103a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = l2.f14103a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = l2.f14103a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = d7.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = z7.f15925a.a(mVarA, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        u3VarA = db.f13051a.a(mVarA, 6);
                        i9 &= -234881025;
                    } else {
                        u3VarA = u3Var;
                    }
                    j10 = jG;
                } else {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        function2B = l2.f14103a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = l2.f14103a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = l2.f14103a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = l2.f14103a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = d7.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = z7.f15925a.a(mVarA, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        u3VarA = db.f13051a.a(mVarA, 6);
                        i9 &= -234881025;
                    } else {
                        u3VarA = u3Var;
                    }
                    j10 = jG;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                }
                int i2111118 = (234881024 & i9) ^ r19;
                if (i2111118 <= 67108864) {
                }
                objN = mVarA.N();
                if (z6) {
                    objN = new s1(u3VarA);
                    mVarA.G(objN);
                } else {
                    objN = new s1(u3VarA);
                    mVarA.G(objN);
                }
                s1Var = (s1) objN;
                long j1118 = background;
                zChanged = mVarA.changed(s1Var) | ((i2111118 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: i1.eb
                        public final Object invoke(Object obj) {
                            return jb.k(s1Var, u3VarA, (u3) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: i1.eb
                        public final Object invoke(Object obj) {
                            return jb.k(s1Var, u3VarA, (u3) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                int i2111119 = i9 >> 12;
                mVar2 = mVarA;
                gf.c(z3.f(eVar3, (Function1) objN2), null, j1118, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i2111119 & 896) | 12582912 | (i2111119 & 7168), 114);
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar3;
                function11 = function2B;
                function12 = function2C;
                function13 = function2D;
                function14 = function2A;
                i19 = iA;
                u3Var2 = u3VarA;
                j8 = j1118;
                j9 = j10;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                u3Var2 = u3Var;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                i19 = i6;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.fb
                    public final Object invoke(Object obj, Object obj2) {
                        return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.P(function10)) {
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
                if (mVarA.w(i6)) {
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
                i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
            }
            if ((i8 & 512) != 0) {
                if ((i7 & 805306368) == 0) {
                    if (mVarA.P(function6)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i9 |= i18;
                }
                if ((i9 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i7 & 1) != 0) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            function2B = l2.f14103a.b();
                        } else {
                            function2B = function7;
                        }
                        if (i10 != 0) {
                            function2C = l2.f14103a.c();
                        } else {
                            function2C = function8;
                        }
                        if (i12 != 0) {
                            function2D = l2.f14103a.d();
                        } else {
                            function2D = function9;
                        }
                        if (i14 != 0) {
                            function2A = l2.f14103a.a();
                        } else {
                            function2A = function10;
                        }
                        if (i16 != 0) {
                            iA = d7.INSTANCE.a();
                        } else {
                            iA = i6;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            background = z7.f15925a.a(mVarA, 6).getBackground();
                        } else {
                            background = j6;
                        }
                        if ((i8 & 128) != 0) {
                            jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                            i9 &= -29360129;
                        } else {
                            jG = j7;
                        }
                        if ((i8 & 256) != 0) {
                            u3VarA = db.f13051a.a(mVarA, 6);
                            i9 &= -234881025;
                        } else {
                            u3VarA = u3Var;
                        }
                        j10 = jG;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                    }
                    int i21111110 = (234881024 & i9) ^ r19;
                    if (i21111110 <= 67108864) {
                    }
                    objN = mVarA.N();
                    if (z6) {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    } else {
                        objN = new s1(u3VarA);
                        mVarA.G(objN);
                    }
                    s1Var = (s1) objN;
                    long j1119 = background;
                    zChanged = mVarA.changed(s1Var) | ((i21111110 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.eb
                            public final Object invoke(Object obj) {
                                return jb.k(s1Var, u3VarA, (u3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    int i21111111 = i9 >> 12;
                    mVar2 = mVarA;
                    gf.c(z3.f(eVar3, (Function1) objN2), null, j1119, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i21111111 & 896) | 12582912 | (i21111111 & 7168), 114);
                    if (w.P()) {
                        w.X();
                    }
                    eVar2 = eVar3;
                    function11 = function2B;
                    function12 = function2C;
                    function13 = function2D;
                    function14 = function2A;
                    i19 = iA;
                    u3Var2 = u3VarA;
                    j8 = j1119;
                    j9 = j10;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    u3Var2 = u3Var;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    i19 = i6;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.fb
                        public final Object invoke(Object obj, Object obj2) {
                            return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i9 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        function2B = l2.f14103a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = l2.f14103a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = l2.f14103a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = l2.f14103a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = d7.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = z7.f15925a.a(mVarA, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        u3VarA = db.f13051a.a(mVarA, 6);
                        i9 &= -234881025;
                    } else {
                        u3VarA = u3Var;
                    }
                    j10 = jG;
                } else {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        function2B = l2.f14103a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = l2.f14103a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = l2.f14103a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = l2.f14103a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = d7.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = z7.f15925a.a(mVarA, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        u3VarA = db.f13051a.a(mVarA, 6);
                        i9 &= -234881025;
                    } else {
                        u3VarA = u3Var;
                    }
                    j10 = jG;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                }
                int i21111112 = (234881024 & i9) ^ r19;
                if (i21111112 <= 67108864) {
                }
                objN = mVarA.N();
                if (z6) {
                    objN = new s1(u3VarA);
                    mVarA.G(objN);
                } else {
                    objN = new s1(u3VarA);
                    mVarA.G(objN);
                }
                s1Var = (s1) objN;
                long j11110 = background;
                zChanged = mVarA.changed(s1Var) | ((i21111112 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: i1.eb
                        public final Object invoke(Object obj) {
                            return jb.k(s1Var, u3VarA, (u3) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: i1.eb
                        public final Object invoke(Object obj) {
                            return jb.k(s1Var, u3VarA, (u3) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                int i21111113 = i9 >> 12;
                mVar2 = mVarA;
                gf.c(z3.f(eVar3, (Function1) objN2), null, j11110, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i21111113 & 896) | 12582912 | (i21111113 & 7168), 114);
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar3;
                function11 = function2B;
                function12 = function2C;
                function13 = function2D;
                function14 = function2A;
                i19 = iA;
                u3Var2 = u3VarA;
                j8 = j11110;
                j9 = j10;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                u3Var2 = u3Var;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                i19 = i6;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.fb
                    public final Object invoke(Object obj, Object obj2) {
                        return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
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
            if (mVarA.w(i6)) {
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
            i9 |= ((i8 & 256) == 0 || !mVarA.changed(u3Var)) ? 33554432 : 67108864;
        }
        if ((i8 & 512) != 0) {
            if ((i7 & 805306368) == 0) {
                if (mVarA.P(function6)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i9 |= i18;
            }
            if ((i9 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0) {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        function2B = l2.f14103a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = l2.f14103a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = l2.f14103a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = l2.f14103a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = d7.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = z7.f15925a.a(mVarA, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        u3VarA = db.f13051a.a(mVarA, 6);
                        i9 &= -234881025;
                    } else {
                        u3VarA = u3Var;
                    }
                    j10 = jG;
                } else {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        function2B = l2.f14103a.b();
                    } else {
                        function2B = function7;
                    }
                    if (i10 != 0) {
                        function2C = l2.f14103a.c();
                    } else {
                        function2C = function8;
                    }
                    if (i12 != 0) {
                        function2D = l2.f14103a.d();
                    } else {
                        function2D = function9;
                    }
                    if (i14 != 0) {
                        function2A = l2.f14103a.a();
                    } else {
                        function2A = function10;
                    }
                    if (i16 != 0) {
                        iA = d7.INSTANCE.a();
                    } else {
                        iA = i6;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        background = z7.f15925a.a(mVarA, 6).getBackground();
                    } else {
                        background = j6;
                    }
                    if ((i8 & 128) != 0) {
                        jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                        i9 &= -29360129;
                    } else {
                        jG = j7;
                    }
                    if ((i8 & 256) != 0) {
                        u3VarA = db.f13051a.a(mVarA, 6);
                        i9 &= -234881025;
                    } else {
                        u3VarA = u3Var;
                    }
                    j10 = jG;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
                }
                int i21111114 = (234881024 & i9) ^ r19;
                if (i21111114 <= 67108864) {
                }
                objN = mVarA.N();
                if (z6) {
                    objN = new s1(u3VarA);
                    mVarA.G(objN);
                } else {
                    objN = new s1(u3VarA);
                    mVarA.G(objN);
                }
                s1Var = (s1) objN;
                long j11111 = background;
                zChanged = mVarA.changed(s1Var) | ((i21111114 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: i1.eb
                        public final Object invoke(Object obj) {
                            return jb.k(s1Var, u3VarA, (u3) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: i1.eb
                        public final Object invoke(Object obj) {
                            return jb.k(s1Var, u3VarA, (u3) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                int i21111115 = i9 >> 12;
                mVar2 = mVarA;
                gf.c(z3.f(eVar3, (Function1) objN2), null, j11111, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i21111115 & 896) | 12582912 | (i21111115 & 7168), 114);
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar3;
                function11 = function2B;
                function12 = function2C;
                function13 = function2D;
                function14 = function2A;
                i19 = iA;
                u3Var2 = u3VarA;
                j8 = j11111;
                j9 = j10;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                u3Var2 = u3Var;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                i19 = i6;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.fb
                    public final Object invoke(Object obj, Object obj2) {
                        return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        if ((i9 & 306783379) != 306783378) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i9 & 1)) {
            mVarA.Q();
            if ((i7 & 1) != 0) {
                if (i22 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i23 != 0) {
                    function2B = l2.f14103a.b();
                } else {
                    function2B = function7;
                }
                if (i10 != 0) {
                    function2C = l2.f14103a.c();
                } else {
                    function2C = function8;
                }
                if (i12 != 0) {
                    function2D = l2.f14103a.d();
                } else {
                    function2D = function9;
                }
                if (i14 != 0) {
                    function2A = l2.f14103a.a();
                } else {
                    function2A = function10;
                }
                if (i16 != 0) {
                    iA = d7.INSTANCE.a();
                } else {
                    iA = i6;
                }
                if ((i8 & 64) != 0) {
                    i9 &= -3670017;
                    background = z7.f15925a.a(mVarA, 6).getBackground();
                } else {
                    background = j6;
                }
                if ((i8 & 128) != 0) {
                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                    i9 &= -29360129;
                } else {
                    jG = j7;
                }
                if ((i8 & 256) != 0) {
                    u3VarA = db.f13051a.a(mVarA, 6);
                    i9 &= -234881025;
                } else {
                    u3VarA = u3Var;
                }
                j10 = jG;
            } else {
                if (i22 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i23 != 0) {
                    function2B = l2.f14103a.b();
                } else {
                    function2B = function7;
                }
                if (i10 != 0) {
                    function2C = l2.f14103a.c();
                } else {
                    function2C = function8;
                }
                if (i12 != 0) {
                    function2D = l2.f14103a.d();
                } else {
                    function2D = function9;
                }
                if (i14 != 0) {
                    function2A = l2.f14103a.a();
                } else {
                    function2A = function10;
                }
                if (i16 != 0) {
                    iA = d7.INSTANCE.a();
                } else {
                    iA = i6;
                }
                if ((i8 & 64) != 0) {
                    i9 &= -3670017;
                    background = z7.f15925a.a(mVarA, 6).getBackground();
                } else {
                    background = j6;
                }
                if ((i8 & 128) != 0) {
                    jG = h2.g(background, mVarA, (i9 >> 18) & 14);
                    i9 &= -29360129;
                } else {
                    jG = j7;
                }
                if ((i8 & 256) != 0) {
                    u3VarA = db.f13051a.a(mVarA, 6);
                    i9 &= -234881025;
                } else {
                    u3VarA = u3Var;
                }
                j10 = jG;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1211482744, i9, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:93)");
            }
            int i21111116 = (234881024 & i9) ^ r19;
            if (i21111116 <= 67108864) {
            }
            objN = mVarA.N();
            if (z6) {
                objN = new s1(u3VarA);
                mVarA.G(objN);
            } else {
                objN = new s1(u3VarA);
                mVarA.G(objN);
            }
            s1Var = (s1) objN;
            long j11112 = background;
            zChanged = mVarA.changed(s1Var) | ((i21111116 <= 67108864 && mVarA.changed(u3VarA)) || (i9 & 100663296) == 67108864);
            objN2 = mVarA.N();
            if (zChanged) {
                objN2 = new Function1() { // from class: i1.eb
                    public final Object invoke(Object obj) {
                        return jb.k(s1Var, u3VarA, (u3) obj);
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function1() { // from class: i1.eb
                    public final Object invoke(Object obj) {
                        return jb.k(s1Var, u3VarA, (u3) obj);
                    }
                };
                mVarA.G(objN2);
            }
            int i21111117 = i9 >> 12;
            mVar2 = mVarA;
            gf.c(z3.f(eVar3, (Function1) objN2), null, j11112, j10, 0.0f, 0.0f, null, v.e(848889571, true, new a(iA, function2B, function6, function2D, function2A, s1Var, function2C), mVarA, 54), mVar2, (i21111117 & 896) | 12582912 | (i21111117 & 7168), 114);
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar3;
            function11 = function2B;
            function12 = function2C;
            function13 = function2D;
            function14 = function2A;
            i19 = iA;
            u3Var2 = u3VarA;
            j8 = j11112;
            j9 = j10;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar2 = eVar;
            u3Var2 = u3Var;
            function11 = function7;
            function12 = function8;
            function13 = function9;
            function14 = function10;
            i19 = i6;
            j8 = j6;
            j9 = j7;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.fb
                public final Object invoke(Object obj, Object obj2) {
                    return jb.l(eVar2, function11, function12, function13, function14, i19, j8, j9, u3Var2, function6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final int i6, final Function2<? super m, ? super Integer, Unit> function2, final Function3<? super s2, ? super m, ? super Integer, Unit> function3, final Function2<? super m, ? super Integer, Unit> function4, final Function2<? super m, ? super Integer, Unit> function5, final u3 u3Var, final Function2<? super m, ? super Integer, Unit> function6, m mVar, final int i7) {
        int i8;
        int i9;
        int i10;
        m mVarA = mVar.A(-280287501);
        if ((i7 & 6) == 0) {
            i8 = (mVarA.w(i6) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= mVarA.P(function2) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= mVarA.P(function3) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i8 |= mVarA.P(function4) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i8 |= mVarA.P(function5) ? 16384 : 8192;
        }
        if ((196608 & i7) == 0) {
            i8 |= mVarA.changed(u3Var) ? 131072 : 65536;
        }
        if ((i7 & 1572864) == 0) {
            i8 |= mVarA.P(function6) ? 1048576 : 524288;
        }
        if (mVarA.e((i8 & 599187) != 599186, i8 & 1)) {
            if (w.P()) {
                w.Y(-280287501, i8, -1, "androidx.compose.material3.ScaffoldLayout (Scaffold.kt:137)");
            }
            Object objN = mVarA.N();
            m.Companion companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = new d();
                mVarA.G(objN);
            }
            final d dVar = (d) objN;
            boolean z5 = (i8 & 112) == 32;
            Object objN2 = mVarA.N();
            if (z5 || objN2 == companion.a()) {
                objN2 = v.c(605195056, true, new g(function2));
                mVarA.G(objN2);
            }
            final Function2 function7 = (Function2) objN2;
            boolean z6 = (i8 & 7168) == 2048;
            Object objN3 = mVarA.N();
            if (z6 || objN3 == companion.a()) {
                objN3 = v.c(418899191, true, new f(function4));
                mVarA.G(objN3);
            }
            final Function2 function8 = (Function2) objN3;
            boolean z7 = (57344 & i8) == 16384;
            Object objN4 = mVarA.N();
            if (z7 || objN4 == companion.a()) {
                objN4 = v.c(338600263, true, new e(function5));
                mVarA.G(objN4);
            }
            final Function2 function9 = (Function2) objN4;
            boolean z8 = (i8 & 896) == 256;
            Object objN5 = mVarA.N();
            if (z8 || objN5 == companion.a()) {
                objN5 = v.c(-1776388365, true, new b(function3, dVar));
                mVarA.G(objN5);
            }
            final Function2 function10 = (Function2) objN5;
            boolean z9 = (3670016 & i8) == 1048576;
            Object objN6 = mVarA.N();
            if (z9 || objN6 == companion.a()) {
                objN6 = v.c(-1731662488, true, new c(function6));
                mVarA.G(objN6);
            }
            final Function2 function11 = (Function2) objN6;
            boolean zChanged = ((458752 & i8) == 131072) | mVarA.changed(function7) | mVarA.changed(function8) | mVarA.changed(function9) | ((i8 & 14) == 4) | mVarA.changed(function11) | mVarA.changed(function10);
            Object objN7 = mVarA.N();
            if (zChanged || objN7 == companion.a()) {
                i9 = 1;
                i10 = 0;
                Function2 function12 = new Function2() { // from class: i1.gb
                    public final Object invoke(Object obj, Object obj2) {
                        return jb.h(u3Var, function7, function8, function9, i6, function11, dVar, function10, (w0) obj, (b) obj2);
                    }
                };
                mVarA.G(function12);
                objN7 = function12;
            } else {
                i10 = 0;
                i9 = 1;
            }
            f0.a(null, (Function2) objN7, mVarA, i10, i9);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.hb
                public final Object invoke(Object obj, Object obj2) {
                    return jb.j(i6, function2, function3, function4, function5, u3Var, function6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 h(final u3 u3Var, Function2 function2, Function2 function3, Function2 function4, int i6, Function2 function5, d dVar, Function2 function6, final w0 w0Var, x3.b bVar) {
        int iR1;
        int iR2;
        int i7;
        c7 c7Var;
        Integer numValueOf;
        int iIntValue;
        int height;
        int iC;
        final int iL = x3.b.l(bVar.getValue());
        final int iK = x3.b.k(bVar.getValue());
        long jD = x3.b.d(bVar.getValue(), 0, 0, 0, 0, 10, null);
        int iD = u3Var.d(w0Var, w0Var.getLayoutDirection());
        int iB = u3Var.b(w0Var, w0Var.getLayoutDirection());
        int iC2 = u3Var.c(w0Var);
        final androidx.compose.ui.layout.v vVarU0 = ((c0) CollectionsKt.first(w0Var.W0(kb.TopBar, function2))).u0(jD);
        int i8 = (-iD) - iB;
        int i9 = -iC2;
        final androidx.compose.ui.layout.v vVarU1 = ((c0) CollectionsKt.first(w0Var.W0(kb.Snackbar, function3))).u0(x3.c.i(jD, i8, i9));
        final androidx.compose.ui.layout.v vVarU2 = ((c0) CollectionsKt.first(w0Var.W0(kb.Fab, function4))).u0(x3.c.i(jD, i8, i9));
        if (vVarU2.getWidth() == 0 && vVarU2.getHeight() == 0) {
            c7Var = null;
        } else {
            int width = vVarU2.getWidth();
            int height2 = vVarU2.getHeight();
            d7.Companion companion = d7.INSTANCE;
            if (d7.e(i6, companion.c())) {
                if (w0Var.getLayoutDirection() == t.Ltr) {
                    iR1 = w0Var.r1(f13930a);
                    i7 = iR1 + iD;
                } else {
                    iR2 = w0Var.r1(f13930a);
                    i7 = ((iL - iR2) - width) - iB;
                }
            } else if (!d7.e(i6, companion.a()) && !d7.e(i6, companion.b())) {
                i7 = (((iL - width) + iD) - iB) / 2;
            } else if (w0Var.getLayoutDirection() == t.Ltr) {
                iR2 = w0Var.r1(f13930a);
                i7 = ((iL - iR2) - width) - iB;
            } else {
                iR1 = w0Var.r1(f13930a);
                i7 = iR1 + iD;
            }
            c7Var = new c7(i7, width, height2);
        }
        final androidx.compose.ui.layout.v vVarU3 = ((c0) CollectionsKt.first(w0Var.W0(kb.BottomBar, function5))).u0(jD);
        int i10 = 0;
        boolean z5 = vVarU3.getWidth() == 0 && vVarU3.getHeight() == 0;
        if (c7Var != null) {
            if (z5 || d7.e(i6, d7.INSTANCE.b())) {
                height = c7Var.getHeight() + w0Var.r1(f13930a);
                iC = u3Var.c(w0Var);
            } else {
                height = vVarU3.getHeight() + c7Var.getHeight();
                iC = w0Var.r1(f13930a);
            }
            numValueOf = Integer.valueOf(height + iC);
        } else {
            numValueOf = null;
        }
        int height3 = vVarU1.getHeight();
        if (height3 != 0) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Integer numValueOf2 = Integer.valueOf(vVarU3.getHeight());
                if (z5) {
                    numValueOf2 = null;
                }
                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : u3Var.c(w0Var);
            }
            i10 = iIntValue + height3;
        }
        s2 s2VarG = x3.g(u3Var, w0Var);
        final Integer num = numValueOf;
        final c7 c7Var2 = c7Var;
        dVar.f(p2.h(p2.k(s2VarG, w0Var.getLayoutDirection()), (vVarU0.getWidth() == 0 && vVarU0.getHeight() == 0) ? s2VarG.getTop() : w0Var.v0(vVarU0.getHeight()), p2.j(s2VarG, w0Var.getLayoutDirection()), z5 ? s2VarG.getBottom() : w0Var.v0(vVarU3.getHeight())));
        final androidx.compose.ui.layout.v vVarU4 = ((c0) CollectionsKt.first(w0Var.W0(kb.MainContent, function6))).u0(jD);
        final int i11 = i10;
        return androidx.compose.ui.layout.m.s1(w0Var, iL, iK, null, new Function1() { // from class: i1.ib
            public final Object invoke(Object obj) {
                return jb.i(vVarU4, vVarU0, vVarU1, iL, u3Var, w0Var, iK, i11, vVarU3, c7Var2, vVarU2, num, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v vVar2, androidx.compose.ui.layout.v vVar3, int i6, u3 u3Var, w0 w0Var, int i7, int i8, androidx.compose.ui.layout.v vVar4, c7 c7Var, androidx.compose.ui.layout.v vVar5, Integer num, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.K(aVar, vVar, 0, 0, 0.0f, 4, null);
        androidx.compose.ui.layout.v.a.K(aVar, vVar2, 0, 0, 0.0f, 4, null);
        androidx.compose.ui.layout.v.a.K(aVar, vVar3, (((i6 - vVar3.getWidth()) + u3Var.d(w0Var, w0Var.getLayoutDirection())) - u3Var.b(w0Var, w0Var.getLayoutDirection())) / 2, i7 - i8, 0.0f, 4, null);
        androidx.compose.ui.layout.v.a.K(aVar, vVar4, 0, i7 - vVar4.getHeight(), 0.0f, 4, null);
        if (c7Var != null) {
            int left = c7Var.getLeft();
            Intrinsics.checkNotNull(num);
            androidx.compose.ui.layout.v.a.K(aVar, vVar5, left, i7 - num.intValue(), 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(int i6, Function2 function2, Function3 function3, Function2 function4, Function2 function5, u3 u3Var, Function2 function6, int i7, m mVar, int i8) {
        g(i6, function2, function3, function4, function5, u3Var, function6, mVar, b3.a(i7 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(s1 s1Var, u3 u3Var, u3 u3Var2) {
        s1Var.f(x3.h(u3Var, u3Var2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.e eVar, Function2 function2, Function2 function3, Function2 function4, Function2 function5, int i6, long j6, long j7, u3 u3Var, Function3 function6, int i7, int i8, m mVar, int i9) {
        f(eVar, function2, function3, function4, function5, i6, j6, j7, u3Var, function6, mVar, b3.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }
}
