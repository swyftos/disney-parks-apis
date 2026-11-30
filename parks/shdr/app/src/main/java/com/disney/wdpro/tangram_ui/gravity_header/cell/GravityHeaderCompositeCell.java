package com.disney.wdpro.tangram_ui.gravity_header.cell;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.SimpleBanner;
import com.disney.wdpro.media_player_lib.banner.adapter.imp.ModelHalfAdapter;
import com.disney.wdpro.media_player_lib.banner.controller.TimingSwitchController;
import com.disney.wdpro.media_player_lib.banner.controller.gravity.SimpleGravityImageCoverController;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerVideoProgressManager;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.disney.wdpro.tangram_ui.gravity_header.GravityHeaderHelper;
import com.disney.wdpro.tangram_ui.gravity_header.data.GHeaderViewData;
import com.disney.wdpro.tangram_ui.gravity_header.view.GravityHeaderCellView;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0014J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/tangram_ui/gravity_header/cell/GravityHeaderCompositeCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/gravity_header/view/GravityHeaderCellView;", "<init>", "()V", "viewData", "Lcom/disney/wdpro/tangram_ui/gravity_header/data/GHeaderViewData;", "simpleController", "com/disney/wdpro/tangram_ui/gravity_header/cell/GravityHeaderCompositeCell$simpleController$1", "Lcom/disney/wdpro/tangram_ui/gravity_header/cell/GravityHeaderCompositeCell$simpleController$1;", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "unbindView", "view", "onRemoved", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "GravityHeaderStyle", "GravityCustomerData", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GravityHeaderCompositeCell extends BaseCompositeCellWrapper<GravityHeaderCellView> {
    private final GHeaderViewData viewData = new GHeaderViewData(0, 1, null);
    private final GravityHeaderCompositeCell$simpleController$1 simpleController = new BannerController() { // from class: com.disney.wdpro.tangram_ui.gravity_header.cell.GravityHeaderCompositeCell$simpleController$1
        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public /* bridge */ /* synthetic */ View getControllerView() {
            return super.getControllerView();
        }

        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public void onAttached(BaseBanner<?> banner) {
            Intrinsics.checkNotNullParameter(banner, "banner");
        }

        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public /* bridge */ /* synthetic */ void onBannerRefreshData(int i) {
            super.onBannerRefreshData(i);
        }

        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public /* bridge */ /* synthetic */ void onBannerStart() {
            super.onBannerStart();
        }

        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public /* bridge */ /* synthetic */ void onBannerStop() {
            super.onBannerStop();
        }

        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public /* bridge */ /* synthetic */ void onDetach() {
            super.onDetach();
        }

        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public void onIndicatorChanged(int position, int total) {
            this.this$0.viewData.setCurrentPosition(position);
        }

        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public /* bridge */ /* synthetic */ void onPageScrollStateChanged(int i) {
            super.onPageScrollStateChanged(i);
        }

        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public /* bridge */ /* synthetic */ void onPageScrolled(int i, float f, int i2) {
            super.onPageScrolled(i, f, i2);
        }

        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public /* bridge */ /* synthetic */ void onPageSelected(int i) {
            super.onPageSelected(i);
        }

        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public /* bridge */ /* synthetic */ void onStarCurrentBannerItem() {
            super.onStarCurrentBannerItem();
        }

        @Override // com.disney.wdpro.media_player_lib.banner.BannerController
        public /* bridge */ /* synthetic */ void onStopCurrentBannerItem() {
            super.onStopCurrentBannerItem();
        }
    };

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÂ\u0003¢\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/tangram_ui/gravity_header/cell/GravityHeaderCompositeCell$GravityCustomerData;", "", "_timeInterval", "", "_ratio", "", "<init>", "(Ljava/lang/Long;Ljava/lang/Double;)V", "Ljava/lang/Long;", "Ljava/lang/Double;", "timeInterval", "getTimeInterval", "()J", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "getRatio", "()D", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/Double;", UIProperty.action_type_copy, "(Ljava/lang/Long;Ljava/lang/Double;)Lcom/disney/wdpro/tangram_ui/gravity_header/cell/GravityHeaderCompositeCell$GravityCustomerData;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class GravityCustomerData {

        @SerializedName(MapBundleKey.OfflineMapKey.OFFLINE_RATION)
        private final Double _ratio;

        @SerializedName("timeInterval")
        private final Long _timeInterval;

        /* JADX WARN: Multi-variable type inference failed */
        public GravityCustomerData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public GravityCustomerData(Long l, Double d) {
            this._timeInterval = l;
            this._ratio = d;
        }

        public /* synthetic */ GravityCustomerData(Long l, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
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

        public static /* synthetic */ GravityCustomerData copy$default(GravityCustomerData gravityCustomerData, Long l, Double d, int i, Object obj) {
            if ((i & 1) != 0) {
                l = gravityCustomerData._timeInterval;
            }
            if ((i & 2) != 0) {
                d = gravityCustomerData._ratio;
            }
            return gravityCustomerData.copy(l, d);
        }

        public final GravityCustomerData copy(Long _timeInterval, Double _ratio) {
            return new GravityCustomerData(_timeInterval, _ratio);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GravityCustomerData)) {
                return false;
            }
            GravityCustomerData gravityCustomerData = (GravityCustomerData) other;
            return Intrinsics.areEqual(this._timeInterval, gravityCustomerData._timeInterval) && Intrinsics.areEqual(this._ratio, gravityCustomerData._ratio);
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
            return "GravityCustomerData(_timeInterval=" + this._timeInterval + ", _ratio=" + this._ratio + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/tangram_ui/gravity_header/cell/GravityHeaderCompositeCell$GravityHeaderStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginBottom", "", "getDefaultMarginBottom", "()D", "parseWith", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class GravityHeaderStyle extends Style {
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

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return new GravityHeaderStyle();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(GravityHeaderCellView wrapperView, SegmentBean cardData) {
        GravityCustomerData gravityCustomerData;
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        List<BaseData> items = cardData.getItems();
        if (items != null) {
            List<BaseData> list = items;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(GravityHeaderHelper.toBannerData((BaseData) it.next()));
            }
            List list2 = CollectionsKt.toList(arrayList);
            if (list2 == null) {
                return;
            }
            Long l = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            ModelHalfAdapter modelHalfAdapter = new ModelHalfAdapter(list2, (BannerVideoProgressManager) null, 2, (DefaultConstructorMarker) null);
            SimpleBanner banner = wrapperView.getBanner();
            SimpleStyle simpleStyle = cardData.getSimpleStyle();
            if (simpleStyle == null) {
                gravityCustomerData = new GravityCustomerData(l, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
            } else {
                JsonElement jsonElement = simpleStyle.get_customDataJsonElement();
                gravityCustomerData = (GravityCustomerData) (jsonElement == null ? null : TangramUtils.gson.fromJson(jsonElement.toString(), GravityCustomerData.class));
                if (gravityCustomerData == null) {
                    gravityCustomerData = new GravityCustomerData(l, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
                }
            }
            if (gravityCustomerData.getRatio() > TangramUtils.DEFAULT_ZERO_MARGIN) {
                ViewGroup.LayoutParams layoutParams = banner.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.dimensionRatio = "H," + ((int) (gravityCustomerData.getRatio() * ((double) 100))) + ":100";
                banner.setLayoutParams(layoutParams2);
            }
            if (banner.getCurrentPageView2().isFakeDragging()) {
                banner.getCurrentPageView2().endFakeDrag();
            }
            boolean z = list2.size() > 1;
            BaseBanner.bindLifecycleOwner$default(banner, getTangramEngine(), false, 2, null);
            BaseBanner.setAdapter$default(banner, modelHalfAdapter, null, 2, null);
            banner.setLoop(z);
            BaseBanner.setCurrentItem$default(banner, this.viewData.getCurrentPosition(), false, 2, null);
            banner.attachController(true, new SimpleGravityImageCoverController(0, 1, null), this.simpleController);
            if (z) {
                banner.attachController(false, new TimingSwitchController(gravityCustomerData.getTimeInterval()));
            }
            banner.startBanner();
        }
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle
    protected void onRemoved() {
        super.onRemoved();
        this.viewData.setCurrentPosition(1);
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(GravityHeaderCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        SimpleBanner banner = view.getBanner();
        banner.stopBanner();
        banner.clearController();
    }
}
