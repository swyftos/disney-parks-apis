package com.disney.wdpro.ma.jetpack.compose.composable.ma_switch;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.graphics.i0;
import com.google.ar.core.ImageMetadata;
import k1.n3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0013\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/DefaultSwitchColors;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/SwitchColors;", "Landroidx/compose/ui/graphics/i0;", "checkedThumbColor", "checkedTrackColor", "uncheckedThumbColor", "uncheckedTrackColor", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "<init>", "(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "checked", "Lk1/n3;", "thumbColor", "(ZZLandroidx/compose/runtime/Composer;I)Lk1/n3;", "trackColor", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "ma-jetpack-compose_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
final class DefaultSwitchColors implements SwitchColors {
    private final long checkedThumbColor;
    private final long checkedTrackColor;
    private final long disabledCheckedThumbColor;
    private final long disabledCheckedTrackColor;
    private final long disabledUncheckedThumbColor;
    private final long disabledUncheckedTrackColor;
    private final long uncheckedThumbColor;
    private final long uncheckedTrackColor;

    public /* synthetic */ DefaultSwitchColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || DefaultSwitchColors.class != other.getClass()) {
            return false;
        }
        DefaultSwitchColors defaultSwitchColors = (DefaultSwitchColors) other;
        return i0.r(this.checkedThumbColor, defaultSwitchColors.checkedThumbColor) && i0.r(this.checkedTrackColor, defaultSwitchColors.checkedTrackColor) && i0.r(this.uncheckedThumbColor, defaultSwitchColors.uncheckedThumbColor) && i0.r(this.uncheckedTrackColor, defaultSwitchColors.uncheckedTrackColor) && i0.r(this.disabledCheckedThumbColor, defaultSwitchColors.disabledCheckedThumbColor) && i0.r(this.disabledCheckedTrackColor, defaultSwitchColors.disabledCheckedTrackColor) && i0.r(this.disabledUncheckedThumbColor, defaultSwitchColors.disabledUncheckedThumbColor) && i0.r(this.disabledUncheckedTrackColor, defaultSwitchColors.disabledUncheckedTrackColor);
    }

    public int hashCode() {
        return (((((((((((((i0.x(this.checkedThumbColor) * 31) + i0.x(this.checkedTrackColor)) * 31) + i0.x(this.uncheckedThumbColor)) * 31) + i0.x(this.uncheckedTrackColor)) * 31) + i0.x(this.disabledCheckedThumbColor)) * 31) + i0.x(this.disabledCheckedTrackColor)) * 31) + i0.x(this.disabledUncheckedThumbColor)) * 31) + i0.x(this.disabledUncheckedTrackColor);
    }

    @Override // com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.SwitchColors
    public n3<i0> thumbColor(boolean z, boolean z2, Composer composer, int i) {
        long j;
        composer.v(536354678);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(536354678, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.DefaultSwitchColors.thumbColor (MASwitchTouchTarget.kt:358)");
        }
        if (z) {
            j = z2 ? this.checkedThumbColor : this.uncheckedThumbColor;
        } else {
            j = z2 ? this.disabledCheckedThumbColor : this.disabledUncheckedThumbColor;
        }
        n3<i0> n3VarO = d0.o(i0.l(j), composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return n3VarO;
    }

    @Override // com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.SwitchColors
    public n3<i0> trackColor(boolean z, boolean z2, Composer composer, int i) {
        long j;
        composer.v(-1198957013);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1198957013, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.DefaultSwitchColors.trackColor (MASwitchTouchTarget.kt:369)");
        }
        if (z) {
            j = z2 ? this.checkedTrackColor : this.uncheckedTrackColor;
        } else {
            j = z2 ? this.disabledCheckedTrackColor : this.disabledUncheckedTrackColor;
        }
        n3<i0> n3VarO = d0.o(i0.l(j), composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return n3VarO;
    }

    private DefaultSwitchColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.checkedThumbColor = j;
        this.checkedTrackColor = j2;
        this.uncheckedThumbColor = j3;
        this.uncheckedTrackColor = j4;
        this.disabledCheckedThumbColor = j5;
        this.disabledCheckedTrackColor = j6;
        this.disabledUncheckedThumbColor = j7;
        this.disabledUncheckedTrackColor = j8;
    }
}
