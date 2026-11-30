package com.disney.wdpro.tangram_ui.progress_banner;

import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.tangram.config.model.BaseData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/tangram_ui/progress_banner/ProgressBannerHelper;", "", "<init>", "()V", "toBannerData", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "data", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "judgeViewType", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerMediaType;", "url", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProgressBannerHelper {
    public static final ProgressBannerHelper INSTANCE = new ProgressBannerHelper();

    private ProgressBannerHelper() {
    }

    public static final BannerDataBean toBannerData(BaseData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String image = data.getImage();
        String str = image == null ? "" : image;
        String title = data.getTitle();
        String str2 = title == null ? "" : title;
        String subTitle = data.getSubTitle();
        String str3 = subTitle == null ? "" : subTitle;
        BannerMediaType bannerMediaTypeJudgeViewType = INSTANCE.judgeViewType(data.getImage());
        String background = data.getBackground();
        return new BannerDataBean(str, null, background == null ? "" : background, null, null, str2, str3, bannerMediaTypeJudgeViewType, false, null, 794, null);
    }

    public final BannerMediaType judgeViewType(String url) {
        if (url == null || StringsKt.isBlank(url)) {
            return BannerMediaType.IMAGE;
        }
        return StringsKt.endsWith(url, "mp4", true) ? BannerMediaType.VIDEO : BannerMediaType.IMAGE;
    }
}
