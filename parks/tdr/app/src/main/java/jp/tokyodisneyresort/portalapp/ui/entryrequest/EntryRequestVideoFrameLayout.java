package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import K0.A;
import U7.C1948t;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestVideoFrameLayout;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: EntryRequestVideoFrameLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0014\u0010\u0011R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestVideoFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/media3/exoplayer/ExoPlayer;", "g", "()Landroidx/media3/exoplayer/ExoPlayer;", "LK0/A$d;", "listener", "Lza/G;", "setPlayerListener", "(LK0/A$d;)V", "f", "()V", "h", "e", "onDetachedFromWindow", "a", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "Landroidx/media3/ui/PlayerView;", "b", "Landroidx/media3/ui/PlayerView;", "playerView", "c", "LK0/A$d;", "currentListener", "Lkotlin/Function0;", "d", "LKa/a;", "getOnCompletionListener", "()LKa/a;", "setOnCompletionListener", "(LKa/a;)V", "onCompletionListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestVideoFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private ExoPlayer player;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PlayerView playerView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private A.d currentListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Ka.a<G> onCompletionListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntryRequestVideoFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        C1346t.f(context, "context");
        C1346t.f(attrs, "attrs");
        this.onCompletionListener = new Ka.a() { // from class: W8.x1
            @Override // Ka.a
            public final Object invoke() {
                return EntryRequestVideoFrameLayout.d();
            }
        };
        PlayerView playerView = new PlayerView(getContext());
        playerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        playerView.setUseController(false);
        playerView.setResizeMode(4);
        playerView.setShutterBackgroundColor(0);
        this.playerView = playerView;
        addView(playerView);
        setOnTouchListener(new View.OnTouchListener() { // from class: W8.y1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return EntryRequestVideoFrameLayout.c(view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d() {
        return G.a;
    }

    private final void f() {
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

    private final ExoPlayer g() {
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
        ExoPlayer exoPlayerG = g();
        A.d dVar = this.currentListener;
        if (dVar != null) {
            exoPlayerG.l0(dVar);
        }
        this.currentListener = listener;
        exoPlayerG.a0(listener);
    }

    public final void e() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.m();
        }
    }

    public final Ka.a<G> getOnCompletionListener() {
        return this.onCompletionListener;
    }

    public final void h() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.y();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    public final void setOnCompletionListener(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onCompletionListener = aVar;
    }
}
