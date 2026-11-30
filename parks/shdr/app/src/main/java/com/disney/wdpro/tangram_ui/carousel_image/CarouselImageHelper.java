package com.disney.wdpro.tangram_ui.carousel_image;

import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.tangram.config.model.AccessibilityData;
import com.disney.wdpro.tangram.config.model.BaseData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/tangram_ui/carousel_image/CarouselImageHelper;", "", "<init>", "()V", "toBannerData", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "data", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CarouselImageHelper {
    public static final CarouselImageHelper INSTANCE = new CarouselImageHelper();

    private CarouselImageHelper() {
    }

    public static final BannerDataBean toBannerData(BaseData data) {
        String image;
        Intrinsics.checkNotNullParameter(data, "data");
        String background = data.getBackground();
        if (background == null) {
            background = "";
        }
        String str = background;
        String image2 = data.getImage();
        BannerMediaType bannerMediaType = BannerMediaType.CAROUSEL_IMAGE;
        AccessibilityData accessibilityData = data.getAccessibilityData();
        if (accessibilityData == null || (image = accessibilityData.getBackground()) == null) {
            AccessibilityData accessibilityData2 = data.getAccessibilityData();
            image = accessibilityData2 != null ? accessibilityData2.getImage() : null;
        }
        return new BannerDataBean(str, null, null, null, image2, null, null, bannerMediaType, false, image, 366, null);
    }
}
