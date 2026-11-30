package com.disney.wdpro.photopasslib.ui.playback;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.media3.exoplayer.ExoPlayer;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.view.PlayerManager;
import e6.c;
import e6.g0;
import e6.m0;
import e6.r;
import e6.t;
import e6.u;
import e6.x;
import e6.y;
import e6.z;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ym0.a;
import zm0.c0;
import zm0.d0;
import zm0.h0;
import zm0.j0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001VB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bJ\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001a\u0010\bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\bJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001d\u0010\bJ\u000f\u0010 \u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001f\u0010\bJ\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\bJ\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\bJ\u000f\u0010$\u001a\u00020\u0006H\u0000¢\u0006\u0004\b#\u0010\bJ\u000f\u0010%\u001a\u00020\u0006H\u0014¢\u0006\u0004\b%\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010(R*\u0010+\u001a\u00020)2\u0006\u0010*\u001a\u00020)8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u00106\u001a\b\u0012\u0004\u0012\u000202058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020;0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u00104R\u001f\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n058\u0006¢\u0006\f\n\u0004\bD\u00107\u001a\u0004\bE\u00109R\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010HR*\u0010K\u001a\u00020J2\u0006\u0010*\u001a\u00020J8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010Q\u001a\u00020J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010L\u001a\u0004\bR\u0010N\"\u0004\bS\u0010PR*\u0010T\u001a\u00020J2\u0006\u0010*\u001a\u00020J8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010L\u001a\u0004\bT\u0010N\"\u0004\bU\u0010P¨\u0006W"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/playback/PlayerViewModel;", "Landroidx/lifecycle/r1;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "showControls", "()V", "hideControls", "", "page", "setActivePage", "(I)V", "Landroid/net/Uri;", "uri", "setMedia", "(Landroid/net/Uri;)V", "play", "pause", "stop", "replay", "", "position", "seekTo", "(J)V", "startProgressUpdates$photopass_release", "startProgressUpdates", "onUserInteractionToggle", "videoEnded$photopass_release", "videoEnded", "firstPlayback$photopass_release", "firstPlayback", "startAutoHideTimer", "cancelHideJob", "stopProgressUpdates$photopass_release", "stopProgressUpdates", "onCleared", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "Landroidx/media3/exoplayer/ExoPlayer;", "value", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "getPlayer", "()Landroidx/media3/exoplayer/ExoPlayer;", "setPlayer$photopass_release", "(Landroidx/media3/exoplayer/ExoPlayer;)V", "Lzm0/d0;", "Lcom/disney/wdpro/photopasslib/ui/playback/PlayerUiState;", "_uiState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lzm0/c0;", "Lcom/disney/wdpro/photopasslib/ui/playback/PlayerUiEvent;", "_playerEvents", "Lzm0/c0;", "Lzm0/h0;", "playerEvents", "Lzm0/h0;", "getPlayerEvents", "()Lzm0/h0;", "_activePage", "activePage", "getActivePage", "Lkotlinx/coroutines/f2;", "progressJob", "Lkotlinx/coroutines/f2;", "hideControlJob", "", "hasStartedPlayback", "Z", "getHasStartedPlayback", "()Z", "setHasStartedPlayback$photopass_release", "(Z)V", "wasPlayingBeforeRotating", "getWasPlayingBeforeRotating", "setWasPlayingBeforeRotating", "isControlVisible", "setControlVisible$photopass_release", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/disney/wdpro/photopasslib/ui/playback/PlayerViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,279:1\n230#2,5:280\n230#2,5:285\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/disney/wdpro/photopasslib/ui/playback/PlayerViewModel\n*L\n163#1:280,5\n220#1:285,5\n*E\n"})
public final class PlayerViewModel extends r1 {
    private static final long DELAY_FOR_HIDDEN_CONTROLS = 4000;
    private static final long DELAY_FOR_SHOWING_PROGRESS = 500;

    @NotNull
    private final d0<Integer> _activePage;

    @NotNull
    private final c0<PlayerUiEvent> _playerEvents;

    @NotNull
    private final d0<PlayerUiState> _uiState;

    @NotNull
    private final StateFlow<Integer> activePage;

    @NotNull
    private final Application application;
    private boolean hasStartedPlayback;

    @Nullable
    private f2 hideControlJob;
    private boolean isControlVisible;

    @NotNull
    private ExoPlayer player;

    @NotNull
    private final h0<PlayerUiEvent> playerEvents;

    @Nullable
    private f2 progressJob;

    @NotNull
    private final StateFlow<PlayerUiState> uiState;
    private boolean wasPlayingBeforeRotating;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel$hideControls$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel$hideControls$1", f = "PlayerViewModel.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00871 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00871(Continuation<? super C00871> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayerViewModel.this.new C00871(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = PlayerViewModel.this._playerEvents;
                PlayerUiEvent.HideControls hideControls = PlayerUiEvent.HideControls.INSTANCE;
                this.label = 1;
                if (c0Var.emit(hideControls, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel$showControls$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel$showControls$1", f = "PlayerViewModel.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00881 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00881(Continuation<? super C00881> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayerViewModel.this.new C00881(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = PlayerViewModel.this._playerEvents;
                PlayerUiEvent.ShowControls showControls = PlayerUiEvent.ShowControls.INSTANCE;
                this.label = 1;
                if (c0Var.emit(showControls, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel$startAutoHideTimer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel$startAutoHideTimer$1", f = "PlayerViewModel.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00891 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00891(Continuation<? super C00891> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayerViewModel.this.new C00891(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (z0.b(PlayerViewModel.DELAY_FOR_HIDDEN_CONTROLS, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PlayerViewModel.this.hideControls();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PlayerViewModel(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
        this.player = PlayerManager.INSTANCE.getPlayer(application);
        d0<PlayerUiState> d0VarA = s0.a(new PlayerUiState(0, false, false, 0L, 0, 0L, 0.0d, null, 255, null));
        this._uiState = d0VarA;
        this.uiState = k.c(d0VarA);
        c0<PlayerUiEvent> c0VarB = j0.b(0, 0, (a) null, 7, (Object) null);
        this._playerEvents = c0VarB;
        this.playerEvents = k.b(c0VarB);
        d0<Integer> d0VarA2 = s0.a(0);
        this._activePage = d0VarA2;
        this.activePage = k.c(d0VarA2);
        this.player.i(new z.d() { // from class: com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel.1
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(c cVar) {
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

            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(e6.k kVar) {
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

            public void onIsPlayingChanged(boolean isPlaying) {
                Object value;
                d0 d0Var = PlayerViewModel.this._uiState;
                do {
                    value = d0Var.getValue();
                } while (!d0Var.b(value, PlayerUiState.copy$default((PlayerUiState) value, 0, isPlaying, false, 0L, 0, 0L, 0.0d, null, 253, null)));
                if (!isPlaying) {
                    PlayerViewModel.this.stopProgressUpdates$photopass_release();
                    return;
                }
                PlayerViewModel.this.firstPlayback$photopass_release();
                PlayerViewModel.this.startProgressUpdates$photopass_release();
                PlayerViewModel.this.startAutoHideTimer();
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

            public void onPlaybackStateChanged(int playbackState) {
                Object value;
                boolean z = playbackState == 2;
                long duration = PlayerViewModel.this.getPlayer().getDuration() > 0 ? PlayerViewModel.this.getPlayer().getDuration() : ((PlayerUiState) PlayerViewModel.this._uiState.getValue()).getDuration();
                d0 d0Var = PlayerViewModel.this._uiState;
                do {
                    value = d0Var.getValue();
                } while (!d0Var.b(value, PlayerUiState.copy$default((PlayerUiState) value, playbackState, false, z, 0L, 0, duration, 0.0d, null, 218, null)));
                if (playbackState == 4 && ((PlayerUiState) PlayerViewModel.this._uiState.getValue()).getErrorMessage() == null) {
                    PlayerViewModel.this.videoEnded$photopass_release();
                }
            }

            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
                super.onPlaybackSuppressionReasonChanged(i);
            }

            public void onPlayerError(x error) {
                Object value;
                PlayerUiState playerUiState;
                String message;
                Intrinsics.checkNotNullParameter(error, "error");
                super.onPlayerError(error);
                d0 d0Var = PlayerViewModel.this._uiState;
                PlayerViewModel playerViewModel = PlayerViewModel.this;
                do {
                    value = d0Var.getValue();
                    playerUiState = (PlayerUiState) value;
                    message = error.getMessage();
                    if (message == null) {
                        message = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(playerViewModel.getApplication().getApplicationContext().getString(R.string.video_playback_generic_error));
                    }
                } while (!d0Var.b(value, PlayerUiState.copy$default(playerUiState, 4, false, false, 0L, 0, 0L, 0.0d, message, 120, null)));
            }

            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(x xVar) {
                super.onPlayerErrorChanged(xVar);
            }

            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
                super.onPlayerStateChanged(z, i);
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

            public /* bridge */ /* synthetic */ void onTimelineChanged(e6.d0 d0Var, int i) {
                super.onTimelineChanged(d0Var, i);
            }

            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(g0 g0Var) {
                super.onTrackSelectionParametersChanged(g0Var);
            }

            public /* bridge */ /* synthetic */ void onTracksChanged(e6.h0 h0Var) {
                super.onTracksChanged(h0Var);
            }

            public void onVideoSizeChanged(m0 videoSize) {
                Object value;
                Intrinsics.checkNotNullParameter(videoSize, "videoSize");
                int i = videoSize.a;
                int i2 = videoSize.b;
                if (i == 0 || i2 == 0) {
                    return;
                }
                float f = (i * videoSize.d) / i2;
                d0 d0Var = PlayerViewModel.this._uiState;
                do {
                    value = d0Var.getValue();
                } while (!d0Var.b(value, PlayerUiState.copy$default((PlayerUiState) value, 0, false, false, 0L, 0, 0L, f, null, 191, null)));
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
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideControls() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00871(null), 3, (Object) null);
    }

    private final void showControls() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00881(null), 3, (Object) null);
    }

    public final void cancelHideJob() {
        f2 f2Var = this.hideControlJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void firstPlayback$photopass_release() {
        if (this.hasStartedPlayback) {
            return;
        }
        this.hasStartedPlayback = true;
        showControls();
        startAutoHideTimer();
        this.isControlVisible = true;
    }

    @NotNull
    public final StateFlow<Integer> getActivePage() {
        return this.activePage;
    }

    @NotNull
    public final Application getApplication() {
        return this.application;
    }

    public final boolean getHasStartedPlayback() {
        return this.hasStartedPlayback;
    }

    @NotNull
    public final ExoPlayer getPlayer() {
        return this.player;
    }

    @NotNull
    public final h0<PlayerUiEvent> getPlayerEvents() {
        return this.playerEvents;
    }

    @NotNull
    public final StateFlow<PlayerUiState> getUiState() {
        return this.uiState;
    }

    public final boolean getWasPlayingBeforeRotating() {
        return this.wasPlayingBeforeRotating;
    }

    /* JADX INFO: renamed from: isControlVisible, reason: from getter */
    public final boolean getIsControlVisible() {
        return this.isControlVisible;
    }

    protected void onCleared() {
        super.onCleared();
        cancelHideJob();
        this.player.release();
    }

    public final void onUserInteractionToggle() {
        if (this.isControlVisible) {
            showControls();
            startAutoHideTimer();
        } else {
            cancelHideJob();
            hideControls();
        }
        this.isControlVisible = !this.isControlVisible;
    }

    public final void pause() {
        this.player.pause();
    }

    public final void play() {
        if (((PlayerUiState) this._uiState.getValue()).getPlaybackState() == 4) {
            replay();
        } else {
            this.player.play();
            onUserInteractionToggle();
        }
    }

    public final void replay() {
        Object value;
        seekTo(0L);
        play();
        d0<PlayerUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, PlayerUiState.copy$default((PlayerUiState) value, 0, false, false, 0L, 0, 0L, 0.0d, null, 247, null)));
        onUserInteractionToggle();
    }

    public final void seekTo(long position) {
        this.player.seekTo(position);
    }

    public final void setActivePage(int page) {
        this._activePage.setValue(Integer.valueOf(page));
    }

    public final void setControlVisible$photopass_release(boolean z) {
        this.isControlVisible = z;
    }

    public final void setHasStartedPlayback$photopass_release(boolean z) {
        this.hasStartedPlayback = z;
    }

    public final void setMedia(@NotNull Uri uri) {
        r.h hVar;
        Intrinsics.checkNotNullParameter(uri, "uri");
        r currentMediaItem = this.player.getCurrentMediaItem();
        if (Intrinsics.areEqual((currentMediaItem == null || (hVar = currentMediaItem.b) == null) ? null : hVar.a, uri)) {
            return;
        }
        r rVarB = r.b(uri);
        Intrinsics.checkNotNullExpressionValue(rVarB, "fromUri(...)");
        this.player.c(rVarB);
        this.player.prepare();
        this.hasStartedPlayback = false;
    }

    public final void setPlayer$photopass_release(@NotNull ExoPlayer exoPlayer) {
        Intrinsics.checkNotNullParameter(exoPlayer, "<set-?>");
        this.player = exoPlayer;
    }

    public final void setWasPlayingBeforeRotating(boolean z) {
        this.wasPlayingBeforeRotating = z;
    }

    public final void startAutoHideTimer() {
        f2 f2Var = this.hideControlJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.hideControlJob = i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00891(null), 3, (Object) null);
    }

    public final void startProgressUpdates$photopass_release() {
        f2 f2Var = this.progressJob;
        if (f2Var == null || !f2Var.isActive()) {
            this.progressJob = i.d(s1.a(this), (CoroutineContext) null, (r0) null, new PlayerViewModel$startProgressUpdates$1(this, null), 3, (Object) null);
        }
    }

    public final void stop() {
        this.player.pause();
        this.player.stop();
        this.player.clearMediaItems();
        this.hasStartedPlayback = false;
        this.isControlVisible = false;
        cancelHideJob();
        stopProgressUpdates$photopass_release();
        this._uiState.setValue(new PlayerUiState(0, false, false, 0L, 0, 0L, 0.0d, null, 255, null));
    }

    public final void stopProgressUpdates$photopass_release() {
        f2 f2Var = this.progressJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.progressJob = null;
    }

    public final void videoEnded$photopass_release() {
        Object value;
        cancelHideJob();
        this.hasStartedPlayback = false;
        d0<PlayerUiState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, PlayerUiState.copy$default((PlayerUiState) value, 0, false, false, this.player.getDuration(), 0, 0L, 0.0d, null, 245, null)));
    }
}
