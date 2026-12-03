package jp.tokyodisneyresort.portalapp.ui.main.loading;

import K0.A;
import K0.u;
import Ka.a;
import Ka.l;
import O7.N;
import U7.C1948t;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import jp.tokyodisneyresort.portalapp.ui.main.loading.LoadingVideoFrameLayout;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0007\u0018\u0000 ^2\u00020\u0001:\u000206B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u001b\u0010\u000e\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0012\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u0014\u0010\u000fJ\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0018\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0018\u0010\nJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010\r\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\b2\u0006\u0010\r\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001bH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\nR$\u00104\u001a\u00020.2\u0006\u0010/\u001a\u00020.8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R.\u0010G\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\b0?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR(\u0010M\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010\u000fR.\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b0?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010B\u001a\u0004\bO\u0010D\"\u0004\bP\u0010FR.\u0010X\u001a\u0004\u0018\u00010@2\b\u0010/\u001a\u0004\u0018\u00010@8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010\u001f¨\u0006_"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lza/G;", "t", "()V", "p", "Lkotlin/Function0;", "listener", "x", "(LKa/a;)V", "completionListener", "errorListener", "y", "(LKa/a;LKa/a;)V", "z", "l", "k", "onDetachedFromWindow", "onAttachedToWindow", "La8/e;", "dayNight", "", "v", "(La8/e;)Z", "u", "(La8/e;)V", "w", "LK0/A$d;", "setPlayerListener", "(LK0/A$d;)V", "r", "Landroidx/media3/exoplayer/ExoPlayer;", "s", "()Landroidx/media3/exoplayer/ExoPlayer;", "Landroid/net/Uri;", "uri", "isLooping", "C", "(Landroid/net/Uri;Z)V", "q", "Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "value", "a", "Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "getState", "()Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "state", "Landroidx/media3/ui/PlayerView;", "b", "Landroidx/media3/ui/PlayerView;", "playerView", "c", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "d", "LK0/A$d;", "currentListener", "Lkotlin/Function1;", "LO7/N;", "e", "LKa/l;", "getOnParkSelectListener", "()LKa/l;", "setOnParkSelectListener", "(LKa/l;)V", "onParkSelectListener", "f", "LKa/a;", "getOnCompletionListener", "()LKa/a;", "setOnCompletionListener", "onCompletionListener", "g", "getOnParkSelectionReady", "setOnParkSelectionReady", "onParkSelectionReady", "h", "LO7/N;", "getCurrentPark", "()LO7/N;", "setCurrentPark", "(LO7/N;)V", "currentPark", "i", "La8/e;", "getDayNight", "()La8/e;", "setDayNight", "j", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class LoadingVideoFrameLayout extends FrameLayout {
    private static final Uri k = Uri.parse("android.resource://jp.tokyodisneyresort.portalapp/raw/splash_start");
    private static final Uri l = Uri.parse("android.resource://jp.tokyodisneyresort.portalapp/raw/splash_cloud_loop");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private b state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PlayerView playerView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ExoPlayer player;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private A.d currentListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private l<? super N, G> onParkSelectListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private a<G> onCompletionListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private l<? super Boolean, G> onParkSelectionReady;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private N currentPark;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private a8.e dayNight;

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "", "<init>", "(Ljava/lang/String;I)V", "other", "", "b", "(Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;)Z", "a", "c", "d", "e", "f", "g", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum b {
        NONE,
        START,
        LOADING,
        FINISH_LOADING,
        SELECT_PARK,
        ZOOM_PARK,
        FINISH;

        private static final /* synthetic */ Ea.a i = Ea.b.a(a());

        public final boolean b(b other) {
            C1346t.f(other, "other");
            return ordinal() > other.ordinal();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$d", "LK0/A$d;", "", "playbackState", "Lza/G;", "S", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "a0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements A.d {
        d() {
        }

        public void S(int playbackState) {
            if (playbackState == 4) {
                LoadingVideoFrameLayout.this.r(this);
                LoadingVideoFrameLayout.this.state = b.FINISH;
                LoadingVideoFrameLayout.this.getOnCompletionListener().invoke();
            }
        }

        public void a0(PlaybackException error) {
            C1346t.f(error, "error");
            LoadingVideoFrameLayout.this.r(this);
            ExoPlayer exoPlayer = LoadingVideoFrameLayout.this.player;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
            LoadingVideoFrameLayout.this.state = b.FINISH;
            LoadingVideoFrameLayout.this.getOnCompletionListener().invoke();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$e", "LK0/A$d;", "", "playbackState", "Lza/G;", "S", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "a0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements A.d {
        e() {
        }

        public void S(int playbackState) {
            if (playbackState == 4) {
                LoadingVideoFrameLayout.this.r(this);
                LoadingVideoFrameLayout.this.state = b.FINISH;
                LoadingVideoFrameLayout.this.getOnCompletionListener().invoke();
            }
        }

        public void a0(PlaybackException error) {
            C1346t.f(error, "error");
            LoadingVideoFrameLayout.this.r(this);
            ExoPlayer exoPlayer = LoadingVideoFrameLayout.this.player;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
            LoadingVideoFrameLayout.this.state = b.FINISH;
            LoadingVideoFrameLayout.this.getOnCompletionListener().invoke();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$f", "LK0/A$d;", "", "playbackState", "Lza/G;", "S", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "a0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements A.d {
        final /* synthetic */ a<G> b;

        f(a<G> aVar) {
            this.b = aVar;
        }

        public void S(int playbackState) {
            if (playbackState == 4) {
                LoadingVideoFrameLayout.this.r(this);
                this.b.invoke();
            }
        }

        public void a0(PlaybackException error) {
            C1346t.f(error, "error");
            LoadingVideoFrameLayout.this.r(this);
            this.b.invoke();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$g", "LK0/A$d;", "", "playbackState", "Lza/G;", "S", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "a0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements A.d {
        final /* synthetic */ a<G> b;
        final /* synthetic */ a<G> c;

        g(a<G> aVar, a<G> aVar2) {
            this.b = aVar;
            this.c = aVar2;
        }

        public void S(int playbackState) {
            if (playbackState == 4) {
                LoadingVideoFrameLayout.this.r(this);
                this.b.invoke();
            }
        }

        public void a0(PlaybackException error) {
            C1346t.f(error, "error");
            LoadingVideoFrameLayout.this.r(this);
            this.c.invoke();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$h", "LK0/A$d;", "Landroidx/media3/common/PlaybackException;", "error", "Lza/G;", "a0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h implements A.d {
        final /* synthetic */ a<G> b;

        h(a<G> aVar) {
            this.b = aVar;
        }

        public void a0(PlaybackException error) {
            C1346t.f(error, "error");
            LoadingVideoFrameLayout.this.r(this);
            ExoPlayer exoPlayer = LoadingVideoFrameLayout.this.player;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
            this.b.invoke();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$i", "LK0/A$d;", "", "playbackState", "Lza/G;", "S", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "a0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class i implements A.d {
        final /* synthetic */ a<G> b;

        i(a<G> aVar) {
            this.b = aVar;
        }

        public void S(int playbackState) {
            if (playbackState == 4) {
                LoadingVideoFrameLayout.this.r(this);
                LoadingVideoFrameLayout.A(LoadingVideoFrameLayout.this, this.b);
            }
        }

        public void a0(PlaybackException error) {
            C1346t.f(error, "error");
            LoadingVideoFrameLayout.this.r(this);
            ExoPlayer exoPlayer = LoadingVideoFrameLayout.this.player;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
            LoadingVideoFrameLayout.A(LoadingVideoFrameLayout.this, this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingVideoFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        C1346t.f(context, "context");
        C1346t.f(attrs, "attrs");
        this.state = b.NONE;
        PlayerView playerView = new PlayerView(getContext());
        playerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        playerView.setUseController(false);
        playerView.setResizeMode(4);
        playerView.setShutterBackgroundColor(0);
        this.playerView = playerView;
        addView(playerView);
        setOnTouchListener(new View.OnTouchListener() { // from class: r9.Q
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LoadingVideoFrameLayout.f(view, motionEvent);
            }
        });
        this.onParkSelectListener = new l() { // from class: r9.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoadingVideoFrameLayout.n((N) obj);
            }
        };
        this.onCompletionListener = new a() { // from class: r9.T
            @Override // Ka.a
            public final Object invoke() {
                return LoadingVideoFrameLayout.m();
            }
        };
        this.onParkSelectionReady = new l() { // from class: r9.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoadingVideoFrameLayout.o(((Boolean) obj).booleanValue());
            }
        };
        this.dayNight = a8.e.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(final LoadingVideoFrameLayout loadingVideoFrameLayout, a<G> aVar) {
        loadingVideoFrameLayout.state = b.SELECT_PARK;
        loadingVideoFrameLayout.setPlayerListener(loadingVideoFrameLayout.new h(aVar));
        u8.b.a aVar2 = u8.b.c;
        Context context = loadingVideoFrameLayout.getContext();
        C1346t.e(context, "getContext(...)");
        loadingVideoFrameLayout.C(aVar2.d(context, loadingVideoFrameLayout.dayNight.g()), true);
        loadingVideoFrameLayout.onParkSelectionReady.invoke(Boolean.valueOf(loadingVideoFrameLayout.v(loadingVideoFrameLayout.dayNight)));
        loadingVideoFrameLayout.playerView.setOnTouchListener(new View.OnTouchListener() { // from class: r9.V
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LoadingVideoFrameLayout.B(this.a, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(LoadingVideoFrameLayout loadingVideoFrameLayout, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return true;
        }
        loadingVideoFrameLayout.playerView.setOnTouchListener(null);
        if (motionEvent.getX() < view.getWidth() / 2.0f) {
            loadingVideoFrameLayout.w(loadingVideoFrameLayout.dayNight);
            return true;
        }
        loadingVideoFrameLayout.u(loadingVideoFrameLayout.dayNight);
        return true;
    }

    private final void C(Uri uri, boolean isLooping) {
        ExoPlayer exoPlayerS = s();
        exoPlayerS.T(isLooping ? 1 : 0);
        exoPlayerS.I0(u.b(uri));
        exoPlayerS.t();
        exoPlayerS.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n(N it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o(boolean z) {
        return G.a;
    }

    private final void q() {
        ExoPlayer exoPlayer;
        A.d dVar = this.currentListener;
        if (dVar != null && (exoPlayer = this.player) != null) {
            exoPlayer.l0(dVar);
        }
        this.currentListener = null;
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.a();
        }
        this.player = null;
        this.playerView.setPlayer((A) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(A.d listener) {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.l0(listener);
        }
        if (this.currentListener == listener) {
            this.currentListener = null;
        }
    }

    private final ExoPlayer s() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            return exoPlayer;
        }
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        ExoPlayer exoPlayerA = C1948t.a(context);
        this.player = exoPlayerA;
        this.playerView.setPlayer(exoPlayerA);
        return exoPlayerA;
    }

    private final void setPlayerListener(A.d listener) {
        ExoPlayer exoPlayerS = s();
        A.d dVar = this.currentListener;
        if (dVar != null) {
            exoPlayerS.l0(dVar);
        }
        this.currentListener = listener;
        exoPlayerS.a0(listener);
    }

    private final void u(a8.e dayNight) {
        if (this.state.b(b.SELECT_PARK)) {
            return;
        }
        this.state = b.ZOOM_PARK;
        this.onParkSelectListener.invoke(N.b);
        setPlayerListener(new d());
        u8.b.a aVar = u8.b.c;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        C(aVar.d(context, dayNight.i()), false);
    }

    private final boolean v(a8.e dayNight) {
        N n = this.currentPark;
        int i2 = n == null ? -1 : c.a[n.ordinal()];
        if (i2 == 1) {
            u(dayNight);
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        w(dayNight);
        return true;
    }

    private final void w(a8.e dayNight) {
        if (this.state.b(b.SELECT_PARK)) {
            return;
        }
        this.state = b.ZOOM_PARK;
        this.onParkSelectListener.invoke(N.c);
        setPlayerListener(new e());
        u8.b.a aVar = u8.b.c;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        C(aVar.d(context, dayNight.j()), false);
    }

    public final N getCurrentPark() {
        return this.currentPark;
    }

    public final a8.e getDayNight() {
        return this.dayNight;
    }

    public final a<G> getOnCompletionListener() {
        return this.onCompletionListener;
    }

    public final l<N, G> getOnParkSelectListener() {
        return this.onParkSelectListener;
    }

    public final l<Boolean, G> getOnParkSelectionReady() {
        return this.onParkSelectionReady;
    }

    public final b getState() {
        return this.state;
    }

    public final void k() {
        this.state = b.FINISH;
    }

    public final void l() {
        this.onParkSelectionReady.invoke(Boolean.TRUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 8) {
            setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    public final void p() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.m();
        }
    }

    public final void setCurrentPark(N n) {
        this.currentPark = n;
        if (this.state == b.SELECT_PARK) {
            v(this.dayNight);
        }
    }

    public final void setDayNight(a8.e eVar) {
        C1346t.f(eVar, "<set-?>");
        this.dayNight = eVar;
    }

    public final void setOnCompletionListener(a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onCompletionListener = aVar;
    }

    public final void setOnParkSelectListener(l<? super N, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onParkSelectListener = lVar;
    }

    public final void setOnParkSelectionReady(l<? super Boolean, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onParkSelectionReady = lVar;
    }

    public final void t() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.y();
        }
    }

    public final void x(a<G> listener) {
        C1346t.f(listener, "listener");
        this.state = b.START;
        setPlayerListener(new f(listener));
        Uri START_LOADING_VIDEO = k;
        C1346t.e(START_LOADING_VIDEO, "START_LOADING_VIDEO");
        C(START_LOADING_VIDEO, false);
    }

    public final void y(a<G> completionListener, a<G> errorListener) {
        C1346t.f(completionListener, "completionListener");
        C1346t.f(errorListener, "errorListener");
        this.state = b.LOADING;
        setPlayerListener(new g(completionListener, errorListener));
        Uri LOADING_VIDEO = l;
        C1346t.e(LOADING_VIDEO, "LOADING_VIDEO");
        C(LOADING_VIDEO, false);
    }

    public final void z(a<G> errorListener) {
        C1346t.f(errorListener, "errorListener");
        this.state = b.FINISH_LOADING;
        setPlayerListener(new i(errorListener));
        u8.b.a aVar = u8.b.c;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        C(aVar.d(context, this.dayNight.l()), false);
    }
}
