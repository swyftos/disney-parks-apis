package com.disney.wdpro.media_player_lib.banner.controller.video;

import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager;
import com.disney.wdpro.media_player_lib.player.VideoView;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HomePageVideoController extends VideoController {
    private final long delayTime;
    private final HomePageVideoOnStateChangeListener videoStateChangeListener = new HomePageVideoOnStateChangeListener();

    public final class HomePageVideoOnStateChangeListener implements VideoView.OnStateChangeListener {
        public HomePageVideoOnStateChangeListener() {
        }

        @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
        public void onPlayStateChanged(int i) {
            BannerPreloadManager preloadManager;
            if (i != -1) {
                if (i == 3) {
                    BaseBanner banner = HomePageVideoController.this.getBanner();
                    if (banner == null || (preloadManager = banner.getPreloadManager()) == null) {
                        return;
                    }
                    preloadManager.statAllTask();
                    return;
                }
                if (i != 5) {
                    return;
                }
            }
            HomePageVideoController.this.onStarCurrentBannerItem();
        }

        @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
        public void onPlayerStateChanged(int i) {
        }
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.video.VideoController
    public long getDelayTime() {
        return this.delayTime;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.video.VideoController
    public HomePageVideoOnStateChangeListener getVideoStateChangeListener() {
        return this.videoStateChangeListener;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.video.VideoController
    public void startVideoByPosition(int i) {
        VideoAgency currentVideoAgency = getCurrentVideoAgency(i);
        if (currentVideoAgency != null) {
            VideoView video = currentVideoAgency.getVideo();
            if (video.getCurrentPlayState() == 5 || video.getCurrentPlayState() == -1) {
                video.replay(true);
            } else {
                video.start();
            }
        }
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.video.VideoController
    public void stopVideoByPosition(int i) {
        VideoAgency currentVideoAgency = getCurrentVideoAgency(i);
        if (currentVideoAgency != null) {
            VideoView video = currentVideoAgency.getVideo();
            if (CollectionsKt.listOf((Object) 4).contains(Integer.valueOf(video.getCurrentPlayState()))) {
                return;
            }
            video.seekTo(0L);
            video.pauseImmediately();
        }
    }
}
