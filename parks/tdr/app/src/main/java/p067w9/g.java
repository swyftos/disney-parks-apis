package p067w9;

import K0.A;
import K0.u;
import U7.C1948t;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.k;

/* JADX INFO: compiled from: TutorialVideoContentView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u000fJ\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u000fJ\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0015\u0010\u000fR\"\u0010\u001b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lw9/g;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/media3/exoplayer/ExoPlayer;", "H", "()Landroidx/media3/exoplayer/ExoPlayer;", "Lza/G;", "J", "()V", "K", "L", "I", "G", "M", "onDetachedFromWindow", "y", "getPagePosition", "()I", "setPagePosition", "(I)V", "pagePosition", "", "z", "Z", "isVideoSet", "Lw9/e;", "A", "Lw9/e;", "getTutorialPage", "()Lw9/e;", "setTutorialPage", "(Lw9/e;)V", "tutorialPage", "Landroidx/media3/ui/PlayerView;", "B", "Lza/k;", "getPlayerView", "()Landroidx/media3/ui/PlayerView;", "playerView", "C", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class g extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private e tutorialPage;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final k playerView;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private ExoPlayer player;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private int pagePosition;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean isVideoSet;

    public /* synthetic */ g(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ExoPlayer H() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            return exoPlayer;
        }
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        ExoPlayer exoPlayerA = C1948t.a(context);
        this.player = exoPlayerA;
        getPlayerView().setPlayer(exoPlayerA);
        return exoPlayerA;
    }

    private final PlayerView getPlayerView() {
        return (PlayerView) this.playerView.getValue();
    }

    public final void G() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.m();
        }
    }

    public final void I() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.L(1L);
        }
    }

    public final void J() {
        e eVar;
        if (!this.isVideoSet && (eVar = this.tutorialPage) != null) {
            ExoPlayer exoPlayerH = H();
            exoPlayerH.I0(u.b(eVar.i()));
            exoPlayerH.t();
        }
        this.isVideoSet = true;
    }

    public final void K() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.y();
        }
    }

    public final void L() {
        this.isVideoSet = false;
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
    }

    public final void M() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.m();
        }
    }

    public final int getPagePosition() {
        return this.pagePosition;
    }

    public final e getTutorialPage() {
        return this.tutorialPage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.a();
        }
        this.player = null;
        getPlayerView().setPlayer((A) null);
    }

    public final void setPagePosition(int i) {
        this.pagePosition = i;
    }

    public final void setTutorialPage(e eVar) {
        this.tutorialPage = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.playerView = C1287j.e(this, R.id.video_tutorial);
        View.inflate(context, R.layout.custom_tutorial_content, this);
    }
}
