package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import J0.A;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestVideoFrameLayout;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5746u;
import p337za.G;

/* JADX INFO: compiled from: EntryRequestVideoFrameLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0014\u0010\u0011R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestVideoFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/media3/exoplayer/ExoPlayer;", "g", "()Landroidx/media3/exoplayer/ExoPlayer;", "LJ0/A$d;", "listener", "Lza/G;", "setPlayerListener", "(LJ0/A$d;)V", "f", "()V", "h", "e", "onDetachedFromWindow", "a", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "Landroidx/media3/ui/PlayerView;", "b", "Landroidx/media3/ui/PlayerView;", "playerView", "c", "LJ0/A$d;", "currentListener", "Lkotlin/Function0;", "d", "LKa/a;", "getOnCompletionListener", "()LKa/a;", "setOnCompletionListener", "(LKa/a;)V", "onCompletionListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestVideoFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ExoPlayer player;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PlayerView playerView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private A.d currentListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onCompletionListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntryRequestVideoFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        C4448t.f(context, "context");
        C4448t.f(attrs, "attrs");
        this.onCompletionListener = new Ka.a() { // from class: V8.x1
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
        setOnTouchListener(new View.OnTouchListener() { // from class: V8.y1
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
        return G.f62060a;
    }

    private final void f() {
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

    private final ExoPlayer g() {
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

    private final void setPlayerListener(A.d listener) {
        ExoPlayer exoPlayerG = g();
        A.d dVar = this.currentListener;
        if (dVar != null) {
            exoPlayerG.m0(dVar);
        }
        this.currentListener = listener;
        exoPlayerG.h0(listener);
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
        C4448t.f(aVar, "<set-?>");
        this.onCompletionListener = aVar;
    }
}
