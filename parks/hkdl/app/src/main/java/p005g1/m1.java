package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import j1.j;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JK\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u00020\u0004*\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lg1/m1;", "", "<init>", "()V", "Lg1/l1;", "a", "(Landroidx/compose/runtime/Composer;I)Lg1/l1;", "Landroidx/compose/ui/graphics/i0;", "checkedColor", "uncheckedColor", "checkmarkColor", "disabledCheckedColor", "disabledUncheckedColor", "disabledIndeterminateColor", "b", "(JJJJJJLandroidx/compose/runtime/Composer;II)Lg1/l1;", "Lu3/h;", "F", "d", "()F", "StrokeWidth", "Lg1/a2;", "c", "(Lg1/a2;)Lg1/l1;", "defaultCheckboxColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,739:1\n1#2:740\n113#3:741\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxDefaults\n*L\n391#1:741\n*E\n"})
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m1 f14012a = new m1();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float StrokeWidth = h.h(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14014c = 0;

    private m1() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final l1 a(Composer composer, int i6) throws NoWhenBranchMatchedException {
        if (d.P()) {
            d.Y(-9530498, i6, -1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:315)");
        }
        l1 l1VarC = c(u7.f14993a.a(composer, 6));
        if (d.P()) {
            d.X();
        }
        return l1VarC;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final l1 b(long j6, long j7, long j8, long j9, long j10, long j11, Composer composer, int i6, int i7) throws NoWhenBranchMatchedException {
        long jI = (i7 & 1) != 0 ? i0.INSTANCE.i() : j6;
        long jI2 = (i7 & 2) != 0 ? i0.INSTANCE.i() : j7;
        long jI3 = (i7 & 4) != 0 ? i0.INSTANCE.i() : j8;
        long jI4 = (i7 & 8) != 0 ? i0.INSTANCE.i() : j9;
        long jI5 = (i7 & 16) != 0 ? i0.INSTANCE.i() : j10;
        long jI6 = (i7 & 32) != 0 ? i0.INSTANCE.i() : j11;
        if (d.P()) {
            d.Y(-89536160, i6, -1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:341)");
        }
        l1 l1VarC = c(u7.f14993a.a(composer, 6));
        i0.Companion companion = i0.INSTANCE;
        l1 l1VarE = l1VarC.e(jI3, companion.h(), jI, companion.h(), jI4, companion.h(), jI6, jI, jI2, jI4, jI5, jI6);
        if (d.P()) {
            d.X();
        }
        return l1VarE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final l1 c(ColorScheme colorScheme) throws NoWhenBranchMatchedException {
        l1 defaultCheckboxColorsCached = colorScheme.getDefaultCheckboxColorsCached();
        if (defaultCheckboxColorsCached != null) {
            return defaultCheckboxColorsCached;
        }
        j jVar = j.f17833a;
        long jL = d2.l(colorScheme, jVar.c());
        i0.Companion companion = i0.INSTANCE;
        l1 l1Var = new l1(jL, companion.h(), d2.l(colorScheme, jVar.a()), companion.h(), i0.p(d2.l(colorScheme, jVar.b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), companion.h(), i0.p(d2.l(colorScheme, jVar.b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, jVar.a()), d2.l(colorScheme, jVar.f()), i0.p(d2.l(colorScheme, jVar.b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), i0.p(d2.l(colorScheme, jVar.e()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), i0.p(d2.l(colorScheme, jVar.b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.n0(l1Var);
        return l1Var;
    }

    public final float d() {
        return StrokeWidth;
    }
}
