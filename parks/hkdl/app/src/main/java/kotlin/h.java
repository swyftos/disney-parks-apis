package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class h implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function2<Composer, Integer, Unit> f9210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Modifier f9211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Function2<Composer, Integer, Unit> f9212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Function2<Composer, Integer, Unit> f9213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ x1 f9214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ long f9215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ long f9216g;

    /* JADX WARN: Multi-variable type inference failed */
    public h(Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, x1 x1Var, long j6, long j7) {
        this.f9210a = function2;
        this.f9211b = modifier;
        this.f9212c = function3;
        this.f9213d = function4;
        this.f9214e = x1Var;
        this.f9215f = j6;
        this.f9216g = j7;
    }

    public final void a(Composer composer, int i6) {
        if (!composer.g((i6 & 3) != 2, i6 & 1)) {
            composer.r();
            return;
        }
        if (d.P()) {
            d.Y(-488319269, i6, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:181)");
        }
        C0329e.f(this.f9210a, this.f9211b, this.f9212c, this.f9213d, this.f9214e, this.f9215f, this.f9216g, composer, 0, 0);
        if (d.P()) {
            d.X();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((Composer) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
