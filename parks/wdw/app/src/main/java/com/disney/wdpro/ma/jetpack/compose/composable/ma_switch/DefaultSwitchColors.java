package com.disney.wdpro.ma.jetpack.compose.composable.ma_switch;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0013\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/DefaultSwitchColors;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/SwitchColors;", "Landroidx/compose/ui/graphics/i0;", "checkedThumbColor", "checkedTrackColor", "uncheckedThumbColor", "uncheckedTrackColor", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "<init>", "(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", _UrlKt.FRAGMENT_ENCODE_SET, "enabled", "checked", "Ln1/v4;", "thumbColor", "(ZZLn1/m;I)Ln1/v4;", "trackColor", _UrlKt.FRAGMENT_ENCODE_SET, "other", "equals", "(Ljava/lang/Object;)Z", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "()I", "J", "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || DefaultSwitchColors.class != other.getClass()) {
            return false;
        }
        DefaultSwitchColors defaultSwitchColors = (DefaultSwitchColors) other;
        return i0.s(this.checkedThumbColor, defaultSwitchColors.checkedThumbColor) && i0.s(this.checkedTrackColor, defaultSwitchColors.checkedTrackColor) && i0.s(this.uncheckedThumbColor, defaultSwitchColors.uncheckedThumbColor) && i0.s(this.uncheckedTrackColor, defaultSwitchColors.uncheckedTrackColor) && i0.s(this.disabledCheckedThumbColor, defaultSwitchColors.disabledCheckedThumbColor) && i0.s(this.disabledCheckedTrackColor, defaultSwitchColors.disabledCheckedTrackColor) && i0.s(this.disabledUncheckedThumbColor, defaultSwitchColors.disabledUncheckedThumbColor) && i0.s(this.disabledUncheckedTrackColor, defaultSwitchColors.disabledUncheckedTrackColor);
    }

    public int hashCode() {
        return (((((((((((((i0.y(this.checkedThumbColor) * 31) + i0.y(this.checkedTrackColor)) * 31) + i0.y(this.uncheckedThumbColor)) * 31) + i0.y(this.uncheckedTrackColor)) * 31) + i0.y(this.disabledCheckedThumbColor)) * 31) + i0.y(this.disabledCheckedTrackColor)) * 31) + i0.y(this.disabledUncheckedThumbColor)) * 31) + i0.y(this.disabledUncheckedTrackColor);
    }

    @Override // com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.SwitchColors
    @NotNull
    public v4<i0> thumbColor(boolean z, boolean z2, @Nullable m mVar, int i) {
        long j;
        mVar.s(536354678);
        if (w.P()) {
            w.Y(536354678, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.DefaultSwitchColors.thumbColor (MASwitchTouchTarget.kt:358)");
        }
        if (z) {
            j = z2 ? this.checkedThumbColor : this.uncheckedThumbColor;
        } else {
            j = z2 ? this.disabledCheckedThumbColor : this.disabledUncheckedThumbColor;
        }
        v4<i0> v4VarO = j4.o(i0.m(j), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    @Override // com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.SwitchColors
    @NotNull
    public v4<i0> trackColor(boolean z, boolean z2, @Nullable m mVar, int i) {
        long j;
        mVar.s(-1198957013);
        if (w.P()) {
            w.Y(-1198957013, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.DefaultSwitchColors.trackColor (MASwitchTouchTarget.kt:369)");
        }
        if (z) {
            j = z2 ? this.checkedTrackColor : this.uncheckedTrackColor;
        } else {
            j = z2 ? this.disabledCheckedTrackColor : this.disabledUncheckedTrackColor;
        }
        v4<i0> v4VarO = j4.o(i0.m(j), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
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
