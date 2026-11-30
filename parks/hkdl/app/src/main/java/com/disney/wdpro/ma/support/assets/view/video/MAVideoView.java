package com.disney.wdpro.ma.support.assets.view.video;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\u000b\f\rJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView;", "", "addObserver", "", "observer", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAVideoPlaybackEventsObserver;", "removeObserver", "play", "videoAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;", "stop", "MAPlaybackEvents", "MAVideoPlaybackEventsObserver", "MAUnableToPlayVideo", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public interface MAVideoView {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents;", "", "<init>", "()V", "Started", "Ended", "Error", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Ended;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Error;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Started;", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public static abstract class MAPlaybackEvents {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Ended;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents;", "<init>", "()V", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
        public static final class Ended extends MAPlaybackEvents {
            public static final Ended INSTANCE = new Ended();

            private Ended() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Error;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents;", "exception", "Ljava/lang/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
        public static final class Error extends MAPlaybackEvents {
            private final Exception exception;

            public Error(Exception exc) {
                super(null);
                this.exception = exc;
            }

            public final Exception getException() {
                return this.exception;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Started;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents;", "<init>", "()V", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
        public static final class Started extends MAPlaybackEvents {
            public static final Started INSTANCE = new Started();

            private Started() {
                super(null);
            }
        }

        public /* synthetic */ MAPlaybackEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MAPlaybackEvents() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAUnableToPlayVideo;", "Ljava/lang/Exception;", "<init>", "()V", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public static final class MAUnableToPlayVideo extends Exception {
        public MAUnableToPlayVideo() {
            super("There was an error while playing the video");
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAVideoPlaybackEventsObserver;", "", "onPlaybackEvent", "", "event", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents;", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public interface MAVideoPlaybackEventsObserver {
        void onPlaybackEvent(MAPlaybackEvents event);
    }

    void addObserver(MAVideoPlaybackEventsObserver observer);

    void play(MAAssetType.MAVideoAsset videoAsset);

    void removeObserver(MAVideoPlaybackEventsObserver observer);

    void stop();
}
