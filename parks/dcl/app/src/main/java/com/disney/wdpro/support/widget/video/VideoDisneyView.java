package com.disney.wdpro.support.widget.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.MappingTrackSelector;
import androidx.media3.ui.PlayerView;
import androidx.media3.ui.SubtitleView;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.R$styleable;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.twilio.voice.AudioFormat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoDisneyView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Á\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0016\b\u0007\u0018\u0000 z2\u00020\u00012\u00020\u0002:\u0001zB!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ?\u0010)\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J/\u0010+\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u0010\u001aJ\u000f\u00101\u001a\u00020\u0013H\u0002¢\u0006\u0004\b1\u0010\u001aJ\u001f\u00105\u001a\u00020\u00132\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u0007H\u0014¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0013H\u0014¢\u0006\u0004\b7\u0010\u001aJ\u000f\u00108\u001a\u00020\u0013H\u0014¢\u0006\u0004\b8\u0010\u001aJ\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0013H\u0016¢\u0006\u0004\b=\u0010\u001aJ\u0017\u0010>\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u0010/J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b?\u0010/J\u000f\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0013H\u0016¢\u0006\u0004\bE\u0010\u001aJ\u000f\u0010F\u001a\u00020\u0013H\u0016¢\u0006\u0004\bF\u0010\u001aJ\u0017\u0010H\u001a\u00020\u00132\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0010H\u0016¢\u0006\u0004\bJ\u0010AJ\u000f\u0010K\u001a\u00020BH\u0016¢\u0006\u0004\bK\u0010DJ\u001f\u0010O\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020BH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0013H\u0016¢\u0006\u0004\bQ\u0010\u001aJ\u0017\u0010S\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u0007H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u0007H\u0016¢\u0006\u0004\bU\u0010TJ\u000f\u0010V\u001a\u00020\u0010H\u0016¢\u0006\u0004\bV\u0010AJ\u000f\u0010W\u001a\u00020\u0010H\u0016¢\u0006\u0004\bW\u0010AR$\u0010Y\u001a\u0004\u0018\u00010X8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010e\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010g\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010i\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010hR\u0014\u0010j\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010kR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010kR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010w\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010y¨\u0006{"}, d2 = {"Lcom/disney/wdpro/support/widget/video/VideoDisneyView;", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamPlayable;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "videoUrl", "Lcom/disney/wdpro/support/widget/video/RepeatMode;", "repeatMode", "", "videoMuted", "keepContentOnPlayerReset", "", "initVideo", "(Ljava/lang/String;Lcom/disney/wdpro/support/widget/video/RepeatMode;ZZ)V", "com/disney/wdpro/support/widget/video/VideoDisneyView$initVideoBuildListener$1", "initVideoBuildListener", "()Lcom/disney/wdpro/support/widget/video/VideoDisneyView$initVideoBuildListener$1;", "setUpSubtitleView", "()V", "Landroid/net/Uri;", "uri", "Landroidx/media3/exoplayer/source/MediaSource;", "buildMediaSource", "(Landroid/net/Uri;)Landroidx/media3/exoplayer/source/MediaSource;", "Landroidx/media3/common/TrackGroup;", "group", "rendererIndex", "show", "Landroidx/media3/exoplayer/trackselection/MappingTrackSelector$MappedTrackInfo;", "mappedTrackInfo", "groupIndex", "Landroidx/media3/exoplayer/source/TrackGroupArray;", "trackGroups", "toggleSubtitleDisplayGroup", "(Landroidx/media3/common/TrackGroup;IZLandroidx/media3/exoplayer/trackselection/MappingTrackSelector$MappedTrackInfo;ILandroidx/media3/exoplayer/source/TrackGroupArray;)V", "hasSubtitleGroup", "(Landroidx/media3/common/TrackGroup;Landroidx/media3/exoplayer/trackselection/MappingTrackSelector$MappedTrackInfo;II)Z", "muted", "updateSoundButton", "(Z)V", "hidePlaceHolder", "displayPlaceHolder", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "onAttachedToWindow", "onDetachedFromWindow", "Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "initVideoWithConfig", "(Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig;)V", "release", "toggleSound", "toggleSubtitleDisplay", "hasSubtitle", "()Z", "", "getVideoDuration", "()J", "play", "pause", "time", "seek", "(J)V", "isVideoMuted", "getCurrentVideoPosition", "Ljava/lang/Runnable;", "updateProgressAction", "preferredUpdateDelay", "updateProgress", "(Ljava/lang/Runnable;J)V", "cancelPendingProgressUpdates", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "onVideoShutterBackgroundColor", "(I)V", "onVideoBackgroundResource", "isVideoPlaying", "isVideoEnded", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "videoMediaStreamListener", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "getVideoMediaStreamListener", "()Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "setVideoMediaStreamListener", "(Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;)V", "Landroidx/media3/ui/PlayerView;", "videoView", "Landroidx/media3/ui/PlayerView;", "Landroid/widget/TextView;", "muteToggleView", "Landroid/widget/TextView;", "placeholderView", "Landroid/view/View;", "toggleIconOn", "I", "toggleIconOff", "useInnerPlaceHolder", "Z", "Landroidx/media3/exoplayer/ExoPlayer;", "simpleExoPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "videoHasStarted", "Landroidx/media3/exoplayer/trackselection/DefaultTrackSelector;", "trackSelector", "Landroidx/media3/exoplayer/trackselection/DefaultTrackSelector;", "Landroidx/media3/exoplayer/trackselection/DefaultTrackSelector$Parameters;", "trackSelectorParameters", "Landroidx/media3/exoplayer/trackselection/DefaultTrackSelector$Parameters;", "Landroid/os/Handler;", "progressUpdateHandler", "Landroid/os/Handler;", "Lcom/disney/wdpro/support/widget/video/RepeatMode;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VideoDisneyView extends FrameLayout implements VideoMediaStreamPlayable {
    private boolean keepContentOnPlayerReset;
    private final TextView muteToggleView;
    private final View placeholderView;
    private Handler progressUpdateHandler;
    private RepeatMode repeatMode;
    private ExoPlayer simpleExoPlayer;
    private final int toggleIconOff;
    private final int toggleIconOn;
    private DefaultTrackSelector trackSelector;
    private DefaultTrackSelector.Parameters trackSelectorParameters;
    private final boolean useInnerPlaceHolder;
    private boolean videoHasStarted;
    private VideoMediaStreamListener videoMediaStreamListener;
    private boolean videoMuted;
    private final PlayerView videoView;

    /* JADX INFO: compiled from: VideoDisneyView.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RepeatMode.values().length];
            try {
                iArr[RepeatMode.ONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RepeatMode.LOOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoDisneyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R$layout.video_custom_view, this);
        View viewFindViewById = findViewById(R$id.video_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.video_view)");
        PlayerView playerView = (PlayerView) viewFindViewById;
        this.videoView = playerView;
        View viewFindViewById2 = findViewById(R$id.video_sound_toggle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.video_sound_toggle)");
        TextView textView = (TextView) viewFindViewById2;
        this.muteToggleView = textView;
        View viewFindViewById3 = findViewById(R$id.video_loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.video_loader)");
        this.placeholderView = viewFindViewById3;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.VideoDisneyView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…neyView, defStyleAttr, 0)");
        this.useInnerPlaceHolder = typedArrayObtainStyledAttributes.getBoolean(R$styleable.VideoDisneyView_use_inner_loader, true);
        this.toggleIconOn = typedArrayObtainStyledAttributes.getResourceId(R$styleable.VideoDisneyView_sound_toggle_icon_on, R$string.icon_volume_control_unmute);
        this.toggleIconOff = typedArrayObtainStyledAttributes.getResourceId(R$styleable.VideoDisneyView_sound_toggle_icon_off, R$string.icon_volume_control_mute);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.VideoDisneyView_display_sound_toggle, false);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.VideoDisneyView_video_background, 0);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.VideoDisneyView_video_shutter_background_color, ContextCompat.getColor(context, R$color.black));
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.VideoDisneyView_sound_toggle_icon_color, ContextCompat.getColor(context, R$color.white));
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.VideoDisneyView_sound_toggle_height, getResources().getDimension(R$dimen.video_toggle_sound_default_value));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.VideoDisneyView_sound_toggle_width, getResources().getDimension(R$dimen.video_toggle_sound_default_value));
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R$styleable.VideoDisneyView_sound_toggle_font_size, getResources().getDimension(R$dimen.video_toggle_sound_font_size_default_value));
        textView.getLayoutParams().height = (int) dimension;
        textView.getLayoutParams().width = (int) dimension2;
        textView.setTextSize(dimension3);
        textView.setVisibility(z ? 0 : 8);
        textView.setTextColor(color2);
        this.videoMuted = typedArrayObtainStyledAttributes.getBoolean(R$styleable.VideoDisneyView_video_muted, true);
        this.keepContentOnPlayerReset = typedArrayObtainStyledAttributes.getBoolean(R$styleable.VideoDisneyView_keep_content_on_player_reset, false);
        if (resourceId != 0) {
            playerView.setBackgroundResource(resourceId);
            playerView.setClipToOutline(true);
        }
        playerView.setShutterBackgroundColor(color);
        this.repeatMode = RepeatMode.INSTANCE.getRepeatModeById(typedArrayObtainStyledAttributes.getInt(R$styleable.VideoDisneyView_video_repeat_mode, 0));
        typedArrayObtainStyledAttributes.recycle();
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.video.VideoDisneyView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoDisneyView._init_$lambda$0(this.f$0, view);
            }
        });
        this.progressUpdateHandler = new Handler();
    }

    public VideoMediaStreamListener getVideoMediaStreamListener() {
        return this.videoMediaStreamListener;
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void setVideoMediaStreamListener(VideoMediaStreamListener videoMediaStreamListener) {
        this.videoMediaStreamListener = videoMediaStreamListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoDisneyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(VideoDisneyView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.toggleSound(!this$0.isVideoMuted());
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

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        View videoSurfaceView = this.videoView.getVideoSurfaceView();
        if (videoSurfaceView == null) {
            return;
        }
        videoSurfaceView.setVisibility(getVisibility());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        View videoSurfaceView = this.videoView.getVideoSurfaceView();
        if (videoSurfaceView != null) {
            videoSurfaceView.setVisibility(8);
        }
        super.onDetachedFromWindow();
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void initVideoWithConfig(DisneyVideoPlayerConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        RepeatMode repeatMode = config.getRepeatMode();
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
        RepeatMode repeatMode2 = this.repeatMode;
        if (repeatMode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatMode");
            repeatMode2 = null;
        }
        initVideo(videoUrl, repeatMode2, this.videoMuted, this.keepContentOnPlayerReset);
    }

    private final void initVideo(String videoUrl, RepeatMode repeatMode, boolean videoMuted, boolean keepContentOnPlayerReset) {
        displayPlaceHolder();
        DefaultTrackSelector.Parameters parametersBuild = new DefaultTrackSelector.ParametersBuilder(getContext()).build();
        Intrinsics.checkNotNullExpressionValue(parametersBuild, "ParametersBuilder(context).build()");
        this.trackSelectorParameters = parametersBuild;
        DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(getContext(), new AdaptiveTrackSelection.Factory());
        DefaultTrackSelector.Parameters parameters = this.trackSelectorParameters;
        DefaultTrackSelector defaultTrackSelector2 = null;
        if (parameters == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelectorParameters");
            parameters = null;
        }
        defaultTrackSelector.setParameters(parameters);
        this.trackSelector = defaultTrackSelector;
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "Builder().setUsage(C.USA…NTENT_TYPE_MOVIE).build()");
        ExoPlayer.Builder builder = new ExoPlayer.Builder(getContext());
        DefaultTrackSelector defaultTrackSelector3 = this.trackSelector;
        if (defaultTrackSelector3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
        } else {
            defaultTrackSelector2 = defaultTrackSelector3;
        }
        ExoPlayer exoPlayerBuild = builder.setTrackSelector(defaultTrackSelector2).setLoadControl(new DefaultLoadControl()).setSeekParameters(SeekParameters.CLOSEST_SYNC).setAudioAttributes(audioAttributesBuild, true).build();
        this.simpleExoPlayer = exoPlayerBuild;
        this.videoView.setPlayer(exoPlayerBuild);
        this.videoView.setKeepContentOnPlayerReset(keepContentOnPlayerReset);
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.addListener(initVideoBuildListener());
        }
        int i = 0;
        this.videoView.setUseController(false);
        ExoPlayer exoPlayer2 = this.simpleExoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.setPlayWhenReady(true);
            exoPlayer2.setVolume(videoMuted ? 0.0f : 1.0f);
            int i2 = WhenMappings.$EnumSwitchMapping$0[repeatMode.ordinal()];
            if (i2 != 1) {
                i = 2;
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            exoPlayer2.setRepeatMode(i);
            Uri videoUri = Uri.parse(videoUrl);
            Intrinsics.checkNotNullExpressionValue(videoUri, "videoUri");
            exoPlayer2.setMediaSource(buildMediaSource(videoUri), true);
            exoPlayer2.prepare();
        }
        setUpSubtitleView();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.support.widget.video.VideoDisneyView$initVideoBuildListener$1] */
    private final AnonymousClass1 initVideoBuildListener() {
        return new Player.Listener() { // from class: com.disney.wdpro.support.widget.video.VideoDisneyView.initVideoBuildListener.1
            @Override // androidx.media3.common.Player.Listener
            public void onPlayerError(PlaybackException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                VideoDisneyView.this.hidePlaceHolder();
                VideoMediaStreamListener videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
                if (videoMediaStreamListener != null) {
                    videoMediaStreamListener.onPlaybackError();
                }
            }

            @Override // androidx.media3.common.Player.Listener
            public void onLoadingChanged(boolean isLoading) {
                if (!isLoading) {
                    VideoDisneyView.this.hidePlaceHolder();
                }
                VideoMediaStreamListener videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
                if (videoMediaStreamListener != null) {
                    videoMediaStreamListener.onLoadingChanged(isLoading);
                }
            }

            @Override // androidx.media3.common.Player.Listener
            public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
                VideoMediaStreamListener videoMediaStreamListener;
                if (playbackState == 1) {
                    VideoMediaStreamListener videoMediaStreamListener2 = VideoDisneyView.this.getVideoMediaStreamListener();
                    if (videoMediaStreamListener2 != null) {
                        videoMediaStreamListener2.onVideoStateIdle();
                        return;
                    }
                    return;
                }
                if (playbackState == 2) {
                    VideoMediaStreamListener videoMediaStreamListener3 = VideoDisneyView.this.getVideoMediaStreamListener();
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
                VideoDisneyView.this.hidePlaceHolder();
                ExoPlayer exoPlayer = VideoDisneyView.this.simpleExoPlayer;
                if (exoPlayer != null) {
                    VideoDisneyView videoDisneyView = VideoDisneyView.this;
                    long currentPosition = exoPlayer.getCurrentPosition();
                    VideoMediaStreamListener videoMediaStreamListener4 = videoDisneyView.getVideoMediaStreamListener();
                    if (videoMediaStreamListener4 != null) {
                        videoMediaStreamListener4.onVideoStateReady();
                    }
                    if ((!videoDisneyView.videoHasStarted || currentPosition <= 0) && playWhenReady) {
                        videoDisneyView.videoHasStarted = true;
                        VideoMediaStreamListener videoMediaStreamListener5 = videoDisneyView.getVideoMediaStreamListener();
                        if (videoMediaStreamListener5 != null) {
                            videoMediaStreamListener5.onVideoStateStarted();
                        }
                    }
                }
            }

            @Override // androidx.media3.common.Player.Listener
            public void onTimelineChanged(Timeline timeline, int reason) {
                Intrinsics.checkNotNullParameter(timeline, "timeline");
                VideoDisneyView videoDisneyView = VideoDisneyView.this;
                ExoPlayer exoPlayer = videoDisneyView.simpleExoPlayer;
                if (exoPlayer != null) {
                    Timeline.Window window = new Timeline.Window();
                    timeline.getWindow(exoPlayer.getCurrentWindowIndex(), window);
                    long j = window.durationUs;
                    if (j != -9223372036854775807L) {
                        long jUsToMs = C.usToMs(j);
                        VideoMediaStreamListener videoMediaStreamListener = videoDisneyView.getVideoMediaStreamListener();
                        if (videoMediaStreamListener != null) {
                            videoMediaStreamListener.onTimelineChanged(jUsToMs);
                        }
                    }
                }
            }

            @Override // androidx.media3.common.Player.Listener
            public void onPositionDiscontinuity(Player.PositionInfo oldPosition, Player.PositionInfo newPosition, int reason) {
                Intrinsics.checkNotNullParameter(oldPosition, "oldPosition");
                Intrinsics.checkNotNullParameter(newPosition, "newPosition");
                super.onPositionDiscontinuity(oldPosition, newPosition, reason);
                VideoMediaStreamListener videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
                if (videoMediaStreamListener != null) {
                    videoMediaStreamListener.onSeekProcessed();
                }
            }
        };
    }

    private final void setUpSubtitleView() {
        SubtitleView subtitleView = this.videoView.getSubtitleView();
        if (subtitleView != null) {
            subtitleView.setFixedTextSize(2, 16.0f);
        }
    }

    private final MediaSource buildMediaSource(Uri uri) {
        DefaultHttpDataSource.Factory allowCrossProtocolRedirects = new DefaultHttpDataSource.Factory().setUserAgent("DisneyVideoPlayer").setConnectTimeoutMs(AudioFormat.AUDIO_SAMPLE_RATE_8000).setReadTimeoutMs(AudioFormat.AUDIO_SAMPLE_RATE_8000).setAllowCrossProtocolRedirects(true);
        Intrinsics.checkNotNullExpressionValue(allowCrossProtocolRedirects, "Factory()\n              …ssProtocolRedirects(true)");
        ProgressiveMediaSource progressiveMediaSourceCreateMediaSource = new ProgressiveMediaSource.Factory(new DefaultDataSource.Factory(getContext(), allowCrossProtocolRedirects)).createMediaSource(MediaItem.fromUri(uri));
        Intrinsics.checkNotNullExpressionValue(progressiveMediaSourceCreateMediaSource, "Factory(dataSourceFactor…e(MediaItem.fromUri(uri))");
        return progressiveMediaSourceCreateMediaSource;
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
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
        this.videoView.setPlayer(null);
        this.simpleExoPlayer = null;
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void toggleSound(boolean muted) {
        this.videoMuted = muted;
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setVolume(muted ? 0.0f : 1.0f);
            updateSoundButton(muted);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void toggleSubtitleDisplay(boolean show) {
        DefaultTrackSelector defaultTrackSelector = this.trackSelector;
        if (defaultTrackSelector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
            defaultTrackSelector = null;
        }
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = defaultTrackSelector.getCurrentMappedTrackInfo();
        if (currentMappedTrackInfo != null) {
            int rendererCount = currentMappedTrackInfo.getRendererCount();
            int i = 0;
            while (i < rendererCount) {
                if (currentMappedTrackInfo.getRendererType(i) == 3) {
                    TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i);
                    Intrinsics.checkNotNullExpressionValue(trackGroups, "mappedTrackInfo.getTrackGroups(rendererIndex)");
                    int i2 = trackGroups.length;
                    for (int i3 = 0; i3 < i2; i3++) {
                        TrackGroup trackGroup = trackGroups.get(i3);
                        Intrinsics.checkNotNullExpressionValue(trackGroup, "trackGroups.get(groupIndex)");
                        this.toggleSubtitleDisplayGroup(trackGroup, i, show, currentMappedTrackInfo, i3, trackGroups);
                    }
                }
                i++;
                this = this;
                show = show;
            }
        }
    }

    private final void toggleSubtitleDisplayGroup(TrackGroup group, int rendererIndex, boolean show, MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int groupIndex, TrackGroupArray trackGroups) {
        int i = group.length;
        for (int i2 = 0; i2 < i; i2++) {
            DefaultTrackSelector defaultTrackSelector = this.trackSelector;
            DefaultTrackSelector defaultTrackSelector2 = null;
            if (defaultTrackSelector == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
                defaultTrackSelector = null;
            }
            DefaultTrackSelector.Parameters.Builder builderBuildUpon = defaultTrackSelector.getParameters().buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "trackSelector.parameters.buildUpon()");
            builderBuildUpon.clearSelectionOverrides(rendererIndex).setRendererDisabled(rendererIndex, !show);
            if (show && mappedTrackInfo.getTrackSupport(rendererIndex, groupIndex, i2) == 4) {
                builderBuildUpon.setSelectionOverride(rendererIndex, trackGroups, new DefaultTrackSelector.SelectionOverride(groupIndex, i2));
            }
            DefaultTrackSelector defaultTrackSelector3 = this.trackSelector;
            if (defaultTrackSelector3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
            } else {
                defaultTrackSelector2 = defaultTrackSelector3;
            }
            defaultTrackSelector2.setParameters(builderBuildUpon);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public boolean hasSubtitle() {
        DefaultTrackSelector defaultTrackSelector = this.trackSelector;
        if (defaultTrackSelector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
            defaultTrackSelector = null;
        }
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = defaultTrackSelector.getCurrentMappedTrackInfo();
        if (currentMappedTrackInfo != null) {
            int rendererCount = currentMappedTrackInfo.getRendererCount();
            for (int i = 0; i < rendererCount; i++) {
                if (currentMappedTrackInfo.getRendererType(i) == 3) {
                    TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i);
                    Intrinsics.checkNotNullExpressionValue(trackGroups, "mappedTrackInfo.getTrackGroups(rendererIndex)");
                    if (trackGroups.length > 0) {
                        TrackGroup trackGroup = trackGroups.get(0);
                        Intrinsics.checkNotNullExpressionValue(trackGroup, "trackGroups.get(groupIndex)");
                        return hasSubtitleGroup(trackGroup, currentMappedTrackInfo, i, 0);
                    }
                }
            }
        }
        return false;
    }

    private final boolean hasSubtitleGroup(TrackGroup group, MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int rendererIndex, int groupIndex) {
        int i = group.length;
        for (int i2 = 0; i2 < i; i2++) {
            if (mappedTrackInfo.getTrackSupport(rendererIndex, groupIndex, i2) == 4) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public long getVideoDuration() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            return exoPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void play() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void pause() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void seek(long time) {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.seekTo(time);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public boolean isVideoMuted() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        return Intrinsics.areEqual(exoPlayer != null ? Float.valueOf(exoPlayer.getVolume()) : null, 0.0f);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public long getCurrentVideoPosition() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        if (exoPlayer != null) {
            return Util.constrainValue(exoPlayer.getCurrentPosition(), 0L, getVideoDuration());
        }
        return 0L;
    }

    private final void updateSoundButton(boolean muted) {
        if (muted) {
            this.muteToggleView.setText(this.toggleIconOn);
        } else {
            this.muteToggleView.setText(this.toggleIconOff);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hidePlaceHolder() {
        if (this.useInnerPlaceHolder) {
            this.placeholderView.setVisibility(8);
            this.placeholderView.clearAnimation();
        }
    }

    private final void displayPlaceHolder() {
        if (this.useInnerPlaceHolder) {
            this.placeholderView.setVisibility(0);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void updateProgress(Runnable updateProgressAction, long preferredUpdateDelay) {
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
                long jConstrainValue = Util.constrainValue(exoPlayer.getPlaybackParameters().speed > 0.0f ? (long) (Math.min(preferredUpdateDelay, j - (exoPlayer.getCurrentPosition() % j)) / exoPlayer.getPlaybackParameters().speed) : 1000L, 200L, 1000L);
                Handler handler3 = this.progressUpdateHandler;
                if (handler3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressUpdateHandler");
                } else {
                    handler2 = handler3;
                }
                handler2.postDelayed(updateProgressAction, jConstrainValue);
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

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void cancelPendingProgressUpdates() {
        Handler handler = this.progressUpdateHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressUpdateHandler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void onVideoShutterBackgroundColor(int backgroundColor) {
        this.videoView.setShutterBackgroundColor(backgroundColor);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void onVideoBackgroundResource(int backgroundColor) {
        this.videoView.setBackgroundColor(backgroundColor);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public boolean isVideoPlaying() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        return exoPlayer != null && exoPlayer.isPlaying();
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public boolean isVideoEnded() {
        ExoPlayer exoPlayer = this.simpleExoPlayer;
        return exoPlayer != null && exoPlayer.getPlaybackState() == 4;
    }
}
