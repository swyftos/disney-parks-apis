package co.ujet.android.libs.materialcamera.internal;

import android.app.Activity;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.Toast;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
public class VideoStreamView extends SurfaceView implements SurfaceHolder.Callback, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnVideoSizeChangedListener {
    public Activity a;
    public Uri b;
    public Callback c;
    public MediaPlayer d;
    public boolean e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivityOrientation {
    }

    public interface Callback {
        void a();

        void b();

        void c();

        void onError();
    }

    public static int a(Activity activity) {
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (((rotation == 0 || rotation == 2) && i2 > i) || ((rotation == 1 || rotation == 3) && i > i2)) {
            if (rotation != 0) {
                if (rotation != 1) {
                    if (rotation == 2) {
                        return 9;
                    }
                    if (rotation == 3) {
                        return 8;
                    }
                    LogInstrumentation.e("VideoStreamView", "Unknown screen orientation. Defaulting to portrait.");
                    return 1;
                }
                return 0;
            }
            return 1;
        }
        if (rotation != 0) {
            if (rotation != 1) {
                if (rotation == 2) {
                    return 8;
                }
                if (rotation == 3) {
                    return 9;
                }
                LogInstrumentation.e("VideoStreamView", "Unknown screen orientation. Defaulting to landscape.");
                return 0;
            }
            return 1;
        }
        return 0;
    }

    public final void b(Activity activity) {
        this.a = activity;
        MediaPlayer mediaPlayer = this.d;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setDisplay(getHolder());
                this.d.start();
                return;
            } catch (IllegalArgumentException | IllegalStateException e) {
                e.printStackTrace();
                return;
            }
        }
        if (!isInEditMode()) {
            MediaPlayer mediaPlayer2 = this.d;
            if (mediaPlayer2 != null) {
                if (mediaPlayer2.isPlaying()) {
                    this.d.stop();
                }
                this.d.reset();
                this.d.release();
                this.d = null;
            }
            MediaPlayer mediaPlayer3 = new MediaPlayer();
            this.d = mediaPlayer3;
            mediaPlayer3.setAudioStreamType(3);
        }
        Activity activity2 = this.a;
        Uri uri = this.b;
        Callback callback = this.c;
        this.a = activity2;
        this.b = uri;
        this.c = callback;
        if (!isInEditMode()) {
            MediaPlayer mediaPlayer4 = this.d;
            if (mediaPlayer4 != null) {
                if (mediaPlayer4.isPlaying()) {
                    this.d.stop();
                }
                this.d.reset();
                this.d.release();
                this.d = null;
            }
            MediaPlayer mediaPlayer5 = new MediaPlayer();
            this.d = mediaPlayer5;
            mediaPlayer5.setAudioStreamType(3);
        }
        this.d.setOnPreparedListener(this);
        this.d.setOnCompletionListener(this);
        this.d.setOnErrorListener(this);
        this.d.setOnBufferingUpdateListener(this);
        this.d.setOnVideoSizeChangedListener(this);
        try {
            this.d.setDataSource(activity2, uri);
            this.d.prepareAsync();
        } catch (Throwable th) {
            LogInstrumentation.d("VideoStreamView", "Failed to setDataSource/prepareAsync: " + th.getMessage());
            th.printStackTrace();
            Toast.makeText(this.a, th.getMessage(), 1).show();
        }
    }

    public int getCurrentPosition() {
        MediaPlayer mediaPlayer = this.d;
        if (mediaPlayer == null) {
            return -1;
        }
        int currentPosition = mediaPlayer.getCurrentPosition() - 500;
        if (currentPosition < 0) {
            return 0;
        }
        return currentPosition;
    }

    public int getDuration() {
        MediaPlayer mediaPlayer = this.d;
        if (mediaPlayer == null) {
            return -1;
        }
        return mediaPlayer.getDuration();
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        Callback callback = this.c;
        if (callback != null) {
            callback.b();
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        Callback callback = this.c;
        if (callback != null) {
            callback.a();
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MediaPlayer mediaPlayer = this.d;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        this.c.onError();
        return true;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        int measuredHeight;
        super.onMeasure(i, i2);
        try {
            MediaPlayer mediaPlayer = this.d;
            if (mediaPlayer != null) {
                float videoWidth = mediaPlayer.getVideoWidth();
                float videoHeight = this.d.getVideoHeight();
                if (videoWidth != 0.0f && videoHeight != 0.0f) {
                    int iA = a(this.a);
                    float f = videoWidth / videoHeight;
                    if (iA == 1 || iA == 9) {
                        measuredWidth = getMeasuredWidth();
                        measuredHeight = (int) (measuredWidth / f);
                        if (measuredHeight > getMeasuredHeight()) {
                            measuredHeight = getMeasuredHeight();
                            measuredWidth = (int) (measuredHeight * f);
                        }
                    } else {
                        measuredHeight = getMeasuredHeight();
                        measuredWidth = (int) (measuredHeight * f);
                        if (measuredWidth > getMeasuredWidth()) {
                            measuredWidth = getMeasuredWidth();
                            measuredHeight = (int) (measuredWidth / f);
                        }
                    }
                    int[] iArr = {measuredWidth, measuredHeight};
                    setMeasuredDimension(iArr[0], iArr[1]);
                    return;
                }
                super.onMeasure(i, i2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        new Handler().postDelayed(new Runnable() { // from class: co.ujet.android.libs.materialcamera.internal.VideoStreamView.1
            @Override // java.lang.Runnable
            public final void run() {
                MediaPlayer mediaPlayer2;
                VideoStreamView videoStreamView = VideoStreamView.this;
                videoStreamView.b(videoStreamView.a);
                VideoStreamView videoStreamView2 = VideoStreamView.this;
                if (videoStreamView2.e || (mediaPlayer2 = videoStreamView2.d) == null) {
                    return;
                }
                mediaPlayer2.pause();
            }
        }, 250L);
        Callback callback = this.c;
        if (callback != null) {
            callback.c();
        }
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        requestLayout();
    }

    public void setAutoPlay(boolean z) {
        this.e = z;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        surfaceHolder.addCallback(this);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.d.setDisplay(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        surfaceHolder.removeCallback(this);
    }
}
