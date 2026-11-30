package com.disney.wdpro.support.widget.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import androidx.media3.ui.SubtitleView;
import b7.l1;
import b7.w0;
import e6.d0;
import e6.e0;
import e6.g0;
import e6.r;
import e6.x;
import e6.z;
import e7.n;
import e7.u;
import h6.q0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import l6.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000Á\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0016\b\u0007\u0018\u0000 z2\u00020\u00012\u00020\u0002:\u0001HB!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ?\u0010)\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J/\u0010+\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u0010\u001aJ\u000f\u00101\u001a\u00020\u0013H\u0002¢\u0006\u0004\b1\u0010\u001aJ\u001f\u00105\u001a\u00020\u00132\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u0007H\u0014¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0013H\u0014¢\u0006\u0004\b7\u0010\u001aJ\u000f\u00108\u001a\u00020\u0013H\u0014¢\u0006\u0004\b8\u0010\u001aJ\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0013H\u0016¢\u0006\u0004\b=\u0010\u001aJ\u0017\u0010>\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u0010/J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b?\u0010/J\u000f\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0013H\u0016¢\u0006\u0004\bE\u0010\u001aJ\u000f\u0010F\u001a\u00020\u0013H\u0016¢\u0006\u0004\bF\u0010\u001aJ\u0017\u0010H\u001a\u00020\u00132\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0010H\u0016¢\u0006\u0004\bJ\u0010AJ\u000f\u0010K\u001a\u00020BH\u0016¢\u0006\u0004\bK\u0010DJ\u001f\u0010O\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020BH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0013H\u0016¢\u0006\u0004\bQ\u0010\u001aJ\u0017\u0010S\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u0007H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u0007H\u0016¢\u0006\u0004\bU\u0010TJ\u000f\u0010V\u001a\u00020\u0010H\u0016¢\u0006\u0004\bV\u0010AJ\u000f\u0010W\u001a\u00020\u0010H\u0016¢\u0006\u0004\bW\u0010AR$\u0010Y\u001a\u0004\u0018\u00010X8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010e\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010g\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010i\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010hR\u0014\u0010j\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010kR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010kR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010w\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010y¨\u0006{"}, d2 = {"Lcom/disney/wdpro/support/widget/video/VideoDisneyView;", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/support/widget/video/m;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "videoUrl", "Lcom/disney/wdpro/support/widget/video/d;", "repeatMode", "", "videoMuted", "keepContentOnPlayerReset", "", "w", "(Ljava/lang/String;Lcom/disney/wdpro/support/widget/video/d;ZZ)V", "com/disney/wdpro/support/widget/video/VideoDisneyView$c", "x", "()Lcom/disney/wdpro/support/widget/video/VideoDisneyView$c;", "y", "()V", "Landroid/net/Uri;", "uri", "Lb7/d0;", "s", "(Landroid/net/Uri;)Lb7/d0;", "Le6/e0;", "group", "rendererIndex", "show", "Le7/u$a;", "mappedTrackInfo", "groupIndex", "Lb7/l1;", "trackGroups", "z", "(Le6/e0;IZLe7/u$a;ILb7/l1;)V", "u", "(Le6/e0;Le7/u$a;II)Z", "muted", "A", "(Z)V", "v", "t", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "onAttachedToWindow", "onDetachedFromWindow", "Lcom/disney/wdpro/support/widget/video/a;", "config", "j", "(Lcom/disney/wdpro/support/widget/video/a;)V", "release", "b", "c", "l", "()Z", "", "getVideoDuration", "()J", "play", "pause", "time", "a", "(J)V", "e", "getCurrentVideoPosition", "Ljava/lang/Runnable;", "updateProgressAction", "preferredUpdateDelay", "k", "(Ljava/lang/Runnable;J)V", "f", "backgroundColor", "h", "(I)V", "i", "g", "d", "Lcom/disney/wdpro/support/widget/video/l;", "videoMediaStreamListener", "Lcom/disney/wdpro/support/widget/video/l;", "getVideoMediaStreamListener", "()Lcom/disney/wdpro/support/widget/video/l;", "setVideoMediaStreamListener", "(Lcom/disney/wdpro/support/widget/video/l;)V", "Landroidx/media3/ui/PlayerView;", "videoView", "Landroidx/media3/ui/PlayerView;", "Landroid/widget/TextView;", "muteToggleView", "Landroid/widget/TextView;", "placeholderView", "Landroid/view/View;", "toggleIconOn", "I", "toggleIconOff", "useInnerPlaceHolder", "Z", "Landroidx/media3/exoplayer/ExoPlayer;", "simpleExoPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "videoHasStarted", "Le7/n;", "trackSelector", "Le7/n;", "Le7/n$e;", "trackSelectorParameters", "Le7/n$e;", "Landroid/os/Handler;", "progressUpdateHandler", "Landroid/os/Handler;", "Lcom/disney/wdpro/support/widget/video/d;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoDisneyView extends FrameLayout implements m {
    private static final long MAX_PROGRESS_UPDATE_INTERVAL_MS = 1000;
    private static final long MIN_PROGRESS_UPDATE_INTERVAL_MS = 200;
    private static final float MUTE_VOLUME = 0.0f;
    private static final float SUBTITLE_FONT_SIZE = 16.0f;
    private static final float UNMUTE_VOLUME = 1.0f;

    @NotNull
    private static final String USER_AGENT = "DisneyVideoPlayer";
    private static final long VIDEO_START_IN_MS = 0;
    private boolean keepContentOnPlayerReset;

    @NotNull
    private final TextView muteToggleView;

    @NotNull
    private final View placeholderView;
    private Handler progressUpdateHandler;
    private d repeatMode;

    @Nullable
    private ExoPlayer simpleExoPlayer;
    private final int toggleIconOff;
    private final int toggleIconOn;
    private n trackSelector;
    private n.e trackSelectorParameters;
    private final boolean useInnerPlaceHolder;
    private boolean videoHasStarted;

    @Nullable
    private l videoMediaStreamListener;
    private boolean videoMuted;

    @NotNull
    private final PlayerView videoView;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.ONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.LOOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"com/disney/wdpro/support/widget/video/VideoDisneyView$c", "Le6/z$d;", "Le6/x;", "error", "", "onPlayerError", "(Le6/x;)V", "", "isLoading", "onLoadingChanged", "(Z)V", "playWhenReady", "", "playbackState", "onPlayerStateChanged", "(ZI)V", "Le6/d0;", "timeline", "reason", "onTimelineChanged", "(Le6/d0;I)V", "Le6/z$e;", "oldPosition", "newPosition", "onPositionDiscontinuity", "(Le6/z$e;Le6/z$e;I)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements z.d {
        c() {
        }

        public void onLoadingChanged(boolean isLoading) {
            if (!isLoading) {
                VideoDisneyView.this.v();
            }
            l videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
            if (videoMediaStreamListener != null) {
                videoMediaStreamListener.onLoadingChanged(isLoading);
            }
        }

        public void onPlayerError(x error) {
            Intrinsics.checkNotNullParameter(error, "error");
            VideoDisneyView.this.v();
            l videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
            if (videoMediaStreamListener != null) {
                videoMediaStreamListener.onPlaybackError();
            }
        }

        public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
            l videoMediaStreamListener;
            if (playbackState == 1) {
                l videoMediaStreamListener2 = VideoDisneyView.this.getVideoMediaStreamListener();
                if (videoMediaStreamListener2 != null) {
                    videoMediaStreamListener2.onVideoStateIdle();
                    return;
                }
                return;
            }
            if (playbackState == 2) {
                l videoMediaStreamListener3 = VideoDisneyView.this.getVideoMediaStreamListener();
                if (videoMediaStreamListener3 != null) {
                    videoMediaStreamListener3.onVideoStateBuffering();
                    return;
                }
                return;
            }
            if (playbackState != 3) {
                if (playbackState == 4 && (videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener()) != null) {
                    videoMediaStreamListener.onVideoStateEnded();
                    return;
                }
                return;
            }
            VideoDisneyView.this.v();
            ExoPlayer exoPlayer = VideoDisneyView.this.simpleExoPlayer;
            if (exoPlayer != null) {
                VideoDisneyView videoDisneyView = VideoDisneyView.this;
                long currentPosition = exoPlayer.getCurrentPosition();
                l videoMediaStreamListener4 = videoDisneyView.getVideoMediaStreamListener();
                if (videoMediaStreamListener4 != null) {
                    videoMediaStreamListener4.onVideoStateReady();
                }
                if ((!videoDisneyView.videoHasStarted || currentPosition <= 0) && playWhenReady) {
                    videoDisneyView.videoHasStarted = true;
                    l videoMediaStreamListener5 = videoDisneyView.getVideoMediaStreamListener();
                    if (videoMediaStreamListener5 != null) {
                        videoMediaStreamListener5.onVideoStateStarted();
                    }
                }
            }
        }

        public void onPositionDiscontinuity(z.e oldPosition, z.e newPosition, int reason) {
            Intrinsics.checkNotNullParameter(oldPosition, "oldPosition");
            Intrinsics.checkNotNullParameter(newPosition, "newPosition");
            super.onPositionDiscontinuity(oldPosition, newPosition, reason);
            l videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
            if (videoMediaStreamListener != null) {
                videoMediaStreamListener.onSeekProcessed();
            }
        }

        public void onTimelineChanged(d0 timeline, int reason) {
            Intrinsics.checkNotNullParameter(timeline, "timeline");
            VideoDisneyView videoDisneyView = VideoDisneyView.this;
            ExoPlayer exoPlayer = videoDisneyView.simpleExoPlayer;
            if (exoPlayer != null) {
                d0.c cVar = new d0.c();
                timeline.n(exoPlayer.getCurrentWindowIndex(), cVar);
                long j = cVar.m;
                if (j != -9223372036854775807L) {
                    long jA = e6.f.a(j);
                    l videoMediaStreamListener = videoDisneyView.getVideoMediaStreamListener();
                    if (videoMediaStreamListener != null) {
                        videoMediaStreamListener.onTimelineChanged(jA);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoDisneyView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, h80.i.video_custom_view, this);
        PlayerView playerViewFindViewById = findViewById(h80.g.video_view);
        Intrinsics.checkNotNullExpressionValue(playerViewFindViewById, "findViewById(...)");
        PlayerView playerView = playerViewFindViewById;
        this.videoView = playerView;
        View viewFindViewById = findViewById(h80.g.video_sound_toggle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.muteToggleView = textView;
        View viewFindViewById2 = findViewById(h80.g.video_loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.placeholderView = viewFindViewById2;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, h80.n.VideoDisneyView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.useInnerPlaceHolder = typedArrayObtainStyledAttributes.getBoolean(h80.n.VideoDisneyView_use_inner_loader, true);
        this.toggleIconOn = typedArrayObtainStyledAttributes.getResourceId(h80.n.VideoDisneyView_sound_toggle_icon_on, h80.l.icon_volume_control_unmute);
        this.toggleIconOff = typedArrayObtainStyledAttributes.getResourceId(h80.n.VideoDisneyView_sound_toggle_icon_off, h80.l.icon_volume_control_mute);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(h80.n.VideoDisneyView_display_sound_toggle, false);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(h80.n.VideoDisneyView_video_background, 0);
        int color = typedArrayObtainStyledAttributes.getColor(h80.n.VideoDisneyView_video_shutter_background_color, androidx.core.content.a.getColor(context, h80.c.black));
        int color2 = typedArrayObtainStyledAttributes.getColor(h80.n.VideoDisneyView_sound_toggle_icon_color, androidx.core.content.a.getColor(context, h80.c.white));
        float dimension = typedArrayObtainStyledAttributes.getDimension(h80.n.VideoDisneyView_sound_toggle_height, getResources().getDimension(h80.d.video_toggle_sound_default_value));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(h80.n.VideoDisneyView_sound_toggle_width, getResources().getDimension(h80.d.video_toggle_sound_default_value));
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(h80.n.VideoDisneyView_sound_toggle_font_size, getResources().getDimension(h80.d.video_toggle_sound_font_size_default_value));
        textView.getLayoutParams().height = (int) dimension;
        textView.getLayoutParams().width = (int) dimension2;
        textView.setTextSize(dimension3);
        textView.setVisibility(z ? 0 : 8);
        textView.setTextColor(color2);
        this.videoMuted = typedArrayObtainStyledAttributes.getBoolean(h80.n.VideoDisneyView_video_muted, true);
        this.keepContentOnPlayerReset = typedArrayObtainStyledAttributes.getBoolean(h80.n.VideoDisneyView_keep_content_on_player_reset, false);
        if (resourceId != 0) {
            playerView.setBackgroundResource(resourceId);
            playerView.setClipToOutline(true);
        }
        playerView.setShutterBackgroundColor(color);
        this.repeatMode = d.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(h80.n.VideoDisneyView_video_repeat_mode, 0));
        typedArrayObtainStyledAttributes.recycle();
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.video.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoDisneyView.n(this.a, view);
            }
        });
        this.progressUpdateHandler = new Handler();
    }

    private final void A(boolean muted) {
        if (muted) {
            this.muteToggleView.setText(this.toggleIconOn);
        } else {
            this.muteToggleView.setText(this.toggleIconOff);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(VideoDisneyView videoDisneyView, View view) {
        videoDisneyView.b(!videoDisneyView.e());
    }

    private final b7.d0 s(Uri uri) {
        j6.l.b bVarB = new j6.l.b().f(USER_AGENT).c(8000).e(8000).b(true);
        Intrinsics.checkNotNullExpressionValue(bVarB, "setAllowCrossProtocolRedirects(...)");
        w0 w0VarJ = new w0.b(new j6.k.a(getContext(), bVarB)).j(r.b(uri));
        Intrinsics.checkNotNullExpressionValue(w0VarJ, "createMediaSource(...)");
        return w0VarJ;
    }

    private final void t() {
        if (this.useInnerPlaceHolder) {
            this.placeholderView.setVisibility(0);
        }
    }

    private final boolean u(e0 group, u.a mappedTrackInfo, int rendererIndex, int groupIndex) {
        int i = group.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (mappedTrackInfo.g(rendererIndex, groupIndex, i2) == 4) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v() {
        if (this.useInnerPlaceHolder) {
            this.placeholderView.setVisibility(8);
            this.placeholderView.clearAnimation();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void w(String videoUrl, d repeatMode, boolean videoMuted, boolean keepContentOnPlayerReset) throws NoWhenBranchMatchedException {
        t();
        n.e eVarV = new n.f(getContext()).V();
        Intrinsics.checkNotNullExpressionValue(eVarV, "build(...)");
        this.trackSelectorParameters = eVarV;
        n nVar = new n(getContext(), new e7.a.b());
        g0 g0Var = this.trackSelectorParameters;
        e7.x xVar = null;
        if (g0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelectorParameters");
            g0Var = null;
        }
        nVar.m(g0Var);
        this.trackSelector = nVar;
        e6.c cVarA = new e6.c.d().c(1).b(3).a();
        Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
        ExoPlayer.b bVar = new ExoPlayer.b(getContext());
        e7.x xVar2 = this.trackSelector;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
        } else {
            xVar = xVar2;
        }
        ExoPlayer exoPlayerJ = bVar.o(xVar).l(new androidx.media3.exoplayer.d()).n(f0.d).k(cVarA, true).j();
        this.simpleExoPlayer = exoPlayerJ;
        this.videoView.setPlayer(exoPlayerJ);
        this.videoView.setKeepContentOnPlayerReset(keepContentOnPlayerReset);
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.i(x());
        }
        int i = 0;
        this.videoView.setUseController(false);
        ExoPlayer exoPlayer2 = this.simpleExoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.setPlayWhenReady(true);
            exoPlayer2.setVolume(videoMuted ? 0.0f : 1.0f);
            int i2 = b.$EnumSwitchMapping$0[repeatMode.ordinal()];
            if (i2 != 1) {
                i = 2;
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            exoPlayer2.setRepeatMode(i);
            Uri uri = Uri.parse(videoUrl);
            Intrinsics.checkNotNull(uri);
            exoPlayer2.a(s(uri), true);
            exoPlayer2.prepare();
        }
        y();
    }

    private final c x() {
        return new c();
    }

    private final void y() {
        SubtitleView subtitleView = this.videoView.getSubtitleView();
        if (subtitleView != null) {
            subtitleView.b(2, 16.0f);
        }
    }

    private final void z(e0 group, int rendererIndex, boolean show, u.a mappedTrackInfo, int groupIndex, l1 trackGroups) {
        int i = group.a;
        for (int i2 = 0; i2 < i; i2++) {
            n nVar = this.trackSelector;
            n nVar2 = null;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
                nVar = null;
            }
            n.e.a aVarG = nVar.N().g();
            Intrinsics.checkNotNullExpressionValue(aVarG, "buildUpon(...)");
            aVarG.o0(rendererIndex).y0(rendererIndex, !show);
            if (show && mappedTrackInfo.g(rendererIndex, groupIndex, i2) == 4) {
                aVarG.z0(rendererIndex, trackGroups, new n.g(groupIndex, new int[]{i2}));
            }
            n nVar3 = this.trackSelector;
            if (nVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
            } else {
                nVar2 = nVar3;
            }
            nVar2.i0(aVarG);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public void a(long time) {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.seekTo(time);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public void b(boolean muted) {
        this.videoMuted = muted;
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setVolume(muted ? 0.0f : 1.0f);
            A(muted);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public void c(boolean show) {
        u uVar = this.trackSelector;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
            uVar = null;
        }
        u.a aVarO = uVar.o();
        if (aVarO != null) {
            int iD = aVarO.d();
            int i = 0;
            while (i < iD) {
                if (aVarO.e(i) == 3) {
                    l1 l1VarF = aVarO.f(i);
                    Intrinsics.checkNotNullExpressionValue(l1VarF, "getTrackGroups(...)");
                    int i2 = l1VarF.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        e0 e0VarB = l1VarF.b(i3);
                        Intrinsics.checkNotNullExpressionValue(e0VarB, "get(...)");
                        this.z(e0VarB, i, show, aVarO, i3, l1VarF);
                    }
                }
                i++;
                this = this;
                show = show;
            }
        }
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public boolean d() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        return exoPlayer != null && exoPlayer.getPlaybackState() == 4;
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public boolean e() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        return Intrinsics.areEqual(exoPlayer != null ? Float.valueOf(exoPlayer.getVolume()) : null, 0.0f);
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public void f() {
        Handler handler = this.progressUpdateHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressUpdateHandler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public boolean g() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        return exoPlayer != null && exoPlayer.isPlaying();
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public long getCurrentVideoPosition() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            return q0.p(exoPlayer.getCurrentPosition(), 0L, getVideoDuration());
        }
        return 0L;
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public long getVideoDuration() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            return exoPlayer.getDuration();
        }
        return 0L;
    }

    @Nullable
    public l getVideoMediaStreamListener() {
        return this.videoMediaStreamListener;
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public void h(int backgroundColor) {
        this.videoView.setShutterBackgroundColor(backgroundColor);
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public void i(int backgroundColor) {
        this.videoView.setBackgroundColor(backgroundColor);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.support.widget.video.m
    public void j(@NotNull a config) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(config, "config");
        d repeatMode = config.getRepeatMode();
        if (repeatMode != null) {
            this.repeatMode = repeatMode;
        }
        Boolean muted = config.getMuted();
        if (muted != null) {
            this.videoMuted = muted.booleanValue();
        }
        Boolean keepContentOnPlayerReset = config.getKeepContentOnPlayerReset();
        if (keepContentOnPlayerReset != null) {
            this.keepContentOnPlayerReset = keepContentOnPlayerReset.booleanValue();
        }
        String videoUrl = config.getVideoUrl();
        d dVar = this.repeatMode;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatMode");
            dVar = null;
        }
        w(videoUrl, dVar, this.videoMuted, this.keepContentOnPlayerReset);
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public void k(@NotNull Runnable updateProgressAction, long preferredUpdateDelay) {
        Intrinsics.checkNotNullParameter(updateProgressAction, "updateProgressAction");
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            Handler handler = this.progressUpdateHandler;
            Handler handler2 = null;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressUpdateHandler");
                handler = null;
            }
            handler.removeCallbacksAndMessages(null);
            if (exoPlayer.getPlaybackState() == 3 && exoPlayer.getPlayWhenReady()) {
                long j = 1000;
                long jP = q0.p(exoPlayer.getPlaybackParameters().a > 0.0f ? (long) (Math.min(preferredUpdateDelay, j - (exoPlayer.getCurrentPosition() % j)) / exoPlayer.getPlaybackParameters().a) : 1000L, MIN_PROGRESS_UPDATE_INTERVAL_MS, 1000L);
                Handler handler3 = this.progressUpdateHandler;
                if (handler3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressUpdateHandler");
                } else {
                    handler2 = handler3;
                }
                handler2.postDelayed(updateProgressAction, jP);
                return;
            }
            if (exoPlayer.getPlaybackState() == 4 || exoPlayer.getPlaybackState() == 1) {
                return;
            }
            Handler handler4 = this.progressUpdateHandler;
            if (handler4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressUpdateHandler");
            } else {
                handler2 = handler4;
            }
            handler2.postDelayed(updateProgressAction, 1000L);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public boolean l() {
        u uVar = this.trackSelector;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
            uVar = null;
        }
        u.a aVarO = uVar.o();
        if (aVarO != null) {
            int iD = aVarO.d();
            for (int i = 0; i < iD; i++) {
                if (aVarO.e(i) == 3) {
                    l1 l1VarF = aVarO.f(i);
                    Intrinsics.checkNotNullExpressionValue(l1VarF, "getTrackGroups(...)");
                    if (l1VarF.a > 0) {
                        e0 e0VarB = l1VarF.b(0);
                        Intrinsics.checkNotNullExpressionValue(e0VarB, "get(...)");
                        return u(e0VarB, aVarO, i, 0);
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        View videoSurfaceView = this.videoView.getVideoSurfaceView();
        if (videoSurfaceView != null) {
            videoSurfaceView.setVisibility(getVisibility());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        View videoSurfaceView = this.videoView.getVideoSurfaceView();
        if (videoSurfaceView != null) {
            videoSurfaceView.setVisibility(8);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View changedView, int visibility) {
        View videoSurfaceView;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (!Intrinsics.areEqual(changedView, this) || (videoSurfaceView = this.videoView.getVideoSurfaceView()) == null) {
            return;
        }
        videoSurfaceView.setVisibility(visibility);
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public void pause() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public void play() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public void release() {
        Handler handler = this.progressUpdateHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressUpdateHandler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
            exoPlayer.release();
        }
        this.videoView.setPlayer((z) null);
        this.simpleExoPlayer = null;
    }

    @Override // com.disney.wdpro.support.widget.video.m
    public void setVideoMediaStreamListener(@Nullable l lVar) {
        this.videoMediaStreamListener = lVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoDisneyView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
