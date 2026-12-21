package com.disney.wdpro.support.views;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CroppableVideoView extends TextureView implements TextureView.SurfaceTextureListener, MediaPlayer.OnVideoSizeChangedListener {
    private boolean centerCrop;
    private MediaPlayer mediaPlayer;

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
    }

    public CroppableVideoView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CroppableVideoView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.mediaPlayer.stop();
            }
            this.mediaPlayer.reset();
            this.mediaPlayer.setOnVideoSizeChangedListener(null);
            this.mediaPlayer.release();
            this.mediaPlayer = null;
            setSurfaceTextureListener(null);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(new Surface(surfaceTexture));
        }
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mp, int videoWidth, int videoHeight) {
        if (videoWidth <= 0 || videoHeight <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        if (this.centerCrop) {
            float width = getWidth() / videoWidth;
            float height = getHeight() / videoHeight;
            float fMax = Math.max(width, height);
            matrix.setScale(fMax / width, fMax / height, getWidth() / 2.0f, getHeight() / 2.0f);
        } else {
            matrix.setScale(1.0f, 1.0f, 0.0f, 0.0f);
        }
        setTransform(matrix);
    }

    public void setDataSource(Context context, Uri uri) throws IOException {
        if (!initMediaPlayer()) {
            this.mediaPlayer.reset();
        }
        this.mediaPlayer.setDataSource(context, uri);
    }

    public void setOnErrorListener(MediaPlayer.OnErrorListener listener) {
        this.mediaPlayer.setOnErrorListener(listener);
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener listener) {
        this.mediaPlayer.setOnCompletionListener(listener);
    }

    public void prepareAsync(MediaPlayer.OnPreparedListener listener) throws IllegalStateException {
        this.mediaPlayer.setOnPreparedListener(listener);
        this.mediaPlayer.prepareAsync();
    }

    public void setLooping(boolean looping) {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(looping);
        }
    }

    public void setCenterCrop(boolean centerCrop) {
        this.centerCrop = centerCrop;
        invalidate();
    }

    private boolean initMediaPlayer() {
        if (this.mediaPlayer != null) {
            return false;
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.mediaPlayer = mediaPlayer;
        mediaPlayer.setOnVideoSizeChangedListener(this);
        setSurfaceTextureListener(this);
        return true;
    }
}
