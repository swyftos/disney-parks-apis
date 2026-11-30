package com.disney.wdpro.tangram_ui.legalCard;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.bumptech.glide.Glide;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.disney.wdpro.tangram_ui.databinding.ViewElectronicCardBinding;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0002J \u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0002J \u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016J\b\u0010 \u001a\u00020!H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/tangram_ui/legalCard/ElectronicCompositeCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/legalCard/ElectronicCompositeCellView;", "<init>", "()V", "viewBinding", "Lcom/disney/wdpro/tangram_ui/databinding/ViewElectronicCardBinding;", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "setCardBackGroundColor", "layout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "background", "", "setOneItemLayout", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "setTwoItemLayout", "baseDataA", "baseDataB", "setThreeItemLayout", "baseDataC", "setBaseInfo", "textView", "Landroid/widget/TextView;", "image", "Landroid/widget/ImageView;", "unbindView", "view", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "ElectronicCellStyle", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ElectronicCompositeCell extends BaseCompositeCellWrapper<ElectronicCompositeCellView> {
    private ViewElectronicCardBinding viewBinding;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram_ui/legalCard/ElectronicCompositeCell$ElectronicCellStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginTop", "", "getDefaultMarginTop", "()D", "defaultMarginLeft", "getDefaultMarginLeft", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginBottom", "getDefaultMarginBottom", "parseWith", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class ElectronicCellStyle extends Style {
        private final double defaultMarginBottom;
        private final double defaultMarginLeft;
        private final double defaultMarginRight;
        private final double defaultMarginTop;

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginBottom() {
            return this.defaultMarginBottom;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginLeft() {
            return this.defaultMarginLeft;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginRight() {
            return this.defaultMarginRight;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginTop() {
            return this.defaultMarginTop;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public void parseWith(SimpleStyle simpleStyle) {
            super.parseWith(simpleStyle);
        }
    }

    private final void setBaseInfo(final TextView textView, ImageView image, final BaseData baseData) {
        StructuralCellHelperKt.setTitleStyle(this, textView, baseData);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.legalCard.ElectronicCompositeCell$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ElectronicCompositeCell.setBaseInfo$lambda$2$lambda$1(this.f$0, textView, baseData, view);
            }
        });
        Glide.with(image.getContext()).load(baseData.getImage()).into(image);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setBaseInfo$lambda$2$lambda$1(ElectronicCompositeCell electronicCompositeCell, TextView textView, BaseData baseData, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        BaseCell.handleClickAndTrackEvents$default(electronicCompositeCell, textView, baseData, 0, 4, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setCardBackGroundColor(LinearLayoutCompat layout, String background) {
        if (background != null) {
            layout.setBackgroundColor(Color.parseColor(background));
        }
    }

    private final void setOneItemLayout(BaseData baseData) {
        ViewElectronicCardBinding viewElectronicCardBinding = this.viewBinding;
        ViewElectronicCardBinding viewElectronicCardBinding2 = null;
        if (viewElectronicCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding = null;
        }
        viewElectronicCardBinding.electricOtherLayout.setVisibility(8);
        ViewElectronicCardBinding viewElectronicCardBinding3 = this.viewBinding;
        if (viewElectronicCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding3 = null;
        }
        MaterialTextView electricTextViewA = viewElectronicCardBinding3.electricTextViewA;
        Intrinsics.checkNotNullExpressionValue(electricTextViewA, "electricTextViewA");
        ViewElectronicCardBinding viewElectronicCardBinding4 = this.viewBinding;
        if (viewElectronicCardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            viewElectronicCardBinding2 = viewElectronicCardBinding4;
        }
        AppCompatImageView electricImageViewA = viewElectronicCardBinding2.electricImageViewA;
        Intrinsics.checkNotNullExpressionValue(electricImageViewA, "electricImageViewA");
        setBaseInfo(electricTextViewA, electricImageViewA, baseData);
    }

    private final void setThreeItemLayout(BaseData baseDataA, BaseData baseDataB, BaseData baseDataC) {
        ViewElectronicCardBinding viewElectronicCardBinding = this.viewBinding;
        ViewElectronicCardBinding viewElectronicCardBinding2 = null;
        if (viewElectronicCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding = null;
        }
        viewElectronicCardBinding.electricOtherLayout.setVisibility(0);
        ViewElectronicCardBinding viewElectronicCardBinding3 = this.viewBinding;
        if (viewElectronicCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding3 = null;
        }
        MaterialTextView electricTextViewA = viewElectronicCardBinding3.electricTextViewA;
        Intrinsics.checkNotNullExpressionValue(electricTextViewA, "electricTextViewA");
        ViewElectronicCardBinding viewElectronicCardBinding4 = this.viewBinding;
        if (viewElectronicCardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding4 = null;
        }
        AppCompatImageView electricImageViewA = viewElectronicCardBinding4.electricImageViewA;
        Intrinsics.checkNotNullExpressionValue(electricImageViewA, "electricImageViewA");
        setBaseInfo(electricTextViewA, electricImageViewA, baseDataA);
        ViewElectronicCardBinding viewElectronicCardBinding5 = this.viewBinding;
        if (viewElectronicCardBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding5 = null;
        }
        MaterialTextView electricTextViewB = viewElectronicCardBinding5.electricTextViewB;
        Intrinsics.checkNotNullExpressionValue(electricTextViewB, "electricTextViewB");
        ViewElectronicCardBinding viewElectronicCardBinding6 = this.viewBinding;
        if (viewElectronicCardBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding6 = null;
        }
        AppCompatImageView electricImageViewB = viewElectronicCardBinding6.electricImageViewB;
        Intrinsics.checkNotNullExpressionValue(electricImageViewB, "electricImageViewB");
        setBaseInfo(electricTextViewB, electricImageViewB, baseDataB);
        ViewElectronicCardBinding viewElectronicCardBinding7 = this.viewBinding;
        if (viewElectronicCardBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding7 = null;
        }
        MaterialTextView electricTextViewC = viewElectronicCardBinding7.electricTextViewC;
        Intrinsics.checkNotNullExpressionValue(electricTextViewC, "electricTextViewC");
        ViewElectronicCardBinding viewElectronicCardBinding8 = this.viewBinding;
        if (viewElectronicCardBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            viewElectronicCardBinding2 = viewElectronicCardBinding8;
        }
        AppCompatImageView electricImageViewC = viewElectronicCardBinding2.electricImageViewC;
        Intrinsics.checkNotNullExpressionValue(electricImageViewC, "electricImageViewC");
        setBaseInfo(electricTextViewC, electricImageViewC, baseDataC);
    }

    private final void setTwoItemLayout(BaseData baseDataA, BaseData baseDataB) {
        ViewElectronicCardBinding viewElectronicCardBinding = this.viewBinding;
        ViewElectronicCardBinding viewElectronicCardBinding2 = null;
        if (viewElectronicCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding = null;
        }
        viewElectronicCardBinding.electricOtherLayout.setVisibility(0);
        ViewElectronicCardBinding viewElectronicCardBinding3 = this.viewBinding;
        if (viewElectronicCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding3 = null;
        }
        viewElectronicCardBinding3.electricViewC.setVisibility(8);
        ViewElectronicCardBinding viewElectronicCardBinding4 = this.viewBinding;
        if (viewElectronicCardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding4 = null;
        }
        MaterialTextView electricTextViewA = viewElectronicCardBinding4.electricTextViewA;
        Intrinsics.checkNotNullExpressionValue(electricTextViewA, "electricTextViewA");
        ViewElectronicCardBinding viewElectronicCardBinding5 = this.viewBinding;
        if (viewElectronicCardBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding5 = null;
        }
        AppCompatImageView electricImageViewA = viewElectronicCardBinding5.electricImageViewA;
        Intrinsics.checkNotNullExpressionValue(electricImageViewA, "electricImageViewA");
        setBaseInfo(electricTextViewA, electricImageViewA, baseDataA);
        ViewElectronicCardBinding viewElectronicCardBinding6 = this.viewBinding;
        if (viewElectronicCardBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewElectronicCardBinding6 = null;
        }
        MaterialTextView electricTextViewB = viewElectronicCardBinding6.electricTextViewB;
        Intrinsics.checkNotNullExpressionValue(electricTextViewB, "electricTextViewB");
        ViewElectronicCardBinding viewElectronicCardBinding7 = this.viewBinding;
        if (viewElectronicCardBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            viewElectronicCardBinding2 = viewElectronicCardBinding7;
        }
        AppCompatImageView electricImageViewB = viewElectronicCardBinding2.electricImageViewB;
        Intrinsics.checkNotNullExpressionValue(electricImageViewB, "electricImageViewB");
        setBaseInfo(electricTextViewB, electricImageViewB, baseDataB);
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return new ElectronicCellStyle();
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(ElectronicCompositeCellView wrapperView, SegmentBean cardData) {
        BaseData baseData;
        List<BaseData> items;
        BaseData baseData2;
        List<BaseData> items2;
        BaseData baseData3;
        BaseData baseData4;
        List<BaseData> items3;
        BaseData baseData5;
        SimpleStyle.ColorWrap color;
        Map<String, SimpleStyle.BaseColor> colorsMap;
        SimpleStyle.BaseColor baseColor;
        BaseData baseData6;
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.viewBinding = wrapperView.getViewBinding();
        List<BaseData> items4 = cardData.getItems();
        ViewElectronicCardBinding viewElectronicCardBinding = null;
        Integer numValueOf = items4 != null ? Integer.valueOf(items4.size()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            List<BaseData> items5 = cardData.getItems();
            if (items5 == null || (baseData6 = (BaseData) CollectionsKt.firstOrNull((List) items5)) == null) {
                return;
            } else {
                setOneItemLayout(baseData6);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            List<BaseData> items6 = cardData.getItems();
            if (items6 == null || (baseData4 = (BaseData) CollectionsKt.getOrNull(items6, 0)) == null || (items3 = cardData.getItems()) == null || (baseData5 = (BaseData) CollectionsKt.getOrNull(items3, 1)) == null) {
                return;
            } else {
                setTwoItemLayout(baseData4, baseData5);
            }
        } else {
            List<BaseData> items7 = cardData.getItems();
            if (items7 == null || (baseData = (BaseData) CollectionsKt.getOrNull(items7, 0)) == null || (items = cardData.getItems()) == null || (baseData2 = (BaseData) CollectionsKt.getOrNull(items, 1)) == null || (items2 = cardData.getItems()) == null || (baseData3 = (BaseData) CollectionsKt.getOrNull(items2, 2)) == null) {
                return;
            } else {
                setThreeItemLayout(baseData, baseData2, baseData3);
            }
        }
        SimpleStyle simpleStyle = getBaseData().getSimpleStyle();
        String normal = (simpleStyle == null || (color = simpleStyle.getColor()) == null || (colorsMap = color.getColorsMap()) == null || (baseColor = colorsMap.get(SimpleStyle.StyleParamEnum.KEY_STYLE_BACKGROUND.getType())) == null) ? null : baseColor.getNormal();
        ViewElectronicCardBinding viewElectronicCardBinding2 = this.viewBinding;
        if (viewElectronicCardBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            viewElectronicCardBinding = viewElectronicCardBinding2;
        }
        LinearLayoutCompat electricCardLinearLayout = viewElectronicCardBinding.electricCardLinearLayout;
        Intrinsics.checkNotNullExpressionValue(electricCardLinearLayout, "electricCardLinearLayout");
        setCardBackGroundColor(electricCardLinearLayout, normal);
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(ElectronicCompositeCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        ViewElectronicCardBinding viewBinding = view.getViewBinding();
        viewBinding.electricOtherLayout.setVisibility(0);
        viewBinding.electricViewC.setVisibility(0);
    }
}
