package com.disney.wdpro.ma.jetpack.compose.composable.ma_switch;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import c1.s0;
import c1.z3;
import kotlin.Metadata;
import n1.m;
import n1.w;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Js\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/SwitchDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "checkedThumbColor", "checkedTrackColor", "", "checkedTrackAlpha", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedTrackAlpha", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/SwitchColors;", "colors-SQMK_m0", "(JJFJJFJJJJLn1/m;III)Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/SwitchColors;", "colors", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class SwitchDefaults {
    public static final int $stable = 0;

    @NotNull
    public static final SwitchDefaults INSTANCE = new SwitchDefaults();

    private SwitchDefaults() {
    }

    @NotNull
    /* JADX INFO: renamed from: colors-SQMK_m0, reason: not valid java name */
    public final SwitchColors m263colorsSQMK_m0(long j, long j2, float f, long j3, long j4, float f2, long j5, long j6, long j7, long j8, @Nullable m mVar, int i, int i2, int i3) {
        long j9;
        long jG;
        long j10;
        long jG2;
        long jG3;
        long jG4;
        long jM = (i3 & 1) != 0 ? z3.a.a(mVar, z3.b).m() : j;
        long j11 = (i3 & 2) != 0 ? jM : j2;
        float f3 = (i3 & 4) != 0 ? 0.54f : f;
        long jN = (i3 & 8) != 0 ? z3.a.a(mVar, z3.b).n() : j3;
        long jI = (i3 & 16) != 0 ? z3.a.a(mVar, z3.b).i() : j4;
        float f4 = (i3 & 32) != 0 ? 0.38f : f2;
        if ((i3 & 64) != 0) {
            long j12 = jM;
            j9 = j12;
            jG = k0.g(i0.q(j12, s0.a.b(mVar, s0.b), 0.0f, 0.0f, 0.0f, 14, (Object) null), z3.a.a(mVar, z3.b).n());
        } else {
            j9 = jM;
            jG = j5;
        }
        if ((i3 & 128) != 0) {
            long j13 = j11;
            j10 = j13;
            jG2 = k0.g(i0.q(j13, s0.a.b(mVar, s0.b), 0.0f, 0.0f, 0.0f, 14, (Object) null), z3.a.a(mVar, z3.b).n());
        } else {
            j10 = j11;
            jG2 = j6;
        }
        if ((i3 & 256) != 0) {
            jG3 = k0.g(i0.q(jN, s0.a.b(mVar, s0.b), 0.0f, 0.0f, 0.0f, 14, (Object) null), z3.a.a(mVar, z3.b).n());
        } else {
            jG3 = j7;
        }
        if ((i3 & 512) != 0) {
            jG4 = k0.g(i0.q(jI, s0.a.b(mVar, s0.b), 0.0f, 0.0f, 0.0f, 14, (Object) null), z3.a.a(mVar, z3.b).n());
        } else {
            jG4 = j8;
        }
        if (w.P()) {
            w.Y(508993343, i, i2, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.SwitchDefaults.colors (MASwitchTouchTarget.kt:331)");
        }
        long j14 = j9;
        DefaultSwitchColors defaultSwitchColors = new DefaultSwitchColors(j14, i0.q(j10, f3, 0.0f, 0.0f, 0.0f, 14, (Object) null), jN, i0.q(jI, f4, 0.0f, 0.0f, 0.0f, 14, (Object) null), jG, i0.q(jG2, f3, 0.0f, 0.0f, 0.0f, 14, (Object) null), jG3, i0.q(jG4, f4, 0.0f, 0.0f, 0.0f, 14, (Object) null), null);
        if (w.P()) {
            w.X();
        }
        return defaultSwitchColors;
    }
}
