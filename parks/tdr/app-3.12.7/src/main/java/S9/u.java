package S9;

import J0.A;
import android.content.Context;
import android.graphics.ColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.DragDownScaleLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.R0;
import p337za.G;

/* JADX INFO: compiled from: PhotoDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 r2\u00020\u0001:\u0002stB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001e\u0010\u0010R\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u00105R\u001b\u00109\u001a\u00020-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010)\u001a\u0004\b8\u00100R\u001b\u0010>\u001a\u00020:8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010)\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010)\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010)\u001a\u0004\bF\u0010GR\u001b\u0010K\u001a\u00020?8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010)\u001a\u0004\bJ\u0010BR\u001b\u0010N\u001a\u00020?8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010)\u001a\u0004\bM\u0010BR\"\u0010S\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010\r\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010\u001dR\u0016\u0010U\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010\rR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010TR\u0016\u0010X\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\rR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010)\u001a\u0004\b[\u0010\\R(\u0010e\u001a\b\u0012\u0004\u0012\u00020\f0^8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR.\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR(\u0010q\u001a\b\u0012\u0004\u0012\u00020\f0^8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010`\u001a\u0004\bo\u0010b\"\u0004\bp\u0010d¨\u0006u"}, d2 = {"LS9/u;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LJ0/A;", "player", "Lza/G;", "Z", "(LJ0/A;)V", "O", "()V", "", "alpha", "setAlphaWithoutPhoto", "(F)V", "V", "Y", "LS9/u$b;", "P", "()LS9/u$b;", "", "clearPlaybackState", "W", "(Z)V", "onDetachedFromWindow", "", "y", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "Landroid/view/View;", "z", "Lza/k;", "getBackground", "()Landroid/view/View;", "background", "Landroid/widget/FrameLayout;", "A", "getThumbnailLayout", "()Landroid/widget/FrameLayout;", "thumbnailLayout", "Landroid/widget/ImageView;", "B", "getThumbnail", "()Landroid/widget/ImageView;", "thumbnail", "C", "getVideoLayout", "videoLayout", "Landroidx/media3/ui/PlayerView;", "D", "getVideo", "()Landroidx/media3/ui/PlayerView;", "video", "Landroid/widget/TextView;", "E", "getDiscardedVideoText", "()Landroid/widget/TextView;", "discardedVideoText", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "F", "getCheckBox", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "checkBox", "G", "getPurchasedMessage", "purchasedMessage", "H", "getDiscardedPhotoText", "discardedPhotoText", "I", "Q", "()Z", "setPlayOpenAnimation", "isPlayOpenAnimation", "J", "hasVideoPlaybackState", "", "videoPlaybackPositionMs", "shouldResumeVideo", "Ljp/tokyodisneyresort/portalapp/ui/common/DragDownScaleLayout;", "i0", "getDragDownScaleLayout", "()Ljp/tokyodisneyresort/portalapp/ui/common/DragDownScaleLayout;", "dragDownScaleLayout", "Lkotlin/Function0;", "j0", "LKa/a;", "getOnPhotoDragDown", "()LKa/a;", "setOnPhotoDragDown", "(LKa/a;)V", "onPhotoDragDown", "Lkotlin/Function1;", "k0", "LKa/l;", "getOnChangeDragDownDiffRate", "()LKa/l;", "setOnChangeDragDownDiffRate", "(LKa/l;)V", "onChangeDragDownDiffRate", "l0", "getOnOpenAnimationFinished", "setOnOpenAnimationFinished", "onOpenAnimationFinished", "m0", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final p337za.k thumbnailLayout;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final p337za.k thumbnail;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final p337za.k videoLayout;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final p337za.k video;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final p337za.k discardedVideoText;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final p337za.k checkBox;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final p337za.k purchasedMessage;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final p337za.k discardedPhotoText;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private boolean isPlayOpenAnimation;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean hasVideoPlaybackState;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private long videoPlaybackPositionMs;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private boolean shouldResumeVideo;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private final p337za.k dragDownScaleLayout;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onPhotoDragDown;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super Float, G> onChangeDragDownDiffRate;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onOpenAnimationFinished;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public String id;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final p337za.k background;

    /* JADX INFO: renamed from: S9.u$b, reason: from toString */
    /* JADX INFO: compiled from: PhotoDetailView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"LS9/u$b;", "", "", "positionMs", "", "shouldPlay", "<init>", "(JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class VideoPlaybackState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final long positionMs;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean shouldPlay;

        public VideoPlaybackState(long j10, boolean z10) {
            this.positionMs = j10;
            this.shouldPlay = z10;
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

    public /* synthetic */ u(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static G K(u uVar, float f10) {
        uVar.onChangeDragDownDiffRate.invoke(Float.valueOf(f10));
        return G.f62060a;
    }

    public static G L(u uVar) {
        uVar.onPhotoDragDown.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(u uVar, Context context, boolean z10) {
        if (z10) {
            uVar.getThumbnail().setColorFilter(R0.a(R$color.black_alpha30, context));
            uVar.getVideo().setForeground(R0.b(R$color.black_alpha30, context));
        } else {
            uVar.getThumbnail().setColorFilter((ColorFilter) null);
            uVar.getVideo().setForeground(null);
        }
        return G.f62060a;
    }

    private final void O() {
        this.hasVideoPlaybackState = false;
        this.videoPlaybackPositionMs = 0L;
        this.shouldResumeVideo = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(float f10) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T() {
        return G.f62060a;
    }

    public static /* synthetic */ void X(u uVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        uVar.W(z10);
    }

    private final void Z(A player) {
        this.hasVideoPlaybackState = true;
        this.videoPlaybackPositionMs = player.R0();
        this.shouldResumeVideo = player.v0();
    }

    private final DragDownScaleLayout getDragDownScaleLayout() {
        return (DragDownScaleLayout) this.dragDownScaleLayout.getValue();
    }

    public final VideoPlaybackState P() {
        if (!this.hasVideoPlaybackState) {
            return null;
        }
        VideoPlaybackState videoPlaybackState = new VideoPlaybackState(this.videoPlaybackPositionMs, this.shouldResumeVideo);
        O();
        return videoPlaybackState;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final boolean getIsPlayOpenAnimation() {
        return this.isPlayOpenAnimation;
    }

    public final void V() {
        A player = getVideo().getPlayer();
        if (getVideo().getVisibility() != 0 || player == null) {
            O();
        } else {
            Z(player);
            player.m();
        }
    }

    public final void W(boolean clearPlaybackState) {
        A player = getVideo().getPlayer();
        if (clearPlaybackState) {
            O();
        } else if (player != null && getVideo().getVisibility() == 0) {
            Z(player);
        }
        if (player != null) {
            player.a();
        }
        getVideo().setPlayer(null);
    }

    public final void Y() {
        A player = getVideo().getPlayer();
        if (player != null && getVideo().getVisibility() == 0) {
            if (this.shouldResumeVideo) {
                player.y();
            }
            O();
        }
    }

    @Override // android.view.View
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

    @Override // android.view.View
    public final String getId() {
        String str = this.id;
        if (str != null) {
            return str;
        }
        C4448t.w("id");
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

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        X(this, false, 1, null);
    }

    public final void setAlphaWithoutPhoto(float alpha) {
        getBackground().setAlpha(alpha);
        getCheckBox().setAlpha(alpha);
        getPurchasedMessage().setAlpha(alpha);
    }

    public final void setId(String str) {
        C4448t.f(str, "<set-?>");
        this.id = str;
    }

    public final void setOnChangeDragDownDiffRate(Ka.l<? super Float, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onChangeDragDownDiffRate = lVar;
    }

    public final void setOnOpenAnimationFinished(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onOpenAnimationFinished = aVar;
    }

    public final void setOnPhotoDragDown(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onPhotoDragDown = aVar;
    }

    public final void setPlayOpenAnimation(boolean z10) {
        this.isPlayOpenAnimation = z10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.background = C4382l.e(this, R$id.background);
        this.thumbnailLayout = C4382l.e(this, R$id.photo_image_layout);
        this.thumbnail = C4382l.e(this, R$id.photo_image);
        this.videoLayout = C4382l.e(this, R$id.photo_detail_video_layout);
        this.video = C4382l.e(this, R$id.photo_detail_video);
        this.discardedVideoText = C4382l.e(this, R$id.discarded_video_text);
        this.checkBox = C4382l.e(this, R$id.check_box);
        this.purchasedMessage = C4382l.e(this, R$id.purchased_message);
        this.discardedPhotoText = C4382l.e(this, R$id.discarded_photo_text);
        this.dragDownScaleLayout = C4382l.e(this, R$id.drag_down_scale_layout);
        this.onPhotoDragDown = new Ka.a() { // from class: S9.o
            @Override // Ka.a
            public final Object invoke() {
                return u.T();
            }
        };
        this.onChangeDragDownDiffRate = new Ka.l() { // from class: S9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return u.R(((Float) obj).floatValue());
            }
        };
        this.onOpenAnimationFinished = new Ka.a() { // from class: S9.q
            @Override // Ka.a
            public final Object invoke() {
                return u.S();
            }
        };
        View.inflate(context, R$layout.view_photo_detail, this);
        DragDownScaleLayout dragDownScaleLayout = getDragDownScaleLayout();
        dragDownScaleLayout.setOnDragDown(new Ka.a() { // from class: S9.r
            @Override // Ka.a
            public final Object invoke() {
                return u.L(this.f11210a);
            }
        });
        dragDownScaleLayout.setOnChangeDragDownDiffRate(new Ka.l() { // from class: S9.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return u.K(this.f11211a, ((Float) obj).floatValue());
            }
        });
        getCheckBox().setOnCheckedChanged(new Ka.l() { // from class: S9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return u.N(this.f11212a, context, ((Boolean) obj).booleanValue());
            }
        });
    }
}
