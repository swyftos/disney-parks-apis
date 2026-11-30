package com.disney.wdpro.facility.repository;

import com.disney.wdpro.facility.model.DoubleCardModule;
import com.disney.wdpro.facility.model.SingleVideoModule;
import com.disney.wdpro.facility.model.VideoModule;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface MobileNetworkRepository {
    @Nonnull
    List<DoubleCardModule> getDoubleCardModules();

    @Nullable
    SingleVideoModule getSingleVideos();

    VideoModule getVideoModule();
}
