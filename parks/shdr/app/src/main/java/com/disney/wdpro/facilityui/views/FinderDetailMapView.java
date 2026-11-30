package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.databinding.DetailMapCardDefaultImageBinding;
import com.disney.wdpro.facilityui.databinding.DetailMapCardDspLabelBinding;
import com.disney.wdpro.facilityui.databinding.DetailMapCardStatusBinding;
import com.disney.wdpro.facilityui.databinding.FinderDetailMapLayoutBinding;
import com.disney.wdpro.facilityui.databinding.NavigationMapCardLayoutBinding;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001WB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001bJ\u000e\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020#J\u000e\u0010$\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020%J\u000e\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020\u001dJ\u000e\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020/J\u000e\u00100\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020/J\u000e\u00101\u001a\u00020\u001d2\u0006\u00102\u001a\u00020+J\u000e\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020+J\u000e\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020!J\u000e\u00107\u001a\u00020\u001d2\u0006\u00106\u001a\u00020!J\u000e\u00108\u001a\u00020\u001d2\u0006\u00109\u001a\u00020+J6\u0010:\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EJ\u0016\u0010F\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020A2\u0006\u0010G\u001a\u00020+J\u0006\u0010H\u001a\u00020\u001dJ\u0006\u0010I\u001a\u00020\u001dJ\u0006\u0010J\u001a\u00020\u001dJ*\u0010K\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020!2\u0006\u0010M\u001a\u00020!2\b\u0010N\u001a\u0004\u0018\u00010+2\b\u0010O\u001a\u0004\u0018\u00010+J\u0010\u0010P\u001a\u00020\u001d2\b\u0010O\u001a\u0004\u0018\u00010+J\u0006\u0010Q\u001a\u00020\u001dJ\u0006\u0010R\u001a\u00020\u001dJ\u0006\u0010S\u001a\u00020TJ\u0006\u0010U\u001a\u00020VR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/disney/wdpro/facilityui/views/FinderDetailMapView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailMapLayoutBinding;", "mapCardLayoutBinding", "Lcom/disney/wdpro/facilityui/databinding/NavigationMapCardLayoutBinding;", "cardDefaultImageBinding", "Lcom/disney/wdpro/facilityui/databinding/DetailMapCardDefaultImageBinding;", "cardDspLabelBinding", "Lcom/disney/wdpro/facilityui/databinding/DetailMapCardDspLabelBinding;", "cardStatusBinding", "Lcom/disney/wdpro/facilityui/databinding/DetailMapCardStatusBinding;", "planTagView", "Lcom/disney/wdpro/facilityui/views/TodayPlanTagView;", "getPlanTagView", "()Lcom/disney/wdpro/facilityui/views/TodayPlanTagView;", "subViewClickListener", "Lcom/disney/wdpro/facilityui/views/FinderDetailMapView$SubViewClickListener;", "setSubViewOnClickListener", "", "clickListener", "setNavigationBtnVisible", MapBundleKey.MapObjKey.OBJ_SL_VISI, "", "setBackOnClickListener", "Landroid/view/View$OnClickListener;", "setLocationMeOnClickListener", "Lcom/disney/wdpro/support/views/DebouncedOnClickListener;", "setTitle", "title", "Landroid/text/Spanned;", "setPOIName", "name", "", "hidePOIText", "loadLocalImage", "type", "Lcom/disney/wdpro/facilityui/model/FacilityType;", "loadFontIcon", "loadImage", "url", "setSubTextView", "subText", "setDPALayoutVisibility", "isVisible", "setCouponLayoutVisibility", "setDSPTextView", "text", "setShowTimeAndStatusInfo", "showTimes", "", "statusString", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "waitTimes", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "schedules", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "setNavigateTextView", "location", "showCollectView", "hideCollectView", "hideShowTimeInfoAndStatusInfo", "refreshCollectView", "isCollect", "isPlayAnimation", "collectTip", "unCollectTip", "refreshCollectTips", "hideCardView", "showCardView", "getCardView", "Landroid/widget/LinearLayout;", "getBackView", "Landroid/view/View;", "SubViewClickListener", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderDetailMapView extends FrameLayout {
    private DetailMapCardDefaultImageBinding cardDefaultImageBinding;
    private DetailMapCardDspLabelBinding cardDspLabelBinding;
    private DetailMapCardStatusBinding cardStatusBinding;
    private NavigationMapCardLayoutBinding mapCardLayoutBinding;
    private SubViewClickListener subViewClickListener;
    private FinderDetailMapLayoutBinding viewBinding;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/views/FinderDetailMapView$SubViewClickListener;", "", "collectClick", "", "navigateClick", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface SubViewClickListener {
        void collectClick();

        void navigateClick();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderDetailMapView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        FinderDetailMapLayoutBinding finderDetailMapLayoutBindingInflate = FinderDetailMapLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.viewBinding = finderDetailMapLayoutBindingInflate;
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = null;
        if (finderDetailMapLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBindingInflate = null;
        }
        this.mapCardLayoutBinding = NavigationMapCardLayoutBinding.bind(finderDetailMapLayoutBindingInflate.mapCardLayout.getRoot());
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding2 = this.viewBinding;
        if (finderDetailMapLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding2 = null;
        }
        this.cardDefaultImageBinding = DetailMapCardDefaultImageBinding.bind(finderDetailMapLayoutBinding2.cardDefaultImage.getRoot());
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding3 = this.viewBinding;
        if (finderDetailMapLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding3 = null;
        }
        this.cardDspLabelBinding = DetailMapCardDspLabelBinding.bind(finderDetailMapLayoutBinding3.cardDspLabel.getRoot());
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding4 = this.viewBinding;
        if (finderDetailMapLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            finderDetailMapLayoutBinding = finderDetailMapLayoutBinding4;
        }
        this.cardStatusBinding = DetailMapCardStatusBinding.bind(finderDetailMapLayoutBinding.cardStatus.getRoot());
        hidePOIText();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderDetailMapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        FinderDetailMapLayoutBinding finderDetailMapLayoutBindingInflate = FinderDetailMapLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.viewBinding = finderDetailMapLayoutBindingInflate;
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = null;
        if (finderDetailMapLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBindingInflate = null;
        }
        this.mapCardLayoutBinding = NavigationMapCardLayoutBinding.bind(finderDetailMapLayoutBindingInflate.mapCardLayout.getRoot());
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding2 = this.viewBinding;
        if (finderDetailMapLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding2 = null;
        }
        this.cardDefaultImageBinding = DetailMapCardDefaultImageBinding.bind(finderDetailMapLayoutBinding2.cardDefaultImage.getRoot());
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding3 = this.viewBinding;
        if (finderDetailMapLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding3 = null;
        }
        this.cardDspLabelBinding = DetailMapCardDspLabelBinding.bind(finderDetailMapLayoutBinding3.cardDspLabel.getRoot());
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding4 = this.viewBinding;
        if (finderDetailMapLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            finderDetailMapLayoutBinding = finderDetailMapLayoutBinding4;
        }
        this.cardStatusBinding = DetailMapCardStatusBinding.bind(finderDetailMapLayoutBinding.cardStatus.getRoot());
        hidePOIText();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderDetailMapView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        FinderDetailMapLayoutBinding finderDetailMapLayoutBindingInflate = FinderDetailMapLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.viewBinding = finderDetailMapLayoutBindingInflate;
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = null;
        if (finderDetailMapLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBindingInflate = null;
        }
        this.mapCardLayoutBinding = NavigationMapCardLayoutBinding.bind(finderDetailMapLayoutBindingInflate.mapCardLayout.getRoot());
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding2 = this.viewBinding;
        if (finderDetailMapLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding2 = null;
        }
        this.cardDefaultImageBinding = DetailMapCardDefaultImageBinding.bind(finderDetailMapLayoutBinding2.cardDefaultImage.getRoot());
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding3 = this.viewBinding;
        if (finderDetailMapLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding3 = null;
        }
        this.cardDspLabelBinding = DetailMapCardDspLabelBinding.bind(finderDetailMapLayoutBinding3.cardDspLabel.getRoot());
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding4 = this.viewBinding;
        if (finderDetailMapLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            finderDetailMapLayoutBinding = finderDetailMapLayoutBinding4;
        }
        this.cardStatusBinding = DetailMapCardStatusBinding.bind(finderDetailMapLayoutBinding.cardStatus.getRoot());
        hidePOIText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setSubViewOnClickListener$lambda$0(FinderDetailMapView finderDetailMapView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        SubViewClickListener subViewClickListener = finderDetailMapView.subViewClickListener;
        if (subViewClickListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subViewClickListener");
            subViewClickListener = null;
        }
        subViewClickListener.navigateClick();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final View getBackView() {
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        View backView = finderDetailMapLayoutBinding.backView;
        Intrinsics.checkNotNullExpressionValue(backView, "backView");
        return backView;
    }

    public final LinearLayout getCardView() {
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        LinearLayout cardView = finderDetailMapLayoutBinding.cardView;
        Intrinsics.checkNotNullExpressionValue(cardView, "cardView");
        return cardView;
    }

    public final TodayPlanTagView getPlanTagView() {
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        TodayPlanTagView planTagView = finderDetailMapLayoutBinding.planTagView;
        Intrinsics.checkNotNullExpressionValue(planTagView, "planTagView");
        return planTagView;
    }

    public final void hideCardView() {
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        finderDetailMapLayoutBinding.cardView.setVisibility(8);
    }

    public final void hideCollectView() {
        NavigationMapCardLayoutBinding navigationMapCardLayoutBinding = this.mapCardLayoutBinding;
        if (navigationMapCardLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapCardLayoutBinding");
            navigationMapCardLayoutBinding = null;
        }
        navigationMapCardLayoutBinding.collectLayout.setVisibility(8);
        navigationMapCardLayoutBinding.collectView.setVisibility(8);
        navigationMapCardLayoutBinding.collectTip.setVisibility(8);
    }

    public final void hidePOIText() {
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        finderDetailMapLayoutBinding.poiName.setVisibility(8);
    }

    public final void hideShowTimeInfoAndStatusInfo() {
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        DetailMapCardStatusBinding detailMapCardStatusBinding = null;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        finderDetailMapLayoutBinding.showTimeLayout.setVisibility(8);
        finderDetailMapLayoutBinding.showTimeTextView.setVisibility(8);
        DetailMapCardStatusBinding detailMapCardStatusBinding2 = this.cardStatusBinding;
        if (detailMapCardStatusBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardStatusBinding");
        } else {
            detailMapCardStatusBinding = detailMapCardStatusBinding2;
        }
        detailMapCardStatusBinding.statusLayout.setVisibility(8);
    }

    public final void loadFontIcon(FacilityType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        DetailMapCardDefaultImageBinding detailMapCardDefaultImageBinding = this.cardDefaultImageBinding;
        if (detailMapCardDefaultImageBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardDefaultImageBinding");
            detailMapCardDefaultImageBinding = null;
        }
        detailMapCardDefaultImageBinding.defaultImageView.setVisibility(8);
        detailMapCardDefaultImageBinding.defaultFontImageView.setVisibility(0);
        detailMapCardDefaultImageBinding.defaultFontImageView.setText(type.getFinderIcon());
    }

    public final void loadImage(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() == 0) {
            return;
        }
        final DetailMapCardDefaultImageBinding detailMapCardDefaultImageBinding = this.cardDefaultImageBinding;
        if (detailMapCardDefaultImageBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardDefaultImageBinding");
            detailMapCardDefaultImageBinding = null;
        }
        Picasso.get().load(url).config(Bitmap.Config.RGB_565).into(detailMapCardDefaultImageBinding.imageView, new Callback() { // from class: com.disney.wdpro.facilityui.views.FinderDetailMapView$loadImage$1$1
            @Override // com.squareup.picasso.Callback
            public void onError(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.squareup.picasso.Callback
            public void onSuccess() {
                detailMapCardDefaultImageBinding.defaultFontImageView.setVisibility(8);
                detailMapCardDefaultImageBinding.defaultImageView.setVisibility(8);
                detailMapCardDefaultImageBinding.imageView.setVisibility(0);
            }
        });
    }

    public final void loadLocalImage(FacilityType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        DetailMapCardDefaultImageBinding detailMapCardDefaultImageBinding = this.cardDefaultImageBinding;
        if (detailMapCardDefaultImageBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardDefaultImageBinding");
            detailMapCardDefaultImageBinding = null;
        }
        detailMapCardDefaultImageBinding.defaultImageView.setVisibility(0);
        detailMapCardDefaultImageBinding.defaultFontImageView.setVisibility(8);
        int title = type.getTitle();
        if (title == R.string.facility_type_shopping) {
            detailMapCardDefaultImageBinding.defaultImageView.setBackground(getContext().getDrawable(R.drawable.shop));
        } else if (title == R.string.facility_type_dining) {
            detailMapCardDefaultImageBinding.defaultImageView.setBackground(getContext().getDrawable(R.drawable.restaurant));
        }
    }

    public final void refreshCollectTips(String unCollectTip) {
        NavigationMapCardLayoutBinding navigationMapCardLayoutBinding = this.mapCardLayoutBinding;
        if (navigationMapCardLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapCardLayoutBinding");
            navigationMapCardLayoutBinding = null;
        }
        navigationMapCardLayoutBinding.collectTip.setText(unCollectTip);
    }

    public final void refreshCollectView(boolean isCollect, boolean isPlayAnimation, String collectTip, String unCollectTip) {
        NavigationMapCardLayoutBinding navigationMapCardLayoutBinding = this.mapCardLayoutBinding;
        NavigationMapCardLayoutBinding navigationMapCardLayoutBinding2 = null;
        if (navigationMapCardLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapCardLayoutBinding");
            navigationMapCardLayoutBinding = null;
        }
        if (!isCollect) {
            navigationMapCardLayoutBinding.collectView.cancelAnimation();
            navigationMapCardLayoutBinding.collectView.setProgress(0.0f);
            NavigationMapCardLayoutBinding navigationMapCardLayoutBinding3 = this.mapCardLayoutBinding;
            if (navigationMapCardLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapCardLayoutBinding");
            } else {
                navigationMapCardLayoutBinding2 = navigationMapCardLayoutBinding3;
            }
            navigationMapCardLayoutBinding2.collectTip.setText(unCollectTip);
            return;
        }
        if (isPlayAnimation) {
            navigationMapCardLayoutBinding.collectView.playAnimation();
        } else {
            navigationMapCardLayoutBinding.collectView.cancelAnimation();
            navigationMapCardLayoutBinding.collectView.setProgress(1.0f);
        }
        NavigationMapCardLayoutBinding navigationMapCardLayoutBinding4 = this.mapCardLayoutBinding;
        if (navigationMapCardLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapCardLayoutBinding");
        } else {
            navigationMapCardLayoutBinding2 = navigationMapCardLayoutBinding4;
        }
        navigationMapCardLayoutBinding2.collectTip.setText(collectTip);
    }

    public final void setBackOnClickListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        finderDetailMapLayoutBinding.backView.setOnClickListener(clickListener);
    }

    public final void setCouponLayoutVisibility(boolean isVisible) {
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        finderDetailMapLayoutBinding.couponLayout.setVisibility(isVisible ? 0 : 8);
    }

    public final void setDPALayoutVisibility(boolean isVisible) {
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        finderDetailMapLayoutBinding.dpaLayout.setVisibility(isVisible ? 0 : 8);
    }

    public final void setDSPTextView(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        DetailMapCardDspLabelBinding detailMapCardDspLabelBinding = this.cardDspLabelBinding;
        if (detailMapCardDspLabelBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardDspLabelBinding");
            detailMapCardDspLabelBinding = null;
        }
        if (TextUtils.isEmpty(text)) {
            detailMapCardDspLabelBinding.dspLayout.setVisibility(8);
            detailMapCardDspLabelBinding.timeSlotText.setVisibility(8);
        } else {
            detailMapCardDspLabelBinding.dspLayout.setVisibility(0);
            detailMapCardDspLabelBinding.timeSlotText.setVisibility(0);
            detailMapCardDspLabelBinding.timeSlotText.setText(getContext().getString(R.string.dsp_time_notice, text));
        }
    }

    public final void setLocationMeOnClickListener(DebouncedOnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding2 = null;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        finderDetailMapLayoutBinding.locationMeIcon.setOnClickListener(clickListener);
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding3 = this.viewBinding;
        if (finderDetailMapLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            finderDetailMapLayoutBinding2 = finderDetailMapLayoutBinding3;
        }
        finderDetailMapLayoutBinding2.locationMeView.setOnClickListener(clickListener);
    }

    public final void setNavigateTextView(FinderItem finderItem, String location) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(location, "location");
        NavigationMapCardLayoutBinding navigationMapCardLayoutBinding = this.mapCardLayoutBinding;
        if (navigationMapCardLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapCardLayoutBinding");
            navigationMapCardLayoutBinding = null;
        }
        if (FinderDistanceUtil.shouldShowDistance(finderItem, getContext())) {
            navigationMapCardLayoutBinding.navigationDistance.setVisibility(0);
            navigationMapCardLayoutBinding.navigationDividerView.setVisibility(0);
            TextView textView = navigationMapCardLayoutBinding.navigationDistance;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Double lineDistance = finderItem.getLineDistance();
            Intrinsics.checkNotNullExpressionValue(lineDistance, "getLineDistance(...)");
            textView.setText(FinderDistanceUtil.getFormatDistance(context, lineDistance.doubleValue()));
        } else {
            navigationMapCardLayoutBinding.navigationDividerView.setVisibility(8);
            navigationMapCardLayoutBinding.navigationDistance.setVisibility(8);
        }
        if (TextUtils.isEmpty(location)) {
            navigationMapCardLayoutBinding.navigationDividerView.setVisibility(8);
        } else {
            navigationMapCardLayoutBinding.navigationLocation.setText(location);
        }
    }

    public final void setNavigationBtnVisible(boolean visible) {
        NavigationMapCardLayoutBinding navigationMapCardLayoutBinding = this.mapCardLayoutBinding;
        if (navigationMapCardLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapCardLayoutBinding");
            navigationMapCardLayoutBinding = null;
        }
        navigationMapCardLayoutBinding.navigationTxt.setVisibility(visible ? 0 : 8);
        TextView navigationTxt = navigationMapCardLayoutBinding.navigationTxt;
        Intrinsics.checkNotNullExpressionValue(navigationTxt, "navigationTxt");
        if (navigationTxt.getVisibility() == 8) {
            ViewGroup.LayoutParams layoutParams = navigationMapCardLayoutBinding.middleContent.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(11);
            navigationMapCardLayoutBinding.middleContent.setLayoutParams(layoutParams2);
        }
    }

    public final void setPOIName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding2 = null;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        finderDetailMapLayoutBinding.poiName.setVisibility(0);
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding3 = this.viewBinding;
        if (finderDetailMapLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            finderDetailMapLayoutBinding2 = finderDetailMapLayoutBinding3;
        }
        finderDetailMapLayoutBinding2.poiName.setText(name);
    }

    public final void setShowTimeAndStatusInfo(CharSequence showTimes, CharSequence statusString, FacilityStatusRule facilityStatusRule, FinderItem finderItem, WaitTimesEvent waitTimes, SchedulesEvent schedules) {
        Intrinsics.checkNotNullParameter(showTimes, "showTimes");
        Intrinsics.checkNotNullParameter(statusString, "statusString");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(waitTimes, "waitTimes");
        Intrinsics.checkNotNullParameter(schedules, "schedules");
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        DetailMapCardStatusBinding detailMapCardStatusBinding = null;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        FinderAdapterUtils.setENTInfoOrHide(finderDetailMapLayoutBinding.showTimeLayout, finderDetailMapLayoutBinding.showTimeTextView, getContext(), showTimes);
        DetailMapCardStatusBinding detailMapCardStatusBinding2 = this.cardStatusBinding;
        if (detailMapCardStatusBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardStatusBinding");
        } else {
            detailMapCardStatusBinding = detailMapCardStatusBinding2;
        }
        FinderAdapterUtils.setStatusTextOrHide(facilityStatusRule, detailMapCardStatusBinding.statusLayout, detailMapCardStatusBinding.waitTimeLayout, detailMapCardStatusBinding.statusTextView, detailMapCardStatusBinding.waitTimeTextView, statusString, finderItem, waitTimes, schedules);
    }

    public final void setSubTextView(String subText) {
        Intrinsics.checkNotNullParameter(subText, "subText");
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        FinderAdapterUtils.setTextOrHide(finderDetailMapLayoutBinding.locationTextView, subText);
    }

    public final void setSubViewOnClickListener(SubViewClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.subViewClickListener = clickListener;
        NavigationMapCardLayoutBinding navigationMapCardLayoutBinding = this.mapCardLayoutBinding;
        NavigationMapCardLayoutBinding navigationMapCardLayoutBinding2 = null;
        if (navigationMapCardLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapCardLayoutBinding");
            navigationMapCardLayoutBinding = null;
        }
        navigationMapCardLayoutBinding.collectView.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.facilityui.views.FinderDetailMapView.setSubViewOnClickListener.1
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                SubViewClickListener subViewClickListener = FinderDetailMapView.this.subViewClickListener;
                if (subViewClickListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subViewClickListener");
                    subViewClickListener = null;
                }
                subViewClickListener.collectClick();
            }
        });
        NavigationMapCardLayoutBinding navigationMapCardLayoutBinding3 = this.mapCardLayoutBinding;
        if (navigationMapCardLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapCardLayoutBinding");
        } else {
            navigationMapCardLayoutBinding2 = navigationMapCardLayoutBinding3;
        }
        navigationMapCardLayoutBinding2.navigationTxt.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.views.FinderDetailMapView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderDetailMapView.setSubViewOnClickListener$lambda$0(this.f$0, view);
            }
        });
    }

    public final void setTitle(Spanned title) {
        Intrinsics.checkNotNullParameter(title, "title");
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        finderDetailMapLayoutBinding.titleTextView.setText(title);
    }

    public final void showCardView() {
        FinderDetailMapLayoutBinding finderDetailMapLayoutBinding = this.viewBinding;
        if (finderDetailMapLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            finderDetailMapLayoutBinding = null;
        }
        finderDetailMapLayoutBinding.cardView.setVisibility(0);
    }

    public final void showCollectView() {
        NavigationMapCardLayoutBinding navigationMapCardLayoutBinding = this.mapCardLayoutBinding;
        if (navigationMapCardLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapCardLayoutBinding");
            navigationMapCardLayoutBinding = null;
        }
        navigationMapCardLayoutBinding.collectLayout.setVisibility(0);
        navigationMapCardLayoutBinding.collectView.setVisibility(0);
        navigationMapCardLayoutBinding.collectTip.setVisibility(0);
    }
}
