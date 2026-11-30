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
import androidx.media3.exoplayer.trackselection.n;
import androidx.media3.exoplayer.trackselection.u;
import androidx.media3.ui.PlayerView;
import androidx.media3.ui.SubtitleView;
import com.disney.wdpro.support.widget.video.VideoDisneyView;
import d90.k;
import d90.l;
import f6.l0;
import j70.d;
import j70.g;
import j70.i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import x5.d0;
import x5.e0;
import x5.f;
import x5.g0;
import x5.r;
import x5.x;
import x5.z;
import z5.t0;
import z6.l1;
import z6.w0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000Á\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0016\b\u0007\u0018\u0000 z2\u00020\u00012\u00020\u0002:\u0001HB!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ?\u0010)\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J/\u0010+\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u0010\u001aJ\u000f\u00101\u001a\u00020\u0013H\u0002¢\u0006\u0004\b1\u0010\u001aJ\u001f\u00105\u001a\u00020\u00132\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u0007H\u0014¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0013H\u0014¢\u0006\u0004\b7\u0010\u001aJ\u000f\u00108\u001a\u00020\u0013H\u0014¢\u0006\u0004\b8\u0010\u001aJ\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0013H\u0016¢\u0006\u0004\b=\u0010\u001aJ\u0017\u0010>\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u0010/J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b?\u0010/J\u000f\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0013H\u0016¢\u0006\u0004\bE\u0010\u001aJ\u000f\u0010F\u001a\u00020\u0013H\u0016¢\u0006\u0004\bF\u0010\u001aJ\u0017\u0010H\u001a\u00020\u00132\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0010H\u0016¢\u0006\u0004\bJ\u0010AJ\u000f\u0010K\u001a\u00020BH\u0016¢\u0006\u0004\bK\u0010DJ\u001f\u0010O\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020BH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0013H\u0016¢\u0006\u0004\bQ\u0010\u001aJ\u0017\u0010S\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u0007H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u0007H\u0016¢\u0006\u0004\bU\u0010TJ\u000f\u0010V\u001a\u00020\u0010H\u0016¢\u0006\u0004\bV\u0010AJ\u000f\u0010W\u001a\u00020\u0010H\u0016¢\u0006\u0004\bW\u0010AR$\u0010Y\u001a\u0004\u0018\u00010X8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010e\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010g\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010i\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010hR\u0014\u0010j\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010kR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010kR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010w\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010y¨\u0006{"}, d2 = {"Lcom/disney/wdpro/support/widget/video/VideoDisneyView;", "Landroid/widget/FrameLayout;", "Ld90/l;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "videoUrl", "Lcom/disney/wdpro/support/widget/video/a;", "repeatMode", "", "videoMuted", "keepContentOnPlayerReset", "", "w", "(Ljava/lang/String;Lcom/disney/wdpro/support/widget/video/a;ZZ)V", "com/disney/wdpro/support/widget/video/VideoDisneyView$c", "x", "()Lcom/disney/wdpro/support/widget/video/VideoDisneyView$c;", "y", "()V", "Landroid/net/Uri;", "uri", "Lz6/d0;", "s", "(Landroid/net/Uri;)Lz6/d0;", "Lx5/e0;", "group", "rendererIndex", "show", "Landroidx/media3/exoplayer/trackselection/u$a;", "mappedTrackInfo", "groupIndex", "Lz6/l1;", "trackGroups", "z", "(Lx5/e0;IZLandroidx/media3/exoplayer/trackselection/u$a;ILz6/l1;)V", "u", "(Lx5/e0;Landroidx/media3/exoplayer/trackselection/u$a;II)Z", "muted", "A", "(Z)V", "v", "t", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "onAttachedToWindow", "onDetachedFromWindow", "Ld90/a;", "config", "k", "(Ld90/a;)V", "release", "b", "c", "l", "()Z", "", "getVideoDuration", "()J", "play", "pause", "time", "a", "(J)V", "e", "getCurrentVideoPosition", "Ljava/lang/Runnable;", "updateProgressAction", "preferredUpdateDelay", "j", "(Ljava/lang/Runnable;J)V", "f", "backgroundColor", "h", "(I)V", "i", "g", "d", "Ld90/k;", "videoMediaStreamListener", "Ld90/k;", "getVideoMediaStreamListener", "()Ld90/k;", "setVideoMediaStreamListener", "(Ld90/k;)V", "Landroidx/media3/ui/PlayerView;", "videoView", "Landroidx/media3/ui/PlayerView;", "Landroid/widget/TextView;", "muteToggleView", "Landroid/widget/TextView;", "placeholderView", "Landroid/view/View;", "toggleIconOn", "I", "toggleIconOff", "useInnerPlaceHolder", "Z", "Landroidx/media3/exoplayer/ExoPlayer;", "simpleExoPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "videoHasStarted", "Landroidx/media3/exoplayer/trackselection/n;", "trackSelector", "Landroidx/media3/exoplayer/trackselection/n;", "Landroidx/media3/exoplayer/trackselection/n$e;", "trackSelectorParameters", "Landroidx/media3/exoplayer/trackselection/n$e;", "Landroid/os/Handler;", "progressUpdateHandler", "Landroid/os/Handler;", "Lcom/disney/wdpro/support/widget/video/a;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoDisneyView extends FrameLayout implements l {
    private boolean keepContentOnPlayerReset;
    private final TextView muteToggleView;
    private final View placeholderView;
    private Handler progressUpdateHandler;
    private a repeatMode;
    private ExoPlayer simpleExoPlayer;
    private final int toggleIconOff;
    private final int toggleIconOn;
    private n trackSelector;
    private n.e trackSelectorParameters;
    private final boolean useInnerPlaceHolder;
    private boolean videoHasStarted;
    private k videoMediaStreamListener;
    private boolean videoMuted;
    private final PlayerView videoView;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.ONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.LOOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"com/disney/wdpro/support/widget/video/VideoDisneyView$c", "Lx5/z$d;", "Lx5/x;", "error", "", "onPlayerError", "(Lx5/x;)V", "", "isLoading", "onLoadingChanged", "(Z)V", "playWhenReady", "", "playbackState", "onPlayerStateChanged", "(ZI)V", "Lx5/d0;", "timeline", "reason", "onTimelineChanged", "(Lx5/d0;I)V", "Lx5/z$e;", "oldPosition", "newPosition", "onPositionDiscontinuity", "(Lx5/z$e;Lx5/z$e;I)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements z.d {
        c() {
        }

        public void onLoadingChanged(boolean isLoading) {
            if (!isLoading) {
                VideoDisneyView.this.v();
            }
            k videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
            if (videoMediaStreamListener != null) {
                videoMediaStreamListener.onLoadingChanged(isLoading);
            }
        }

        public void onPlayerError(x error) {
            Intrinsics.checkNotNullParameter(error, "error");
            VideoDisneyView.this.v();
            k videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
            if (videoMediaStreamListener != null) {
                videoMediaStreamListener.onPlaybackError();
            }
        }

        public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
            k videoMediaStreamListener;
            if (playbackState == 1) {
                k videoMediaStreamListener2 = VideoDisneyView.this.getVideoMediaStreamListener();
                if (videoMediaStreamListener2 != null) {
                    videoMediaStreamListener2.onVideoStateIdle();
                    return;
                }
                return;
            }
            if (playbackState == 2) {
                k videoMediaStreamListener3 = VideoDisneyView.this.getVideoMediaStreamListener();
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
                k videoMediaStreamListener4 = videoDisneyView.getVideoMediaStreamListener();
                if (videoMediaStreamListener4 != null) {
                    videoMediaStreamListener4.onVideoStateReady();
                }
                if ((!videoDisneyView.videoHasStarted || currentPosition <= 0) && playWhenReady) {
                    videoDisneyView.videoHasStarted = true;
                    k videoMediaStreamListener5 = videoDisneyView.getVideoMediaStreamListener();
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
            k videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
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
                timeline.n(exoPlayer.K(), cVar);
                long j = cVar.m;
                if (j != -9223372036854775807L) {
                    long jA = f.a(j);
                    k videoMediaStreamListener = videoDisneyView.getVideoMediaStreamListener();
                    if (videoMediaStreamListener != null) {
                        videoMediaStreamListener.onTimelineChanged(jA);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoDisneyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, i.video_custom_view, this);
        PlayerView playerViewFindViewById = findViewById(g.video_view);
        Intrinsics.checkNotNullExpressionValue(playerViewFindViewById, "findViewById(...)");
        PlayerView playerView = playerViewFindViewById;
        this.videoView = playerView;
        View viewFindViewById = findViewById(g.video_sound_toggle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.muteToggleView = textView;
        View viewFindViewById2 = findViewById(g.video_loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.placeholderView = viewFindViewById2;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, j70.n.VideoDisneyView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.useInnerPlaceHolder = typedArrayObtainStyledAttributes.getBoolean(j70.n.VideoDisneyView_use_inner_loader, true);
        this.toggleIconOn = typedArrayObtainStyledAttributes.getResourceId(j70.n.VideoDisneyView_sound_toggle_icon_on, j70.l.icon_volume_control_unmute);
        this.toggleIconOff = typedArrayObtainStyledAttributes.getResourceId(j70.n.VideoDisneyView_sound_toggle_icon_off, j70.l.icon_volume_control_mute);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(j70.n.VideoDisneyView_display_sound_toggle, false);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(j70.n.VideoDisneyView_video_background, 0);
        int color = typedArrayObtainStyledAttributes.getColor(j70.n.VideoDisneyView_video_shutter_background_color, androidx.core.content.a.getColor(context, j70.c.black));
        int color2 = typedArrayObtainStyledAttributes.getColor(j70.n.VideoDisneyView_sound_toggle_icon_color, androidx.core.content.a.getColor(context, j70.c.white));
        float dimension = typedArrayObtainStyledAttributes.getDimension(j70.n.VideoDisneyView_sound_toggle_height, getResources().getDimension(d.video_toggle_sound_default_value));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(j70.n.VideoDisneyView_sound_toggle_width, getResources().getDimension(d.video_toggle_sound_default_value));
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(j70.n.VideoDisneyView_sound_toggle_font_size, getResources().getDimension(d.video_toggle_sound_font_size_default_value));
        textView.getLayoutParams().height = (int) dimension;
        textView.getLayoutParams().width = (int) dimension2;
        textView.setTextSize(dimension3);
        textView.setVisibility(z ? 0 : 8);
        textView.setTextColor(color2);
        this.videoMuted = typedArrayObtainStyledAttributes.getBoolean(j70.n.VideoDisneyView_video_muted, true);
        this.keepContentOnPlayerReset = typedArrayObtainStyledAttributes.getBoolean(j70.n.VideoDisneyView_keep_content_on_player_reset, false);
        if (resourceId != 0) {
            playerView.setBackgroundResource(resourceId);
            playerView.setClipToOutline(true);
        }
        playerView.setShutterBackgroundColor(color);
        this.repeatMode = a.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(j70.n.VideoDisneyView_video_repeat_mode, 0));
        typedArrayObtainStyledAttributes.recycle();
        textView.setOnClickListener(new View.OnClickListener() { // from class: d90.j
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

    private final z6.d0 s(Uri uri) {
        c6.n.b bVarB = new c6.n.b().g("DisneyVideoPlayer").c(8000).e(8000).b(true);
        Intrinsics.checkNotNullExpressionValue(bVarB, "setAllowCrossProtocolRedirects(...)");
        w0 w0VarJ = new w0.b(new c6.l.a(getContext(), bVarB)).j(r.b(uri));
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
    private final void w(String videoUrl, a repeatMode, boolean videoMuted, boolean keepContentOnPlayerReset) throws NoWhenBranchMatchedException {
        t();
        n.e eVarX = new n.f(getContext()).X();
        Intrinsics.checkNotNullExpressionValue(eVarX, "build(...)");
        this.trackSelectorParameters = eVarX;
        n nVar = new n(getContext(), new androidx.media3.exoplayer.trackselection.a.b());
        g0 g0Var = this.trackSelectorParameters;
        androidx.media3.exoplayer.trackselection.x xVar = null;
        if (g0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelectorParameters");
            g0Var = null;
        }
        nVar.m(g0Var);
        this.trackSelector = nVar;
        x5.c cVarA = new x5.c.d().c(1).b(3).a();
        Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
        ExoPlayer.b bVar = new ExoPlayer.b(getContext());
        androidx.media3.exoplayer.trackselection.x xVar2 = this.trackSelector;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
        } else {
            xVar = xVar2;
        }
        ExoPlayer exoPlayerL = bVar.t(xVar).q(new androidx.media3.exoplayer.d()).s(l0.d).n(cVarA, true).l();
        this.simpleExoPlayer = exoPlayerL;
        this.videoView.setPlayer(exoPlayerL);
        this.videoView.setKeepContentOnPlayerReset(keepContentOnPlayerReset);
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.e0(x());
        }
        int i = 0;
        this.videoView.setUseController(false);
        ExoPlayer exoPlayer2 = this.simpleExoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.M(true);
            exoPlayer2.d(videoMuted ? 0.0f : 1.0f);
            int i2 = b.$EnumSwitchMapping$0[repeatMode.ordinal()];
            if (i2 != 1) {
                i = 2;
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            exoPlayer2.k0(i);
            Uri uri = Uri.parse(videoUrl);
            Intrinsics.checkNotNull(uri);
            exoPlayer2.C(s(uri), true);
            exoPlayer2.f();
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
            aVarG.r0(rendererIndex).D0(rendererIndex, !show);
            if (show && mappedTrackInfo.g(rendererIndex, groupIndex, i2) == 4) {
                aVarG.E0(rendererIndex, trackGroups, new n.g(groupIndex, new int[]{i2}));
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

    @Override // d90.l
    public void a(long time) {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.seekTo(time);
        }
    }

    @Override // d90.l
    public void b(boolean muted) {
        this.videoMuted = muted;
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.d(muted ? 0.0f : 1.0f);
            A(muted);
        }
    }

    @Override // d90.l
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

    @Override // d90.l
    public boolean d() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        return exoPlayer != null && exoPlayer.i0() == 4;
    }

    @Override // d90.l
    public boolean e() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        return Intrinsics.areEqual(exoPlayer != null ? Float.valueOf(exoPlayer.b0()) : null, 0.0f);
    }

    @Override // d90.l
    public void f() {
        Handler handler = this.progressUpdateHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressUpdateHandler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
    }

    @Override // d90.l
    public boolean g() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        return exoPlayer != null && exoPlayer.isPlaying();
    }

    @Override // d90.l
    public long getCurrentVideoPosition() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            return t0.p(exoPlayer.getCurrentPosition(), 0L, getVideoDuration());
        }
        return 0L;
    }

    @Override // d90.l
    public long getVideoDuration() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            return exoPlayer.getDuration();
        }
        return 0L;
    }

    public k getVideoMediaStreamListener() {
        return this.videoMediaStreamListener;
    }

    @Override // d90.l
    public void h(int backgroundColor) {
        this.videoView.setShutterBackgroundColor(backgroundColor);
    }

    @Override // d90.l
    public void i(int backgroundColor) {
        this.videoView.setBackgroundColor(backgroundColor);
    }

    @Override // d90.l
    public void j(Runnable updateProgressAction, long preferredUpdateDelay) {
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
            if (exoPlayer.i0() == 3 && exoPlayer.r()) {
                long j = 1000;
                long jP = t0.p(exoPlayer.c().a > 0.0f ? (long) (Math.min(preferredUpdateDelay, j - (exoPlayer.getCurrentPosition() % j)) / exoPlayer.c().a) : 1000L, 200L, 1000L);
                Handler handler3 = this.progressUpdateHandler;
                if (handler3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressUpdateHandler");
                } else {
                    handler2 = handler3;
                }
                handler2.postDelayed(updateProgressAction, jP);
                return;
            }
            if (exoPlayer.i0() == 4 || exoPlayer.i0() == 1) {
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // d90.l
    public void k(d90.a config) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(config, "config");
        a repeatMode = config.getRepeatMode();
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
        a aVar = this.repeatMode;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatMode");
            aVar = null;
        }
        w(videoUrl, aVar, this.videoMuted, this.keepContentOnPlayerReset);
    }

    @Override // d90.l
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
    protected void onVisibilityChanged(View changedView, int visibility) {
        View videoSurfaceView;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (!Intrinsics.areEqual(changedView, this) || (videoSurfaceView = this.videoView.getVideoSurfaceView()) == null) {
            return;
        }
        videoSurfaceView.setVisibility(visibility);
    }

    @Override // d90.l
    public void pause() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.M(false);
        }
    }

    @Override // d90.l
    public void play() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.M(true);
        }
    }

    @Override // d90.l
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

    @Override // d90.l
    public void setVideoMediaStreamListener(k kVar) {
        this.videoMediaStreamListener = kVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoDisneyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
