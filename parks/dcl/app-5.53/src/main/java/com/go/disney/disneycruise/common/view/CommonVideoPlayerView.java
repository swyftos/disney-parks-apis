package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.ui.PlayerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.utils.video.VideoPlayerImpl;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonVideoPlayerView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001;B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u0019J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0004\u001a\u00020\u0003H\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ0\u0010#\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!H\u0096\u0001¢\u0006\u0004\b#\u0010$R$\u0010%\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001e\u0010:\u001a\u0004\u0018\u0001058\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CommonVideoPlayerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "videoUrl", "", "seekTo", "Landroidx/media3/exoplayer/trackselection/DefaultTrackSelector;", "trackSelector", "Landroidx/media3/exoplayer/DefaultLoadControl;", "loadControl", "Landroidx/media3/exoplayer/DefaultRenderersFactory;", "renderersFactory", "", "initVideoPlayer", "(Ljava/lang/String;JLandroidx/media3/exoplayer/trackselection/DefaultTrackSelector;Landroidx/media3/exoplayer/DefaultLoadControl;Landroidx/media3/exoplayer/DefaultRenderersFactory;)V", "pause", "()V", "resume", "releasePlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "buildExoPlayer", "(Landroid/content/Context;)Landroidx/media3/exoplayer/ExoPlayer;", "exoPlayer", "path", "Landroidx/media3/common/Player$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setupPlayer", "(Landroidx/media3/exoplayer/ExoPlayer;JLjava/lang/String;Landroidx/media3/common/Player$Listener;)V", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "getPlayer", "()Landroidx/media3/exoplayer/ExoPlayer;", "setPlayer", "(Landroidx/media3/exoplayer/ExoPlayer;)V", "Lcom/go/disney/disneycruise/common/view/CommonVideoPlayerView$OnEvenListener;", "eventListener", "Lcom/go/disney/disneycruise/common/view/CommonVideoPlayerView$OnEvenListener;", "getEventListener", "()Lcom/go/disney/disneycruise/common/view/CommonVideoPlayerView$OnEvenListener;", "setEventListener", "(Lcom/go/disney/disneycruise/common/view/CommonVideoPlayerView$OnEvenListener;)V", "Landroidx/media3/ui/PlayerView;", "commonVideoPlayerView", "Landroidx/media3/ui/PlayerView;", "Landroidx/media3/exoplayer/ExoPlayer$Builder;", "getBuilder", "()Landroidx/media3/exoplayer/ExoPlayer$Builder;", "setBuilder", "(Landroidx/media3/exoplayer/ExoPlayer$Builder;)V", "builder", "OnEvenListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonVideoPlayerView extends ConstraintLayout {
    private final /* synthetic */ VideoPlayerImpl $$delegate_0;
    private final PlayerView commonVideoPlayerView;
    private OnEvenListener eventListener;
    private ExoPlayer player;

    /* JADX INFO: compiled from: CommonVideoPlayerView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CommonVideoPlayerView$OnEvenListener;", "", "onPlayerError", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface OnEvenListener {
        void onPlayerError();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonVideoPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public ExoPlayer buildExoPlayer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_0.buildExoPlayer(context);
    }

    public ExoPlayer.Builder getBuilder() {
        return this.$$delegate_0.getBuilder();
    }

    public void setBuilder(ExoPlayer.Builder builder) {
        this.$$delegate_0.setBuilder(builder);
    }

    public void setupPlayer(ExoPlayer exoPlayer, long seekTo, String path, Player.Listener listener) {
        Intrinsics.checkNotNullParameter(exoPlayer, "exoPlayer");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.$$delegate_0.setupPlayer(exoPlayer, seekTo, path, listener);
    }

    public /* synthetic */ CommonVideoPlayerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CommonVideoPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0 = new VideoPlayerImpl();
        LayoutInflater.from(context).inflate(R$layout.view_common_video_player, (ViewGroup) this, true);
        this.commonVideoPlayerView = findViewById(R$id.commonVideoPlayerView);
    }

    public final ExoPlayer getPlayer() {
        return this.player;
    }

    public final void setPlayer(ExoPlayer exoPlayer) {
        this.player = exoPlayer;
    }

    public final OnEvenListener getEventListener() {
        return this.eventListener;
    }

    public final void setEventListener(OnEvenListener onEvenListener) {
        this.eventListener = onEvenListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initVideoPlayer$default(CommonVideoPlayerView commonVideoPlayerView, String str, long j, DefaultTrackSelector defaultTrackSelector, DefaultLoadControl defaultLoadControl, DefaultRenderersFactory defaultRenderersFactory, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            defaultTrackSelector = new DefaultTrackSelector(commonVideoPlayerView.getContext());
        }
        DefaultTrackSelector defaultTrackSelector2 = defaultTrackSelector;
        if ((i & 8) != 0) {
            defaultLoadControl = new DefaultLoadControl();
        }
        DefaultLoadControl defaultLoadControl2 = defaultLoadControl;
        if ((i & 16) != 0) {
            defaultRenderersFactory = new DefaultRenderersFactory(commonVideoPlayerView.getContext());
        }
        commonVideoPlayerView.initVideoPlayer(str, j2, defaultTrackSelector2, defaultLoadControl2, defaultRenderersFactory);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initVideoPlayer(String videoUrl, long seekTo, DefaultTrackSelector trackSelector, DefaultLoadControl loadControl, DefaultRenderersFactory renderersFactory) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(trackSelector, "trackSelector");
        Intrinsics.checkNotNullParameter(loadControl, "loadControl");
        Intrinsics.checkNotNullParameter(renderersFactory, "renderersFactory");
        setBuilder(new ExoPlayer.Builder(getContext(), renderersFactory));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ExoPlayer exoPlayerBuildExoPlayer = buildExoPlayer(context);
        this.player = exoPlayerBuildExoPlayer;
        this.commonVideoPlayerView.setPlayer(exoPlayerBuildExoPlayer);
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            setupPlayer(exoPlayer, seekTo, videoUrl, new Player.Listener() { // from class: com.go.disney.disneycruise.common.view.CommonVideoPlayerView$initVideoPlayer$1$1
                public void onPlayerError(PlaybackException error) {
                    Intrinsics.checkNotNullParameter(error, AnalyticsConstants.WEB_FLOW_ERROR);
                    CommonVideoPlayerView.OnEvenListener eventListener = this.this$0.getEventListener();
                    if (eventListener != null) {
                        eventListener.onPlayerError();
                    }
                }
            });
        }
    }

    public final void pause() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
    }

    public final void resume() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        }
    }

    public final void releasePlayer() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.stop();
            exoPlayer.release();
        }
        this.commonVideoPlayerView.setPlayer((Player) null);
        this.player = null;
    }
}
