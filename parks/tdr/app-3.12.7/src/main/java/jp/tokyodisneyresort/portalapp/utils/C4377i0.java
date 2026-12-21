package jp.tokyodisneyresort.portalapp.utils;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import java.util.Timer;
import java.util.TimerTask;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.R0;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OlcSoundEffect.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/i0;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "rawRes", "", "isLooping", "Lza/G;", "d", "(IZ)V", "g", "()V", "c", "a", "Landroid/content/Context;", "Landroid/media/MediaPlayer;", "b", "Landroid/media/MediaPlayer;", "mediaPlayer", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4377i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MediaPlayer mediaPlayer;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.i0$b */
    /* JADX INFO: compiled from: OlcSoundEffect.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/i0$b", "Ljava/util/TimerTask;", "Lza/G;", "run", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends TimerTask {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p144kotlin.jvm.internal.L f46916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f46917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Timer f46918d;

        b(p144kotlin.jvm.internal.L l10, float f10, Timer timer) {
            this.f46916b = l10;
            this.f46917c = f10;
            this.f46918d = timer;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MediaPlayer mediaPlayer = C4377i0.this.mediaPlayer;
            if (mediaPlayer != null) {
                float f10 = this.f46916b.f47255a;
                mediaPlayer.setVolume(f10, f10);
            }
            p144kotlin.jvm.internal.L l10 = this.f46916b;
            float f11 = l10.f47255a - this.f46917c;
            l10.f47255a = f11;
            if (f11 <= 0.0f) {
                this.f46918d.cancel();
                this.f46918d.purge();
                C4377i0.this.g();
            }
        }
    }

    public C4377i0(Context context) {
        C4448t.f(context, "context");
        this.context = context;
    }

    public static /* synthetic */ void e(C4377i0 c4377i0, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        c4377i0.d(i10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(C4377i0 c4377i0, MediaPlayer mediaPlayer) {
        c4377i0.g();
    }

    public final void c() {
        p144kotlin.jvm.internal.L l10 = new p144kotlin.jvm.internal.L();
        l10.f47255a = 1.0f;
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
        float f10 = l10.f47255a / 5;
        Timer timer = new Timer(true);
        timer.schedule(new b(l10, f10, timer), 100L, 100L);
    }

    public final void d(int rawRes, boolean isLooping) {
        MediaPlayer mediaPlayer;
        Context context = this.context;
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(context, Uri.parse(R0.d(rawRes, context)));
        this.mediaPlayer = mediaPlayerCreate;
        if (mediaPlayerCreate != null) {
            mediaPlayerCreate.setLooping(isLooping);
        }
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setVolume(1.0f, 1.0f);
        }
        if (!isLooping && (mediaPlayer = this.mediaPlayer) != null) {
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: jp.tokyodisneyresort.portalapp.utils.h0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer3) {
                    C4377i0.f(this.f46909a, mediaPlayer3);
                }
            });
        }
        MediaPlayer mediaPlayer3 = this.mediaPlayer;
        if (mediaPlayer3 != null) {
            mediaPlayer3.start();
        }
    }

    public final void g() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.reset();
            mediaPlayer.release();
            this.mediaPlayer = null;
        }
    }
}
