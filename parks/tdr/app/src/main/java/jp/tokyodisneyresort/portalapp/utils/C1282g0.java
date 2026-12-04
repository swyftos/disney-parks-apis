package jp.tokyodisneyresort.portalapp.utils;

import U7.P0;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import java.util.Timer;
import java.util.TimerTask;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OlcSoundEffect.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/g0;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "rawRes", "", "isLooping", "Lza/G;", "d", "(IZ)V", "g", "()V", "c", "a", "Landroid/content/Context;", "Landroid/media/MediaPlayer;", "b", "Landroid/media/MediaPlayer;", "mediaPlayer", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1282g0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private MediaPlayer mediaPlayer;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.g0$b */
    /* JADX INFO: compiled from: OlcSoundEffect.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/g0$b", "Ljava/util/TimerTask;", "Lza/G;", "run", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends TimerTask {
        final /* synthetic */ p032kotlin.jvm.internal.L b;
        final /* synthetic */ float c;
        final /* synthetic */ Timer d;

        b(p032kotlin.jvm.internal.L l, float f, Timer timer) {
            this.b = l;
            this.c = f;
            this.d = timer;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MediaPlayer mediaPlayer = C1282g0.this.mediaPlayer;
            if (mediaPlayer != null) {
                float f = this.b.a;
                mediaPlayer.setVolume(f, f);
            }
            p032kotlin.jvm.internal.L l = this.b;
            float f2 = l.a - this.c;
            l.a = f2;
            if (f2 <= 0.0f) {
                this.d.cancel();
                this.d.purge();
                C1282g0.this.g();
            }
        }
    }

    public C1282g0(Context context) {
        C1346t.f(context, "context");
        this.context = context;
    }

    public static /* synthetic */ void e(C1282g0 c1282g0, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        c1282g0.d(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(C1282g0 c1282g0, MediaPlayer mediaPlayer) {
        c1282g0.g();
    }

    public final void c() {
        p032kotlin.jvm.internal.L l = new p032kotlin.jvm.internal.L();
        l.a = 1.0f;
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
        float f = l.a / 5;
        Timer timer = new Timer(true);
        timer.schedule(new b(l, f, timer), 100L, 100L);
    }

    public final void d(int rawRes, boolean isLooping) {
        MediaPlayer mediaPlayer;
        Context context = this.context;
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(context, Uri.parse(P0.d(rawRes, context)));
        this.mediaPlayer = mediaPlayerCreate;
        if (mediaPlayerCreate != null) {
            mediaPlayerCreate.setLooping(isLooping);
        }
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setVolume(1.0f, 1.0f);
        }
        if (!isLooping && (mediaPlayer = this.mediaPlayer) != null) {
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: jp.tokyodisneyresort.portalapp.utils.f0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer3) {
                    C1282g0.f(this.a, mediaPlayer3);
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
