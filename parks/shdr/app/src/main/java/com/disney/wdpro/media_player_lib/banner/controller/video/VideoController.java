package com.disney.wdpro.media_player_lib.banner.controller.video;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager;
import com.disney.wdpro.media_player_lib.player.ProgressManager;
import com.disney.wdpro.media_player_lib.player.VideoView;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class VideoController implements BannerController {
    private BaseBanner<?> banner;
    private final long delayTime = 100;
    private final VideoView.OnStateChangeListener videoStateChangeListener = new VideoOnStateChangeListener();

    public final class VideoOnStateChangeListener implements VideoView.OnStateChangeListener {
        public VideoOnStateChangeListener() {
        }

        @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
        public void onPlayStateChanged(int i) {
            BaseBanner banner;
            BannerPreloadManager preloadManager;
            if (i != 3 || (banner = VideoController.this.getBanner()) == null || (preloadManager = banner.getPreloadManager()) == null) {
                return;
            }
            preloadManager.statAllTask();
        }

        @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
        public void onPlayerStateChanged(int i) {
        }
    }

    private final void asyncStartCurrentView(final int i) {
        RecyclerView recyclerView;
        BaseBanner banner = getBanner();
        if (banner == null || (recyclerView = banner.getRecyclerView()) == null) {
            return;
        }
        recyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.media_player_lib.banner.controller.video.VideoController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                VideoController.asyncStartCurrentView$lambda$2(this.f$0, i);
            }
        }, getDelayTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void asyncStartCurrentView$lambda$2(VideoController videoController, int i) {
        videoController.startCurrentVideo();
        VideoAgency currentVideoAgency = videoController.getCurrentVideoAgency(i);
        if (currentVideoAgency != null) {
            VideoView video = currentVideoAgency.getVideo();
            video.removeOnStateChangeListener(videoController.getVideoStateChangeListener());
            video.addOnStateChangeListener(videoController.getVideoStateChangeListener());
        }
    }

    public BaseBanner getBanner() {
        return this.banner;
    }

    public final VideoAgency getCurrentVideoAgency(int i) {
        RecyclerView recyclerView;
        BaseBanner banner = getBanner();
        if (banner == null || (recyclerView = banner.getRecyclerView()) == null || i <= -1 || recyclerView.isComputingLayout()) {
            return null;
        }
        Object objFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i);
        if (objFindViewHolderForLayoutPosition instanceof VideoAgency) {
            return (VideoAgency) objFindViewHolderForLayoutPosition;
        }
        return null;
    }

    public long getDelayTime() {
        return this.delayTime;
    }

    public VideoView.OnStateChangeListener getVideoStateChangeListener() {
        return this.videoStateChangeListener;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onAttached(BaseBanner banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        setBanner(banner);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onBannerStart() {
        super.onBannerStart();
        startCurrentVideo();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onBannerStop() {
        super.onBannerStop();
        stopCurrentVideo();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onDetach() {
        super.onDetach();
        setBanner(null);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onIndicatorChanged(int i, int i2) {
        asyncStartCurrentView(i);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onPageSelected(int i) {
        super.onPageSelected(i);
        BaseBanner banner = getBanner();
        if (banner != null) {
            stopVideoByPosition(banner.getPreviousPosition());
        }
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onStarCurrentBannerItem() {
        startCurrentVideo();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onStopCurrentBannerItem() {
        stopCurrentVideo();
    }

    public void setBanner(BaseBanner baseBanner) {
        this.banner = baseBanner;
    }

    public final void startCurrentVideo() {
        BaseBanner banner = getBanner();
        if (banner != null) {
            startVideoByPosition(banner.getCurrentPosition());
        }
    }

    public void startVideoByPosition(int i) {
        VideoAgency currentVideoAgency = getCurrentVideoAgency(i);
        if (currentVideoAgency != null) {
            VideoView video = currentVideoAgency.getVideo();
            ProgressManager progressManager = currentVideoAgency.getProgressManager();
            if (video.getCurrentPlayState() == 3) {
                return;
            }
            if (video.getCurrentPlayState() == 4) {
                video.seekTo(progressManager.getSavedProgress(video.getProcessKey()));
            } else {
                video.release();
            }
            video.start();
        }
    }

    public final void stopCurrentVideo() {
        BaseBanner banner = getBanner();
        if (banner != null) {
            stopVideoByPosition(banner.getCurrentPosition());
        }
    }

    public void stopVideoByPosition(int i) {
        VideoAgency currentVideoAgency = getCurrentVideoAgency(i);
        if (currentVideoAgency != null) {
            final VideoView video = currentVideoAgency.getVideo();
            if (CollectionsKt.listOf((Object[]) new Integer[]{4, 0}).contains(Integer.valueOf(video.getCurrentPlayState()))) {
                if (video.getCurrentPlayState() == 0) {
                    video.postDelayed(new Runnable() { // from class: com.disney.wdpro.media_player_lib.banner.controller.video.VideoController$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            video.pauseImmediately();
                        }
                    }, 100L);
                }
            } else {
                video.saveProgress();
                video.pause();
                video.pauseImmediately();
            }
        }
    }
}
