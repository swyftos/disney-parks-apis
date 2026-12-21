package com.disney.wdpro.ma.view_commons;

import android.content.Context;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MATextStyleConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"applyTextConfig", "", "Landroid/widget/TextView;", "textConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "ma-view-commons_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMATextStyleConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MATextStyleConfig.kt\ncom/disney/wdpro/ma/view_commons/MATextStyleConfigKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class MATextStyleConfigKt {
    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
    public static final void applyTextConfig(TextView textView, MATextStyleConfig textConfig) {
        int paddingTop;
        int paddingBottom;
        int paddingStart;
        int paddingEnd;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        textView.setText(textConfig.getTextWithAccessibility().getText());
        textView.setContentDescription(textConfig.getTextWithAccessibility().getAccessibilityText());
        Integer textStyle = textConfig.getTextStyle();
        if (textStyle != null) {
            TextViewCompat.setTextAppearance(textView, textStyle.intValue());
        }
        MATextStyleConfig.PaddingConfig paddingConfig = textConfig.getPaddingConfig();
        if (paddingConfig != null) {
            MADimensionSpec top = paddingConfig.getPadding().getTop();
            if (top != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer = paddingConfig.getDimensionTransformer();
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                MADimensionSpec.MADimensionInPx mADimensionInPxTransform = dimensionTransformer.transform(context, top);
                if (mADimensionInPxTransform != null) {
                    paddingTop = mADimensionInPxTransform.getPx();
                } else {
                    paddingTop = textView.getPaddingTop();
                }
            } else {
                paddingTop = textView.getPaddingTop();
            }
            MADimensionSpec bottom = paddingConfig.getPadding().getBottom();
            if (bottom != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer2 = paddingConfig.getDimensionTransformer();
                Context context2 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                MADimensionSpec.MADimensionInPx mADimensionInPxTransform2 = dimensionTransformer2.transform(context2, bottom);
                if (mADimensionInPxTransform2 != null) {
                    paddingBottom = mADimensionInPxTransform2.getPx();
                } else {
                    paddingBottom = textView.getPaddingBottom();
                }
            } else {
                paddingBottom = textView.getPaddingBottom();
            }
            MADimensionSpec start = paddingConfig.getPadding().getStart();
            if (start != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer3 = paddingConfig.getDimensionTransformer();
                Context context3 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                MADimensionSpec.MADimensionInPx mADimensionInPxTransform3 = dimensionTransformer3.transform(context3, start);
                if (mADimensionInPxTransform3 != null) {
                    paddingStart = mADimensionInPxTransform3.getPx();
                } else {
                    paddingStart = textView.getPaddingStart();
                }
            } else {
                paddingStart = textView.getPaddingStart();
            }
            MADimensionSpec end = paddingConfig.getPadding().getEnd();
            if (end != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer4 = paddingConfig.getDimensionTransformer();
                Context context4 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "context");
                MADimensionSpec.MADimensionInPx mADimensionInPxTransform4 = dimensionTransformer4.transform(context4, end);
                if (mADimensionInPxTransform4 != null) {
                    paddingEnd = mADimensionInPxTransform4.getPx();
                } else {
                    paddingEnd = textView.getPaddingEnd();
                }
            } else {
                paddingEnd = textView.getPaddingEnd();
            }
            textView.setPadding(paddingStart, paddingTop, paddingEnd, paddingBottom);
        }
    }
}
