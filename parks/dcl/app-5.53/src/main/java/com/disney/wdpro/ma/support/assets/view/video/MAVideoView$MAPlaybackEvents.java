package com.disney.wdpro.ma.support.assets.view.video;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MAVideoView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"com/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents", "", "<init>", "()V", "Ended", "Error", "Started", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Ended;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Error;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Started;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MAVideoView$MAPlaybackEvents {
    public /* synthetic */ MAVideoView$MAPlaybackEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MAVideoView$MAPlaybackEvents() {
    }

    /* JADX INFO: compiled from: MAVideoView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Started;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents;", "()V", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Started extends MAVideoView$MAPlaybackEvents {
        public static final Started INSTANCE = new Started();

        private Started() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MAVideoView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Ended;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents;", "()V", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Ended extends MAVideoView$MAPlaybackEvents {
        public static final Ended INSTANCE = new Ended();

        private Ended() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MAVideoView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents$Error;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAPlaybackEvents;", "exception", "Ljava/lang/Exception;", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Error extends MAVideoView$MAPlaybackEvents {
        private final Exception exception;

        public Error(Exception exc) {
            super(null);
            this.exception = exc;
        }

        public final Exception getException() {
            return this.exception;
        }
    }
}
