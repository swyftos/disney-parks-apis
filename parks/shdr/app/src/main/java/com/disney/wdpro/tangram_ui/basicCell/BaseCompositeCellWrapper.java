package com.disney.wdpro.tangram_ui.basicCell;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import com.disney.wdpro.tangram.structure.cell.BaseCompositeCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\u001d\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0017R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "T", "Landroid/view/View;", "Lcom/disney/wdpro/tangram/structure/cell/BaseCompositeCell;", "<init>", "()V", FacilityTypeSelectorFragment.ITEMS_ARGS, "", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "initHeader", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "(Landroid/view/View;Lcom/disney/wdpro/tangram/config/model/SegmentBean;)V", "unbindView", "view", "(Landroid/view/View;)V", "BaseCompositeCellStyle", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseCompositeCellWrapper<T extends View> extends BaseCompositeCell<T> {
    private List<BaseData> items = new ArrayList();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper$BaseCompositeCellStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginTop", "", "getDefaultMarginTop", "()D", "defaultMarginLeft", "getDefaultMarginLeft", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginBottom", "getDefaultMarginBottom", "parseWith", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class BaseCompositeCellStyle extends Style {
        private final double defaultMarginTop;
        private final double defaultMarginLeft = 14.0d;
        private final double defaultMarginRight = 14.0d;
        private final double defaultMarginBottom = 40.0d;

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

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initHeader$lambda$1(BaseCompositeCellWrapper baseCompositeCellWrapper, LinearLayoutCompat linearLayoutCompat, BaseData baseData, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Intrinsics.checkNotNull(linearLayoutCompat);
        BaseCell.handleClickAndTrackEvents$default(baseCompositeCellWrapper, linearLayoutCompat, baseData, 0, 4, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return new BaseCompositeCellStyle();
    }

    public final List<BaseData> getItems() {
        return this.items;
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initHeader(T wrapperView, SegmentBean cardData) {
        List<BaseData> items;
        String subTitle;
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) wrapperView.findViewById(R.id.header);
        if (linearLayoutCompat == null || (items = cardData.getItems()) == null) {
            return;
        }
        List<BaseData> list = items;
        if (list.isEmpty()) {
            return;
        }
        final BaseData baseData = (BaseData) CollectionsKt.first((List) items);
        if (!TangramUtils.INSTANCE.isHeaderCell(baseData.getStringType())) {
            linearLayoutCompat.setVisibility(8);
            this.items.addAll(list);
            return;
        }
        String title = baseData.getTitle();
        boolean z = ((title == null || StringsKt.isBlank(title)) && ((subTitle = baseData.getSubTitle()) == null || StringsKt.isBlank(subTitle))) ? false : true;
        linearLayoutCompat.setVisibility(z ? 0 : 8);
        if (z) {
            ViewGroup viewGroup = (ViewGroup) linearLayoutCompat.findViewById(R.id.headerInclude);
            LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(-1, -2);
            Style.Companion companion = Style.INSTANCE;
            ((LinearLayout.LayoutParams) layoutParams).topMargin = companion.dp2px(TangramUtils.DEFAULT_ZERO_MARGIN);
            ((LinearLayout.LayoutParams) layoutParams).leftMargin = companion.dp2px(TangramUtils.DEFAULT_ZERO_MARGIN);
            ((LinearLayout.LayoutParams) layoutParams).bottomMargin = companion.dp2px(18.0d);
            ((LinearLayout.LayoutParams) layoutParams).rightMargin = companion.dp2px(TangramUtils.DEFAULT_ZERO_MARGIN);
            viewGroup.setLayoutParams(layoutParams);
            TextView textView = (TextView) viewGroup.findViewById(R.id.title);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.subTitle);
            final LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) viewGroup.findViewById(R.id.subTitleLayout);
            ImageView imageView = (ImageView) viewGroup.findViewById(R.id.subTileImage);
            View viewFindViewById = viewGroup.findViewById(R.id.dividerView);
            Intrinsics.checkNotNull(textView);
            StructuralCellHelperKt.setTitleStyle(this, textView, baseData);
            String subTitle2 = baseData.getSubTitle();
            boolean z2 = subTitle2 == null || StringsKt.isBlank(subTitle2);
            Intrinsics.checkNotNull(linearLayoutCompat2);
            linearLayoutCompat2.setVisibility(z2 ? 8 : 0);
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(z2 ? 8 : 0);
            Intrinsics.checkNotNull(viewFindViewById);
            viewFindViewById.setVisibility(z2 ? 8 : 0);
            if (linearLayoutCompat2.getVisibility() == 0) {
                AccessibilityUtil.setAccessibilityDelegate(textView2, Button.class.getName());
                Intrinsics.checkNotNull(textView2);
                StructuralCellHelperKt.setSubTitleStyle(this, textView2, baseData);
                linearLayoutCompat2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BaseCompositeCellWrapper.initHeader$lambda$1(this.f$0, linearLayoutCompat2, baseData, view);
                    }
                });
            }
        }
        this.items.addAll(items.subList(1, items.size()));
    }

    public final void setItems(List<BaseData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(T view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        ArrayList arrayList = new ArrayList();
        this.items = arrayList;
        arrayList.clear();
    }
}
