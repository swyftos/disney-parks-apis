package com.disney.wdpro.ma.view_commons.extensions;

import android.content.Context;
import android.view.ViewGroup;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAViewGroupExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MAViewGroupExtensions {

    /* JADX INFO: compiled from: MAViewGroupExtensions.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:13:0x0054  */
        /* JADX WARN: Code duplicated, block: B:19:0x007a  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:7:0x002e  */
        public static void applyContainerConfig(MAViewGroupExtensions mAViewGroupExtensions, ViewGroup receiver, MAContainerConfig config) {
            int paddingTop;
            int paddingBottom;
            int paddingStart;
            int paddingEnd;
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(config, "config");
            MADimensionSpec top = config.getPadding().getTop();
            if (top != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer = config.getDimensionTransformer();
                Context context = receiver.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                MADimensionSpec.MADimensionInPx mADimensionInPxTransform = dimensionTransformer.transform(context, top);
                if (mADimensionInPxTransform != null) {
                    paddingTop = mADimensionInPxTransform.getPx();
                } else {
                    paddingTop = receiver.getPaddingTop();
                }
            } else {
                paddingTop = receiver.getPaddingTop();
            }
            MADimensionSpec bottom = config.getPadding().getBottom();
            if (bottom != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer2 = config.getDimensionTransformer();
                Context context2 = receiver.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                MADimensionSpec.MADimensionInPx mADimensionInPxTransform2 = dimensionTransformer2.transform(context2, bottom);
                if (mADimensionInPxTransform2 != null) {
                    paddingBottom = mADimensionInPxTransform2.getPx();
                } else {
                    paddingBottom = receiver.getPaddingBottom();
                }
            } else {
                paddingBottom = receiver.getPaddingBottom();
            }
            MADimensionSpec start = config.getPadding().getStart();
            if (start != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer3 = config.getDimensionTransformer();
                Context context3 = receiver.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                MADimensionSpec.MADimensionInPx mADimensionInPxTransform3 = dimensionTransformer3.transform(context3, start);
                if (mADimensionInPxTransform3 != null) {
                    paddingStart = mADimensionInPxTransform3.getPx();
                } else {
                    paddingStart = receiver.getPaddingStart();
                }
            } else {
                paddingStart = receiver.getPaddingStart();
            }
            MADimensionSpec end = config.getPadding().getEnd();
            if (end != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer4 = config.getDimensionTransformer();
                Context context4 = receiver.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "context");
                MADimensionSpec.MADimensionInPx mADimensionInPxTransform4 = dimensionTransformer4.transform(context4, end);
                if (mADimensionInPxTransform4 != null) {
                    paddingEnd = mADimensionInPxTransform4.getPx();
                } else {
                    paddingEnd = receiver.getPaddingEnd();
                }
            } else {
                paddingEnd = receiver.getPaddingEnd();
            }
            receiver.setPadding(paddingStart, paddingTop, paddingEnd, paddingBottom);
            receiver.setContentDescription(config.getContentDescription());
            receiver.setImportantForAccessibility(config.getImportantForAccessibility());
            receiver.setFocusable(config.getIsFocusable());
            receiver.setBackground(config.getBackground());
        }
    }
}
