package com.disney.wdpro.tangram_ui.progress_banner.cell;

import android.view.View;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BannerViewModel;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.SimpleBanner;
import com.disney.wdpro.media_player_lib.banner.adapter.imp.ModelHalfAdapter;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.ProgressIndicatorController;
import com.disney.wdpro.media_player_lib.banner.controller.video.HomePageVideoController;
import com.disney.wdpro.media_player_lib.banner.listener.BannerClickListener;
import com.disney.wdpro.media_player_lib.banner.page_transformer.DepthPageTransformer;
import com.disney.wdpro.media_player_lib.banner.util.BannerUtils;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerVideoProgressManager;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.disney.wdpro.tangram_ui.progress_banner.data.ProgressBannerViewData;
import com.disney.wdpro.tangram_ui.progress_banner.view.ProgressBannerCellView;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002\u000e\u0013\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001cH&J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001cH\u0002J\u0018\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0002H\u0016J\b\u0010(\u001a\u00020\u0016H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/disney/wdpro/tangram_ui/progress_banner/cell/BaseProgressBannerCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/progress_banner/view/ProgressBannerCellView;", "<init>", "()V", "viewData", "Lcom/disney/wdpro/tangram_ui/progress_banner/data/ProgressBannerViewData;", "processManager", "Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/BannerVideoProgressManager;", "getProcessManager", "()Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/BannerVideoProgressManager;", "processManager$delegate", "Lkotlin/Lazy;", "bannerListener", "com/disney/wdpro/tangram_ui/progress_banner/cell/BaseProgressBannerCell$bannerListener$2$1", "getBannerListener", "()Lcom/disney/wdpro/tangram_ui/progress_banner/cell/BaseProgressBannerCell$bannerListener$2$1;", "bannerListener$delegate", "simpleController", "com/disney/wdpro/tangram_ui/progress_banner/cell/BaseProgressBannerCell$simpleController$1", "Lcom/disney/wdpro/tangram_ui/progress_banner/cell/BaseProgressBannerCell$simpleController$1;", "onBannerClicked", "", "target", "Landroid/view/View;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "initBannerData", "", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "baseDataList", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "validDataList", "filterData", "initWrapperView", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "unbindView", "view", "onRemoved", "ProgressCustomerData", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseProgressBannerCell extends BaseCompositeCellWrapper<ProgressBannerCellView> {
    private List<? extends BaseData> validDataList;
    private final ProgressBannerViewData viewData = new ProgressBannerViewData(0, 1, null);

    /* JADX INFO: renamed from: processManager$delegate, reason: from kotlin metadata */
    private final Lazy processManager = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.tangram_ui.progress_banner.cell.BaseProgressBannerCell$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return BaseProgressBannerCell.processManager_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: bannerListener$delegate, reason: from kotlin metadata */
    private final Lazy bannerListener = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.tangram_ui.progress_banner.cell.BaseProgressBannerCell$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return BaseProgressBannerCell.bannerListener_delegate$lambda$1(this.f$0);
        }
    });
    private final BaseProgressBannerCell$simpleController$1 simpleController = new BannerController() { // from class: com.disney.wdpro.tangram_ui.progress_banner.cell.BaseProgressBannerCell$simpleController$1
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

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/tangram_ui/progress_banner/cell/BaseProgressBannerCell$ProgressCustomerData;", "", "_timeInterval", "", "<init>", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "timeInterval", "getTimeInterval", "()J", "component1", "()Ljava/lang/Long;", UIProperty.action_type_copy, "(Ljava/lang/Long;)Lcom/disney/wdpro/tangram_ui/progress_banner/cell/BaseProgressBannerCell$ProgressCustomerData;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class ProgressCustomerData {

        @SerializedName("timeInterval")
        private final Long _timeInterval;

        /* JADX WARN: Multi-variable type inference failed */
        public ProgressCustomerData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public ProgressCustomerData(Long l) {
            this._timeInterval = l;
        }

        public /* synthetic */ ProgressCustomerData(Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final Long get_timeInterval() {
            return this._timeInterval;
        }

        public static /* synthetic */ ProgressCustomerData copy$default(ProgressCustomerData progressCustomerData, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                l = progressCustomerData._timeInterval;
            }
            return progressCustomerData.copy(l);
        }

        public final ProgressCustomerData copy(Long _timeInterval) {
            return new ProgressCustomerData(_timeInterval);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProgressCustomerData) && Intrinsics.areEqual(this._timeInterval, ((ProgressCustomerData) other)._timeInterval);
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
            if (l == null) {
                return 0;
            }
            return l.hashCode();
        }

        public String toString() {
            return "ProgressCustomerData(_timeInterval=" + this._timeInterval + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.tangram_ui.progress_banner.cell.BaseProgressBannerCell$bannerListener$2$1] */
    public static final BaseProgressBannerCell$bannerListener$2$1 bannerListener_delegate$lambda$1(final BaseProgressBannerCell baseProgressBannerCell) {
        return new BannerClickListener() { // from class: com.disney.wdpro.tangram_ui.progress_banner.cell.BaseProgressBannerCell$bannerListener$2$1
            @Override // com.disney.wdpro.media_player_lib.banner.listener.BannerClickListener
            public void onClick(View target, BannerDataBean data, int position) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(data, "data");
                this.this$0.onBannerClicked(target, position - 1);
            }
        };
    }

    private final List<BaseData> filterData(List<? extends BaseData> baseDataList) {
        List listSubList = baseDataList.subList(0, RangesKt.coerceAtMost(baseDataList.size(), 5));
        this.validDataList = listSubList;
        if (listSubList != null) {
            return listSubList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("validDataList");
        return null;
    }

    private final BaseProgressBannerCell$bannerListener$2$1 getBannerListener() {
        return (BaseProgressBannerCell$bannerListener$2$1) this.bannerListener.getValue();
    }

    private final BannerVideoProgressManager getProcessManager() {
        return (BannerVideoProgressManager) this.processManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BannerVideoProgressManager processManager_delegate$lambda$0() {
        return new BannerVideoProgressManager();
    }

    public abstract List<BannerDataBean> initBannerData(List<? extends BaseData> baseDataList);

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(ProgressBannerCellView wrapperView, SegmentBean cardData) {
        ProgressCustomerData progressCustomerData;
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        SimpleStyle simpleStyle = cardData.getSimpleStyle();
        int i = 1;
        Long l = null;
        Object[] objArr = 0;
        if (simpleStyle == null) {
            progressCustomerData = new ProgressCustomerData(l, i, objArr == true ? 1 : 0);
        } else {
            JsonElement jsonElement = simpleStyle.get_customDataJsonElement();
            progressCustomerData = (ProgressCustomerData) (jsonElement == null ? null : TangramUtils.gson.fromJson(jsonElement.toString(), ProgressCustomerData.class));
            if (progressCustomerData == null) {
                progressCustomerData = new ProgressCustomerData(l, i, objArr == true ? 1 : 0);
            }
        }
        List<BannerDataBean> listInitBannerData = initBannerData(filterData(getItems()));
        SimpleBanner banner = wrapperView.getViewBinding().banner;
        Intrinsics.checkNotNullExpressionValue(banner, "banner");
        BaseBanner.bindLifecycleOwner$default(banner, getTangramEngine(), false, 2, null);
        if (banner.getCurrentPageView2().isFakeDragging()) {
            banner.getCurrentPageView2().endFakeDrag();
        }
        banner.setAdapter(new ModelHalfAdapter(listInitBannerData, getProcessManager(), (BannerViewModel) null, BannerUtils.BannerViewType.HOME_PAGE), banner.getPreloadManager());
        banner.setOnClickListener(getBannerListener());
        banner.getCurrentPageView2().setPageTransformer(new DepthPageTransformer(1.0f));
        banner.setLoop(true);
        banner.getCurrentPageView2().setCurrentItem(this.viewData.getCurrentPosition(), false);
        banner.attachController(true, new HomePageVideoController(), new ProgressIndicatorController(!AccessibilityUtil.getInstance(banner.getContext()).isAccessibilityService() ? progressCustomerData.getTimeInterval() : 0L, 0, 2, null), this.simpleController);
        banner.setBackgroundColor(-16777216);
        if (AccessibilityUtil.getInstance(banner.getContext()).isAccessibilityService()) {
            return;
        }
        banner.startBanner();
    }

    public void onBannerClicked(View target, int position) {
        Intrinsics.checkNotNullParameter(target, "target");
        List<? extends BaseData> list = this.validDataList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("validDataList");
            list = null;
        }
        BaseData baseData = (BaseData) CollectionsKt.getOrNull(list, position);
        if (baseData == null) {
            return;
        }
        BaseCell.handleClickAndTrackEvents$default(this, target, baseData, 0, 4, null);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle
    protected void onRemoved() {
        this.viewData.reset();
        this.validDataList = CollectionsKt.emptyList();
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(ProgressBannerCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        SimpleBanner simpleBanner = view.getViewBinding().banner;
        simpleBanner.stopBanner();
        simpleBanner.clearController();
    }
}
