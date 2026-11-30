package com.disney.wdpro.photopasslib.ui.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.media3.exoplayer.ExoPlayer;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJ\u0010\u0010&\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010(\u001a\u00020'H\u0014J\u000e\u0010)\u001a\u00020'2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010*\u001a\u00020'J\b\u0010+\u001a\u00020'H\u0002J\u0006\u0010\"\u001a\u00020'J\u0006\u0010,\u001a\u00020'J\u0006\u0010-\u001a\u00020'J\u0016\u0010.\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010/\u001a\u00020#J\u0006\u00100\u001a\u00020'J\u000e\u00101\u001a\u00020'2\u0006\u00102\u001a\u00020#J\u000e\u00103\u001a\u00020'2\u0006\u00104\u001a\u00020#J\u000e\u00105\u001a\u00020'2\u0006\u00104\u001a\u00020#J\u000e\u00106\u001a\u00020'2\u0006\u0010/\u001a\u00020#J\u0006\u00107\u001a\u00020'J\u0006\u00108\u001a\u00020'J\u000e\u00109\u001a\u00020'2\u0006\u0010:\u001a\u00020;J\u0006\u0010<\u001a\u00020'J\u000e\u0010=\u001a\u00020'2\u0006\u0010 \u001a\u00020!J\b\u0010>\u001a\u0004\u0018\u00010\u001fJ\b\u0010?\u001a\u00020'H\u0002J \u0010@\u001a\u00020'2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000bH\u0016J\u0010\u0010E\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020BH\u0016J \u0010F\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020B2\u0006\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000bH\u0016J\u0010\u0010G\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020BH\u0016R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/VideoCardView;", "Landroid/widget/RelativeLayout;", "Landroid/view/TextureView$SurfaceTextureListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "surface", "Landroid/view/Surface;", "playButton", "Landroid/widget/ImageView;", "pauseButton", "artCardView", "getArtCardView", "()Landroid/widget/ImageView;", "setArtCardView", "(Landroid/widget/ImageView;)V", "videoView", "Lcom/disney/wdpro/photopasslib/ui/view/VideoTextureView;", "videoWatermark", "progressSpinner", "Landroid/view/View;", "cachedBitmap", "Landroid/graphics/Bitmap;", "playerListener", "Lcom/disney/wdpro/photopasslib/ui/view/VideoPlayerListener;", "isVideoReady", "", "isBuffering", "userPressPlay", "init", "", "onFinishInflate", "attachPlayer", "detachPlayer", "attachSurfaceIfAvailable", "resetPlaybackState", "videoEnded", "setIsBuffering", "isPlaying", "showWatermark", "showOrHideProgress", "isProgress", "showOrHideArtCardView", "show", "showOrHideVideoView", "updatedPlayPause", "showPlayOrPause", "hidePlayAndPause", "updateAspectRatio", "ratio", "", "releaseSurface", "setVideoPlayerListener", "getBitmapFromVideoCard", "setupControls", "onSurfaceTextureAvailable", "surfaceTexture", "Landroid/graphics/SurfaceTexture;", "width", "height", "onSurfaceTextureDestroyed", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoCardView.kt\ncom/disney/wdpro/photopasslib/ui/view/VideoCardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,239:1\n1#2:240\n88#3:241\n*S KotlinDebug\n*F\n+ 1 VideoCardView.kt\ncom/disney/wdpro/photopasslib/ui/view/VideoCardView\n*L\n196#1:241\n*E\n"})
public final class VideoCardView extends RelativeLayout implements TextureView.SurfaceTextureListener {
    public static final int $stable = 8;
    public ImageView artCardView;

    @Nullable
    private Bitmap cachedBitmap;
    private boolean isBuffering;
    private boolean isVideoReady;

    @Nullable
    private ImageView pauseButton;

    @Nullable
    private ImageView playButton;

    @Nullable
    private ExoPlayer player;

    @Nullable
    private VideoPlayerListener playerListener;
    private View progressSpinner;

    @Nullable
    private Surface surface;
    private boolean userPressPlay;
    private VideoTextureView videoView;
    private ImageView videoWatermark;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCardView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void attachSurfaceIfAvailable() {
        VideoTextureView videoTextureView = this.videoView;
        if (videoTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
            videoTextureView = null;
        }
        SurfaceTexture surfaceTexture = videoTextureView.getSurfaceTexture();
        if (surfaceTexture == null) {
            return;
        }
        if (this.surface == null) {
            this.surface = new Surface(surfaceTexture);
        }
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.clearVideoSurface();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.setVideoSurface(this.surface);
        }
    }

    private final void init(Context context) {
        LayoutInflater.from(context).inflate(R.layout.video_card_view, this);
    }

    private final void setupControls() {
        ImageView imageView = this.playButton;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ui.view.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCardView.setupControls$lambda$0(this.a, view);
                }
            });
        }
        ImageView imageView2 = this.pauseButton;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ui.view.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCardView.setupControls$lambda$1(this.a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupControls$lambda$0(VideoCardView videoCardView, View view) {
        videoCardView.userPressPlay = true;
        if (!videoCardView.isVideoReady) {
            videoCardView.showOrHideProgress(true);
            videoCardView.hidePlayAndPause();
        }
        VideoPlayerListener videoPlayerListener = videoCardView.playerListener;
        if (videoPlayerListener != null) {
            videoPlayerListener.onPlayClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupControls$lambda$1(VideoCardView videoCardView, View view) {
        VideoPlayerListener videoPlayerListener = videoCardView.playerListener;
        if (videoPlayerListener != null) {
            videoPlayerListener.onPauseClicked();
        }
    }

    public final void attachPlayer(@NotNull ExoPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer == player) {
            attachSurfaceIfAvailable();
            return;
        }
        if (exoPlayer != null) {
            exoPlayer.clearVideoSurface();
        }
        this.player = player;
        VideoTextureView videoTextureView = this.videoView;
        if (videoTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
            videoTextureView = null;
        }
        videoTextureView.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ui.view.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.attachSurfaceIfAvailable();
            }
        });
    }

    public final void detachPlayer() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.clearVideoSurface();
        }
        this.player = null;
    }

    @NotNull
    public final ImageView getArtCardView() {
        ImageView imageView = this.artCardView;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("artCardView");
        return null;
    }

    @Nullable
    public final Bitmap getBitmapFromVideoCard() {
        Bitmap bitmap = this.cachedBitmap;
        if (bitmap != null) {
            return bitmap;
        }
        ImageView artCardView = getArtCardView();
        if (artCardView == null) {
            this.cachedBitmap = null;
            return null;
        }
        RectF displayRectF = PhotoPassExtensionsUtils.getDisplayRectF(artCardView);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) displayRectF.width(), (int) displayRectF.height(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(0.0f, -displayRectF.top);
        draw(canvas);
        return bitmapCreateBitmap;
    }

    public final void hidePlayAndPause() {
        ImageView imageView = this.pauseButton;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.playButton;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
    }

    public final void isVideoReady() {
        this.isVideoReady = true;
        this.isBuffering = false;
        showOrHideProgress(false);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.texture_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.videoView = (VideoTextureView) viewFindViewById;
        this.playButton = (ImageView) findViewById(R.id.video_badge_play_item);
        this.pauseButton = (ImageView) findViewById(R.id.video_badge_pause_item);
        View viewFindViewById2 = findViewById(R.id.img_video_watermark);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.videoWatermark = (ImageView) viewFindViewById2;
        VideoTextureView videoTextureView = this.videoView;
        if (videoTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
            videoTextureView = null;
        }
        videoTextureView.setSurfaceTextureListener(this);
        View viewFindViewById3 = findViewById(R.id.art_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setArtCardView((ImageView) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.progress_spinner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.progressSpinner = viewFindViewById4;
        setupControls();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@NotNull SurfaceTexture surfaceTexture, int width, int height) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        attachSurfaceIfAvailable();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@NotNull SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.clearVideoSurface();
        }
        Surface surface2 = this.surface;
        if (surface2 != null) {
            surface2.release();
        }
        this.surface = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NotNull SurfaceTexture surface, int width, int height) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@NotNull SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    public final void releaseSurface() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.clearVideoSurface();
        }
    }

    public final void resetPlaybackState() {
        this.userPressPlay = false;
        this.isVideoReady = false;
        this.isBuffering = false;
        showOrHideProgress(false);
        ImageView imageView = this.playButton;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.pauseButton;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
    }

    public final void setArtCardView(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.artCardView = imageView;
    }

    public final void setIsBuffering(boolean isBuffering, boolean isPlaying) {
        this.isBuffering = isBuffering;
        boolean z = this.userPressPlay;
        if (!z && isBuffering) {
            showPlayOrPause();
            showOrHideProgress(false);
            return;
        }
        if (z && isBuffering && !isPlaying) {
            hidePlayAndPause();
            showOrHideProgress(true);
        } else if (z && this.isVideoReady && isPlaying) {
            showOrHideProgress(false);
        } else if (z && isBuffering && isPlaying) {
            showOrHideProgress(true);
        }
    }

    public final void setVideoPlayerListener(@NotNull VideoPlayerListener playerListener) {
        Intrinsics.checkNotNullParameter(playerListener, "playerListener");
        this.playerListener = playerListener;
    }

    public final void showOrHideArtCardView(boolean show) {
        r.e(getArtCardView(), show);
    }

    public final void showOrHideProgress(boolean isProgress) {
        View view = this.progressSpinner;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressSpinner");
            view = null;
        }
        view.setVisibility(isProgress ? 0 : 8);
    }

    public final void showOrHideVideoView(boolean show) {
        VideoTextureView videoTextureView = this.videoView;
        if (videoTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
            videoTextureView = null;
        }
        r.e(videoTextureView, show);
    }

    public final void showPlayOrPause() {
        if (this.isBuffering && this.isVideoReady) {
            ImageView imageView = this.playButton;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.pauseButton;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            showOrHideProgress(true);
            return;
        }
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer == null || !exoPlayer.isPlaying()) {
            ImageView imageView3 = this.playButton;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView4 = this.pauseButton;
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
    }

    public final void showWatermark() {
        ImageView imageView = this.videoWatermark;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoWatermark");
            imageView = null;
        }
        imageView.setVisibility(0);
    }

    public final void updateAspectRatio(double ratio) {
        VideoTextureView videoTextureView = this.videoView;
        if (videoTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
            videoTextureView = null;
        }
        videoTextureView.setAspectRatio(ratio);
    }

    public final void updatedPlayPause(boolean isPlaying) {
        ImageView imageView = this.playButton;
        if (imageView != null) {
            imageView.setVisibility(isPlaying ? 8 : 0);
        }
        ImageView imageView2 = this.pauseButton;
        if (imageView2 != null) {
            imageView2.setVisibility(isPlaying ? 0 : 8);
        }
    }

    public final void videoEnded() {
        showPlayOrPause();
        showOrHideProgress(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }
}
