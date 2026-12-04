package T9;

import K0.A;
import U7.P0;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.DragDownScaleLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: PhotoDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 t2\u00020\u0001:\u0002uvB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001e\u0010\u0010R\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u00105R\u001b\u00109\u001a\u00020-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010)\u001a\u0004\b8\u00100R\u001b\u0010>\u001a\u00020:8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010)\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010)\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010)\u001a\u0004\bF\u0010GR\u001b\u0010K\u001a\u00020?8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010)\u001a\u0004\bJ\u0010BR\u001b\u0010N\u001a\u00020?8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010)\u001a\u0004\bM\u0010BR\"\u0010T\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010\u001dR\u0016\u0010V\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010PR\u0016\u0010Y\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010UR\u0016\u0010Z\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010PR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010)\u001a\u0004\b]\u0010^R(\u0010g\u001a\b\u0012\u0004\u0012\u00020\f0`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR.\u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR(\u0010s\u001a\b\u0012\u0004\u0012\u00020\f0`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010b\u001a\u0004\bq\u0010d\"\u0004\br\u0010f¨\u0006w"}, d2 = {"LT9/u;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LK0/A;", "player", "Lza/G;", "X", "(LK0/A;)V", "N", "()V", "", "alpha", "setAlphaWithoutPhoto", "(F)V", "T", "W", "LT9/u$b;", "O", "()LT9/u$b;", "", "clearPlaybackState", "U", "(Z)V", "onDetachedFromWindow", "", "y", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "Landroid/view/View;", "z", "Lza/k;", "getBackground", "()Landroid/view/View;", "background", "Landroid/widget/FrameLayout;", "A", "getThumbnailLayout", "()Landroid/widget/FrameLayout;", "thumbnailLayout", "Landroid/widget/ImageView;", "B", "getThumbnail", "()Landroid/widget/ImageView;", "thumbnail", "C", "getVideoLayout", "videoLayout", "Landroidx/media3/ui/PlayerView;", "D", "getVideo", "()Landroidx/media3/ui/PlayerView;", "video", "Landroid/widget/TextView;", "E", "getDiscardedVideoText", "()Landroid/widget/TextView;", "discardedVideoText", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "F", "getCheckBox", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "checkBox", "G", "getPurchasedMessage", "purchasedMessage", "H", "getDiscardedPhotoText", "discardedPhotoText", "I", "Z", "P", "()Z", "setPlayOpenAnimation", "isPlayOpenAnimation", "J", "hasVideoPlaybackState", "", "V", "videoPlaybackPositionMs", "shouldResumeVideo", "Ljp/tokyodisneyresort/portalapp/ui/common/DragDownScaleLayout;", "i0", "getDragDownScaleLayout", "()Ljp/tokyodisneyresort/portalapp/ui/common/DragDownScaleLayout;", "dragDownScaleLayout", "Lkotlin/Function0;", "j0", "LKa/a;", "getOnPhotoDragDown", "()LKa/a;", "setOnPhotoDragDown", "(LKa/a;)V", "onPhotoDragDown", "Lkotlin/Function1;", "k0", "LKa/l;", "getOnChangeDragDownDiffRate", "()LKa/l;", "setOnChangeDragDownDiffRate", "(LKa/l;)V", "onChangeDragDownDiffRate", "l0", "getOnOpenAnimationFinished", "setOnOpenAnimationFinished", "onOpenAnimationFinished", "m0", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class u extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final p079za.k thumbnailLayout;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final p079za.k thumbnail;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final p079za.k videoLayout;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final p079za.k video;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final p079za.k discardedVideoText;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final p079za.k checkBox;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final p079za.k purchasedMessage;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final p079za.k discardedPhotoText;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean isPlayOpenAnimation;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private boolean hasVideoPlaybackState;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private long videoPlaybackPositionMs;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private boolean shouldResumeVideo;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final p079za.k dragDownScaleLayout;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private Ka.a<G> onPhotoDragDown;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private Ka.l<? super Float, G> onChangeDragDownDiffRate;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private Ka.a<G> onOpenAnimationFinished;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public String id;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final p079za.k background;

    /* JADX INFO: renamed from: T9.u$b, reason: from toString */
    /* JADX INFO: compiled from: PhotoDetailView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"LT9/u$b;", "", "", "positionMs", "", "shouldPlay", "<init>", "(JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class VideoPlaybackState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final long positionMs;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final boolean shouldPlay;

        public VideoPlaybackState(long j, boolean z) {
            this.positionMs = j;
            this.shouldPlay = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getPositionMs() {
            return this.positionMs;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShouldPlay() {
            return this.shouldPlay;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoPlaybackState)) {
                return false;
            }
            VideoPlaybackState videoPlaybackState = (VideoPlaybackState) other;
            return this.positionMs == videoPlaybackState.positionMs && this.shouldPlay == videoPlaybackState.shouldPlay;
        }

        public int hashCode() {
            return (Long.hashCode(this.positionMs) * 31) + Boolean.hashCode(this.shouldPlay);
        }

        public String toString() {
            return "VideoPlaybackState(positionMs=" + this.positionMs + ", shouldPlay=" + this.shouldPlay + ")";
        }
    }

    public /* synthetic */ u(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static G J(u uVar, float f) {
        uVar.onChangeDragDownDiffRate.invoke(Float.valueOf(f));
        return G.a;
    }

    public static G K(u uVar) {
        uVar.onPhotoDragDown.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(u uVar, Context context, boolean z) {
        if (z) {
            uVar.getThumbnail().setColorFilter(P0.a(R.color.black_alpha30, context));
            uVar.getVideo().setForeground(P0.b(R.color.black_alpha30, context));
        } else {
            uVar.getThumbnail().setColorFilter((ColorFilter) null);
            uVar.getVideo().setForeground(null);
        }
        return G.a;
    }

    private final void N() {
        this.hasVideoPlaybackState = false;
        this.videoPlaybackPositionMs = 0L;
        this.shouldResumeVideo = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(float f) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S() {
        return G.a;
    }

    public static /* synthetic */ void V(u uVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        uVar.U(z);
    }

    private final void X(A player) {
        this.hasVideoPlaybackState = true;
        this.videoPlaybackPositionMs = player.R0();
        this.shouldResumeVideo = player.w0();
    }

    private final DragDownScaleLayout getDragDownScaleLayout() {
        return (DragDownScaleLayout) this.dragDownScaleLayout.getValue();
    }

    public final VideoPlaybackState O() {
        if (!this.hasVideoPlaybackState) {
            return null;
        }
        VideoPlaybackState videoPlaybackState = new VideoPlaybackState(this.videoPlaybackPositionMs, this.shouldResumeVideo);
        N();
        return videoPlaybackState;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final boolean getIsPlayOpenAnimation() {
        return this.isPlayOpenAnimation;
    }

    public final void T() {
        A player = getVideo().getPlayer();
        if (getVideo().getVisibility() != 0 || player == null) {
            N();
        } else {
            X(player);
            player.m();
        }
    }

    public final void U(boolean clearPlaybackState) {
        A player = getVideo().getPlayer();
        if (clearPlaybackState) {
            N();
        } else if (player != null && getVideo().getVisibility() == 0) {
            X(player);
        }
        if (player != null) {
            player.a();
        }
        getVideo().setPlayer((A) null);
    }

    public final void W() {
        A player = getVideo().getPlayer();
        if (player != null && getVideo().getVisibility() == 0) {
            if (this.shouldResumeVideo) {
                player.y();
            }
            N();
        }
    }

    public final View getBackground() {
        return (View) this.background.getValue();
    }

    public final OlcCheckBox getCheckBox() {
        return (OlcCheckBox) this.checkBox.getValue();
    }

    public final TextView getDiscardedPhotoText() {
        return (TextView) this.discardedPhotoText.getValue();
    }

    public final TextView getDiscardedVideoText() {
        return (TextView) this.discardedVideoText.getValue();
    }

    public final String getId() {
        String str = this.id;
        if (str != null) {
            return str;
        }
        C1346t.w("id");
        return null;
    }

    public final Ka.l<Float, G> getOnChangeDragDownDiffRate() {
        return this.onChangeDragDownDiffRate;
    }

    public final Ka.a<G> getOnOpenAnimationFinished() {
        return this.onOpenAnimationFinished;
    }

    public final Ka.a<G> getOnPhotoDragDown() {
        return this.onPhotoDragDown;
    }

    public final TextView getPurchasedMessage() {
        return (TextView) this.purchasedMessage.getValue();
    }

    public final ImageView getThumbnail() {
        return (ImageView) this.thumbnail.getValue();
    }

    public final FrameLayout getThumbnailLayout() {
        return (FrameLayout) this.thumbnailLayout.getValue();
    }

    public final PlayerView getVideo() {
        return (PlayerView) this.video.getValue();
    }

    public final FrameLayout getVideoLayout() {
        return (FrameLayout) this.videoLayout.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        V(this, false, 1, null);
    }

    public final void setAlphaWithoutPhoto(float alpha) {
        getBackground().setAlpha(alpha);
        getCheckBox().setAlpha(alpha);
        getPurchasedMessage().setAlpha(alpha);
    }

    public final void setId(String str) {
        C1346t.f(str, "<set-?>");
        this.id = str;
    }

    public final void setOnChangeDragDownDiffRate(Ka.l<? super Float, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onChangeDragDownDiffRate = lVar;
    }

    public final void setOnOpenAnimationFinished(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onOpenAnimationFinished = aVar;
    }

    public final void setOnPhotoDragDown(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onPhotoDragDown = aVar;
    }

    public final void setPlayOpenAnimation(boolean z) {
        this.isPlayOpenAnimation = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public u(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.background = C1287j.e(this, R.id.background);
        this.thumbnailLayout = C1287j.e(this, R.id.photo_image_layout);
        this.thumbnail = C1287j.e(this, R.id.photo_image);
        this.videoLayout = C1287j.e(this, R.id.photo_detail_video_layout);
        this.video = C1287j.e(this, R.id.photo_detail_video);
        this.discardedVideoText = C1287j.e(this, R.id.discarded_video_text);
        this.checkBox = C1287j.e(this, R.id.check_box);
        this.purchasedMessage = C1287j.e(this, R.id.purchased_message);
        this.discardedPhotoText = C1287j.e(this, R.id.discarded_photo_text);
        this.dragDownScaleLayout = C1287j.e(this, R.id.drag_down_scale_layout);
        this.onPhotoDragDown = new Ka.a() { // from class: T9.o
            @Override // Ka.a
            public final Object invoke() {
                return u.S();
            }
        };
        this.onChangeDragDownDiffRate = new Ka.l() { // from class: T9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return u.Q(((Float) obj).floatValue());
            }
        };
        this.onOpenAnimationFinished = new Ka.a() { // from class: T9.q
            @Override // Ka.a
            public final Object invoke() {
                return u.R();
            }
        };
        View.inflate(context, R.layout.view_photo_detail, this);
        DragDownScaleLayout dragDownScaleLayout = getDragDownScaleLayout();
        dragDownScaleLayout.setOnDragDown(new Ka.a() { // from class: T9.r
            @Override // Ka.a
            public final Object invoke() {
                return u.K(this.a);
            }
        });
        dragDownScaleLayout.setOnChangeDragDownDiffRate(new Ka.l() { // from class: T9.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return u.J(this.a, ((Float) obj).floatValue());
            }
        });
        getCheckBox().setOnCheckedChanged(new Ka.l() { // from class: T9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return u.M(this.a, context, ((Boolean) obj).booleanValue());
            }
        });
    }
}
