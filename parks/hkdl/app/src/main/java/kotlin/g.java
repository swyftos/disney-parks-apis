package kotlin;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.c0;
import p008k1.q3;
import u2.d0;
import u3.h;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogImpl$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,450:1\n113#2:451\n113#2:489\n70#3:452\n67#3,9:453\n77#3:493\n79#4,6:462\n86#4,3:477\n89#4,2:486\n93#4:492\n347#5,9:468\n356#5:488\n357#5,2:490\n4206#6,6:480\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogImpl$1\n*L\n152#1:451\n153#1:489\n152#1:452\n152#1:453,9\n152#1:493\n152#1:462,6\n152#1:477,3\n152#1:486,2\n152#1:492\n152#1:468,9\n152#1:488\n152#1:490,2\n152#1:480,6\n*E\n"})
public final class g implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function2<Composer, Integer, Unit> f9180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Function2<Composer, Integer, Unit> f9181b;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9183b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3) {
            this.f9182a = function2;
            this.f9183b = function3;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1975681962, i6, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:153)");
            }
            Function2<Composer, Integer, Unit> function2 = this.f9182a;
            if (function2 == null) {
                composer.v(690531395);
            } else {
                composer.v(-254819458);
                function2.invoke(composer, 0);
            }
            composer.t();
            this.f9183b.invoke(composer, 0);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3) {
        this.f9180a = function2;
        this.f9181b = function3;
    }

    public final void a(Composer composer, int i6) {
        if (!composer.g((i6 & 3) != 2, i6 & 1)) {
            composer.r();
            return;
        }
        if (d.P()) {
            d.Y(-309297447, i6, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:151)");
        }
        float f6 = 8;
        Modifier modifierO = o2.o(g3.h(Modifier.INSTANCE, 0.0f, 1, null), h.h(f6), h.h(2));
        Function2<Composer, Integer, Unit> function2 = this.f9180a;
        Function2<Composer, Integer, Unit> function3 = this.f9181b;
        d0 d0VarI = p.i(e.INSTANCE.o(), false);
        int iA = p008k1.g.a(composer, 0);
        c0 c0VarI = composer.i();
        Modifier modifierE = c.e(composer, modifierO);
        w2.g.Companion companion = w2.g.INSTANCE;
        Function0<w2.g> function0A = companion.a();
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
        q3.b(composerA, d0VarI, companion.e());
        q3.b(composerA, c0VarI, companion.g());
        Function2<w2.g, Integer, Unit> function2B = companion.b();
        if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
            composerA.I(Integer.valueOf(iA));
            composerA.e(Integer.valueOf(iA), function2B);
        }
        q3.b(composerA, modifierE, companion.f());
        v vVar = v.f3649a;
        C0329e.h(h.h(f6), h.h(12), s1.v.e(-1975681962, true, new a(function2, function3), composer, 54), composer, 438);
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
