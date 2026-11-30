package p004i1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.s0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.g1;
import androidx.core.app.NotificationCompat;
import f0.l;
import j1.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.d0;
import p002g3.g0;
import p002g3.u;
import p008n1.h0;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w2;
import p008n1.x2;
import p008n1.z4;
import t2.j0;
import t2.t0;
import v1.v;
import x3.d;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ae\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0089\u0001\u0010\u0016\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0091\u0001\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a5\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b \u0010!\"\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "color", "contentColor", "Lx3/h;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/t;", "border", "Lkotlin/Function0;", "", "content", "c", "(Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/x1;JJFFLandroidx/compose/foundation/t;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "onClick", "", "enabled", "Lf0/m;", "interactionSource", "e", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;ZLandroidx/compose/ui/graphics/x1;JJFFLandroidx/compose/foundation/t;Lf0/m;Lkotlin/jvm/functions/Function2;Ln1/m;III)V", "selected", "d", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;ZLandroidx/compose/ui/graphics/x1;JJFFLandroidx/compose/foundation/t;Lf0/m;Lkotlin/jvm/functions/Function2;Ln1/m;III)V", "backgroundColor", "", "h", "(Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/x1;JLandroidx/compose/foundation/t;F)Landroidx/compose/ui/e;", "elevation", "i", "(JFLn1/m;I)J", "Ln1/w2;", "a", "Ln1/w2;", "getLocalAbsoluteTonalElevation", "()Ln1/w2;", "LocalAbsoluteTonalElevation", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,488:1\n113#2:489\n113#2:490\n113#2:493\n113#2:494\n113#2:503\n113#2:504\n113#2:513\n113#2:514\n113#2:523\n75#3:491\n75#3:501\n75#3:511\n75#3:521\n49#4:492\n49#4:502\n49#4:512\n49#4:522\n1282#5,6:495\n1282#5,6:505\n1282#5,6:515\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt\n*L\n101#1:489\n102#1:490\n203#1:493\n204#1:494\n309#1:503\n310#1:504\n416#1:513\n417#1:514\n487#1:523\n106#1:491\n211#1:501\n317#1:511\n424#1:521\n106#1:492\n211#1:502\n317#1:512\n424#1:522\n210#1:495,6\n316#1:505,6\n423#1:515,6\n*E\n"})
public final class gf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<h> f13490a = h0.h(null, new Function0() { // from class: i1.ef
        public final Object invoke() {
            return gf.b();
        }
    }, 1, null);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,488:1\n75#2:489\n1#3:490\n1282#4,6:491\n1282#4,6:497\n70#5:503\n67#5,9:504\n77#5:543\n79#6,6:513\n86#6,3:528\n89#6,2:537\n93#6:542\n347#7,9:519\n356#7,3:539\n4206#8,6:531\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$1\n*L\n119#1:489\n121#1:491,6\n127#1:497,6\n111#1:503\n111#1:504,9\n111#1:543\n111#1:513,6\n111#1:528,3\n111#1:537,2\n111#1:542\n111#1:519,9\n111#1:539,3\n111#1:531,6\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f13491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x1 f13492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f13493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f13494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f13495e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f13496f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13497g;

        /* JADX INFO: renamed from: i1.gf$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0179a implements PointerInputEventHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0179a f13498a = new C0179a();

            C0179a() {
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
            public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(e eVar, x1 x1Var, long j6, float f6, BorderStroke borderStroke, float f7, Function2<? super m, ? super Integer, Unit> function2) {
            this.f13491a = eVar;
            this.f13492b = x1Var;
            this.f13493c = j6;
            this.f13494d = f6;
            this.f13495e = borderStroke;
            this.f13496f = f7;
            this.f13497g = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(g0 g0Var) {
            d0.d0(g0Var, true);
            return Unit.INSTANCE;
        }

        public final void b(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(421772006, i6, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:110)");
            }
            e eVarH = gf.h(this.f13491a, this.f13492b, gf.i(this.f13493c, this.f13494d, mVar, 0), this.f13495e, ((d) mVar.l(g1.f())).T1(this.f13496f));
            Object objN = mVar.N();
            m.Companion companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = new Function1() { // from class: i1.ff
                    public final Object invoke(Object obj) {
                        return gf.a.c((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            e eVarE = u.e(eVarH, false, (Function1) objN);
            Unit unit = Unit.INSTANCE;
            Object objN2 = mVar.N();
            if (objN2 == companion.a()) {
                objN2 = C0179a.f13498a;
                mVar.G(objN2);
            }
            e eVarC = t0.c(eVarE, unit, (PointerInputEventHandler) objN2);
            Function2<m, Integer, Unit> function2 = this.f13497g;
            x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), true);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE2 = androidx.compose.ui.c.e(mVar, eVarC);
            g.Companion companion2 = g.INSTANCE;
            Function0<g> function0A = companion2.a();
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
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE2, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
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
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,488:1\n75#2:489\n1#3:490\n70#4:491\n67#4,9:492\n77#4:531\n79#5,6:501\n86#5,3:516\n89#5,2:525\n93#5:530\n347#6,9:507\n356#6,3:527\n4206#7,6:519\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$2\n*L\n225#1:489\n216#1:491\n216#1:492,9\n216#1:531\n216#1:501,6\n216#1:516,3\n216#1:525,2\n216#1:530\n216#1:507,9\n216#1:527,3\n216#1:519,6\n*E\n"})
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f13499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x1 f13500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f13501c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f13502d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f13503e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ f0.m f13504f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f13505g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f13506h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f13507i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13508j;

        /* JADX WARN: Multi-variable type inference failed */
        b(e eVar, x1 x1Var, long j6, float f6, BorderStroke borderStroke, f0.m mVar, boolean z5, Function0<Unit> function0, float f7, Function2<? super m, ? super Integer, Unit> function2) {
            this.f13499a = eVar;
            this.f13500b = x1Var;
            this.f13501c = j6;
            this.f13502d = f6;
            this.f13503e = borderStroke;
            this.f13504f = mVar;
            this.f13505g = z5;
            this.f13506h = function0;
            this.f13507i = f7;
            this.f13508j = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(849208527, i6, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:215)");
            }
            e eVarC = y0.c(z.f(gf.h(w7.h(this.f13499a), this.f13500b, gf.i(this.f13501c, this.f13502d, mVar, 0), this.f13503e, ((d) mVar.l(g1.f())).T1(this.f13507i)), this.f13504f, bb.e(false, 0.0f, 0L, 7, null), this.f13505g, null, null, this.f13506h, 24, null), null, 1, null);
            Function2<m, Integer, Unit> function2 = this.f13508j;
            x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), true);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE = androidx.compose.ui.c.e(mVar, eVarC);
            g.Companion companion = g.INSTANCE;
            Function0<g> function0A = companion.a();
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
            z4.b(mVarA, d0VarI, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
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
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$3\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,488:1\n75#2:489\n1#3:490\n70#4:491\n67#4,9:492\n77#4:531\n79#5,6:501\n86#5,3:516\n89#5,2:525\n93#5:530\n347#6,9:507\n356#6,3:527\n4206#7,6:519\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$3\n*L\n331#1:489\n322#1:491\n322#1:492,9\n322#1:531\n322#1:501,6\n322#1:516,3\n322#1:525,2\n322#1:530\n322#1:507,9\n322#1:527,3\n322#1:519,6\n*E\n"})
    static final class c implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f13509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x1 f13510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f13511c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f13512d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f13513e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f13514f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ f0.m f13515g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f13516h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f13517i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ float f13518j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13519k;

        /* JADX WARN: Multi-variable type inference failed */
        c(e eVar, x1 x1Var, long j6, float f6, BorderStroke borderStroke, boolean z5, f0.m mVar, boolean z6, Function0<Unit> function0, float f7, Function2<? super m, ? super Integer, Unit> function2) {
            this.f13509a = eVar;
            this.f13510b = x1Var;
            this.f13511c = j6;
            this.f13512d = f6;
            this.f13513e = borderStroke;
            this.f13514f = z5;
            this.f13515g = mVar;
            this.f13516h = z6;
            this.f13517i = function0;
            this.f13518j = f7;
            this.f13519k = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1508735219, i6, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:321)");
            }
            e eVarC = y0.c(androidx.compose.foundation.selection.a.b(gf.h(w7.h(this.f13509a), this.f13510b, gf.i(this.f13511c, this.f13512d, mVar, 0), this.f13513e, ((d) mVar.l(g1.f())).T1(this.f13518j)), this.f13514f, this.f13515g, bb.e(false, 0.0f, 0L, 7, null), this.f13516h, null, this.f13517i, 16, null), null, 1, null);
            Function2<m, Integer, Unit> function2 = this.f13519k;
            x2.d0 d0VarI = q.i(b2.e.INSTANCE.o(), true);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE = androidx.compose.ui.c.e(mVar, eVarC);
            g.Companion companion = g.INSTANCE;
            Function0<g> function0A = companion.a();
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
            z4.b(mVarA, d0VarI, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final h b() {
        return h.e(h.h(0));
    }

    public static final void c(@Nullable e eVar, @Nullable x1 x1Var, long j6, long j7, float f6, float f7, @Nullable BorderStroke borderStroke, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            eVar = e.INSTANCE;
        }
        if ((i7 & 2) != 0) {
            x1Var = q1.a();
        }
        if ((i7 & 4) != 0) {
            j6 = z7.f15925a.a(mVar, 6).getSurface();
        }
        if ((i7 & 8) != 0) {
            j7 = h2.g(j6, mVar, (i6 >> 6) & 14);
        }
        if ((i7 & 16) != 0) {
            f6 = h.h(0);
        }
        if ((i7 & 32) != 0) {
            f7 = h.h(0);
        }
        if ((i7 & 64) != 0) {
            borderStroke = null;
        }
        if (w.P()) {
            w.Y(-1093433818, i6, -1, "androidx.compose.material3.Surface (Surface.kt:104)");
        }
        w2<h> w2Var = f13490a;
        float fH = h.h(((h) mVar.l(w2Var)).getValue() + f6);
        h0.d(new x2[]{r2.a().d(androidx.compose.ui.graphics.i0.m(j7)), w2Var.d(h.e(fH))}, v.e(421772006, true, new a(eVar, x1Var, j6, fH, borderStroke, f7, function2), mVar, 54), mVar, x2.f19849i | 48);
        if (w.P()) {
            w.X();
        }
    }

    public static final void d(boolean z5, @NotNull Function0<Unit> function0, @Nullable e eVar, boolean z6, @Nullable x1 x1Var, long j6, long j7, float f6, float f7, @Nullable BorderStroke borderStroke, @Nullable f0.m mVar, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar2, int i6, int i7, int i8) {
        e eVar2 = (i8 & 4) != 0 ? e.INSTANCE : eVar;
        boolean z7 = (i8 & 8) != 0 ? true : z6;
        x1 x1VarA = (i8 & 16) != 0 ? q1.a() : x1Var;
        long surface = (i8 & 32) != 0 ? z7.f15925a.a(mVar2, 6).getSurface() : j6;
        long jG = (i8 & 64) != 0 ? h2.g(surface, mVar2, (i6 >> 15) & 14) : j7;
        float fH = (i8 & 128) != 0 ? h.h(0) : f6;
        float fH2 = (i8 & 256) != 0 ? h.h(0) : f7;
        BorderStroke borderStroke2 = (i8 & 512) != 0 ? null : borderStroke;
        f0.m mVar3 = (i8 & 1024) == 0 ? mVar : null;
        if (w.P()) {
            w.Y(1416521139, i6, i7, "androidx.compose.material3.Surface (Surface.kt:313)");
        }
        if (mVar3 == null) {
            mVar2.s(1528143336);
            Object objN = mVar2.N();
            if (objN == m.INSTANCE.a()) {
                objN = l.a();
                mVar2.G(objN);
            }
            mVar3 = (f0.m) objN;
        } else {
            mVar2.s(-227800369);
        }
        mVar2.q();
        w2<h> w2Var = f13490a;
        float fH3 = h.h(((h) mVar2.l(w2Var)).getValue() + fH);
        h0.d(new x2[]{r2.a().d(androidx.compose.ui.graphics.i0.m(jG)), w2Var.d(h.e(fH3))}, v.e(1508735219, true, new c(eVar2, x1VarA, surface, fH3, borderStroke2, z5, mVar3, z7, function0, fH2, function2), mVar2, 54), mVar2, x2.f19849i | 48);
        if (w.P()) {
            w.X();
        }
    }

    public static final void e(@NotNull Function0<Unit> function0, @Nullable e eVar, boolean z5, @Nullable x1 x1Var, long j6, long j7, float f6, float f7, @Nullable BorderStroke borderStroke, @Nullable f0.m mVar, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar2, int i6, int i7, int i8) {
        e eVar2 = (i8 & 2) != 0 ? e.INSTANCE : eVar;
        boolean z6 = (i8 & 4) != 0 ? true : z5;
        x1 x1VarA = (i8 & 8) != 0 ? q1.a() : x1Var;
        long surface = (i8 & 16) != 0 ? z7.f15925a.a(mVar2, 6).getSurface() : j6;
        long jG = (i8 & 32) != 0 ? h2.g(surface, mVar2, (i6 >> 12) & 14) : j7;
        float fH = (i8 & 64) != 0 ? h.h(0) : f6;
        float fH2 = (i8 & 128) != 0 ? h.h(0) : f7;
        BorderStroke borderStroke2 = (i8 & 256) != 0 ? null : borderStroke;
        f0.m mVar3 = (i8 & 512) == 0 ? mVar : null;
        if (w.P()) {
            w.Y(-1472753265, i6, i7, "androidx.compose.material3.Surface (Surface.kt:207)");
        }
        if (mVar3 == null) {
            mVar2.s(-1701037204);
            Object objN = mVar2.N();
            if (objN == m.INSTANCE.a()) {
                objN = l.a();
                mVar2.G(objN);
            }
            mVar3 = (f0.m) objN;
        } else {
            mVar2.s(2023337163);
        }
        mVar2.q();
        w2<h> w2Var = f13490a;
        float fH3 = h.h(((h) mVar2.l(w2Var)).getValue() + fH);
        h0.d(new x2[]{r2.a().d(androidx.compose.ui.graphics.i0.m(jG)), w2Var.d(h.e(fH3))}, v.e(849208527, true, new b(eVar2, x1VarA, surface, fH3, borderStroke2, mVar3, z6, function0, fH2, function2), mVar2, 54), mVar2, x2.f19849i | 48);
        if (w.P()) {
            w.X();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e h(e eVar, x1 x1Var, long j6, BorderStroke borderStroke, float f6) {
        x1 x1Var2;
        e eVarB;
        if (f6 > 0.0f) {
            x1Var2 = x1Var;
            eVarB = w0.b(e.INSTANCE, (124895 & 1) != 0 ? 1.0f : 0.0f, (124895 & 2) != 0 ? 1.0f : 0.0f, (124895 & 4) == 0 ? 0.0f : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : f6, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & 1024) != 0 ? f2.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? q1.a() : x1Var2, (124895 & NotificationCompat.FLAG_BUBBLE) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? androidx.compose.ui.graphics.y0.a() : 0L, (32768 & 124895) != 0 ? androidx.compose.ui.graphics.y0.a() : 0L, (124895 & 65536) != 0 ? s0.INSTANCE.a() : 0);
        } else {
            x1Var2 = x1Var;
            eVarB = e.INSTANCE;
        }
        return f2.e.a(androidx.compose.foundation.h.c(eVar.then(eVarB).then(borderStroke != null ? androidx.compose.foundation.m.g(e.INSTANCE, borderStroke, x1Var2) : e.INSTANCE), j6, x1Var2), x1Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(long j6, float f6, m mVar, int i6) {
        if (w.P()) {
            w.Y(-2079918090, i6, -1, "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:478)");
        }
        long jE = h2.e(z7.f15925a.a(mVar, 6), j6, f6, mVar, (i6 << 3) & 1008);
        if (w.P()) {
            w.X();
        }
        return jE;
    }
}
