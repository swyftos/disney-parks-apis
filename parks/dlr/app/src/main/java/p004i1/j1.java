package p004i1;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JK\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u00020\u0004*\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Li1/j1;", "", "<init>", "()V", "Li1/i1;", "a", "(Ln1/m;I)Li1/i1;", "Landroidx/compose/ui/graphics/i0;", "checkedColor", "uncheckedColor", "checkmarkColor", "disabledCheckedColor", "disabledUncheckedColor", "disabledIndeterminateColor", "b", "(JJJJJJLn1/m;II)Li1/i1;", "Lx3/h;", "F", "d", "()F", "StrokeWidth", "Li1/e2;", "c", "(Li1/e2;)Li1/i1;", "defaultCheckboxColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,739:1\n1#2:740\n113#3:741\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxDefaults\n*L\n391#1:741\n*E\n"})
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j1 f13859a = new j1();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float StrokeWidth = h.h(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13861c = 0;

    private j1() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final i1 a(@Nullable m mVar, int i6) throws NoWhenBranchMatchedException {
        if (w.P()) {
            w.Y(-9530498, i6, -1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:315)");
        }
        i1 i1VarC = c(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return i1VarC;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final i1 b(long j6, long j7, long j8, long j9, long j10, long j11, @Nullable m mVar, int i6, int i7) throws NoWhenBranchMatchedException {
        long j12 = (i7 & 1) != 0 ? i0.INSTANCE.j() : j6;
        long j13 = (i7 & 2) != 0 ? i0.INSTANCE.j() : j7;
        long j14 = (i7 & 4) != 0 ? i0.INSTANCE.j() : j8;
        long j15 = (i7 & 8) != 0 ? i0.INSTANCE.j() : j9;
        long j16 = (i7 & 16) != 0 ? i0.INSTANCE.j() : j10;
        long j17 = (i7 & 32) != 0 ? i0.INSTANCE.j() : j11;
        if (w.P()) {
            w.Y(-89536160, i6, -1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:341)");
        }
        i1 i1VarC = c(z7.f15925a.a(mVar, 6));
        i0.Companion companion = i0.INSTANCE;
        i1 i1VarE = i1VarC.e(j14, companion.i(), j12, companion.i(), j15, companion.i(), j17, j12, j13, j15, j16, j17);
        if (w.P()) {
            w.X();
        }
        return i1VarE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final i1 c(@NotNull ColorScheme colorScheme) throws NoWhenBranchMatchedException {
        i1 defaultCheckboxColorsCached = colorScheme.getDefaultCheckboxColorsCached();
        if (defaultCheckboxColorsCached != null) {
            return defaultCheckboxColorsCached;
        }
        j jVar = j.f18439a;
        long jL = h2.l(colorScheme, jVar.c());
        i0.Companion companion = i0.INSTANCE;
        i1 i1Var = new i1(jL, companion.i(), h2.l(colorScheme, jVar.a()), companion.i(), i0.q(h2.l(colorScheme, jVar.b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), companion.i(), i0.q(h2.l(colorScheme, jVar.b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, jVar.a()), h2.l(colorScheme, jVar.f()), i0.q(h2.l(colorScheme, jVar.b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(colorScheme, jVar.e()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(colorScheme, jVar.b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.q0(i1Var);
        return i1Var;
    }

    public final float d() {
        return StrokeWidth;
    }
}
