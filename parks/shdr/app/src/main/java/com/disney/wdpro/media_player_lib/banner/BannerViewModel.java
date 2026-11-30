package com.disney.wdpro.media_player_lib.banner;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerVideoProgressManager;
import com.disney.wdpro.media_player_lib.player.VideoViewManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BannerViewModel extends ViewModel {
    private MutableLiveData _isInFullMode = new MutableLiveData(null);
    private MutableLiveData _videoPlayProgressTrackMode;
    private Integer backUpOrientation;
    private List<BannerDataBean> bannerData;
    private int currentPosition;
    private final LiveData isInFullMode;
    private boolean isLoop;
    private boolean isMuteBanner;
    private final BannerVideoProgressManager processManager;
    private final LiveData videoPlayProgressTrackMode;

    public BannerViewModel() {
        MutableLiveData mutableLiveData = new MutableLiveData(null);
        this._videoPlayProgressTrackMode = mutableLiveData;
        this.isInFullMode = this._isInFullMode;
        this.videoPlayProgressTrackMode = mutableLiveData;
        this.processManager = new BannerVideoProgressManager();
        this.bannerData = new ArrayList();
        this.currentPosition = -1;
        initViewModel();
    }

    private final void initViewModel() {
        VideoViewManager videoViewManagerCreateNewInstance = VideoViewManager.createNewInstance();
        videoViewManagerCreateNewInstance.setPlayOnMobileNetwork(false);
        VideoViewManager.setAgency(videoViewManagerCreateNewInstance);
    }

    public final Integer getBackUpOrientation() {
        return this.backUpOrientation;
    }

    public final List getBannerData() {
        return this.bannerData;
    }

    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    public final BannerVideoProgressManager getProcessManager() {
        return this.processManager;
    }

    public final LiveData getVideoPlayProgressTrackMode() {
        return this.videoPlayProgressTrackMode;
    }

    public final LiveData isInFullMode() {
        return this.isInFullMode;
    }

    public final boolean isLoop() {
        return this.isLoop;
    }

    public final boolean isMuteBanner() {
        return this.isMuteBanner;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        VideoViewManager.instance().removeAll();
        VideoViewManager.setAgency(null);
    }

    public final void postIsFullModel(boolean z) {
        this._isInFullMode.postValue(Boolean.valueOf(z));
    }

    public final void postIsVideoPlayTrackModel(BannerDataBean trackBannerDataBean) {
        Intrinsics.checkNotNullParameter(trackBannerDataBean, "trackBannerDataBean");
        this._videoPlayProgressTrackMode.postValue(trackBannerDataBean);
    }

    public final void setBackUpOrientation(Integer num) {
        this.backUpOrientation = num;
    }

    public final void setBannerData(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bannerData = list;
    }

    public final void setCurrentPosition(int i) {
        this.currentPosition = i;
    }

    public final void setIsFullModel(boolean z) {
        this._isInFullMode.setValue(Boolean.valueOf(z));
    }

    public final void setLoop(boolean z) {
        this.isLoop = z;
    }

    public final void setMuteBanner(boolean z) {
        this.isMuteBanner = z;
    }
}
