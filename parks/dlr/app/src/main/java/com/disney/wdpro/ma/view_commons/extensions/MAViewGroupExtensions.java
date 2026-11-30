package com.disney.wdpro.ma.view_commons.extensions;

import android.content.Context;
import android.view.ViewGroup;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "", "applyContainerConfig", "", "Landroid/view/ViewGroup;", "config", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAViewGroupExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void applyContainerConfig(@NotNull MAViewGroupExtensions mAViewGroupExtensions, @NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            Intrinsics.checkNotNullParameter(viewGroup, "$receiver");
            Intrinsics.checkNotNullParameter(mAContainerConfig, "config");
            MAViewGroupExtensions.super.applyContainerConfig(viewGroup, mAContainerConfig);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x007a  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x002e  */
    default void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
        int paddingTop;
        int paddingBottom;
        int paddingStart;
        int paddingEnd;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(mAContainerConfig, "config");
        MADimensionSpec top = mAContainerConfig.getPadding().getTop();
        if (top != null) {
            MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer = mAContainerConfig.getDimensionTransformer();
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MADimensionSpec.MADimensionInPx mADimensionInPxTransform = dimensionTransformer.transform(context, top);
            if (mADimensionInPxTransform != null) {
                paddingTop = mADimensionInPxTransform.getPx();
            } else {
                paddingTop = viewGroup.getPaddingTop();
            }
        } else {
            paddingTop = viewGroup.getPaddingTop();
        }
        MADimensionSpec bottom = mAContainerConfig.getPadding().getBottom();
        if (bottom != null) {
            MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer2 = mAContainerConfig.getDimensionTransformer();
            Context context2 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            MADimensionSpec.MADimensionInPx mADimensionInPxTransform2 = dimensionTransformer2.transform(context2, bottom);
            if (mADimensionInPxTransform2 != null) {
                paddingBottom = mADimensionInPxTransform2.getPx();
            } else {
                paddingBottom = viewGroup.getPaddingBottom();
            }
        } else {
            paddingBottom = viewGroup.getPaddingBottom();
        }
        MADimensionSpec start = mAContainerConfig.getPadding().getStart();
        if (start != null) {
            MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer3 = mAContainerConfig.getDimensionTransformer();
            Context context3 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            MADimensionSpec.MADimensionInPx mADimensionInPxTransform3 = dimensionTransformer3.transform(context3, start);
            if (mADimensionInPxTransform3 != null) {
                paddingStart = mADimensionInPxTransform3.getPx();
            } else {
                paddingStart = viewGroup.getPaddingStart();
            }
        } else {
            paddingStart = viewGroup.getPaddingStart();
        }
        MADimensionSpec end = mAContainerConfig.getPadding().getEnd();
        if (end != null) {
            MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer4 = mAContainerConfig.getDimensionTransformer();
            Context context4 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            MADimensionSpec.MADimensionInPx mADimensionInPxTransform4 = dimensionTransformer4.transform(context4, end);
            if (mADimensionInPxTransform4 != null) {
                paddingEnd = mADimensionInPxTransform4.getPx();
            } else {
                paddingEnd = viewGroup.getPaddingEnd();
            }
        } else {
            paddingEnd = viewGroup.getPaddingEnd();
        }
        viewGroup.setPadding(paddingStart, paddingTop, paddingEnd, paddingBottom);
        viewGroup.setContentDescription(mAContainerConfig.getContentDescription());
        viewGroup.setImportantForAccessibility(mAContainerConfig.getImportantForAccessibility());
        viewGroup.setFocusable(mAContainerConfig.isFocusable());
        viewGroup.setBackground(mAContainerConfig.getBackground());
    }
}
