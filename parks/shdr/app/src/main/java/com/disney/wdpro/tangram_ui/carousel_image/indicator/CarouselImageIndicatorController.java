package com.disney.wdpro.tangram_ui.carousel_image.indicator;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.adapter.BaseBannerAdapter;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram_ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\r\u001a\u00020\u000e2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016J \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J \u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/tangram_ui/carousel_image/indicator/CarouselImageIndicatorController;", "Lcom/disney/wdpro/media_player_lib/banner/BannerController;", "layoutRes", "", "<init>", "(I)V", "banner", "Lcom/disney/wdpro/media_player_lib/banner/BaseBanner;", "indicatorView", "Lcom/airbnb/lottie/LottieAnimationView;", "view", "Landroid/view/View;", "rawId", "onAttached", "", "onPageScrolled", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "positionOffset", "", "positionOffsetPixels", "calculateProgress", "numPages", "getControllerView", "Companion", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CarouselImageIndicatorController implements BannerController {
    public static final int INDICATOR_COUNT_FIVE = 5;
    public static final int INDICATOR_COUNT_FOUR = 4;
    public static final int INDICATOR_COUNT_THREE = 3;
    public static final int INDICATOR_COUNT_TWO = 2;
    private BaseBanner<?> banner;
    private LottieAnimationView indicatorView;
    private final int layoutRes;
    private int rawId;
    private View view;

    public CarouselImageIndicatorController() {
        this(0, 1, null);
    }

    public CarouselImageIndicatorController(int i) {
        this.layoutRes = i;
    }

    public /* synthetic */ CarouselImageIndicatorController(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? R.layout.view_carousel_image_banner_indicator : i);
    }

    private final float calculateProgress(int position, float positionOffset, int numPages) {
        float f = 1.0f / numPages;
        return ((position - 1) * f) + (positionOffset * f);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public View getControllerView() {
        View view = this.view;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onAttached(BaseBanner<?> banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.banner = banner;
        BannerController.Companion companion = BannerController.Companion;
        View viewInflate = LayoutInflater.from(banner.getContext()).inflate(this.layoutRes, (ViewGroup) banner, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View realView = companion.getRealView(viewInflate);
        this.view = realView;
        LottieAnimationView lottieAnimationView = null;
        if (realView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            realView = null;
        }
        this.indicatorView = (LottieAnimationView) realView.findViewById(R.id.banner_indicator);
        BaseBannerAdapter adapter = banner.getAdapter();
        if (banner.getContext() != null) {
            int realTotalCount = adapter.getRealTotalCount();
            if (realTotalCount == 2) {
                this.rawId = R.raw.indicator_with_two;
            } else if (realTotalCount == 3) {
                this.rawId = R.raw.indicator_with_three;
            } else if (realTotalCount == 4) {
                this.rawId = R.raw.indicator_with_four;
            } else if (realTotalCount == 5) {
                this.rawId = R.raw.indicator_with_five;
            }
        }
        if (this.rawId != 0) {
            LottieAnimationView lottieAnimationView2 = this.indicatorView;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorView");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            lottieAnimationView.setAnimation(this.rawId);
        }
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
    public /* bridge */ /* synthetic */ void onIndicatorChanged(int i, int i2) {
        super.onIndicatorChanged(i, i2);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public /* bridge */ /* synthetic */ void onPageScrollStateChanged(int i) {
        super.onPageScrollStateChanged(i);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        super.onPageScrolled(position, positionOffset, positionOffsetPixels);
        BaseBanner<?> baseBanner = this.banner;
        LottieAnimationView lottieAnimationView = null;
        if (baseBanner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            baseBanner = null;
        }
        BaseBannerAdapter adapter = baseBanner.getAdapter();
        int realTotalCount = ((int) (adapter.getRealTotalCount() * 72 * calculateProgress(position, positionOffset, adapter.getRealTotalCount()))) + 50;
        LottieAnimationView lottieAnimationView2 = this.indicatorView;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorView");
        } else {
            lottieAnimationView = lottieAnimationView2;
        }
        lottieAnimationView.setFrame(realTotalCount);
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
}
