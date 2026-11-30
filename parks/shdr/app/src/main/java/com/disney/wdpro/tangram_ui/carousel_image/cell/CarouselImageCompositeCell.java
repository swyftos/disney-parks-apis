package com.disney.wdpro.tangram_ui.carousel_image.cell;

import android.view.View;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.listener.BannerClickListener;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.disney.wdpro.tangram_ui.carousel_image.CarouselImageHelper;
import com.disney.wdpro.tangram_ui.carousel_image.banner.CarouselImageBanner;
import com.disney.wdpro.tangram_ui.carousel_image.view.CarouselImageCellView;
import com.disney.wdpro.tangram_ui.gravity_header.data.GHeaderViewData;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0002H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0016J(\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/tangram_ui/carousel_image/cell/CarouselImageCompositeCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/carousel_image/view/CarouselImageCellView;", "<init>", "()V", "viewData", "Lcom/disney/wdpro/tangram_ui/gravity_header/data/GHeaderViewData;", "newDataList", "", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "validDataList", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "unbindView", "view", "onRemoved", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "onBannerClicked", "itemListData", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "HomePageHeaderStyle", "HomagePageHeaderCustomerData", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CarouselImageCompositeCell extends BaseCompositeCellWrapper<CarouselImageCellView> {
    private final GHeaderViewData viewData = new GHeaderViewData(0, 1, null);
    private List<BannerDataBean> newDataList = new ArrayList();
    private List<BaseData> validDataList = new ArrayList();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÂ\u0003¢\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/tangram_ui/carousel_image/cell/CarouselImageCompositeCell$HomagePageHeaderCustomerData;", "", "_timeInterval", "", "_ratio", "", "<init>", "(Ljava/lang/Long;Ljava/lang/Double;)V", "Ljava/lang/Long;", "Ljava/lang/Double;", "timeInterval", "getTimeInterval", "()J", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "getRatio", "()D", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/Double;", UIProperty.action_type_copy, "(Ljava/lang/Long;Ljava/lang/Double;)Lcom/disney/wdpro/tangram_ui/carousel_image/cell/CarouselImageCompositeCell$HomagePageHeaderCustomerData;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class HomagePageHeaderCustomerData {

        @SerializedName(MapBundleKey.OfflineMapKey.OFFLINE_RATION)
        private final Double _ratio;

        @SerializedName("timeInterval")
        private final Long _timeInterval;

        /* JADX WARN: Multi-variable type inference failed */
        public HomagePageHeaderCustomerData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public HomagePageHeaderCustomerData(Long l, Double d) {
            this._timeInterval = l;
            this._ratio = d;
        }

        public /* synthetic */ HomagePageHeaderCustomerData(Long l, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : d);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final Long get_timeInterval() {
            return this._timeInterval;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final Double get_ratio() {
            return this._ratio;
        }

        public static /* synthetic */ HomagePageHeaderCustomerData copy$default(HomagePageHeaderCustomerData homagePageHeaderCustomerData, Long l, Double d, int i, Object obj) {
            if ((i & 1) != 0) {
                l = homagePageHeaderCustomerData._timeInterval;
            }
            if ((i & 2) != 0) {
                d = homagePageHeaderCustomerData._ratio;
            }
            return homagePageHeaderCustomerData.copy(l, d);
        }

        public final HomagePageHeaderCustomerData copy(Long _timeInterval, Double _ratio) {
            return new HomagePageHeaderCustomerData(_timeInterval, _ratio);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HomagePageHeaderCustomerData)) {
                return false;
            }
            HomagePageHeaderCustomerData homagePageHeaderCustomerData = (HomagePageHeaderCustomerData) other;
            return Intrinsics.areEqual(this._timeInterval, homagePageHeaderCustomerData._timeInterval) && Intrinsics.areEqual(this._ratio, homagePageHeaderCustomerData._ratio);
        }

        public final double getRatio() {
            Double d = this._ratio;
            return d != null ? d.doubleValue() : TangramUtils.DEFAULT_ZERO_MARGIN;
        }

        public final long getTimeInterval() {
            Long l = this._timeInterval;
            if (l != null) {
                return l.longValue() * ((long) 1000);
            }
            return 3000L;
        }

        public int hashCode() {
            Long l = this._timeInterval;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            Double d = this._ratio;
            return iHashCode + (d != null ? d.hashCode() : 0);
        }

        public String toString() {
            return "HomagePageHeaderCustomerData(_timeInterval=" + this._timeInterval + ", _ratio=" + this._ratio + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/tangram_ui/carousel_image/cell/CarouselImageCompositeCell$HomePageHeaderStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginBottom", "", "getDefaultMarginBottom", "()D", "parseWith", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class HomePageHeaderStyle extends Style {
        private final double defaultMarginBottom = 20.0d;

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginBottom() {
            return this.defaultMarginBottom;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public void parseWith(SimpleStyle simpleStyle) {
            super.parseWith(simpleStyle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBannerClicked(CarouselImageCellView wrapperView, List<BaseData> itemListData, int position) {
        BaseData baseData;
        int realPosition = wrapperView.getBanner().getAdapter().getRealPosition(position);
        if (itemListData == null || (baseData = (BaseData) CollectionsKt.getOrNull(itemListData, realPosition)) == null) {
            return;
        }
        BaseCell.handleClickAndTrackEvents$default(this, wrapperView, baseData, 0, 4, null);
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return new HomePageHeaderStyle();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(final CarouselImageCellView wrapperView, SegmentBean cardData) {
        HomagePageHeaderCustomerData homagePageHeaderCustomerData;
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        List<BaseData> items = cardData.getItems();
        Long l = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (items != null) {
            int iCoerceAtMost = RangesKt.coerceAtMost(items.size(), 5);
            List<BaseData> items2 = cardData.getItems();
            List<BaseData> listSubList = items2 != null ? items2.subList(0, iCoerceAtMost) : null;
            this.validDataList = listSubList;
            if (listSubList == null) {
                return;
            }
            List<BaseData> list = listSubList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(CarouselImageHelper.toBannerData((BaseData) it.next()));
            }
            List<BannerDataBean> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList == null) {
                return;
            } else {
                this.newDataList = mutableList;
            }
        }
        SimpleStyle simpleStyle = cardData.getSimpleStyle();
        if (simpleStyle == null) {
            homagePageHeaderCustomerData = new HomagePageHeaderCustomerData(l, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        } else {
            JsonElement jsonElement = simpleStyle.get_customDataJsonElement();
            homagePageHeaderCustomerData = (HomagePageHeaderCustomerData) (jsonElement == null ? null : TangramUtils.gson.fromJson(jsonElement.toString(), HomagePageHeaderCustomerData.class));
            if (homagePageHeaderCustomerData == null) {
                homagePageHeaderCustomerData = new HomagePageHeaderCustomerData(l, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
            }
        }
        String str = "H," + ((int) (homagePageHeaderCustomerData.getRatio() * ((double) 100))) + ":100";
        CarouselImageBanner banner = wrapperView.getBanner();
        banner.updateLayoutParams(banner, homagePageHeaderCustomerData, str);
        banner.bindLifecycleOwner(getTangramEngine(), true);
        banner.setDatas(this.newDataList, homagePageHeaderCustomerData.getTimeInterval(), this.viewData);
        banner.setOnClickListener(new BannerClickListener() { // from class: com.disney.wdpro.tangram_ui.carousel_image.cell.CarouselImageCompositeCell$initWrapperView$2$1
            @Override // com.disney.wdpro.media_player_lib.banner.listener.BannerClickListener
            public void onClick(View target, BannerDataBean data, int position) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(data, "data");
                CarouselImageCompositeCell carouselImageCompositeCell = this.this$0;
                carouselImageCompositeCell.onBannerClicked(wrapperView, carouselImageCompositeCell.validDataList, position);
            }
        });
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle
    protected void onRemoved() {
        super.onRemoved();
        this.viewData.setCurrentPosition(1);
        this.validDataList = new ArrayList();
        this.newDataList = new ArrayList();
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(CarouselImageCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        CarouselImageBanner banner = view.getBanner();
        banner.stopBanner();
        banner.clearController();
    }
}
