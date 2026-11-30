package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import j1.v0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u00020\u0004*\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lg1/df;", "", "<init>", "()V", "Lg1/cf;", "a", "(Landroidx/compose/runtime/Composer;I)Lg1/cf;", "Lg1/sg;", "c", "(Landroidx/compose/runtime/Composer;I)I", "Lg1/a2;", "b", "(Lg1/a2;)Lg1/cf;", "defaultTimePickerColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2144:1\n1#2:2145\n*E\n"})
public final class df {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final df f13009a = new df();

    private df() {
    }

    public final cf a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-2085808058, i6, -1, "androidx.compose.material3.TimePickerDefaults.colors (TimePicker.kt:284)");
        }
        cf cfVarB = b(u7.f14993a.a(composer, 6));
        if (d.P()) {
            d.X();
        }
        return cfVarB;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final cf b(ColorScheme colorScheme) throws NoWhenBranchMatchedException {
        cf defaultTimePickerColorsCached = colorScheme.getDefaultTimePickerColorsCached();
        if (defaultTimePickerColorsCached != null) {
            return defaultTimePickerColorsCached;
        }
        v0 v0Var = v0.f18219a;
        cf cfVar = new cf(d2.l(colorScheme, v0Var.a()), d2.l(colorScheme, v0Var.f()), d2.l(colorScheme, v0Var.j()), d2.l(colorScheme, v0Var.n()), d2.l(colorScheme, v0Var.d()), d2.l(colorScheme, v0Var.i()), d2.l(colorScheme, v0Var.p()), i0.INSTANCE.h(), d2.l(colorScheme, v0Var.q()), d2.l(colorScheme, v0Var.r()), d2.l(colorScheme, v0Var.y()), d2.l(colorScheme, v0Var.A()), d2.l(colorScheme, v0Var.z()), d2.l(colorScheme, v0Var.B()), null);
        colorScheme.y0(cfVar);
        return cfVar;
    }

    public final int c(Composer composer, int i6) {
        if (d.P()) {
            d.Y(517161502, i6, -1, "androidx.compose.material3.TimePickerDefaults.layoutType (TimePicker.kt:381)");
        }
        int iD1 = lg.d1(composer, 0);
        if (d.P()) {
            d.X();
        }
        return iD1;
    }
}
