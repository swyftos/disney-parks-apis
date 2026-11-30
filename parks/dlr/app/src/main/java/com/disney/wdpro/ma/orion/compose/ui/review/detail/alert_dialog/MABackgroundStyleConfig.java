package com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MABackgroundStyleConfig;", "", "Landroidx/compose/ui/graphics/i0;", "color", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MAAlpha;", "alpha", "<init>", "(JLcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MAAlpha;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-0d7_KjU", "()J", "component1", "component2", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MAAlpha;", "copy-DxMtmZc", "(JLcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MAAlpha;)Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MABackgroundStyleConfig;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getColor-0d7_KjU", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/MAAlpha;", "getAlpha", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MABackgroundStyleConfig {
    public static final int $stable = 0;

    @NotNull
    private final MAAlpha alpha;
    private final long color;

    public /* synthetic */ MABackgroundStyleConfig(long j, MAAlpha mAAlpha, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, mAAlpha);
    }

    /* JADX INFO: renamed from: copy-DxMtmZc$default, reason: not valid java name */
    public static /* synthetic */ MABackgroundStyleConfig m333copyDxMtmZc$default(MABackgroundStyleConfig mABackgroundStyleConfig, long j, MAAlpha mAAlpha, int i, Object obj) {
        if ((i & 1) != 0) {
            j = mABackgroundStyleConfig.color;
        }
        if ((i & 2) != 0) {
            mAAlpha = mABackgroundStyleConfig.alpha;
        }
        return mABackgroundStyleConfig.m335copyDxMtmZc(j, mAAlpha);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAlpha getAlpha() {
        return this.alpha;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-DxMtmZc, reason: not valid java name */
    public final MABackgroundStyleConfig m335copyDxMtmZc(long color, @NotNull MAAlpha alpha) {
        Intrinsics.checkNotNullParameter(alpha, "alpha");
        return new MABackgroundStyleConfig(color, alpha, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MABackgroundStyleConfig)) {
            return false;
        }
        MABackgroundStyleConfig mABackgroundStyleConfig = (MABackgroundStyleConfig) other;
        return i0.s(this.color, mABackgroundStyleConfig.color) && this.alpha == mABackgroundStyleConfig.alpha;
    }

    @NotNull
    public final MAAlpha getAlpha() {
        return this.alpha;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m336getColor0d7_KjU() {
        return this.color;
    }

    public int hashCode() {
        return (i0.y(this.color) * 31) + this.alpha.hashCode();
    }

    @NotNull
    public String toString() {
        return "MABackgroundStyleConfig(color=" + i0.z(this.color) + ", alpha=" + this.alpha + ")";
    }

    private MABackgroundStyleConfig(long j, MAAlpha mAAlpha) {
        Intrinsics.checkNotNullParameter(mAAlpha, "alpha");
        this.color = j;
        this.alpha = mAAlpha;
    }

    public /* synthetic */ MABackgroundStyleConfig(long j, MAAlpha mAAlpha, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU() : j, (i & 2) != 0 ? MAAlpha.ALPHA_80 : mAAlpha, null);
    }
}
