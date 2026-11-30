package com.disney.wdpro.media_player_lib.controller.base;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ControlWrapper implements MediaPlayerControl, IVideoController {
    private final IVideoController mController;
    private final MediaPlayerControl mPlayerControl;

    public ControlWrapper(MediaPlayerControl mediaPlayerControl, IVideoController iVideoController) {
        this.mPlayerControl = mediaPlayerControl;
        this.mController = iVideoController;
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public int getBufferedPercentage() {
        return this.mPlayerControl.getBufferedPercentage();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public long getCurrentPosition() {
        return this.mPlayerControl.getCurrentPosition();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IVideoController
    public int getCutoutHeight() {
        return this.mController.getCutoutHeight();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public long getDuration() {
        return this.mPlayerControl.getDuration();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public float getSpeed() {
        return this.mPlayerControl.getSpeed();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IVideoController
    public boolean hasCutout() {
        return this.mController.hasCutout();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IVideoController
    public void hide() {
        this.mController.hide();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public boolean isFullScreen() {
        return this.mPlayerControl.isFullScreen();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IVideoController
    public boolean isLocked() {
        return this.mController.isLocked();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public boolean isMute() {
        return this.mPlayerControl.isMute();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public boolean isPlaying() {
        return this.mPlayerControl.isPlaying();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IVideoController
    public boolean isShowing() {
        return this.mController.isShowing();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public void pause() {
        this.mPlayerControl.pause();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public void replay(boolean z) {
        this.mPlayerControl.replay(z);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public void seekTo(long j) {
        this.mPlayerControl.seekTo(j);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IVideoController
    public void setLocked(boolean z) {
        this.mController.setLocked(z);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public void setMute(boolean z) {
        this.mPlayerControl.setMute(z);
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IVideoController
    public void show() {
        this.mController.show();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public void start() {
        this.mPlayerControl.start();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IVideoController
    public void startFadeOut() {
        this.mController.startFadeOut();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public void startFullScreen() {
        this.mPlayerControl.startFullScreen();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IVideoController
    public void startProgress() {
        this.mController.startProgress();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IVideoController
    public void stopFadeOut() {
        this.mController.stopFadeOut();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.MediaPlayerControl
    public void stopFullScreen() {
        this.mPlayerControl.stopFullScreen();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.base.IVideoController
    public void stopProgress() {
        this.mController.stopProgress();
    }

    public void toggleLockState() {
        setLocked(!isLocked());
    }

    public void togglePlay() {
        if (isPlaying()) {
            pause();
        } else {
            start();
        }
    }

    public void toggleShowState() {
        if (isShowing()) {
            hide();
        } else {
            show();
        }
    }
}
