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
import com.disney.wdpro.support.R;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import com.google.android.exoplayer2.util.Util;
import com.tekartik.sqflite.Constant;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoDisneyView.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001A\u0018\u0000 f2\u00020\u00012\u00020\u0002:\u0001fB\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020.H\u0002J\b\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u000201H\u0016J\b\u00103\u001a\u00020\rH\u0016J(\u00104\u001a\u00020\r2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nH\u0002J\b\u0010;\u001a\u00020.H\u0002J\u0010\u0010<\u001a\u00020.2\u0006\u0010=\u001a\u00020>H\u0016J0\u0010<\u001a\u00020.2\u0006\u0010=\u001a\u00020>2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\r2\u0006\u0010?\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\r\u0010@\u001a\u00020AH\u0002¢\u0006\u0002\u0010BJ\u0010\u0010C\u001a\u00020.2\u0006\u0010D\u001a\u00020EH\u0016J\b\u0010F\u001a\u00020\rH\u0016J\b\u0010G\u001a\u00020\rH\u0016J\b\u0010H\u001a\u00020\rH\u0016J\b\u0010I\u001a\u00020\rH\u0016J\b\u0010J\u001a\u00020.H\u0014J\b\u0010K\u001a\u00020.H\u0014J\u0010\u0010L\u001a\u00020.2\u0006\u0010M\u001a\u00020\nH\u0016J\u0010\u0010N\u001a\u00020.2\u0006\u0010M\u001a\u00020\nH\u0016J\u0018\u0010O\u001a\u00020.2\u0006\u0010P\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\nH\u0014J\b\u0010R\u001a\u00020.H\u0016J\b\u0010S\u001a\u00020.H\u0016J\b\u0010T\u001a\u00020.H\u0016J\u0010\u0010U\u001a\u00020.2\u0006\u0010V\u001a\u000201H\u0016J\u0010\u0010W\u001a\u00020.2\u0006\u0010X\u001a\u00020\nH\u0002J\b\u0010Y\u001a\u00020.H\u0002J\u0010\u0010Z\u001a\u00020.2\u0006\u0010[\u001a\u00020\rH\u0016J\u0010\u0010\\\u001a\u00020.2\u0006\u0010]\u001a\u00020\rH\u0016J8\u0010^\u001a\u00020.2\u0006\u00105\u001a\u0002062\u0006\u00109\u001a\u00020\n2\u0006\u0010]\u001a\u00020\r2\u0006\u00107\u001a\u0002082\u0006\u0010:\u001a\u00020\n2\u0006\u0010_\u001a\u00020`H\u0002J\u0018\u0010a\u001a\u00020.2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u000201H\u0016J\u0010\u0010e\u001a\u00020.2\u0006\u0010[\u001a\u00020\rH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/disney/wdpro/support/widget/video/VideoDisneyView;", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamPlayable;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "keepContentOnPlayerReset", "", "muteToggleView", "Landroid/widget/TextView;", "placeholderView", "Landroid/view/View;", "progressUpdateHandler", "Landroid/os/Handler;", "repeatMode", "Lcom/disney/wdpro/support/widget/video/RepeatMode;", "simpleExoPlayer", "Lcom/google/android/exoplayer2/SimpleExoPlayer;", "toggleIconOff", "toggleIconOn", "trackSelector", "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;", "trackSelectorParameters", "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;", "useInnerPlaceHolder", "videoHasStarted", "videoMediaStreamListener", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "getVideoMediaStreamListener", "()Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "setVideoMediaStreamListener", "(Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;)V", "videoMuted", "videoView", "Lcom/google/android/exoplayer2/ui/PlayerView;", "buildMediaSource", "Lcom/google/android/exoplayer2/source/MediaSource;", "uri", "Landroid/net/Uri;", "cancelPendingProgressUpdates", "", "displayPlaceHolder", "getCurrentVideoPosition", "", "getVideoDuration", "hasSubtitle", "hasSubtitleGroup", "group", "Lcom/google/android/exoplayer2/source/TrackGroup;", "mappedTrackInfo", "Lcom/google/android/exoplayer2/trackselection/MappingTrackSelector$MappedTrackInfo;", "rendererIndex", "groupIndex", "hidePlaceHolder", "initVideo", "videoUrl", "", "resizeMode", "initVideoBuildListener", "com/disney/wdpro/support/widget/video/VideoDisneyView$initVideoBuildListener$1", "()Lcom/disney/wdpro/support/widget/video/VideoDisneyView$initVideoBuildListener$1;", "initVideoWithConfig", "config", "Lcom/disney/wdpro/support/widget/video/DisneyVideoPlayerConfig;", "isVideoEnded", "isVideoInitialized", "isVideoMuted", "isVideoPlaying", "onAttachedToWindow", "onDetachedFromWindow", "onVideoBackgroundResource", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "onVideoShutterBackgroundColor", "onVisibilityChanged", "changedView", "visibility", "pause", "play", "release", "seek", "time", "setSubtitleViewHeight", "height", "setSubtitleViewMargin", "toggleSound", "muted", "toggleSubtitleDisplay", "show", "toggleSubtitleDisplayGroup", "trackGroups", "Lcom/google/android/exoplayer2/source/TrackGroupArray;", "updateProgress", "updateProgressAction", "Ljava/lang/Runnable;", "preferredUpdateDelay", "updateSoundButton", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VideoDisneyView extends FrameLayout implements VideoMediaStreamPlayable {
    private static final long MAX_PROGRESS_UPDATE_INTERVAL_MS = 1000;
    private static final long MIN_PROGRESS_UPDATE_INTERVAL_MS = 200;
    private static final float MUTE_VOLUME = 0.0f;
    private static final float UNMUTE_VOLUME = 1.0f;
    private static final String USER_AGENT = "DisneyVideoPlayer";
    private static final long VIDEO_START_IN_MS = 0;
    private static final int VIDEO_SUBTITLE_HEIGHT = 250;
    private static final int VIDEO_SUBTITLE_MARGIN = 50;
    public Map<Integer, View> _$_findViewCache;
    private boolean keepContentOnPlayerReset;
    private final TextView muteToggleView;
    private final View placeholderView;
    private Handler progressUpdateHandler;
    private RepeatMode repeatMode;
    private SimpleExoPlayer simpleExoPlayer;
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
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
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

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoDisneyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        View.inflate(context, R.layout.video_custom_view, this);
        View viewFindViewById = findViewById(R.id.video_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.video_view)");
        PlayerView playerView = (PlayerView) viewFindViewById;
        this.videoView = playerView;
        View viewFindViewById2 = findViewById(R.id.video_sound_toggle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.video_sound_toggle)");
        TextView textView = (TextView) viewFindViewById2;
        this.muteToggleView = textView;
        View viewFindViewById3 = findViewById(R.id.video_loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.video_loader)");
        this.placeholderView = viewFindViewById3;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.VideoDisneyView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…neyView, defStyleAttr, 0)");
        this.useInnerPlaceHolder = typedArrayObtainStyledAttributes.getBoolean(R.styleable.VideoDisneyView_use_inner_loader, true);
        this.toggleIconOn = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoDisneyView_sound_toggle_icon_on, R.string.icon_volume_control_unmute);
        this.toggleIconOff = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoDisneyView_sound_toggle_icon_off, R.string.icon_volume_control_mute);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.VideoDisneyView_display_sound_toggle, false);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.VideoDisneyView_video_background, 0);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.VideoDisneyView_video_shutter_background_color, ContextCompat.getColor(context, R.color.black));
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.VideoDisneyView_sound_toggle_icon_color, ContextCompat.getColor(context, R.color.white));
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.VideoDisneyView_sound_toggle_height, getResources().getDimension(R.dimen.video_toggle_sound_default_value));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.VideoDisneyView_sound_toggle_width, getResources().getDimension(R.dimen.video_toggle_sound_default_value));
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R.styleable.VideoDisneyView_sound_toggle_font_size, getResources().getDimension(R.dimen.video_toggle_sound_font_size_default_value));
        textView.getLayoutParams().height = (int) dimension;
        textView.getLayoutParams().width = (int) dimension2;
        textView.setTextSize(dimension3);
        textView.setVisibility(z ? 0 : 8);
        textView.setTextColor(color2);
        this.videoMuted = typedArrayObtainStyledAttributes.getBoolean(R.styleable.VideoDisneyView_video_muted, true);
        this.keepContentOnPlayerReset = typedArrayObtainStyledAttributes.getBoolean(R.styleable.VideoDisneyView_keep_content_on_player_reset, false);
        if (resourceId != 0) {
            playerView.setBackgroundResource(resourceId);
            playerView.setClipToOutline(true);
        }
        playerView.setShutterBackgroundColor(color);
        this.repeatMode = RepeatMode.INSTANCE.getRepeatModeById(typedArrayObtainStyledAttributes.getInt(R.styleable.VideoDisneyView_video_repeat_mode, 0));
        typedArrayObtainStyledAttributes.recycle();
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.video.VideoDisneyView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoDisneyView._init_$lambda$0(this.f$0, view);
            }
        });
        this.progressUpdateHandler = new Handler();
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public int calculateVideoPercentageProgress() {
        return VideoMediaStreamPlayable.DefaultImpls.calculateVideoPercentageProgress(this);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public VideoMediaStreamListener getVideoMediaStreamListener() {
        return this.videoMediaStreamListener;
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void setVideoMediaStreamListener(VideoMediaStreamListener videoMediaStreamListener) {
        this.videoMediaStreamListener = videoMediaStreamListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoDisneyView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoDisneyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(VideoDisneyView videoDisneyView, View view) {
        Intrinsics.checkNotNullParameter(videoDisneyView, "this$0");
        videoDisneyView.toggleSound(!videoDisneyView.isVideoMuted());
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void initVideo(String videoUrl) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        RepeatMode repeatMode = this.repeatMode;
        if (repeatMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatMode");
            repeatMode = null;
        }
        initVideo(videoUrl, repeatMode, this.videoMuted, 0, this.keepContentOnPlayerReset);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void initVideoWithConfig(DisneyVideoPlayerConfig config) throws NoWhenBranchMatchedException {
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
        initVideo(videoUrl, repeatMode2, this.videoMuted, config.getResizeMode(), this.keepContentOnPlayerReset);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void initVideo(String videoUrl, RepeatMode repeatMode, boolean videoMuted, int resizeMode, boolean keepContentOnPlayerReset) throws NoWhenBranchMatchedException {
        int i;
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
        SimpleExoPlayer.Builder builder = new SimpleExoPlayer.Builder(getContext(), new DefaultRenderersFactory(getContext()));
        DefaultTrackSelector defaultTrackSelector3 = this.trackSelector;
        if (defaultTrackSelector3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
        } else {
            defaultTrackSelector2 = defaultTrackSelector3;
        }
        SimpleExoPlayer simpleExoPlayerBuild = builder.setTrackSelector(defaultTrackSelector2).setLoadControl(new DefaultLoadControl()).setSeekParameters(SeekParameters.CLOSEST_SYNC).setAudioAttributes(audioAttributesBuild, true).build();
        this.simpleExoPlayer = simpleExoPlayerBuild;
        this.videoView.setPlayer(simpleExoPlayerBuild);
        this.videoView.setResizeMode(resizeMode);
        this.videoView.setKeepContentOnPlayerReset(keepContentOnPlayerReset);
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.addListener(initVideoBuildListener());
        }
        this.videoView.setUseController(false);
        SimpleExoPlayer simpleExoPlayer2 = this.simpleExoPlayer;
        if (simpleExoPlayer2 != null) {
            simpleExoPlayer2.setPlayWhenReady(true);
            simpleExoPlayer2.setVolume(videoMuted ? 0.0f : 1.0f);
            int i2 = WhenMappings.$EnumSwitchMapping$0[repeatMode.ordinal()];
            if (i2 != 1) {
                i = 2;
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = 0;
            }
            simpleExoPlayer2.setRepeatMode(i);
            Uri uri = Uri.parse(videoUrl);
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            simpleExoPlayer2.prepare(buildMediaSource(uri), true, false);
        }
        setSubtitleViewHeight(250);
        setSubtitleViewMargin();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.support.widget.video.VideoDisneyView$initVideoBuildListener$1] */
    private final AnonymousClass1 initVideoBuildListener() {
        return new Player.EventListener() { // from class: com.disney.wdpro.support.widget.video.VideoDisneyView.initVideoBuildListener.1
            public void onPlayerError(ExoPlaybackException error) {
                Intrinsics.checkNotNullParameter(error, Constant.PARAM_ERROR);
                VideoDisneyView.this.hidePlaceHolder();
                VideoMediaStreamListener videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
                if (videoMediaStreamListener != null) {
                    videoMediaStreamListener.onPlaybackError();
                }
            }

            public void onLoadingChanged(boolean isLoading) {
                if (!isLoading) {
                    VideoDisneyView.this.hidePlaceHolder();
                }
                VideoMediaStreamListener videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
                if (videoMediaStreamListener != null) {
                    videoMediaStreamListener.onLoadingChanged(isLoading);
                }
            }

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
                SimpleExoPlayer simpleExoPlayer = VideoDisneyView.this.simpleExoPlayer;
                if (simpleExoPlayer != null) {
                    VideoDisneyView videoDisneyView = VideoDisneyView.this;
                    long currentPosition = simpleExoPlayer.getCurrentPosition();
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

            public void onTimelineChanged(Timeline timeline, int reason) {
                Intrinsics.checkNotNullParameter(timeline, "timeline");
                VideoDisneyView videoDisneyView = VideoDisneyView.this;
                SimpleExoPlayer simpleExoPlayer = videoDisneyView.simpleExoPlayer;
                if (simpleExoPlayer != null) {
                    Timeline.Window window = new Timeline.Window();
                    timeline.getWindow(simpleExoPlayer.getCurrentWindowIndex(), window);
                    if (window.durationUs != C.TIME_UNSET) {
                        long jUsToMs = C.usToMs(window.durationUs);
                        VideoMediaStreamListener videoMediaStreamListener = videoDisneyView.getVideoMediaStreamListener();
                        if (videoMediaStreamListener != null) {
                            videoMediaStreamListener.onTimelineChanged(jUsToMs);
                        }
                    }
                }
            }

            public void onSeekProcessed() {
                VideoMediaStreamListener videoMediaStreamListener = VideoDisneyView.this.getVideoMediaStreamListener();
                if (videoMediaStreamListener != null) {
                    videoMediaStreamListener.onSeekProcessed();
                }
            }
        };
    }

    private final void setSubtitleViewHeight(int height) {
        SubtitleView subtitleView = this.videoView.getSubtitleView();
        if (subtitleView != null) {
            subtitleView.setPadding(0, 0, 0, height);
        }
    }

    private final void setSubtitleViewMargin() {
        int i = (int) (((double) (50 * getContext().getResources().getDisplayMetrics().density)) + 0.5d);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(i, getTop(), i, getBottom());
        SubtitleView subtitleView = this.videoView.getSubtitleView();
        if (subtitleView == null) {
            return;
        }
        subtitleView.setLayoutParams(layoutParams);
    }

    private final MediaSource buildMediaSource(Uri uri) {
        DefaultHttpDataSource.Factory allowCrossProtocolRedirects = new DefaultHttpDataSource.Factory().setUserAgent(USER_AGENT).setConnectTimeoutMs(8000).setReadTimeoutMs(8000).setAllowCrossProtocolRedirects(true);
        Intrinsics.checkNotNullExpressionValue(allowCrossProtocolRedirects, "Factory()\n              …ssProtocolRedirects(true)");
        ProgressiveMediaSource progressiveMediaSourceCreateMediaSource = new ProgressiveMediaSource.Factory(new DefaultDataSourceFactory(getContext(), allowCrossProtocolRedirects)).createMediaSource(MediaItem.fromUri(uri));
        Intrinsics.checkNotNullExpressionValue(progressiveMediaSourceCreateMediaSource, "Factory(\n               …e(MediaItem.fromUri(uri))");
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
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.stop();
            simpleExoPlayer.release();
        }
        this.videoView.setPlayer(null);
        this.simpleExoPlayer = null;
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public boolean isVideoInitialized() {
        return this.simpleExoPlayer != null;
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void toggleSound(boolean muted) {
        this.videoMuted = muted;
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setVolume(muted ? 0.0f : 1.0f);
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
            DefaultTrackSelector.ParametersBuilder parametersBuilderBuildUpon = defaultTrackSelector.getParameters().buildUpon();
            Intrinsics.checkNotNullExpressionValue(parametersBuilderBuildUpon, "trackSelector.parameters.buildUpon()");
            parametersBuilderBuildUpon.clearSelectionOverrides(rendererIndex).setRendererDisabled(rendererIndex, !show);
            if (show && mappedTrackInfo.getTrackSupport(rendererIndex, groupIndex, i2) == 4) {
                parametersBuilderBuildUpon.setSelectionOverride(rendererIndex, trackGroups, new DefaultTrackSelector.SelectionOverride(groupIndex, i2));
            }
            DefaultTrackSelector defaultTrackSelector3 = this.trackSelector;
            if (defaultTrackSelector3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
            } else {
                defaultTrackSelector2 = defaultTrackSelector3;
            }
            defaultTrackSelector2.setParameters(parametersBuilderBuildUpon);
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
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            return simpleExoPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void play() {
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setPlayWhenReady(true);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void pause() {
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setPlayWhenReady(false);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public void seek(long time) {
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.seekTo(time);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public boolean isVideoMuted() {
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        return Intrinsics.areEqual(simpleExoPlayer != null ? Float.valueOf(simpleExoPlayer.getVolume()) : null, 0.0f);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public long getCurrentVideoPosition() {
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            return Util.constrainValue(simpleExoPlayer.getCurrentPosition(), 0L, getVideoDuration());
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
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            Handler handler = this.progressUpdateHandler;
            Handler handler2 = null;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressUpdateHandler");
                handler = null;
            }
            handler.removeCallbacksAndMessages(null);
            if (simpleExoPlayer.getPlaybackState() == 3 && simpleExoPlayer.getPlayWhenReady()) {
                long j = 1000;
                long jConstrainValue = Util.constrainValue(simpleExoPlayer.getPlaybackParameters().speed > 0.0f ? (long) (Math.min(preferredUpdateDelay, j - (simpleExoPlayer.getCurrentPosition() % j)) / simpleExoPlayer.getPlaybackParameters().speed) : 1000L, MIN_PROGRESS_UPDATE_INTERVAL_MS, 1000L);
                Handler handler3 = this.progressUpdateHandler;
                if (handler3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressUpdateHandler");
                } else {
                    handler2 = handler3;
                }
                handler2.postDelayed(updateProgressAction, jConstrainValue);
                return;
            }
            if (simpleExoPlayer.getPlaybackState() == 4 || simpleExoPlayer.getPlaybackState() == 1) {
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
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        return simpleExoPlayer != null && simpleExoPlayer.isPlaying();
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable
    public boolean isVideoEnded() {
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        return simpleExoPlayer != null && simpleExoPlayer.getPlaybackState() == 4;
    }
}
