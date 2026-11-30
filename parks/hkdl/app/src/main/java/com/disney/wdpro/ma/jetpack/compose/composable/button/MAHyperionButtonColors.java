package com.disney.wdpro.ma.jetpack.compose.composable.button;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.graphics.i0;
import b1.w;
import com.google.ar.core.ImageMetadata;
import k1.n3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0003\u0010\fJ\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0004\u0010\fJ\u001a\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonColors;", "Lb1/w;", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "disabledBackgroundColor", "disabledContentColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Lk1/n3;", "(ZLandroidx/compose/runtime/Composer;I)Lk1/n3;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "ma-jetpack-compose_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
final class MAHyperionButtonColors implements w {
    private final long backgroundColor;
    private final long contentColor;
    private final long disabledBackgroundColor;
    private final long disabledContentColor;

    public /* synthetic */ MAHyperionButtonColors(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4);
    }

    public n3<i0> backgroundColor(boolean z, Composer composer, int i) {
        composer.v(216287667);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(216287667, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonColors.backgroundColor (MAHyperionButtonComposable.kt:290)");
        }
        n3<i0> n3VarO = d0.o(i0.l(z ? this.backgroundColor : this.disabledBackgroundColor), composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return n3VarO;
    }

    public n3<i0> contentColor(boolean z, Composer composer, int i) {
        composer.v(-182043100);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-182043100, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonColors.contentColor (MAHyperionButtonComposable.kt:295)");
        }
        n3<i0> n3VarO = d0.o(i0.l(z ? this.contentColor : this.disabledContentColor), composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return n3VarO;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || MAHyperionButtonColors.class != other.getClass()) {
            return false;
        }
        MAHyperionButtonColors mAHyperionButtonColors = (MAHyperionButtonColors) other;
        return i0.r(this.backgroundColor, mAHyperionButtonColors.backgroundColor) && i0.r(this.contentColor, mAHyperionButtonColors.contentColor) && i0.r(this.disabledBackgroundColor, mAHyperionButtonColors.disabledBackgroundColor) && i0.r(this.disabledContentColor, mAHyperionButtonColors.disabledContentColor);
    }

    public int hashCode() {
        return (((((i0.x(this.backgroundColor) * 31) + i0.x(this.contentColor)) * 31) + i0.x(this.disabledBackgroundColor)) * 31) + i0.x(this.disabledContentColor);
    }

    private MAHyperionButtonColors(long j, long j2, long j3, long j4) {
        this.backgroundColor = j;
        this.contentColor = j2;
        this.disabledBackgroundColor = j3;
        this.disabledContentColor = j4;
    }
}
