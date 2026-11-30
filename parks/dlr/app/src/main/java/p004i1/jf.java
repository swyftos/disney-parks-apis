package p004i1;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J¯\u0001\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u00020\u0004*\u00020\u001f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Li1/jf;", "", "<init>", "()V", "Li1/hf;", "a", "(Ln1/m;I)Li1/hf;", "Landroidx/compose/ui/graphics/i0;", "checkedThumbColor", "checkedTrackColor", "checkedBorderColor", "checkedIconColor", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedBorderColor", "uncheckedIconColor", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledCheckedBorderColor", "disabledCheckedIconColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "disabledUncheckedBorderColor", "disabledUncheckedIconColor", "b", "(JJJJJJJJJJJJJJJJLn1/m;III)Li1/hf;", "Lx3/h;", "F", "getIconSize-D9Ej5fM", "()F", "IconSize", "Li1/e2;", "c", "(Li1/e2;)Li1/hf;", "defaultSwitchColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,631:1\n1#2:632\n113#3:633\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchDefaults\n*L\n436#1:633\n*E\n"})
public final class jf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final jf f13961a = new jf();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize = h.h(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13963c = 0;

    private jf() {
    }

    @NotNull
    public final hf a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(435552781, i6, -1, "androidx.compose.material3.SwitchDefaults.colors (Switch.kt:306)");
        }
        hf hfVarC = c(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return hfVarC;
    }

    @NotNull
    public final hf b(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, @Nullable m mVar, int i6, int i7, int i8) {
        long jG;
        long jG2;
        long jG3;
        long jG4;
        long jG5;
        int i9;
        long jG6;
        long jG7;
        long jN = (i8 & 1) != 0 ? h2.n(u0.f18796a.o(), mVar, 6) : j6;
        long jN2 = (i8 & 2) != 0 ? h2.n(u0.f18796a.r(), mVar, 6) : j7;
        long jI = (i8 & 4) != 0 ? i0.INSTANCE.i() : j8;
        long jN3 = (i8 & 8) != 0 ? h2.n(u0.f18796a.q(), mVar, 6) : j9;
        long jN4 = (i8 & 16) != 0 ? h2.n(u0.f18796a.y(), mVar, 6) : j10;
        long jN5 = (i8 & 32) != 0 ? h2.n(u0.f18796a.B(), mVar, 6) : j11;
        long jN6 = (i8 & 64) != 0 ? h2.n(u0.f18796a.x(), mVar, 6) : j12;
        long jN7 = (i8 & 128) != 0 ? h2.n(u0.f18796a.A(), mVar, 6) : j13;
        if ((i8 & 256) != 0) {
            u0 u0Var = u0.f18796a;
            jG = k0.g(i0.q(h2.n(u0Var.a(), mVar, 6), u0Var.b(), 0.0f, 0.0f, 0.0f, 14, null), z7.f15925a.a(mVar, 6).getSurface());
        } else {
            jG = j14;
        }
        if ((i8 & 512) != 0) {
            u0 u0Var2 = u0.f18796a;
            jG2 = k0.g(i0.q(h2.n(u0Var2.e(), mVar, 6), u0Var2.f(), 0.0f, 0.0f, 0.0f, 14, null), z7.f15925a.a(mVar, 6).getSurface());
        } else {
            jG2 = j15;
        }
        long jI2 = (i8 & 1024) != 0 ? i0.INSTANCE.i() : j16;
        if ((i8 & 2048) != 0) {
            u0 u0Var3 = u0.f18796a;
            jG3 = k0.g(i0.q(h2.n(u0Var3.c(), mVar, 6), u0Var3.d(), 0.0f, 0.0f, 0.0f, 14, null), z7.f15925a.a(mVar, 6).getSurface());
        } else {
            jG3 = j17;
        }
        if ((i8 & NotificationCompat.FLAG_BUBBLE) != 0) {
            u0 u0Var4 = u0.f18796a;
            jG4 = k0.g(i0.q(h2.n(u0Var4.g(), mVar, 6), u0Var4.h(), 0.0f, 0.0f, 0.0f, 14, null), z7.f15925a.a(mVar, 6).getSurface());
        } else {
            jG4 = j18;
        }
        if ((i8 & 8192) != 0) {
            u0 u0Var5 = u0.f18796a;
            jG5 = k0.g(i0.q(h2.n(u0Var5.k(), mVar, 6), u0Var5.f(), 0.0f, 0.0f, 0.0f, 14, null), z7.f15925a.a(mVar, 6).getSurface());
        } else {
            jG5 = j19;
        }
        if ((i8 & 16384) != 0) {
            u0 u0Var6 = u0.f18796a;
            i9 = 6;
            jG6 = k0.g(i0.q(h2.n(u0Var6.l(), mVar, 6), u0Var6.f(), 0.0f, 0.0f, 0.0f, 14, null), z7.f15925a.a(mVar, 6).getSurface());
        } else {
            i9 = 6;
            jG6 = j20;
        }
        if ((i8 & 32768) != 0) {
            u0 u0Var7 = u0.f18796a;
            jG7 = k0.g(i0.q(h2.n(u0Var7.i(), mVar, i9), u0Var7.j(), 0.0f, 0.0f, 0.0f, 14, null), z7.f15925a.a(mVar, i9).getSurface());
        } else {
            jG7 = j21;
        }
        if (w.P()) {
            w.Y(1937926421, i6, i7, "androidx.compose.material3.SwitchDefaults.colors (Switch.kt:369)");
        }
        long j22 = jN;
        hf hfVar = new hf(j22, jN2, jI, jN3, jN4, jN5, jN6, jN7, jG, jG2, jI2, jG3, jG4, jG5, jG6, jG7, null);
        if (w.P()) {
            w.X();
        }
        return hfVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final hf c(@NotNull ColorScheme colorScheme) throws NoWhenBranchMatchedException {
        hf defaultSwitchColorsCached = colorScheme.getDefaultSwitchColorsCached();
        if (defaultSwitchColorsCached != null) {
            return defaultSwitchColorsCached;
        }
        u0 u0Var = u0.f18796a;
        long jL = h2.l(colorScheme, u0Var.o());
        long jL2 = h2.l(colorScheme, u0Var.r());
        i0.Companion companion = i0.INSTANCE;
        hf hfVar = new hf(jL, jL2, companion.i(), h2.l(colorScheme, u0Var.q()), h2.l(colorScheme, u0Var.y()), h2.l(colorScheme, u0Var.B()), h2.l(colorScheme, u0Var.x()), h2.l(colorScheme, u0Var.A()), k0.g(i0.q(h2.l(colorScheme, u0Var.a()), u0Var.b(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), k0.g(i0.q(h2.l(colorScheme, u0Var.e()), u0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), companion.i(), k0.g(i0.q(h2.l(colorScheme, u0Var.c()), u0Var.d(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), k0.g(i0.q(h2.l(colorScheme, u0Var.g()), u0Var.h(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), k0.g(i0.q(h2.l(colorScheme, u0Var.k()), u0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), k0.g(i0.q(h2.l(colorScheme, u0Var.l()), u0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), k0.g(i0.q(h2.l(colorScheme, u0Var.i()), u0Var.j(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), null);
        colorScheme.B0(hfVar);
        return hfVar;
    }
}
