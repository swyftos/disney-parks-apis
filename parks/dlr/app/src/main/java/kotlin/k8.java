package kotlin;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Js\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lc1/k8;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "checkedThumbColor", "checkedTrackColor", "", "checkedTrackAlpha", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedTrackAlpha", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "Lc1/j8;", "a", "(JJFJJFJJJJLn1/m;III)Lc1/j8;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final k8 f9309a = new k8();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9310b = 0;

    private k8() {
    }

    @NotNull
    public final j8 a(long j6, long j7, float f6, long j8, long j9, float f7, long j10, long j11, long j12, long j13, @Nullable m mVar, int i6, int i7, int i8) {
        long j14;
        long jG;
        int i9;
        long jG2;
        long jG3;
        long jM = (i8 & 1) != 0 ? z3.f10204a.a(mVar, 6).m() : j6;
        long j15 = (i8 & 2) != 0 ? jM : j7;
        float f8 = (i8 & 4) != 0 ? 0.54f : f6;
        long jN = (i8 & 8) != 0 ? z3.f10204a.a(mVar, 6).n() : j8;
        long jI = (i8 & 16) != 0 ? z3.f10204a.a(mVar, 6).i() : j9;
        float f9 = (i8 & 32) != 0 ? 0.38f : f7;
        if ((i8 & 64) != 0) {
            long j16 = jM;
            j14 = j16;
            jG = k0.g(i0.q(j16, s0.f9796a.b(mVar, 6), 0.0f, 0.0f, 0.0f, 14, null), z3.f10204a.a(mVar, 6).n());
        } else {
            j14 = jM;
            jG = j10;
        }
        long jG4 = (i8 & 128) != 0 ? k0.g(i0.q(j15, s0.f9796a.b(mVar, 6), 0.0f, 0.0f, 0.0f, 14, null), z3.f10204a.a(mVar, 6).n()) : j11;
        if ((i8 & 256) != 0) {
            i9 = 6;
            jG2 = k0.g(i0.q(jN, s0.f9796a.b(mVar, 6), 0.0f, 0.0f, 0.0f, 14, null), z3.f10204a.a(mVar, 6).n());
        } else {
            i9 = 6;
            jG2 = j12;
        }
        if ((i8 & 512) != 0) {
            jG3 = k0.g(i0.q(jI, s0.f9796a.b(mVar, i9), 0.0f, 0.0f, 0.0f, 14, null), z3.f10204a.a(mVar, i9).n());
        } else {
            jG3 = j13;
        }
        if (w.P()) {
            w.Y(-1032127534, i6, i7, "androidx.compose.material.SwitchDefaults.colors (Switch.kt:341)");
        }
        long j17 = j14;
        b1 b1Var = new b1(j17, i0.q(j15, f8, 0.0f, 0.0f, 0.0f, 14, null), jN, i0.q(jI, f9, 0.0f, 0.0f, 0.0f, 14, null), jG, i0.q(jG4, f8, 0.0f, 0.0f, 0.0f, 14, null), jG2, i0.q(jG3, f9, 0.0f, 0.0f, 0.0f, 14, null), null);
        if (w.P()) {
            w.X();
        }
        return b1Var;
    }
}
