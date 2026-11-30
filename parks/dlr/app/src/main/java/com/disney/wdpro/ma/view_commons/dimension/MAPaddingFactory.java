package com.disney.wdpro.ma.view_commons.dimension;

import android.content.Context;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.view_commons.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ.\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "padding16Dp", "", "getDefaultPadding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getPadding", "topPx", "bottomPx", "startPx", "endPx", "Companion", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPaddingFactory {
    public static final int NO_PADDING = 0;
    private final int padding16Dp;

    @Inject
    public MAPaddingFactory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.padding16Dp = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.ma_16dp);
    }

    public static /* synthetic */ MAPadding getPadding$default(MAPaddingFactory mAPaddingFactory, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = mAPaddingFactory.padding16Dp;
        }
        if ((i5 & 2) != 0) {
            i2 = mAPaddingFactory.padding16Dp;
        }
        if ((i5 & 4) != 0) {
            i3 = mAPaddingFactory.padding16Dp;
        }
        if ((i5 & 8) != 0) {
            i4 = mAPaddingFactory.padding16Dp;
        }
        return mAPaddingFactory.getPadding(i, i2, i3, i4);
    }

    @NotNull
    public final MAPadding getDefaultPadding() {
        return new MAPadding(new MADimensionSpec.MADimensionInPx(this.padding16Dp), new MADimensionSpec.MADimensionInPx(this.padding16Dp), new MADimensionSpec.MADimensionInPx(this.padding16Dp), new MADimensionSpec.MADimensionInPx(this.padding16Dp));
    }

    @NotNull
    public final MAPadding getPadding(int topPx, int bottomPx, int startPx, int endPx) {
        return new MAPadding(new MADimensionSpec.MADimensionInPx(topPx), new MADimensionSpec.MADimensionInPx(bottomPx), new MADimensionSpec.MADimensionInPx(startPx), new MADimensionSpec.MADimensionInPx(endPx));
    }
}
