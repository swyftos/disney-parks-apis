package p005g1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.s0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.g1;
import e0.l;
import e0.m;
import h1.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.d0;
import p004d3.f0;
import p004d3.u;
import p008k1.b0;
import p008k1.c0;
import p008k1.g;
import p008k1.g2;
import p008k1.h2;
import p008k1.q3;
import q2.j0;
import q2.t0;
import u3.h;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ae\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0089\u0001\u0010\u0016\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0091\u0001\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a5\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b \u0010!\"\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "color", "contentColor", "Lu3/h;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/t;", "border", "Lkotlin/Function0;", "", "content", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/x1;JJFFLandroidx/compose/foundation/t;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "onClick", "", "enabled", "Le0/m;", "interactionSource", "e", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/x1;JJFFLandroidx/compose/foundation/t;Le0/m;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "selected", "d", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/x1;JJFFLandroidx/compose/foundation/t;Le0/m;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "backgroundColor", "", "h", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/x1;JLandroidx/compose/foundation/t;F)Landroidx/compose/ui/Modifier;", "elevation", "i", "(JFLandroidx/compose/runtime/Composer;I)J", "Lk1/g2;", "a", "Lk1/g2;", "getLocalAbsoluteTonalElevation", "()Lk1/g2;", "LocalAbsoluteTonalElevation", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,488:1\n113#2:489\n113#2:490\n113#2:493\n113#2:494\n113#2:503\n113#2:504\n113#2:513\n113#2:514\n113#2:523\n75#3:491\n75#3:501\n75#3:511\n75#3:521\n49#4:492\n49#4:502\n49#4:512\n49#4:522\n1282#5,6:495\n1282#5,6:505\n1282#5,6:515\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt\n*L\n101#1:489\n102#1:490\n203#1:493\n204#1:494\n309#1:503\n310#1:504\n416#1:513\n417#1:514\n487#1:523\n106#1:491\n211#1:501\n317#1:511\n424#1:521\n106#1:492\n211#1:502\n317#1:512\n424#1:522\n210#1:495,6\n316#1:505,6\n423#1:515,6\n*E\n"})
public final class pd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g2<h> f14462a = b0.h(null, new Function0() { // from class: g1.nd
        public final Object invoke() {
            return pd.b();
        }
    }, 1, null);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,488:1\n75#2:489\n1#3:490\n1282#4,6:491\n1282#4,6:497\n70#5:503\n67#5,9:504\n77#5:543\n79#6,6:513\n86#6,3:528\n89#6,2:537\n93#6:542\n347#7,9:519\n356#7,3:539\n4206#8,6:531\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$1\n*L\n119#1:489\n121#1:491,6\n127#1:497,6\n111#1:503\n111#1:504,9\n111#1:543\n111#1:513,6\n111#1:528,3\n111#1:537,2\n111#1:542\n111#1:519,9\n111#1:539,3\n111#1:531,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f14463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x1 f14464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f14465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f14466d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f14467e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f14468f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f14469g;

        /* JADX INFO: renamed from: g1.pd$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0195a implements PointerInputEventHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0195a f14470a = new C0195a();

            C0195a() {
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
            public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Modifier modifier, x1 x1Var, long j6, float f6, BorderStroke borderStroke, float f7, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f14463a = modifier;
            this.f14464b = x1Var;
            this.f14465c = j6;
            this.f14466d = f6;
            this.f14467e = borderStroke;
            this.f14468f = f7;
            this.f14469g = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(f0 f0Var) {
            d0.b0(f0Var, true);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(421772006, i6, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:110)");
            }
            Modifier modifierH = pd.h(this.f14463a, this.f14464b, pd.i(this.f14465c, this.f14466d, composer, 0), this.f14467e, ((u3.d) composer.p(g1.f())).V1(this.f14468f));
            Object objO = composer.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = new Function1() { // from class: g1.od
                    public final Object invoke(Object obj) {
                        return pd.a.c((f0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierE = u.e(modifierH, false, (Function1) objO);
            Unit unit = Unit.INSTANCE;
            Object objO2 = composer.O();
            if (objO2 == companion.a()) {
                objO2 = C0195a.f14470a;
                composer.I(objO2);
            }
            Modifier modifierC = t0.c(modifierE, unit, (PointerInputEventHandler) objO2);
            Function2<Composer, Integer, Unit> function2 = this.f14469g;
            u2.d0 d0VarI = p.i(e.INSTANCE.o(), true);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composer, modifierC);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                g.d();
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
            q3.b(composerA, modifierE2, companion2.f());
            v vVar = v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,488:1\n75#2:489\n1#3:490\n70#4:491\n67#4,9:492\n77#4:531\n79#5,6:501\n86#5,3:516\n89#5,2:525\n93#5:530\n347#6,9:507\n356#6,3:527\n4206#7,6:519\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$2\n*L\n225#1:489\n216#1:491\n216#1:492,9\n216#1:531\n216#1:501,6\n216#1:516,3\n216#1:525,2\n216#1:530\n216#1:507,9\n216#1:527,3\n216#1:519,6\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f14471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x1 f14472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f14473c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f14474d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f14475e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ m f14476f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f14477g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f14478h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f14479i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f14480j;

        /* JADX WARN: Multi-variable type inference failed */
        b(Modifier modifier, x1 x1Var, long j6, float f6, BorderStroke borderStroke, m mVar, boolean z6, Function0<Unit> function0, float f7, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f14471a = modifier;
            this.f14472b = x1Var;
            this.f14473c = j6;
            this.f14474d = f6;
            this.f14475e = borderStroke;
            this.f14476f = mVar;
            this.f14477g = z6;
            this.f14478h = function0;
            this.f14479i = f7;
            this.f14480j = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(849208527, i6, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:215)");
            }
            Modifier modifierC = y0.c(z.f(pd.h(r7.h(this.f14471a), this.f14472b, pd.i(this.f14473c, this.f14474d, composer, 0), this.f14475e, ((u3.d) composer.p(g1.f())).V1(this.f14479i)), this.f14476f, wa.e(false, 0.0f, 0L, 7, null), this.f14477g, null, null, this.f14478h, 24, null), null, 1, null);
            Function2<Composer, Integer, Unit> function2 = this.f14480j;
            u2.d0 d0VarI = p.i(e.INSTANCE.o(), true);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierC);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            v vVar = v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$3\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,488:1\n75#2:489\n1#3:490\n70#4:491\n67#4,9:492\n77#4:531\n79#5,6:501\n86#5,3:516\n89#5,2:525\n93#5:530\n347#6,9:507\n356#6,3:527\n4206#7,6:519\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$3\n*L\n331#1:489\n322#1:491\n322#1:492,9\n322#1:531\n322#1:501,6\n322#1:516,3\n322#1:525,2\n322#1:530\n322#1:507,9\n322#1:527,3\n322#1:519,6\n*E\n"})
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f14481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x1 f14482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f14483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f14484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BorderStroke f14485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f14486f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ m f14487g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f14488h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f14489i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ float f14490j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f14491k;

        /* JADX WARN: Multi-variable type inference failed */
        c(Modifier modifier, x1 x1Var, long j6, float f6, BorderStroke borderStroke, boolean z6, m mVar, boolean z7, Function0<Unit> function0, float f7, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f14481a = modifier;
            this.f14482b = x1Var;
            this.f14483c = j6;
            this.f14484d = f6;
            this.f14485e = borderStroke;
            this.f14486f = z6;
            this.f14487g = mVar;
            this.f14488h = z7;
            this.f14489i = function0;
            this.f14490j = f7;
            this.f14491k = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(1508735219, i6, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:321)");
            }
            Modifier modifierC = y0.c(androidx.compose.foundation.selection.a.b(pd.h(r7.h(this.f14481a), this.f14482b, pd.i(this.f14483c, this.f14484d, composer, 0), this.f14485e, ((u3.d) composer.p(g1.f())).V1(this.f14490j)), this.f14486f, this.f14487g, wa.e(false, 0.0f, 0L, 7, null), this.f14488h, null, this.f14489i, 16, null), null, 1, null);
            Function2<Composer, Integer, Unit> function2 = this.f14491k;
            u2.d0 d0VarI = p.i(e.INSTANCE.o(), true);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierC);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            v vVar = v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h b() {
        return h.e(h.h(0));
    }

    public static final void c(Modifier modifier, x1 x1Var, long j6, long j7, float f6, float f7, BorderStroke borderStroke, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if ((i7 & 2) != 0) {
            x1Var = q1.a();
        }
        if ((i7 & 4) != 0) {
            j6 = u7.f14993a.a(composer, 6).getSurface();
        }
        if ((i7 & 8) != 0) {
            j7 = d2.g(j6, composer, (i6 >> 6) & 14);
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
        if (d.P()) {
            d.Y(-1093433818, i6, -1, "androidx.compose.material3.Surface (Surface.kt:104)");
        }
        g2<h> g2Var = f14462a;
        float fH = h.h(((h) composer.p(g2Var)).getValue() + f6);
        b0.d(new h2[]{n2.a().d(i0.l(j7)), g2Var.d(h.e(fH))}, s1.v.e(421772006, true, new a(modifier, x1Var, j6, fH, borderStroke, f7, function2), composer, 54), composer, h2.f19058i | 48);
        if (d.P()) {
            d.X();
        }
    }

    public static final void d(boolean z6, Function0<Unit> function0, Modifier modifier, boolean z7, x1 x1Var, long j6, long j7, float f6, float f7, BorderStroke borderStroke, m mVar, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6, int i7, int i8) {
        Modifier modifier2 = (i8 & 4) != 0 ? Modifier.INSTANCE : modifier;
        boolean z8 = (i8 & 8) != 0 ? true : z7;
        x1 x1VarA = (i8 & 16) != 0 ? q1.a() : x1Var;
        long surface = (i8 & 32) != 0 ? u7.f14993a.a(composer, 6).getSurface() : j6;
        long jG = (i8 & 64) != 0 ? d2.g(surface, composer, (i6 >> 15) & 14) : j7;
        float fH = (i8 & 128) != 0 ? h.h(0) : f6;
        float fH2 = (i8 & 256) != 0 ? h.h(0) : f7;
        BorderStroke borderStroke2 = (i8 & 512) != 0 ? null : borderStroke;
        m mVar2 = (i8 & 1024) == 0 ? mVar : null;
        if (d.P()) {
            d.Y(1416521139, i6, i7, "androidx.compose.material3.Surface (Surface.kt:313)");
        }
        if (mVar2 == null) {
            composer.v(1528143336);
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = l.a();
                composer.I(objO);
            }
            mVar2 = (m) objO;
        } else {
            composer.v(-227800369);
        }
        composer.t();
        g2<h> g2Var = f14462a;
        float fH3 = h.h(((h) composer.p(g2Var)).getValue() + fH);
        b0.d(new h2[]{n2.a().d(i0.l(jG)), g2Var.d(h.e(fH3))}, s1.v.e(1508735219, true, new c(modifier2, x1VarA, surface, fH3, borderStroke2, z6, mVar2, z8, function0, fH2, function2), composer, 54), composer, h2.f19058i | 48);
        if (d.P()) {
            d.X();
        }
    }

    public static final void e(Function0<Unit> function0, Modifier modifier, boolean z6, x1 x1Var, long j6, long j7, float f6, float f7, BorderStroke borderStroke, m mVar, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6, int i7, int i8) {
        Modifier modifier2 = (i8 & 2) != 0 ? Modifier.INSTANCE : modifier;
        boolean z7 = (i8 & 4) != 0 ? true : z6;
        x1 x1VarA = (i8 & 8) != 0 ? q1.a() : x1Var;
        long surface = (i8 & 16) != 0 ? u7.f14993a.a(composer, 6).getSurface() : j6;
        long jG = (i8 & 32) != 0 ? d2.g(surface, composer, (i6 >> 12) & 14) : j7;
        float fH = (i8 & 64) != 0 ? h.h(0) : f6;
        float fH2 = (i8 & 128) != 0 ? h.h(0) : f7;
        BorderStroke borderStroke2 = (i8 & 256) != 0 ? null : borderStroke;
        m mVar2 = (i8 & 512) == 0 ? mVar : null;
        if (d.P()) {
            d.Y(-1472753265, i6, i7, "androidx.compose.material3.Surface (Surface.kt:207)");
        }
        if (mVar2 == null) {
            composer.v(-1701037204);
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = l.a();
                composer.I(objO);
            }
            mVar2 = (m) objO;
        } else {
            composer.v(2023337163);
        }
        composer.t();
        g2<h> g2Var = f14462a;
        float fH3 = h.h(((h) composer.p(g2Var)).getValue() + fH);
        b0.d(new h2[]{n2.a().d(i0.l(jG)), g2Var.d(h.e(fH3))}, s1.v.e(849208527, true, new b(modifier2, x1VarA, surface, fH3, borderStroke2, mVar2, z7, function0, fH2, function2), composer, 54), composer, h2.f19058i | 48);
        if (d.P()) {
            d.X();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier h(Modifier modifier, x1 x1Var, long j6, BorderStroke borderStroke, float f6) {
        x1 x1Var2;
        Modifier modifierB;
        if (f6 > 0.0f) {
            x1Var2 = x1Var;
            modifierB = w0.b(Modifier.INSTANCE, (124895 & 1) != 0 ? 1.0f : 0.0f, (124895 & 2) != 0 ? 1.0f : 0.0f, (124895 & 4) == 0 ? 0.0f : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : f6, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & 1024) != 0 ? f2.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? q1.a() : x1Var2, (124895 & 4096) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? androidx.compose.ui.graphics.y0.a() : 0L, (32768 & 124895) != 0 ? androidx.compose.ui.graphics.y0.a() : 0L, (124895 & 65536) != 0 ? s0.INSTANCE.a() : 0);
        } else {
            x1Var2 = x1Var;
            modifierB = Modifier.INSTANCE;
        }
        return c2.e.a(androidx.compose.foundation.h.c(modifier.then(modifierB).then(borderStroke != null ? androidx.compose.foundation.m.g(Modifier.INSTANCE, borderStroke, x1Var2) : Modifier.INSTANCE), j6, x1Var2), x1Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(long j6, float f6, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-2079918090, i6, -1, "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:478)");
        }
        long jE = d2.e(u7.f14993a.a(composer, 6), j6, f6, composer, (i6 << 3) & 1008);
        if (d.P()) {
            d.X();
        }
        return jE;
    }
}
