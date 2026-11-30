package com.disney.wdpro.tangram_ui.carousel_image;

import android.view.View;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.adapter.BaseBannerAdapter;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram_ui.carousel_image.banner.CarouselImageBanner;
import com.disney.wdpro.tangram_ui.gravity_header.data.GHeaderViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\u00020\u000b2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\fH\u0016J\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/tangram_ui/carousel_image/CarouselImageSimpleController;", "Lcom/disney/wdpro/media_player_lib/banner/BannerController;", "viewData", "Lcom/disney/wdpro/tangram_ui/gravity_header/data/GHeaderViewData;", "<init>", "(Lcom/disney/wdpro/tangram_ui/gravity_header/data/GHeaderViewData;)V", "banner", "Lcom/disney/wdpro/tangram_ui/carousel_image/banner/CarouselImageBanner;", "manualDrag", "", "onAttached", "", "Lcom/disney/wdpro/media_player_lib/banner/BaseBanner;", "onIndicatorChanged", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "total", "onPageScrollStateChanged", "state", "onPageSelected", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CarouselImageSimpleController implements BannerController {
    private CarouselImageBanner banner;
    private boolean manualDrag;
    private final GHeaderViewData viewData;

    public CarouselImageSimpleController(GHeaderViewData viewData) {
        Intrinsics.checkNotNullParameter(viewData, "viewData");
        this.viewData = viewData;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public /* bridge */ /* synthetic */ View getControllerView() {
        return super.getControllerView();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onAttached(BaseBanner<?> banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.banner = (CarouselImageBanner) banner;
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
        super.onIndicatorChanged(position, total);
        this.viewData.setCurrentPosition(position);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onPageScrollStateChanged(int state) {
        super.onPageScrollStateChanged(state);
        CarouselImageBanner carouselImageBanner = this.banner;
        CarouselImageBanner carouselImageBanner2 = null;
        if (carouselImageBanner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            carouselImageBanner = null;
        }
        boolean zIsFakeDragging = carouselImageBanner.getCurrentPageView2().isFakeDragging();
        CarouselImageBanner carouselImageBanner3 = this.banner;
        if (carouselImageBanner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            carouselImageBanner3 = null;
        }
        BaseBannerAdapter adapter = carouselImageBanner3.getAdapter();
        boolean z = true;
        if (state == 1) {
            if (zIsFakeDragging) {
                CarouselImageBanner carouselImageBanner4 = this.banner;
                if (carouselImageBanner4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("banner");
                    carouselImageBanner4 = null;
                }
                int realPosition = adapter.getRealPosition(carouselImageBanner4.getCurrentPosition());
                CarouselImageBanner carouselImageBanner5 = this.banner;
                if (carouselImageBanner5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("banner");
                    carouselImageBanner5 = null;
                }
                int realPosition2 = adapter.getRealPosition(carouselImageBanner5.getCurrentPosition() + 1);
                if (realPosition < adapter.getItems().size() && realPosition2 < adapter.getItems().size()) {
                    CarouselImageBanner carouselImageBanner6 = this.banner;
                    if (carouselImageBanner6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("banner");
                    } else {
                        carouselImageBanner2 = carouselImageBanner6;
                    }
                    carouselImageBanner2.setCustomViewUrls(((BannerDataBean) adapter.getItems().get(realPosition)).getUrl(), ((BannerDataBean) adapter.getItems().get(realPosition2)).getUrl());
                }
                z = false;
            }
            this.manualDrag = z;
        }
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public /* bridge */ /* synthetic */ void onPageScrolled(int i, float f, int i2) {
        super.onPageScrolled(i, f, i2);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onPageSelected(int position) {
        super.onPageSelected(position);
        CarouselImageBanner carouselImageBanner = this.banner;
        CarouselImageBanner carouselImageBanner2 = null;
        if (carouselImageBanner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            carouselImageBanner = null;
        }
        BaseBannerAdapter adapter = carouselImageBanner.getAdapter();
        CarouselImageBanner carouselImageBanner3 = this.banner;
        if (carouselImageBanner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            carouselImageBanner3 = null;
        }
        if (carouselImageBanner3.getBannerPositionQueue().size() > 0) {
            CarouselImageBanner carouselImageBanner4 = this.banner;
            if (carouselImageBanner4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("banner");
                carouselImageBanner4 = null;
            }
            Integer last = carouselImageBanner4.getBannerPositionQueue().getLast();
            Intrinsics.checkNotNullExpressionValue(last, "getLast(...)");
            int realPosition = adapter.getRealPosition(last.intValue());
            CarouselImageBanner carouselImageBanner5 = this.banner;
            if (carouselImageBanner5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("banner");
                carouselImageBanner5 = null;
            }
            Integer first = carouselImageBanner5.getBannerPositionQueue().getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "getFirst(...)");
            int realPosition2 = adapter.getRealPosition(first.intValue());
            if (this.manualDrag) {
                CarouselImageBanner carouselImageBanner6 = this.banner;
                if (carouselImageBanner6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("banner");
                } else {
                    carouselImageBanner2 = carouselImageBanner6;
                }
                carouselImageBanner2.setCustomViewUrls(((BannerDataBean) adapter.getItems().get(realPosition2)).getUrl(), ((BannerDataBean) adapter.getItems().get(realPosition)).getUrl());
                this.manualDrag = false;
            }
        }
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public /* bridge */ /* synthetic */ void onStarCurrentBannerItem() {
        super.onStarCurrentBannerItem();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public /* bridge */ /* synthetic */ void onStopCurrentBannerItem() {
        super.onStopCurrentBannerItem();
    }
}
