package com.disney.wdpro.tangram_ui.trisectionGroup;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.disney.wdpro.tangram_ui.basicCell.widget.RoundedConnerConstraintLayout;
import com.disney.wdpro.tangram_ui.databinding.ViewUpImageSubtitleBlurBgCellBinding;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/tangram_ui/trisectionGroup/BaseTrisectionCellWrapper;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/trisectionGroup/TrisectionCellWrapperView;", "<init>", "()V", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "initWrapperData", "bindViewData", "getSwitchLevel", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "subTitleIsGone", "", "unbindView", "view", "Companion", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseTrisectionCellWrapper extends BaseCompositeCellWrapper<TrisectionCellWrapperView> {
    private static final double CARD_BLUR_HEIGHT;
    private static final double CARD_HEIGHT;
    private static final double SUB_CARD_BLUR_HEIGHT;
    private static final double SUB_CARD_HEIGHT;

    static {
        Style.Companion companion = Style.INSTANCE;
        CARD_HEIGHT = companion.dp2px(228.0d);
        SUB_CARD_HEIGHT = companion.dp2px(110.0d);
        CARD_BLUR_HEIGHT = companion.dp2px(64.0d);
        SUB_CARD_BLUR_HEIGHT = companion.dp2px(40.0d);
    }

    private final void bindViewData(TrisectionCellWrapperView wrapperView) {
        int i = 0;
        for (Object obj : getItems()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final BaseData baseData = (BaseData) obj;
            if (i >= wrapperView.getViewList().size()) {
                return;
            }
            ViewGroup viewGroup = wrapperView.getViewList().get(i);
            final ViewUpImageSubtitleBlurBgCellBinding viewUpImageSubtitleBlurBgCellBindingInflate = ViewUpImageSubtitleBlurBgCellBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
            Intrinsics.checkNotNullExpressionValue(viewUpImageSubtitleBlurBgCellBindingInflate, "inflate(...)");
            viewUpImageSubtitleBlurBgCellBindingInflate.roundedConstraintLayout.setRound(Style.INSTANCE.dp2px(12.0d));
            String title = baseData.getTitle();
            if (title == null) {
                title = "";
            }
            String subTitle = baseData.getSubTitle();
            boolean z = true;
            boolean z2 = subTitle == null || StringsKt.isBlank(subTitle);
            MaterialTextView titleTextView = viewUpImageSubtitleBlurBgCellBindingInflate.titleTextView;
            Intrinsics.checkNotNullExpressionValue(titleTextView, "titleTextView");
            StructuralCellHelperKt.setTitleStyle(this, titleTextView, baseData);
            viewUpImageSubtitleBlurBgCellBindingInflate.titleTextView.setText(StructuralCellHelperKt.addHyphenBreakOpportunities(title));
            MaterialTextView titleTextView2 = viewUpImageSubtitleBlurBgCellBindingInflate.titleTextView;
            Intrinsics.checkNotNullExpressionValue(titleTextView2, "titleTextView");
            int i3 = 8;
            titleTextView2.setVisibility(!StringsKt.isBlank(title) ? 0 : 8);
            MaterialTextView subTitleTextView = viewUpImageSubtitleBlurBgCellBindingInflate.subTitleTextView;
            Intrinsics.checkNotNullExpressionValue(subTitleTextView, "subTitleTextView");
            StructuralCellHelperKt.setSubTitleStyle(this, subTitleTextView, baseData);
            viewUpImageSubtitleBlurBgCellBindingInflate.subTitleTextView.setText(StructuralCellHelperKt.addHyphenBreakOpportunities(subTitle));
            MaterialTextView subTitleTextView2 = viewUpImageSubtitleBlurBgCellBindingInflate.subTitleTextView;
            Intrinsics.checkNotNullExpressionValue(subTitleTextView2, "subTitleTextView");
            subTitleTextView2.setVisibility(!z2 ? 0 : 8);
            if (i == 0) {
                viewUpImageSubtitleBlurBgCellBindingInflate.titleTextView.setMaxLines(!z2 ? 1 : 2);
            } else {
                viewUpImageSubtitleBlurBgCellBindingInflate.titleTextView.setMaxLines(1);
                MaterialTextView materialTextView = viewUpImageSubtitleBlurBgCellBindingInflate.titleTextView;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                materialTextView.setEllipsize(truncateAt);
                viewUpImageSubtitleBlurBgCellBindingInflate.subTitleTextView.setEllipsize(truncateAt);
            }
            LinearLayoutCompat textContainer = viewUpImageSubtitleBlurBgCellBindingInflate.textContainer;
            Intrinsics.checkNotNullExpressionValue(textContainer, "textContainer");
            if (StringsKt.isBlank(title) && z2) {
                z = false;
            }
            if (z) {
                i3 = 0;
            }
            textContainer.setVisibility(i3);
            AppCompatImageView imageView = viewUpImageSubtitleBlurBgCellBindingInflate.imageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            GlideUtilKt.loadUriWithDisneyStyle$default(imageView, baseData.getImage(), null, 2, null);
            viewUpImageSubtitleBlurBgCellBindingInflate.roundedConstraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.trisectionGroup.BaseTrisectionCellWrapper$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseTrisectionCellWrapper.bindViewData$lambda$1$lambda$0(this.f$0, viewUpImageSubtitleBlurBgCellBindingInflate, baseData, view);
                }
            });
            viewGroup.addView(viewUpImageSubtitleBlurBgCellBindingInflate.getRoot());
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bindViewData$lambda$1$lambda$0(BaseTrisectionCellWrapper baseTrisectionCellWrapper, ViewUpImageSubtitleBlurBgCellBinding viewUpImageSubtitleBlurBgCellBinding, BaseData baseData, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        RoundedConnerConstraintLayout roundedConstraintLayout = viewUpImageSubtitleBlurBgCellBinding.roundedConstraintLayout;
        Intrinsics.checkNotNullExpressionValue(roundedConstraintLayout, "roundedConstraintLayout");
        BaseCell.handleClickAndTrackEvents$default(baseTrisectionCellWrapper, roundedConstraintLayout, baseData, 0, 4, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final int getSwitchLevel(int index, boolean subTitleIsGone) {
        double d = 100;
        return (int) (((subTitleIsGone ? SUB_CARD_BLUR_HEIGHT : CARD_BLUR_HEIGHT) / (index == 0 ? CARD_HEIGHT : SUB_CARD_HEIGHT)) * d * d);
    }

    public abstract void initWrapperData(TrisectionCellWrapperView wrapperView, SegmentBean cardData);

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(TrisectionCellWrapperView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        initWrapperData(wrapperView, cardData);
        bindViewData(wrapperView);
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(TrisectionCellWrapperView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        view.clear();
    }
}
