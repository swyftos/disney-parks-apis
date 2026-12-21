package jp.tokyodisneyresort.portalapp.ui.main.loading;

import J0.A;
import J0.u;
import Ka.a;
import Ka.l;
import L7.N;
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
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5746u;
import p337za.G;

/* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u0000 d2\u00020\u0001:\u000228B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u001b\u0010\u000e\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0012\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u0015\u0010\u000fJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nJ\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0018\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0018\u0010\nJ\u000f\u0010\u0019\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\nJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u0017\u0010$\u001a\u00020\b2\u0006\u0010\r\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010\r\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010%J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\b2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u001cH\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\nR$\u00106\u001a\u0002002\u0006\u00101\u001a\u0002008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R.\u0010I\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\b0A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010O\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010\u000fR(\u0010S\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010K\u001a\u0004\bQ\u0010M\"\u0004\bR\u0010\u000fR.\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\b0A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010D\u001a\u0004\bU\u0010F\"\u0004\bV\u0010HR.\u0010^\u001a\u0004\u0018\u00010B2\b\u00101\u001a\u0004\u0018\u00010B8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010 ¨\u0006e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lza/G;", "x", "()V", "t", "Lkotlin/Function0;", "listener", "B", "(LKa/a;)V", "completionListener", "errorListener", "C", "(LKa/a;LKa/a;)V", "onEntryVideoUnavailable", "D", "o", "m", "onDetachedFromWindow", "onAttachedToWindow", "LZ7/e;", "dayNight", "", "z", "(LZ7/e;)Z", "y", "(LZ7/e;)V", "A", "n", "LJ0/A$d;", "setPlayerListener", "(LJ0/A$d;)V", "v", "Landroidx/media3/exoplayer/ExoPlayer;", "w", "()Landroidx/media3/exoplayer/ExoPlayer;", "Landroid/net/Uri;", "uri", "isLooping", "G", "(Landroid/net/Uri;Z)V", "u", "Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "value", "a", "Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "getState", "()Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "state", "Landroidx/media3/ui/PlayerView;", "b", "Landroidx/media3/ui/PlayerView;", "playerView", "c", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "d", "LJ0/A$d;", "currentListener", "Lkotlin/Function1;", "LL7/N;", "e", "LKa/l;", "getOnParkSelectListener", "()LKa/l;", "setOnParkSelectListener", "(LKa/l;)V", "onParkSelectListener", "f", "LKa/a;", "getOnSelectParkVideoCompletionListener", "()LKa/a;", "setOnSelectParkVideoCompletionListener", "onSelectParkVideoCompletionListener", "g", "getOnSelectParkVideoUnavailableListener", "setOnSelectParkVideoUnavailableListener", "onSelectParkVideoUnavailableListener", "h", "getOnParkSelectionReady", "setOnParkSelectionReady", "onParkSelectionReady", "i", "LL7/N;", "getCurrentPark", "()LL7/N;", "setCurrentPark", "(LL7/N;)V", "currentPark", "j", "LZ7/e;", "getDayNight", "()LZ7/e;", "setDayNight", "k", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoadingVideoFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Uri f44611l = Uri.parse("android.resource://jp.tokyodisneyresort.portalapp/raw/splash_start");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Uri f44612m = Uri.parse("android.resource://jp.tokyodisneyresort.portalapp/raw/splash_cloud_loop");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PlayerView playerView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ExoPlayer player;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private A.d currentListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private l<? super N, G> onParkSelectListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a<G> onSelectParkVideoCompletionListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a<G> onSelectParkVideoUnavailableListener;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private l<? super Boolean, G> onParkSelectionReady;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private N currentPark;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Z7.e dayNight;

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;", "", "<init>", "(Ljava/lang/String;I)V", "other", "", "b", "(Ljp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$b;)Z", "a", "c", "d", "e", "f", "g", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum b {
        NONE,
        START,
        LOADING,
        FINISH_LOADING,
        SELECT_PARK,
        ZOOM_PARK,
        FINISH;


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f44631i = Ea.b.a(a());

        public final boolean b(b other) {
            C4448t.f(other, "other");
            return ordinal() > other.ordinal();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44632a;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f44632a = iArr;
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$d", "LJ0/A$d;", "", "playbackState", "Lza/G;", "W", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "b0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements A.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f44634b;

        d(String str) {
            this.f44634b = str;
        }

        @Override // J0.A.d
        public void W(int playbackState) {
            if (playbackState == 4) {
                LoadingVideoFrameLayout.this.v(this);
                LoadingVideoFrameLayout.this.state = b.FINISH;
                LoadingVideoFrameLayout.this.getOnSelectParkVideoCompletionListener().invoke();
            }
        }

        @Override // J0.A.d
        public void b0(PlaybackException error) {
            C4448t.f(error, "error");
            jc.a.INSTANCE.d(error, "selectLandVideo playback error, file=" + this.f44634b, new Object[0]);
            LoadingVideoFrameLayout.this.n();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$e", "LJ0/A$d;", "", "playbackState", "Lza/G;", "W", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "b0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements A.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f44636b;

        e(String str) {
            this.f44636b = str;
        }

        @Override // J0.A.d
        public void W(int playbackState) {
            if (playbackState == 4) {
                LoadingVideoFrameLayout.this.v(this);
                LoadingVideoFrameLayout.this.state = b.FINISH;
                LoadingVideoFrameLayout.this.getOnSelectParkVideoCompletionListener().invoke();
            }
        }

        @Override // J0.A.d
        public void b0(PlaybackException error) {
            C4448t.f(error, "error");
            jc.a.INSTANCE.d(error, "selectSeaVideo playback error, file=" + this.f44636b, new Object[0]);
            LoadingVideoFrameLayout.this.n();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$f", "LJ0/A$d;", "", "playbackState", "Lza/G;", "W", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "b0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements A.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a<G> f44638b;

        f(a<G> aVar) {
            this.f44638b = aVar;
        }

        @Override // J0.A.d
        public void W(int playbackState) {
            if (playbackState == 4) {
                LoadingVideoFrameLayout.this.v(this);
                this.f44638b.invoke();
            }
        }

        @Override // J0.A.d
        public void b0(PlaybackException error) {
            C4448t.f(error, "error");
            LoadingVideoFrameLayout.this.v(this);
            this.f44638b.invoke();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$g", "LJ0/A$d;", "", "playbackState", "Lza/G;", "W", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "b0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements A.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a<G> f44640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a<G> f44641c;

        g(a<G> aVar, a<G> aVar2) {
            this.f44640b = aVar;
            this.f44641c = aVar2;
        }

        @Override // J0.A.d
        public void W(int playbackState) {
            if (playbackState == 4) {
                LoadingVideoFrameLayout.this.v(this);
                this.f44640b.invoke();
            }
        }

        @Override // J0.A.d
        public void b0(PlaybackException error) {
            C4448t.f(error, "error");
            LoadingVideoFrameLayout.this.v(this);
            jc.a.INSTANCE.d(error, "loading video playback error", new Object[0]);
            this.f44641c.invoke();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$h", "LJ0/A$d;", "Landroidx/media3/common/PlaybackException;", "error", "Lza/G;", "b0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements A.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f44643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a<G> f44644c;

        h(String str, a<G> aVar) {
            this.f44643b = str;
            this.f44644c = aVar;
        }

        @Override // J0.A.d
        public void b0(PlaybackException error) {
            C4448t.f(error, "error");
            LoadingVideoFrameLayout.this.v(this);
            ExoPlayer exoPlayer = LoadingVideoFrameLayout.this.player;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
            jc.a.INSTANCE.d(error, "selectAreaVideo playback error, file=" + this.f44643b, new Object[0]);
            this.f44644c.invoke();
        }
    }

    /* JADX INFO: compiled from: LoadingVideoFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/loading/LoadingVideoFrameLayout$i", "LJ0/A$d;", "", "playbackState", "Lza/G;", "W", "(I)V", "Landroidx/media3/common/PlaybackException;", "error", "b0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements A.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a<G> f44646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f44647c;

        i(a<G> aVar, String str) {
            this.f44646b = aVar;
            this.f44647c = str;
        }

        @Override // J0.A.d
        public void W(int playbackState) {
            if (playbackState == 4) {
                LoadingVideoFrameLayout.this.v(this);
                LoadingVideoFrameLayout.E(LoadingVideoFrameLayout.this, this.f44646b);
            }
        }

        @Override // J0.A.d
        public void b0(PlaybackException error) {
            C4448t.f(error, "error");
            LoadingVideoFrameLayout.this.v(this);
            ExoPlayer exoPlayer = LoadingVideoFrameLayout.this.player;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
            jc.a.INSTANCE.d(error, "zoomVideo playback error, file=" + this.f44647c, new Object[0]);
            this.f44646b.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingVideoFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        C4448t.f(context, "context");
        C4448t.f(attrs, "attrs");
        this.state = b.NONE;
        PlayerView playerView = new PlayerView(getContext());
        playerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        playerView.setUseController(false);
        playerView.setResizeMode(4);
        playerView.setShutterBackgroundColor(0);
        this.playerView = playerView;
        addView(playerView);
        setOnTouchListener(new View.OnTouchListener() { // from class: q9.W
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LoadingVideoFrameLayout.g(view, motionEvent);
            }
        });
        this.onParkSelectListener = new l() { // from class: q9.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoadingVideoFrameLayout.p((N) obj);
            }
        };
        this.onSelectParkVideoCompletionListener = new a() { // from class: q9.Y
            @Override // Ka.a
            public final Object invoke() {
                return LoadingVideoFrameLayout.r();
            }
        };
        this.onSelectParkVideoUnavailableListener = new a() { // from class: q9.Z
            @Override // Ka.a
            public final Object invoke() {
                return LoadingVideoFrameLayout.s();
            }
        };
        this.onParkSelectionReady = new l() { // from class: q9.a0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return LoadingVideoFrameLayout.q(((Boolean) obj).booleanValue());
            }
        };
        this.dayNight = Z7.e.DAY;
    }

    private final void A(Z7.e dayNight) {
        if (this.state.b(b.SELECT_PARK)) {
            return;
        }
        this.state = b.ZOOM_PARK;
        this.onParkSelectListener.invoke(N.TDS);
        String localFileName = dayNight.getSelectSeaVideo().getLocalFileName();
        p270u8.l.Companion companion = p270u8.l.INSTANCE;
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        if (companion.e(context, localFileName)) {
            setPlayerListener(new e(localFileName));
            Context context2 = getContext();
            C4448t.e(context2, "getContext(...)");
            G(companion.d(context2, dayNight.getSelectSeaVideo()), false);
            return;
        }
        jc.a.INSTANCE.g("selectSeaVideo cache missing, file=" + localFileName, new Object[0]);
        n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(final LoadingVideoFrameLayout loadingVideoFrameLayout, a<G> aVar) {
        loadingVideoFrameLayout.state = b.SELECT_PARK;
        String localFileName = loadingVideoFrameLayout.dayNight.getSelectAreaVideo().getLocalFileName();
        p270u8.l.Companion companion = p270u8.l.INSTANCE;
        Context context = loadingVideoFrameLayout.getContext();
        C4448t.e(context, "getContext(...)");
        if (!companion.e(context, localFileName)) {
            jc.a.INSTANCE.g("selectAreaVideo cache missing, file=" + localFileName, new Object[0]);
            aVar.invoke();
            return;
        }
        loadingVideoFrameLayout.setPlayerListener(loadingVideoFrameLayout.new h(localFileName, aVar));
        Context context2 = loadingVideoFrameLayout.getContext();
        C4448t.e(context2, "getContext(...)");
        loadingVideoFrameLayout.G(companion.d(context2, loadingVideoFrameLayout.dayNight.getSelectAreaVideo()), true);
        loadingVideoFrameLayout.onParkSelectionReady.invoke(Boolean.valueOf(loadingVideoFrameLayout.z(loadingVideoFrameLayout.dayNight)));
        loadingVideoFrameLayout.playerView.setOnTouchListener(new View.OnTouchListener() { // from class: q9.b0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LoadingVideoFrameLayout.F(this.f50416a, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(LoadingVideoFrameLayout loadingVideoFrameLayout, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return true;
        }
        loadingVideoFrameLayout.playerView.setOnTouchListener(null);
        if (motionEvent.getX() < view.getWidth() / 2.0f) {
            loadingVideoFrameLayout.A(loadingVideoFrameLayout.dayNight);
            return true;
        }
        loadingVideoFrameLayout.y(loadingVideoFrameLayout.dayNight);
        return true;
    }

    private final void G(Uri uri, boolean isLooping) {
        ExoPlayer exoPlayerW = w();
        exoPlayerW.T(isLooping ? 1 : 0);
        exoPlayerW.H0(u.b(uri));
        exoPlayerW.t();
        exoPlayerW.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        A.d dVar = this.currentListener;
        if (dVar != null) {
            v(dVar);
        }
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        this.state = b.FINISH;
        this.onSelectParkVideoUnavailableListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p(N it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(boolean z10) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s() {
        return G.f62060a;
    }

    private final void setPlayerListener(A.d listener) {
        ExoPlayer exoPlayerW = w();
        A.d dVar = this.currentListener;
        if (dVar != null) {
            exoPlayerW.m0(dVar);
        }
        this.currentListener = listener;
        exoPlayerW.h0(listener);
    }

    private final void u() {
        ExoPlayer exoPlayer;
        A.d dVar = this.currentListener;
        if (dVar != null && (exoPlayer = this.player) != null) {
            exoPlayer.m0(dVar);
        }
        this.currentListener = null;
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.a();
        }
        this.player = null;
        this.playerView.setPlayer(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(A.d listener) {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.m0(listener);
        }
        if (this.currentListener == listener) {
            this.currentListener = null;
        }
    }

    private final ExoPlayer w() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            return exoPlayer;
        }
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        ExoPlayer exoPlayerA = C5746u.a(context);
        this.player = exoPlayerA;
        this.playerView.setPlayer(exoPlayerA);
        return exoPlayerA;
    }

    private final void y(Z7.e dayNight) {
        if (this.state.b(b.SELECT_PARK)) {
            return;
        }
        this.state = b.ZOOM_PARK;
        this.onParkSelectListener.invoke(N.TDL);
        String localFileName = dayNight.getSelectLandVideo().getLocalFileName();
        p270u8.l.Companion companion = p270u8.l.INSTANCE;
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        if (companion.e(context, localFileName)) {
            setPlayerListener(new d(localFileName));
            Context context2 = getContext();
            C4448t.e(context2, "getContext(...)");
            G(companion.d(context2, dayNight.getSelectLandVideo()), false);
            return;
        }
        jc.a.INSTANCE.g("selectLandVideo cache missing, file=" + localFileName, new Object[0]);
        n();
    }

    private final boolean z(Z7.e dayNight) {
        N n10 = this.currentPark;
        int i10 = n10 == null ? -1 : c.f44632a[n10.ordinal()];
        if (i10 == 1) {
            y(dayNight);
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        A(dayNight);
        return true;
    }

    public final void B(a<G> listener) {
        C4448t.f(listener, "listener");
        this.state = b.START;
        setPlayerListener(new f(listener));
        Uri START_LOADING_VIDEO = f44611l;
        C4448t.e(START_LOADING_VIDEO, "START_LOADING_VIDEO");
        G(START_LOADING_VIDEO, false);
    }

    public final void C(a<G> completionListener, a<G> errorListener) {
        C4448t.f(completionListener, "completionListener");
        C4448t.f(errorListener, "errorListener");
        this.state = b.LOADING;
        setPlayerListener(new g(completionListener, errorListener));
        Uri LOADING_VIDEO = f44612m;
        C4448t.e(LOADING_VIDEO, "LOADING_VIDEO");
        G(LOADING_VIDEO, false);
    }

    public final void D(a<G> onEntryVideoUnavailable) {
        C4448t.f(onEntryVideoUnavailable, "onEntryVideoUnavailable");
        this.state = b.FINISH_LOADING;
        String localFileName = this.dayNight.getZoomVideo().getLocalFileName();
        p270u8.l.Companion companion = p270u8.l.INSTANCE;
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        if (companion.e(context, localFileName)) {
            setPlayerListener(new i(onEntryVideoUnavailable, localFileName));
            Context context2 = getContext();
            C4448t.e(context2, "getContext(...)");
            G(companion.d(context2, this.dayNight.getZoomVideo()), false);
            return;
        }
        jc.a.INSTANCE.g("zoomVideo cache missing, file=" + localFileName, new Object[0]);
        onEntryVideoUnavailable.invoke();
    }

    public final N getCurrentPark() {
        return this.currentPark;
    }

    public final Z7.e getDayNight() {
        return this.dayNight;
    }

    public final l<N, G> getOnParkSelectListener() {
        return this.onParkSelectListener;
    }

    public final l<Boolean, G> getOnParkSelectionReady() {
        return this.onParkSelectionReady;
    }

    public final a<G> getOnSelectParkVideoCompletionListener() {
        return this.onSelectParkVideoCompletionListener;
    }

    public final a<G> getOnSelectParkVideoUnavailableListener() {
        return this.onSelectParkVideoUnavailableListener;
    }

    public final b getState() {
        return this.state;
    }

    public final void m() {
        this.state = b.FINISH;
    }

    public final void o() {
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
        u();
    }

    public final void setCurrentPark(N n10) {
        this.currentPark = n10;
        if (this.state == b.SELECT_PARK) {
            z(this.dayNight);
        }
    }

    public final void setDayNight(Z7.e eVar) {
        C4448t.f(eVar, "<set-?>");
        this.dayNight = eVar;
    }

    public final void setOnParkSelectListener(l<? super N, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onParkSelectListener = lVar;
    }

    public final void setOnParkSelectionReady(l<? super Boolean, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onParkSelectionReady = lVar;
    }

    public final void setOnSelectParkVideoCompletionListener(a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onSelectParkVideoCompletionListener = aVar;
    }

    public final void setOnSelectParkVideoUnavailableListener(a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onSelectParkVideoUnavailableListener = aVar;
    }

    public final void t() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.m();
        }
    }

    public final void x() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.y();
        }
    }
}
