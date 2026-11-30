package com.disney.wdpro.tangram_ui.carousel_image.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.adapter.imp.ModelHalfAdapter;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.controller.TimingSwitchController;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerVideoProgressManager;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.carousel_image.CarouselImageSimpleController;
import com.disney.wdpro.tangram_ui.carousel_image.cell.CarouselImageCompositeCell;
import com.disney.wdpro.tangram_ui.carousel_image.indicator.CarouselImageIndicatorController;
import com.disney.wdpro.tangram_ui.gravity_header.data.GHeaderViewData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018J\u001e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0018R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/tangram_ui/carousel_image/banner/CarouselImageBanner;", "Lcom/disney/wdpro/media_player_lib/banner/BaseBanner;", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "bannerLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "customAnimationView", "Lcom/disney/wdpro/tangram_ui/carousel_image/banner/CustomAnimationView;", "setDatas", "", "newDataList", "", "timeInterval", "", "viewData", "Lcom/disney/wdpro/tangram_ui/gravity_header/data/GHeaderViewData;", "setCustomViewUrls", "currentUrl", "", "nextUrl", "updateLayoutParams", "view", "Landroid/view/View;", "customData", "Lcom/disney/wdpro/tangram_ui/carousel_image/cell/CarouselImageCompositeCell$HomagePageHeaderCustomerData;", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CarouselImageBanner extends BaseBanner<BannerDataBean> {
    private CustomAnimationView customAnimationView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CarouselImageBanner(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CarouselImageBanner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CarouselImageBanner(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselImageBanner(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewFindViewById = findViewById(R.id.custom_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.customAnimationView = (CustomAnimationView) viewFindViewById;
    }

    public /* synthetic */ CarouselImageBanner(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.layout.view_carousel_image_banner : i2);
    }

    public final void setCustomViewUrls(String currentUrl, String nextUrl) {
        Intrinsics.checkNotNullParameter(currentUrl, "currentUrl");
        Intrinsics.checkNotNullParameter(nextUrl, "nextUrl");
        this.customAnimationView.setUrls(currentUrl, nextUrl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setDatas(List<BannerDataBean> newDataList, long timeInterval, GHeaderViewData viewData) {
        Intrinsics.checkNotNullParameter(newDataList, "newDataList");
        Intrinsics.checkNotNullParameter(viewData, "viewData");
        Object[] objArr = 0;
        BaseBanner.setAdapter$default(this, new ModelHalfAdapter((List) newDataList, (BannerVideoProgressManager) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0)), null, 2, null);
        if (getCurrentPageView2().isFakeDragging()) {
            getCurrentPageView2().endFakeDrag();
        }
        int i = 0;
        int i2 = 1;
        boolean z = newDataList.size() > 1;
        setLoop(z);
        BaseBanner.setCurrentItem$default(this, viewData.getCurrentPosition(), false, 2, null);
        attachController(true, new CarouselImageIndicatorController(i, i2, objArr == true ? 1 : 0), new CarouselImageSimpleController(viewData));
        if (z) {
            attachController(false, new TimingSwitchController(timeInterval));
        }
        startBanner();
        this.customAnimationView.initUrl(newDataList.get(newDataList.size() > 1 ? viewData.getCurrentPosition() - 1 : 0).getUrl());
    }

    public final void updateLayoutParams(View view, CarouselImageCompositeCell.HomagePageHeaderCustomerData customData, String ratio) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(customData, "customData");
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        if (customData.getRatio() > TangramUtils.DEFAULT_ZERO_MARGIN) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.dimensionRatio = ratio;
            view.setLayoutParams(layoutParams2);
        }
    }
}
