package com.go.disney.disneycruise.common.utils.video;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoPlayerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/go/disney/disneycruise/common/utils/video/VideoPlayerImpl;", "", "<init>", "()V", "Landroidx/media3/datasource/DataSource$Factory;", "getDataSourceFactory", "()Landroidx/media3/datasource/DataSource$Factory;", "Landroid/net/Uri;", "uri", "Landroidx/media3/exoplayer/source/MediaSource;", "buildMediaSource", "(Landroid/net/Uri;)Landroidx/media3/exoplayer/source/MediaSource;", "Landroid/content/Context;", "context", "Landroidx/media3/exoplayer/ExoPlayer;", "buildExoPlayer", "(Landroid/content/Context;)Landroidx/media3/exoplayer/ExoPlayer;", "exoPlayer", "", "seekTo", "", "path", "Landroidx/media3/common/Player$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setupPlayer", "(Landroidx/media3/exoplayer/ExoPlayer;JLjava/lang/String;Landroidx/media3/common/Player$Listener;)V", "Landroidx/media3/exoplayer/ExoPlayer$Builder;", "builder", "Landroidx/media3/exoplayer/ExoPlayer$Builder;", "getBuilder", "()Landroidx/media3/exoplayer/ExoPlayer$Builder;", "setBuilder", "(Landroidx/media3/exoplayer/ExoPlayer$Builder;)V", "Landroidx/media3/datasource/DefaultHttpDataSource$Factory;", "httpDataSourceFactory", "Landroidx/media3/datasource/DefaultHttpDataSource$Factory;", "getHttpDataSourceFactory", "()Landroidx/media3/datasource/DefaultHttpDataSource$Factory;", "setHttpDataSourceFactory", "(Landroidx/media3/datasource/DefaultHttpDataSource$Factory;)V", "Landroidx/media3/exoplayer/source/ProgressiveMediaSource$Factory;", "progressiveMediaSource", "Landroidx/media3/exoplayer/source/ProgressiveMediaSource$Factory;", "getProgressiveMediaSource", "()Landroidx/media3/exoplayer/source/ProgressiveMediaSource$Factory;", "setProgressiveMediaSource", "(Landroidx/media3/exoplayer/source/ProgressiveMediaSource$Factory;)V", "Landroidx/media3/datasource/DefaultHttpDataSource;", "httpDefaultDataSource", "Landroidx/media3/datasource/DefaultHttpDataSource;", "getHttpDefaultDataSource", "()Landroidx/media3/datasource/DefaultHttpDataSource;", "setHttpDefaultDataSource", "(Landroidx/media3/datasource/DefaultHttpDataSource;)V", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VideoPlayerImpl {
    private ExoPlayer.Builder builder;
    private DefaultHttpDataSource httpDefaultDataSource;
    public static final int $stable = 8;
    private DefaultHttpDataSource.Factory httpDataSourceFactory = new DefaultHttpDataSource.Factory();
    private ProgressiveMediaSource.Factory progressiveMediaSource = new ProgressiveMediaSource.Factory(getDataSourceFactory());

    public VideoPlayerImpl() {
        DefaultHttpDataSource defaultHttpDataSourceCreateDataSource = this.httpDataSourceFactory.createDataSource();
        Intrinsics.checkNotNullExpressionValue(defaultHttpDataSourceCreateDataSource, "createDataSource(...)");
        this.httpDefaultDataSource = defaultHttpDataSourceCreateDataSource;
    }

    public ExoPlayer.Builder getBuilder() {
        return this.builder;
    }

    public void setBuilder(ExoPlayer.Builder builder) {
        this.builder = builder;
    }

    private final DataSource.Factory getDataSourceFactory() {
        return new DataSource.Factory() { // from class: com.go.disney.disneycruise.common.utils.video.VideoPlayerImpl$$ExternalSyntheticLambda0
            public final DataSource createDataSource() {
                return VideoPlayerImpl.getDataSourceFactory$lambda$1(this.f$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataSource getDataSourceFactory$lambda$1(VideoPlayerImpl videoPlayerImpl) {
        DefaultHttpDataSource defaultHttpDataSource = videoPlayerImpl.httpDefaultDataSource;
        defaultHttpDataSource.setRequestProperty("range", "bytes=0-1023");
        return defaultHttpDataSource;
    }

    public ExoPlayer buildExoPlayer(Context context) {
        ExoPlayer.Builder mediaSourceFactory;
        Intrinsics.checkNotNullParameter(context, "context");
        ExoPlayer.Builder builder = getBuilder();
        if (builder == null || (mediaSourceFactory = builder.setMediaSourceFactory(new DefaultMediaSourceFactory(context).setDataSourceFactory(getDataSourceFactory()))) == null) {
            return null;
        }
        return mediaSourceFactory.build();
    }

    private final MediaSource buildMediaSource(Uri uri) {
        ProgressiveMediaSource progressiveMediaSourceCreateMediaSource = this.progressiveMediaSource.createMediaSource(MediaItem.fromUri(uri));
        Intrinsics.checkNotNullExpressionValue(progressiveMediaSourceCreateMediaSource, "createMediaSource(...)");
        return progressiveMediaSourceCreateMediaSource;
    }

    public void setupPlayer(ExoPlayer exoPlayer, long seekTo, String path, Player.Listener listener) {
        Intrinsics.checkNotNullParameter(exoPlayer, "exoPlayer");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Uri uri = Uri.parse(path);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        exoPlayer.setMediaSource(buildMediaSource(uri));
        exoPlayer.addListener(listener);
        exoPlayer.setPlayWhenReady(true);
        exoPlayer.seekTo(seekTo);
    }
}
