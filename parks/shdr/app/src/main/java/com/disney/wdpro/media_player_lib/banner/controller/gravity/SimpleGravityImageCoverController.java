package com.disney.wdpro.media_player_lib.banner.controller.gravity;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.media_player_lib.R$id;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.media_player_lib.banner.bean.TypeData;
import com.disney.wdpro.media_player_lib.banner.util.BannerUtils;
import com.disney.wdpro.support.views.gravity_rotation.GravityRotationManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SimpleGravityImageCoverController extends BaseGravityManagerController {
    private final Lazy coverImage$delegate;
    private final int layoutRes;
    private View view;

    public SimpleGravityImageCoverController(int i) {
        this.layoutRes = i;
        this.coverImage$delegate = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.media_player_lib.banner.controller.gravity.SimpleGravityImageCoverController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return SimpleGravityImageCoverController.coverImage_delegate$lambda$0(this.f$0);
            }
        });
    }

    public /* synthetic */ SimpleGravityImageCoverController(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? R$layout.view_gravity_cover : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView coverImage_delegate$lambda$0(SimpleGravityImageCoverController simpleGravityImageCoverController) {
        View view = simpleGravityImageCoverController.view;
        if (view != null) {
            return (ImageView) view.findViewById(R$id.gravity_out_cover);
        }
        return null;
    }

    private final void refreshCover(int i) {
        BaseBanner banner = getBanner();
        if (banner == null) {
            return;
        }
        if (banner.isLoop() && BannerUtils.getRealPosition(true, i, banner.getRealTotalCount()) != i - 1) {
            setShowCover(false);
            return;
        }
        ImageView coverImage = getCoverImage();
        if (coverImage == null) {
            return;
        }
        TypeData item = banner.getAdapter().getItem(i);
        BannerDataBean bannerDataBean = item instanceof BannerDataBean ? (BannerDataBean) item : null;
        coverImage.setVisibility(BannerMediaType.GRAVITY_IMAGE != (bannerDataBean != null ? bannerDataBean.getViewType() : null) || bannerDataBean.getCoverOut() == null ? 4 : 0);
        if (coverImage.getVisibility() == 0) {
            Glide.with(coverImage).load(bannerDataBean != null ? bannerDataBean.getCoverOut() : null).into(coverImage);
        }
        setShowCover(coverImage.getVisibility() == 0);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public View getControllerView() {
        return this.view;
    }

    public final ImageView getCoverImage() {
        return (ImageView) this.coverImage$delegate.getValue();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.gravity.BaseGravityManagerController, com.disney.wdpro.media_player_lib.banner.BannerController
    public void onAttached(BaseBanner banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        super.onAttached(banner);
        setBanner(banner);
        Context context = banner.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setManager(new GravityRotationManager(context, banner.getLifecycleOwner()));
        BannerController.Companion companion = BannerController.Companion;
        View viewInflate = LayoutInflater.from(banner.getContext()).inflate(this.layoutRes, (ViewGroup) banner, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.view = companion.getRealView(viewInflate);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.gravity.BaseGravityManagerController, com.disney.wdpro.media_player_lib.banner.BannerController
    public void onBannerStart() {
        BaseBanner banner = getBanner();
        if (banner != null) {
            refreshCover(banner.getCurrentPosition());
            super.onBannerStart();
        }
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.gravity.BaseGravityManagerController, com.disney.wdpro.media_player_lib.banner.BannerController
    public void onDetach() {
        super.onDetach();
        this.view = null;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onPageScrollStateChanged(int i) {
        BaseBanner banner = getBanner();
        if (banner != null) {
            banner.getRealTotalCount();
        }
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.gravity.BaseGravityManagerController, com.disney.wdpro.media_player_lib.banner.BannerController
    public void onPageSelected(int i) {
        refreshCover(i);
        super.onPageSelected(i);
    }
}
