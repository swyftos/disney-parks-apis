package com.disney.wdpro.ma.view_commons.configs;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import com.disney.wdpro.mblecore.services.AppLifecycleObserver;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ6\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014JL\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;", "", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "paddingFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;)V", "create", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "textWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "padding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "importantForAccessibility", "", "isFocusable", "", AppLifecycleObserver.BACKGROUND, "Landroid/graphics/drawable/Drawable;", "topPxPadding", "bottomPxPadding", "startPxPadding", "endPxPadding", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAContainerConfigFactory {

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @NotNull
    private final MAPaddingFactory paddingFactory;

    @Inject
    public MAContainerConfigFactory(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, @NotNull MAPaddingFactory mAPaddingFactory) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(mAPaddingFactory, "paddingFactory");
        this.dimensionTransformer = mADimensionSpecTransformer;
        this.paddingFactory = mAPaddingFactory;
    }

    public static /* synthetic */ MAContainerConfig create$default(MAContainerConfigFactory mAContainerConfigFactory, TextWithAccessibility textWithAccessibility, MAPadding mAPadding, int i, boolean z, Drawable drawable, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            mAPadding = mAContainerConfigFactory.paddingFactory.getDefaultPadding();
        }
        MAPadding mAPadding2 = mAPadding;
        int i3 = (i2 & 4) != 0 ? 1 : i;
        if ((i2 & 8) != 0) {
            z = i3 == 1;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            drawable = new ColorDrawable(-1);
        }
        return mAContainerConfigFactory.create(textWithAccessibility, mAPadding2, i3, z2, drawable);
    }

    @NotNull
    public final MAContainerConfig create(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAPadding padding, int importantForAccessibility, boolean isFocusable, @NotNull Drawable background) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(background, AppLifecycleObserver.BACKGROUND);
        return new MAContainerConfig(this.dimensionTransformer, padding, textWithAccessibility.getAccessibilityText(), importantForAccessibility, isFocusable, background);
    }

    public static /* synthetic */ MAContainerConfig create$default(MAContainerConfigFactory mAContainerConfigFactory, TextWithAccessibility textWithAccessibility, int i, int i2, int i3, int i4, int i5, boolean z, Drawable drawable, int i6, Object obj) {
        if ((i6 & 32) != 0) {
            i5 = 1;
        }
        if ((i6 & 64) != 0) {
            z = i5 == 1;
        }
        if ((i6 & 128) != 0) {
            drawable = new ColorDrawable(-1);
        }
        return mAContainerConfigFactory.create(textWithAccessibility, i, i2, i3, i4, i5, z, drawable);
    }

    @NotNull
    public final MAContainerConfig create(@NotNull TextWithAccessibility textWithAccessibility, int topPxPadding, int bottomPxPadding, int startPxPadding, int endPxPadding, int importantForAccessibility, boolean isFocusable, @NotNull Drawable background) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        Intrinsics.checkNotNullParameter(background, AppLifecycleObserver.BACKGROUND);
        return new MAContainerConfig(this.dimensionTransformer, this.paddingFactory.getPadding(topPxPadding, bottomPxPadding, startPxPadding, endPxPadding), textWithAccessibility.getAccessibilityText(), importantForAccessibility, isFocusable, background);
    }
}
