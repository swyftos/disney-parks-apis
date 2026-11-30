package com.disney.wdpro.tangram_ui.notification;

import android.view.View;
import android.view.animation.Animation;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.google.android.material.textview.MaterialTextView;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/MarqueeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/notification/MarqueeCellView;", "<init>", "()V", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "beforeUnBindView", "view", "titleSetting", "CustomerData", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MarqueeCellWrapper extends BaseCompositeCellWrapper<MarqueeCellView> {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/MarqueeCellWrapper$CustomerData;", "", "_timeInterval", "", "<init>", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "timeInterval", "getTimeInterval", "()I", "component1", "()Ljava/lang/Integer;", UIProperty.action_type_copy, "(Ljava/lang/Integer;)Lcom/disney/wdpro/tangram_ui/notification/MarqueeCellWrapper$CustomerData;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class CustomerData {

        @SerializedName("timeInterval")
        private final Integer _timeInterval;

        /* JADX WARN: Multi-variable type inference failed */
        public CustomerData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public CustomerData(Integer num) {
            this._timeInterval = num;
        }

        public /* synthetic */ CustomerData(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final Integer get_timeInterval() {
            return this._timeInterval;
        }

        public static /* synthetic */ CustomerData copy$default(CustomerData customerData, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                num = customerData._timeInterval;
            }
            return customerData.copy(num);
        }

        public final CustomerData copy(Integer _timeInterval) {
            return new CustomerData(_timeInterval);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomerData) && Intrinsics.areEqual(this._timeInterval, ((CustomerData) other)._timeInterval);
        }

        public final int getTimeInterval() {
            Integer num = this._timeInterval;
            if (num != null) {
                return num.intValue() * 1000;
            }
            return 3000;
        }

        public int hashCode() {
            Integer num = this._timeInterval;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "CustomerData(_timeInterval=" + this._timeInterval + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initWrapperView$lambda$0(MarqueeCellWrapper marqueeCellWrapper, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Intrinsics.checkNotNull(view);
        BaseCell.handleClickAndTrackEvents$default(marqueeCellWrapper, view, marqueeCellWrapper.getBaseData(), 0, 4, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    public final void titleSetting(MarqueeCellView wrapperView, SegmentBean cardData) {
        String string;
        BaseData baseData;
        MaterialTextView titleText = wrapperView.getTitleText();
        List<BaseData> items = cardData.getItems();
        if (items == null || (baseData = (BaseData) CollectionsKt.getOrNull(items, wrapperView.getMarqueeView().getDisplayedChild())) == null || (string = baseData.getTitle()) == null) {
            string = wrapperView.getContext().getString(R.string.default_marquee_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string == null) {
                string = wrapperView.getContext().getString(R.string.default_marquee_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        titleText.setText(string);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void beforeUnBindView(MarqueeCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.beforeUnBindView(view);
        view.getMarqueeView().resetFlipper();
        Animation inAnimation = view.getMarqueeView().getInAnimation();
        if (inAnimation != null) {
            inAnimation.setAnimationListener(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(final MarqueeCellView wrapperView, final SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        JsonElement customDataJsonElement = cardData.getCustomDataJsonElement();
        Integer num = null;
        Object[] objArr = 0;
        CustomerData customerData = (CustomerData) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), CustomerData.class));
        int i = 1;
        if (customerData == null) {
            customerData = new CustomerData(num, i, objArr == true ? 1 : 0);
        }
        wrapperView.getMarqueeView().setItemShowCount(1);
        wrapperView.getMarqueeView().setFlipInterval(customerData.getTimeInterval());
        wrapperView.getMarqueeView().setInAnimation(R.anim.anim_marquee_in, 1000L);
        wrapperView.getMarqueeView().setOutAnimation(R.anim.anim_marquee_out, 1000L);
        MarqueeViewAdapter marqueeViewAdapter = new MarqueeViewAdapter();
        wrapperView.getMarqueeView().setAdapter(marqueeViewAdapter);
        marqueeViewAdapter.setDates(cardData.getItems());
        titleSetting(wrapperView, cardData);
        marqueeViewAdapter.setMarqueeViewOnItemClickListener(new MarqueeViewAdapter.OnItemClickListener() { // from class: com.disney.wdpro.tangram_ui.notification.MarqueeCellWrapper.initWrapperView.1
            @Override // com.disney.wdpro.tangram_ui.notification.MarqueeViewAdapter.OnItemClickListener
            public void onItemClick(Object bean) {
                MarqueeCellWrapper marqueeCellWrapper = MarqueeCellWrapper.this;
                CustomizeMarqueeView marqueeView = wrapperView.getMarqueeView();
                BaseData baseData = (BaseData) bean;
                if (baseData == null) {
                    baseData = new BaseData();
                }
                BaseCell.handleClickAndTrackEvents$default(marqueeCellWrapper, marqueeView, baseData, 0, 4, null);
            }
        });
        wrapperView.getMarqueeView().getInAnimation().setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.tangram_ui.notification.MarqueeCellWrapper.initWrapperView.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MarqueeCellWrapper.this.titleSetting(wrapperView, cardData);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        wrapperView.getMoreLayout().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.notification.MarqueeCellWrapper$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MarqueeCellWrapper.initWrapperView$lambda$0(this.f$0, view);
            }
        });
    }
}
