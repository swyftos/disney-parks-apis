package com.disney.wdpro.eservices_ui.resort.player;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityManager;
import android.widget.RelativeLayout;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import b7.w0;
import com.disney.wdpro.eservices_ui.commons.base.ViewModelBaseActivity;
import com.disney.wdpro.eservices_ui.commons.utils.DeepLinkUriParserUtils;
import com.disney.wdpro.eservices_ui.databinding.ActivityDtrVideoPlayerBinding;
import com.disney.wdpro.eservices_ui.databinding.DtrVideoPlayerErrorViewBinding;
import com.disney.wdpro.eservices_ui.databinding.DtrVideoPlayerResetViewBinding;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider;
import com.disney.wdpro.facility.model.CardMedia;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.facilityui.maps.provider.google.t0;
import e6.d0;
import e6.g0;
import e6.h0;
import e6.k;
import e6.m0;
import e6.r;
import e6.t;
import e6.u;
import e6.x;
import e6.y;
import e6.z;
import e7.n;
import j6.l;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l6.e;
import l6.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 Q2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002RQB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u0017\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010-H\u0014¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0005H\u0014¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0005H\u0014¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\u0005H\u0014¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0005H\u0014¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\u0005H\u0014¢\u0006\u0004\b5\u0010\u0004J\u0017\u00108\u001a\u00020\u00052\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010A\u001a\u00060@R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerActivity;", "Lcom/disney/wdpro/eservices_ui/commons/base/ViewModelBaseActivity;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel;", "<init>", "()V", "", "loadObservers", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State;", "state", "handleState", "(Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$State;)V", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;", "events", "handleEvents", "(Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel$Events;)V", "", "isEnabled", "enableOrDisableAccessibility", "(Z)V", "initPlayer", "initializePLayer", "Le6/r;", "mediaItem", "Lb7/d0;", "buildMediaSource", "(Le6/r;)Lb7/d0;", "showResetVideoText", "hideResetVideoText", "showErrorText", "hideErrorText", "checkForAccessibilityMode", "showPlaybackControls", "hidePlaybackControls", "showLoader", "hideLoader", "pausePlayer", "restorePlayer", "restartVideo", "enterFullScreenMode", "exitFullScreenMode", "injectThis", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerViewModel;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onResume", "onPause", "onStop", "onDestroy", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Le7/n;", "trackSelector", "Le7/n;", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerActivity$PlaybackStateListener;", "playBackStateListener", "Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerActivity$PlaybackStateListener;", "playWhenReady", "Z", "", "currentWindow", "I", "", "playBackPosition", "J", "", CardMedia.VIDEO_URL, "Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/databinding/ActivityDtrVideoPlayerBinding;", "binding", "Lcom/disney/wdpro/eservices_ui/databinding/ActivityDtrVideoPlayerBinding;", "Companion", "PlaybackStateListener", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDTRFullScreenPlayerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DTRFullScreenPlayerActivity.kt\ncom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,343:1\n1#2:344\n*E\n"})
public final class DTRFullScreenPlayerActivity extends ViewModelBaseActivity<DTRFullScreenPlayerViewModel> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String USER_AGENT = "DisneyVideoPlayer";

    @NotNull
    private static final String VIDEO_URL_PARAM = "video_url_param";

    @Nullable
    private ActivityDtrVideoPlayerBinding binding;
    private int currentWindow;
    private long playBackPosition;
    private PlaybackStateListener playBackStateListener;

    @Nullable
    private ExoPlayer player;
    private n trackSelector;
    private boolean playWhenReady = true;

    @NotNull
    private String videoUrl = "";

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerActivity$Companion;", "", "<init>", "()V", "VIDEO_URL_PARAM", "", "USER_AGENT", "createIntentForVideoURL", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "videoURL", "videoUri", "Landroid/net/Uri;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentForVideoURL(@NotNull Context context, @NotNull String videoURL) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(videoURL, "videoURL");
            Intent intent = new Intent(context, (Class<?>) DTRFullScreenPlayerActivity.class);
            intent.putExtra(DTRFullScreenPlayerActivity.VIDEO_URL_PARAM, videoURL);
            return intent;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentForVideoURL(@NotNull Context context, @NotNull Uri videoUri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(videoUri, "videoUri");
            Intent intent = new Intent(context, (Class<?>) DTRFullScreenPlayerActivity.class);
            intent.putExtra(DTRFullScreenPlayerActivity.VIDEO_URL_PARAM, DeepLinkUriParserUtils.getVideoURL(videoUri));
            return intent;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerActivity$PlaybackStateListener;", "Le6/z$d;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/player/DTRFullScreenPlayerActivity;)V", "", "playWhenReady", "", "playbackState", "", "onPlayerStateChanged", "(ZI)V", "Le6/x;", ResortConfigurationModel.ERROR_KEY, "onPlayerError", "(Le6/x;)V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PlaybackStateListener implements z.d {
        public PlaybackStateListener() {
        }

        public /* bridge */ /* synthetic */ void onAudioAttributesChanged(e6.c cVar) {
            super.onAudioAttributesChanged(cVar);
        }

        public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
            super.onAudioSessionIdChanged(i);
        }

        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(z.b bVar) {
            super.onAvailableCommandsChanged(bVar);
        }

        public /* bridge */ /* synthetic */ void onCues(g6.c cVar) {
            super.onCues(cVar);
        }

        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(k kVar) {
            super.onDeviceInfoChanged(kVar);
        }

        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
            super.onDeviceVolumeChanged(i, z);
        }

        public /* bridge */ /* synthetic */ void onEvents(z zVar, z.c cVar) {
            super.onEvents(zVar, cVar);
        }

        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
            super.onIsLoadingChanged(z);
        }

        public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
            super.onIsPlayingChanged(z);
        }

        @Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
            super.onLoadingChanged(z);
        }

        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
            super.onMaxSeekToPreviousPositionChanged(j);
        }

        public /* bridge */ /* synthetic */ void onMediaItemTransition(r rVar, int i) {
            super.onMediaItemTransition(rVar, i);
        }

        public /* bridge */ /* synthetic */ void onMediaMetadataChanged(t tVar) {
            super.onMediaMetadataChanged(tVar);
        }

        public /* bridge */ /* synthetic */ void onMetadata(u uVar) {
            super.onMetadata(uVar);
        }

        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            super.onPlayWhenReadyChanged(z, i);
        }

        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(y yVar) {
            super.onPlaybackParametersChanged(yVar);
        }

        public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
            super.onPlaybackStateChanged(i);
        }

        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            super.onPlaybackSuppressionReasonChanged(i);
        }

        public void onPlayerError(@NotNull x error) {
            Intrinsics.checkNotNullParameter(error, ResortConfigurationModel.ERROR_KEY);
            DTRFullScreenPlayerActivity.access$getViewModel(DTRFullScreenPlayerActivity.this).onPlayerError();
        }

        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(x xVar) {
            super.onPlayerErrorChanged(xVar);
        }

        @Deprecated(message = "Deprecated in Java")
        public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
            if (playbackState == 2) {
                DTRFullScreenPlayerActivity.access$getViewModel(DTRFullScreenPlayerActivity.this).onPlayerBuffering();
            } else if (playbackState == 3) {
                DTRFullScreenPlayerActivity.access$getViewModel(DTRFullScreenPlayerActivity.this).onPlayerReady();
            } else {
                if (playbackState != 4) {
                    return;
                }
                DTRFullScreenPlayerActivity.access$getViewModel(DTRFullScreenPlayerActivity.this).onPlayerEnded();
            }
        }

        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(t tVar) {
            super.onPlaylistMetadataChanged(tVar);
        }

        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
            super.onPositionDiscontinuity(i);
        }

        public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
            super.onRenderedFirstFrame();
        }

        public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
            super.onRepeatModeChanged(i);
        }

        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
            super.onSeekBackIncrementChanged(j);
        }

        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
            super.onSeekForwardIncrementChanged(j);
        }

        public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            super.onShuffleModeEnabledChanged(z);
        }

        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            super.onSkipSilenceEnabledChanged(z);
        }

        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
            super.onSurfaceSizeChanged(i, i2);
        }

        public /* bridge */ /* synthetic */ void onTimelineChanged(d0 d0Var, int i) {
            super.onTimelineChanged(d0Var, i);
        }

        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(g0 g0Var) {
            super.onTrackSelectionParametersChanged(g0Var);
        }

        public /* bridge */ /* synthetic */ void onTracksChanged(h0 h0Var) {
            super.onTracksChanged(h0Var);
        }

        public /* bridge */ /* synthetic */ void onVideoSizeChanged(m0 m0Var) {
            super.onVideoSizeChanged(m0Var);
        }

        public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
            super.onVolumeChanged(f);
        }

        @Deprecated
        public /* bridge */ /* synthetic */ void onCues(List list) {
            super.onCues(list);
        }

        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(z.e eVar, z.e eVar2, int i) {
            super.onPositionDiscontinuity(eVar, eVar2, i);
        }
    }

    public static final /* synthetic */ DTRFullScreenPlayerViewModel access$getViewModel(DTRFullScreenPlayerActivity dTRFullScreenPlayerActivity) {
        return (DTRFullScreenPlayerViewModel) dTRFullScreenPlayerActivity.getViewModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final b7.d0 buildMediaSource(r mediaItem) {
        l.b bVarB = new l.b().f(USER_AGENT).c(8000).e(8000).b(true);
        Intrinsics.checkNotNullExpressionValue(bVarB, "setAllowCrossProtocolRedirects(...)");
        w0 w0VarJ = new w0.b(new j6.k.a(getApplicationContext(), bVarB)).j(mediaItem);
        Intrinsics.checkNotNullExpressionValue(w0VarJ, "createMediaSource(...)");
        return w0VarJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkForAccessibilityMode() {
        Object systemService = getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        ((DTRFullScreenPlayerViewModel) getViewModel()).onAccessibilityModeEnabled(((AccessibilityManager) systemService).isEnabled());
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentForVideoURL(@NotNull Context context, @NotNull Uri uri) {
        return INSTANCE.createIntentForVideoURL(context, uri);
    }

    private final void enableOrDisableAccessibility(boolean isEnabled) {
        if (!isEnabled) {
            hidePlaybackControls();
        } else {
            showPlaybackControls();
            pausePlayer();
        }
    }

    private final void enterFullScreenMode() {
        PlayerView playerView;
        PlayerView playerView2;
        WindowInsetsController windowInsetsController;
        if (Build.VERSION.SDK_INT < 30) {
            ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
            if (activityDtrVideoPlayerBinding == null || (playerView = activityDtrVideoPlayerBinding.videoPlayerView) == null) {
                return;
            }
            playerView.setSystemUiVisibility(4871);
            return;
        }
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding2 = this.binding;
        if (activityDtrVideoPlayerBinding2 == null || (playerView2 = activityDtrVideoPlayerBinding2.videoPlayerView) == null || (windowInsetsController = playerView2.getWindowInsetsController()) == null) {
            return;
        }
        windowInsetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
        windowInsetsController.setSystemBarsBehavior(2);
    }

    private final void exitFullScreenMode() {
        PlayerView playerView;
        PlayerView playerView2;
        WindowInsetsController windowInsetsController;
        if (Build.VERSION.SDK_INT < 30) {
            ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
            if (activityDtrVideoPlayerBinding == null || (playerView = activityDtrVideoPlayerBinding.videoPlayerView) == null) {
                return;
            }
            playerView.setSystemUiVisibility(0);
            return;
        }
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding2 = this.binding;
        if (activityDtrVideoPlayerBinding2 == null || (playerView2 = activityDtrVideoPlayerBinding2.videoPlayerView) == null || (windowInsetsController = playerView2.getWindowInsetsController()) == null) {
            return;
        }
        windowInsetsController.show(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
    }

    private final void handleEvents(DTRFullScreenPlayerViewModel.Events events) {
        if (events instanceof DTRFullScreenPlayerViewModel.Events.OnRestartVideo) {
            restartVideo();
            return;
        }
        if (events instanceof DTRFullScreenPlayerViewModel.Events.OnPlayerBuffering) {
            hideErrorText();
            hideResetVideoText();
            showLoader();
            return;
        }
        if (events instanceof DTRFullScreenPlayerViewModel.Events.OnPlayerReady) {
            hideLoader();
            return;
        }
        if (events instanceof DTRFullScreenPlayerViewModel.Events.OnPlayerEnded) {
            showResetVideoText();
            return;
        }
        if (events instanceof DTRFullScreenPlayerViewModel.Events.OnPlayerError) {
            showErrorText();
            return;
        }
        if (events instanceof DTRFullScreenPlayerViewModel.Events.OnAccessibilityEnabled) {
            enableOrDisableAccessibility(((DTRFullScreenPlayerViewModel.Events.OnAccessibilityEnabled) events).getIsEnabled());
        } else if (events instanceof DTRFullScreenPlayerViewModel.Events.OnEnterFullScreenMode) {
            enterFullScreenMode();
        } else if (events instanceof DTRFullScreenPlayerViewModel.Events.OnExitFullScreenMode) {
            exitFullScreenMode();
        }
    }

    private final void handleState(DTRFullScreenPlayerViewModel.State state) {
        if (state instanceof DTRFullScreenPlayerViewModel.State.OnStart) {
            initPlayer();
            return;
        }
        if (state instanceof DTRFullScreenPlayerViewModel.State.OnResume) {
            restorePlayer();
            checkForAccessibilityMode();
        } else if (state instanceof DTRFullScreenPlayerViewModel.State.OnPause) {
            pausePlayer();
        }
    }

    private final void hideErrorText() {
        DtrVideoPlayerErrorViewBinding dtrVideoPlayerErrorViewBinding;
        RelativeLayout root;
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
        if (activityDtrVideoPlayerBinding == null || (dtrVideoPlayerErrorViewBinding = activityDtrVideoPlayerBinding.errorView) == null || (root = dtrVideoPlayerErrorViewBinding.getRoot()) == null) {
            return;
        }
        root.setVisibility(8);
    }

    private final void hideLoader() {
        View view;
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
        if (activityDtrVideoPlayerBinding == null || (view = activityDtrVideoPlayerBinding.loadingIndicator) == null) {
            return;
        }
        view.setVisibility(8);
    }

    private final void hidePlaybackControls() {
        PlayerView playerView;
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
        if (activityDtrVideoPlayerBinding == null || (playerView = activityDtrVideoPlayerBinding.videoPlayerView) == null) {
            return;
        }
        playerView.setControllerHideOnTouch(true);
        playerView.setControllerShowTimeoutMs(t0.LOCATION_UPDATE_INTERVAL);
    }

    private final void hideResetVideoText() {
        DtrVideoPlayerResetViewBinding dtrVideoPlayerResetViewBinding;
        RelativeLayout root;
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
        if (activityDtrVideoPlayerBinding == null || (dtrVideoPlayerResetViewBinding = activityDtrVideoPlayerBinding.resetView) == null || (root = dtrVideoPlayerResetViewBinding.getRoot()) == null) {
            return;
        }
        root.setVisibility(8);
    }

    private final void initPlayer() {
        if (this.player == null) {
            initializePLayer();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initializePLayer() {
        PlayerView playerView;
        this.trackSelector = new n(getApplicationContext(), new e7.a.b());
        e6.c cVarA = new e6.c.d().c(1).b(3).a();
        Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
        ExoPlayer.b bVar = new ExoPlayer.b(getApplicationContext(), new e(getApplicationContext()));
        e7.x xVar = this.trackSelector;
        PlaybackStateListener playbackStateListener = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackSelector");
            xVar = null;
        }
        ExoPlayer exoPlayerJ = bVar.o(xVar).l(new androidx.media3.exoplayer.d()).n(f0.c).k(cVarA, true).j();
        this.player = exoPlayerJ;
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
        if (activityDtrVideoPlayerBinding != null && (playerView = activityDtrVideoPlayerBinding.videoPlayerView) != null) {
            playerView.setPlayer(exoPlayerJ);
        }
        r rVarB = r.b(Uri.parse(this.videoUrl));
        Intrinsics.checkNotNullExpressionValue(rVarB, "fromUri(...)");
        b7.d0 d0VarBuildMediaSource = buildMediaSource(rVarB);
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(this.playWhenReady);
            exoPlayer.seekTo(this.currentWindow, this.playBackPosition);
            PlaybackStateListener playbackStateListener2 = this.playBackStateListener;
            if (playbackStateListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playBackStateListener");
            } else {
                playbackStateListener = playbackStateListener2;
            }
            exoPlayer.i(playbackStateListener);
            exoPlayer.g(d0VarBuildMediaSource);
            exoPlayer.prepare();
        }
    }

    private final void loadObservers() {
        ((DTRFullScreenPlayerViewModel) getViewModel()).getPlayerStatesLiveData().removeObservers(this);
        ((DTRFullScreenPlayerViewModel) getViewModel()).getPlayerStatesLiveData().observe(this, new DTRFullScreenPlayerActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.player.c
            public final Object invoke(Object obj) {
                return DTRFullScreenPlayerActivity.loadObservers$lambda$0(this.a, (DTRFullScreenPlayerViewModel.State) obj);
            }
        }));
        ((DTRFullScreenPlayerViewModel) getViewModel()).getPlayerEventsLiveData().removeObservers(this);
        ((DTRFullScreenPlayerViewModel) getViewModel()).getPlayerEventsLiveData().observe(this, new DTRFullScreenPlayerActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.player.d
            public final Object invoke(Object obj) {
                return DTRFullScreenPlayerActivity.loadObservers$lambda$1(this.a, (DTRFullScreenPlayerViewModel.Events) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$0(DTRFullScreenPlayerActivity dTRFullScreenPlayerActivity, DTRFullScreenPlayerViewModel.State state) {
        Intrinsics.checkNotNullParameter(state, "it");
        dTRFullScreenPlayerActivity.handleState(state);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$1(DTRFullScreenPlayerActivity dTRFullScreenPlayerActivity, DTRFullScreenPlayerViewModel.Events events) {
        Intrinsics.checkNotNullParameter(events, "it");
        dTRFullScreenPlayerActivity.handleEvents(events);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(DTRFullScreenPlayerActivity dTRFullScreenPlayerActivity, View view) {
        ((DTRFullScreenPlayerViewModel) dTRFullScreenPlayerActivity.getViewModel()).onResetVideoButtonPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(DTRFullScreenPlayerActivity dTRFullScreenPlayerActivity, View view) {
        ((DTRFullScreenPlayerViewModel) dTRFullScreenPlayerActivity.getViewModel()).onTryAgainButtonPressed();
    }

    private final void pausePlayer() {
        this.playWhenReady = false;
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
        ExoPlayer exoPlayer2 = this.player;
        this.playBackPosition = exoPlayer2 != null ? exoPlayer2.getCurrentPosition() : 0L;
    }

    private final void restartVideo() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.seekTo(0L);
        }
        this.playWhenReady = true;
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.setPlayWhenReady(true);
        }
        ExoPlayer exoPlayer3 = this.player;
        if (exoPlayer3 != null) {
            exoPlayer3.prepare();
        }
    }

    private final void restorePlayer() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.seekTo(this.playBackPosition);
        }
        this.playWhenReady = true;
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.setPlayWhenReady(true);
        }
    }

    private final void showErrorText() {
        DtrVideoPlayerErrorViewBinding dtrVideoPlayerErrorViewBinding;
        RelativeLayout root;
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
        if (activityDtrVideoPlayerBinding == null || (dtrVideoPlayerErrorViewBinding = activityDtrVideoPlayerBinding.errorView) == null || (root = dtrVideoPlayerErrorViewBinding.getRoot()) == null) {
            return;
        }
        root.setVisibility(0);
    }

    private final void showLoader() {
        View view;
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
        if (activityDtrVideoPlayerBinding == null || (view = activityDtrVideoPlayerBinding.loadingIndicator) == null) {
            return;
        }
        view.setVisibility(0);
    }

    private final void showPlaybackControls() {
        PlayerView playerView;
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
        if (activityDtrVideoPlayerBinding == null || (playerView = activityDtrVideoPlayerBinding.videoPlayerView) == null) {
            return;
        }
        playerView.setControllerHideOnTouch(false);
        playerView.setControllerShowTimeoutMs(0);
    }

    private final void showResetVideoText() {
        DtrVideoPlayerResetViewBinding dtrVideoPlayerResetViewBinding;
        RelativeLayout root;
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
        if (activityDtrVideoPlayerBinding == null || (dtrVideoPlayerResetViewBinding = activityDtrVideoPlayerBinding.resetView) == null || (root = dtrVideoPlayerResetViewBinding.getRoot()) == null) {
            return;
        }
        root.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectThis() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider");
        ((ResortUIComponentProvider) application).getResortUiComponent().inject(this);
    }

    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super/*androidx.appcompat.app.d*/.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        if (i == 2) {
            ((DTRFullScreenPlayerViewModel) getViewModel()).onLandscapeModeEntered();
        } else if (i == 1) {
            ((DTRFullScreenPlayerViewModel) getViewModel()).onPortraitModeEntered();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        DtrVideoPlayerResetViewBinding dtrVideoPlayerResetViewBinding;
        RelativeLayout relativeLayout;
        DtrVideoPlayerErrorViewBinding dtrVideoPlayerErrorViewBinding;
        RelativeLayout relativeLayout2;
        super.onCreate(savedInstanceState);
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBindingInflate = ActivityDtrVideoPlayerBinding.inflate(getLayoutInflater());
        this.binding = activityDtrVideoPlayerBindingInflate;
        setContentView(activityDtrVideoPlayerBindingInflate != null ? activityDtrVideoPlayerBindingInflate.getRoot() : null);
        String stringExtra = getIntent().getStringExtra(VIDEO_URL_PARAM);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.videoUrl = stringExtra;
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding = this.binding;
        if (activityDtrVideoPlayerBinding != null && (dtrVideoPlayerErrorViewBinding = activityDtrVideoPlayerBinding.errorView) != null && (relativeLayout2 = dtrVideoPlayerErrorViewBinding.errorView) != null) {
            relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.player.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DTRFullScreenPlayerActivity.onCreate$lambda$0(this.a, view);
                }
            });
        }
        ActivityDtrVideoPlayerBinding activityDtrVideoPlayerBinding2 = this.binding;
        if (activityDtrVideoPlayerBinding2 != null && (dtrVideoPlayerResetViewBinding = activityDtrVideoPlayerBinding2.resetView) != null && (relativeLayout = dtrVideoPlayerResetViewBinding.resetViewContainer) != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.player.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DTRFullScreenPlayerActivity.onCreate$lambda$1(this.a, view);
                }
            });
        }
        this.playBackStateListener = new PlaybackStateListener();
        loadObservers();
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        this.binding = null;
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        ((DTRFullScreenPlayerViewModel) getViewModel()).onPause();
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        ((DTRFullScreenPlayerViewModel) getViewModel()).onResume();
    }

    protected void onStart() {
        super/*com.disney.wdpro.commons.d*/.onStart();
        initPlayer();
    }

    protected void onStop() {
        super/*com.disney.wdpro.commons.d*/.onStop();
        ((DTRFullScreenPlayerViewModel) getViewModel()).onStop();
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentForVideoURL(@NotNull Context context, @NotNull String str) {
        return INSTANCE.createIntentForVideoURL(context, str);
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public DTRFullScreenPlayerViewModel m350getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (DTRFullScreenPlayerViewModel) v1.f(this, factory).a(DTRFullScreenPlayerViewModel.class);
    }
}
