package p004i1;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u00020\u0004*\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Li1/mg;", "", "<init>", "()V", "Li1/lg;", "a", "(Ln1/m;I)Li1/lg;", "Li1/ai;", "c", "(Ln1/m;I)I", "Li1/e2;", "b", "(Li1/e2;)Li1/lg;", "defaultTimePickerColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2144:1\n1#2:2145\n*E\n"})
public final class mg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final mg f14248a = new mg();

    private mg() {
    }

    @NotNull
    public final lg a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-2085808058, i6, -1, "androidx.compose.material3.TimePickerDefaults.colors (TimePicker.kt:284)");
        }
        lg lgVarB = b(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return lgVarB;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final lg b(@NotNull ColorScheme colorScheme) throws NoWhenBranchMatchedException {
        lg defaultTimePickerColorsCached = colorScheme.getDefaultTimePickerColorsCached();
        if (defaultTimePickerColorsCached != null) {
            return defaultTimePickerColorsCached;
        }
        x0 x0Var = x0.f18967a;
        lg lgVar = new lg(h2.l(colorScheme, x0Var.a()), h2.l(colorScheme, x0Var.f()), h2.l(colorScheme, x0Var.j()), h2.l(colorScheme, x0Var.n()), h2.l(colorScheme, x0Var.d()), h2.l(colorScheme, x0Var.i()), h2.l(colorScheme, x0Var.p()), i0.INSTANCE.i(), h2.l(colorScheme, x0Var.q()), h2.l(colorScheme, x0Var.r()), h2.l(colorScheme, x0Var.y()), h2.l(colorScheme, x0Var.A()), h2.l(colorScheme, x0Var.z()), h2.l(colorScheme, x0Var.B()), null);
        colorScheme.E0(lgVar);
        return lgVar;
    }

    public final int c(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(517161502, i6, -1, "androidx.compose.material3.TimePickerDefaults.layoutType (TimePicker.kt:381)");
        }
        int iD1 = th.d1(mVar, 0);
        if (w.P()) {
            w.X();
        }
        return iD1;
    }
}
