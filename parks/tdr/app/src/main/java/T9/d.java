package T9;

import K0.A;
import K0.L;
import S9.N;
import S9.PhotoItem;
import U7.C1948t;
import U7.P0;
import U7.l1;
import U7.q1;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import com.bumptech.glide.load.engine.GlideException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.Z;
import n0.J;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: PhotoDetailPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00182\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010#\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u00103\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000e0+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R6\u0010=\u001a\b\u0012\u0004\u0012\u000205042\f\u00106\u001a\b\u0012\u0004\u0012\u000205048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010@\u001a\b\u0012\u0004\u0012\u000205048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00108\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R*\u0010B\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010I\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010A\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER\"\u0010M\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010A\u001a\u0004\bK\u0010C\"\u0004\bL\u0010ER$\u0010U\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010PR\u0018\u0010Z\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006["}, d2 = {"LT9/d;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "view", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "Landroid/view/View;", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "o", "e", "(Ljava/lang/Object;)I", "c", "Landroid/content/Context;", "LS9/N;", "LS9/N;", "w", "()LS9/N;", "E", "(LS9/N;)V", "photoItemListener", "Lkotlin/Function0;", "LKa/a;", "getOnPhotoDragDownListener", "()LKa/a;", "D", "(LKa/a;)V", "onPhotoDragDownListener", "Lkotlin/Function1;", "", "f", "LKa/l;", "getOnPhotoDragDownDiffRateListener", "()LKa/l;", "C", "(LKa/l;)V", "onPhotoDragDownDiffRateListener", "", "LS9/M;", "value", "g", "Ljava/util/List;", "x", "()Ljava/util/List;", "F", "(Ljava/util/List;)V", "photos", "getSelectedPhotos", "G", "selectedPhotos", "Z", "isShowCheckBox", "()Z", "H", "(Z)V", "j", "getShowPurchaseLabel", "I", "showPurchaseLabel", "k", "getUseWatermarkImage", "J", "useWatermarkImage", "LT9/u;", "l", "LT9/u;", "y", "()LT9/u;", "setPrimaryView", "(LT9/u;)V", "primaryView", "m", "latestPrimaryView", "n", "Ljava/lang/Integer;", "latestPrimaryViewIndex", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class d extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private N photoItemListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Ka.a<G> onPhotoDragDownListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Ka.l<? super Float, G> onPhotoDragDownDiffRateListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private List<PhotoItem> selectedPhotos;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isShowCheckBox;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean showPurchaseLabel;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean useWatermarkImage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private u primaryView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private u latestPrimaryView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Integer latestPrimaryViewIndex;

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class b implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ d b;
        final /* synthetic */ PhotoItem c;

        public b(View view, d dVar, PhotoItem photoItem) {
            this.a = view;
            this.b = dVar;
            this.c = photoItem;
        }

        @Override // java.lang.Runnable
        public final void run() {
            N photoItemListener = this.b.getPhotoItemListener();
            if (photoItemListener != null) {
                photoItemListener.c(this.c);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ OlcCheckBox a;
        final /* synthetic */ PhotoItem b;
        final /* synthetic */ d c;

        public c(OlcCheckBox olcCheckBox, PhotoItem photoItem, d dVar) {
            this.a = olcCheckBox;
            this.b = photoItem;
            this.c = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.setError(this.b.q());
            N photoItemListener = this.c.getPhotoItemListener();
            if (photoItemListener != null) {
                photoItemListener.b(this.a.e(), this.b);
            }
        }
    }

    /* JADX INFO: renamed from: T9.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class ViewOnClickListenerC0045d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ u b;

        /* JADX INFO: renamed from: T9.d$d$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ ViewOnClickListenerC0045d b;

            public a(View view, ViewOnClickListenerC0045d viewOnClickListenerC0045d) {
                this.a = view;
                this.b = viewOnClickListenerC0045d;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public ViewOnClickListenerC0045d(View view, u uVar) {
            this.a = view;
            this.b = uVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            A player = this.b.getVideo().getPlayer();
            if (player == null) {
                return;
            }
            if (player.J0()) {
                player.m();
            } else {
                player.y();
            }
        }
    }

    /* JADX INFO: compiled from: PhotoDetailPagerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"T9/d$e", "LK0/A$d;", "LK0/L;", "videoSize", "Lza/G;", "f", "(LK0/L;)V", "Y", "()V", "Landroidx/media3/common/PlaybackException;", "error", "a0", "(Landroidx/media3/common/PlaybackException;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements A.d {
        final /* synthetic */ u a;

        e(u uVar) {
            this.a = uVar;
        }

        public void Y() {
            this.a.getThumbnailLayout().setVisibility(4);
            this.a.getThumbnail().setVisibility(4);
        }

        public void a0(PlaybackException error) {
            C1346t.f(error, "error");
            this.a.getVideo().setVisibility(8);
            this.a.getVideoLayout().setVisibility(8);
            this.a.getThumbnail().setVisibility(0);
            this.a.getThumbnailLayout().setVisibility(0);
        }

        public void f(L videoSize) {
            C1346t.f(videoSize, "videoSize");
            if (videoSize.a <= 0 || videoSize.b <= 0) {
                return;
            }
            ConstraintLayout parent = this.a.getVideoLayout().getParent();
            C1346t.d(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            ConstraintLayout constraintLayout = parent;
            FrameLayout videoLayout = this.a.getVideoLayout();
            ConstraintLayout.b layoutParams = videoLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar = layoutParams;
            bVar.I = videoSize.a + ":" + videoSize.b;
            bVar.j = -1;
            bVar.i = constraintLayout.getId();
            videoLayout.setLayoutParams(bVar);
        }
    }

    /* JADX INFO: compiled from: PhotoDetailPagerAdapter.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"T9/d$f", "LN3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LO3/i;", "target", "", "isFirstResource", "k", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LO3/i;Z)Z", "resource", "Lx3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LO3/i;Lx3/a;Z)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements N3.h<Drawable> {
        final /* synthetic */ u a;
        final /* synthetic */ d b;
        final /* synthetic */ PhotoItem c;

        /* JADX INFO: compiled from: View.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        public static final class a implements Runnable {
            final /* synthetic */ View a;
            final /* synthetic */ d b;
            final /* synthetic */ PhotoItem c;

            public a(View view, d dVar, PhotoItem photoItem) {
                this.a = view;
                this.b = dVar;
                this.c = photoItem;
            }

            @Override // java.lang.Runnable
            public final void run() {
                N photoItemListener = this.b.getPhotoItemListener();
                if (photoItemListener != null) {
                    photoItemListener.c(this.c);
                }
            }
        }

        /* JADX INFO: compiled from: View.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        public static final class b implements Runnable {
            final /* synthetic */ View a;
            final /* synthetic */ d b;
            final /* synthetic */ PhotoItem c;

            public b(View view, d dVar, PhotoItem photoItem) {
                this.a = view;
                this.b = dVar;
                this.c = photoItem;
            }

            @Override // java.lang.Runnable
            public final void run() {
                N photoItemListener = this.b.getPhotoItemListener();
                if (photoItemListener != null) {
                    photoItemListener.c(this.c);
                }
            }
        }

        f(u uVar, d dVar, PhotoItem photoItem) {
            this.a = uVar;
            this.b = dVar;
            this.c = photoItem;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean f(Drawable resource, Object model, O3.i<Drawable> target, x3.a dataSource, boolean isFirstResource) {
            C1346t.f(resource, "resource");
            C1346t.f(model, "model");
            C1346t.f(target, "target");
            C1346t.f(dataSource, "dataSource");
            this.c.C(true);
            this.a.getCheckBox().setAvailable(this.c.z());
            ImageView thumbnail = this.a.getThumbnail();
            J.a(thumbnail, new b(thumbnail, this.b, this.c));
            return false;
        }

        public boolean k(GlideException e, Object model, O3.i<Drawable> target, boolean isFirstResource) {
            C1346t.f(target, "target");
            ImageView thumbnail = this.a.getThumbnail();
            J.a(thumbnail, new a(thumbnail, this.b, this.c));
            return false;
        }
    }

    public d(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.onPhotoDragDownListener = new Ka.a() { // from class: T9.b
            @Override // Ka.a
            public final Object invoke() {
                return d.B();
            }
        };
        this.onPhotoDragDownDiffRateListener = new Ka.l() { // from class: T9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return d.A(((Float) obj).floatValue());
            }
        };
        this.photos = C1321q.k();
        this.selectedPhotos = C1321q.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A(float f2) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G z(u uVar, Uri uri) {
        uVar.U(false);
        u.VideoPlaybackState videoPlaybackStateO = uVar.O();
        uVar.getVideoLayout().setVisibility(0);
        uVar.getVideo().setVisibility(0);
        Context context = uVar.getContext();
        C1346t.e(context, "getContext(...)");
        ExoPlayer exoPlayerA = C1948t.a(context);
        uVar.getVideo().setPlayer(exoPlayerA);
        exoPlayerA.a0(new e(uVar));
        exoPlayerA.I0(K0.u.b(uri));
        if (videoPlaybackStateO != null) {
            exoPlayerA.L(videoPlaybackStateO.getPositionMs());
        }
        exoPlayerA.t();
        if (videoPlaybackStateO == null || videoPlaybackStateO.getShouldPlay()) {
            exoPlayerA.y();
        }
        return G.a;
    }

    public final void C(Ka.l<? super Float, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onPhotoDragDownDiffRateListener = lVar;
    }

    public final void D(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onPhotoDragDownListener = aVar;
    }

    public final void E(N n) {
        this.photoItemListener = n;
    }

    public final void F(List<PhotoItem> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.photos, value)) {
            return;
        }
        this.photos = value;
        j();
    }

    public final void G(List<PhotoItem> list) {
        C1346t.f(list, "<set-?>");
        this.selectedPhotos = list;
    }

    public final void H(boolean z) {
        if (this.isShowCheckBox == z) {
            return;
        }
        this.isShowCheckBox = z;
        j();
    }

    public final void I(boolean z) {
        this.showPurchaseLabel = z;
    }

    public final void J(boolean z) {
        this.useWatermarkImage = z;
    }

    public void a(ViewGroup container, int position, Object view) {
        C1346t.f(container, "container");
        C1346t.f(view, "view");
        u uVar = view instanceof u ? (u) view : null;
        if (uVar != null) {
            u.V(uVar, false, 1, null);
        }
        container.removeView((View) view);
    }

    public int d() {
        return this.photos.size();
    }

    public int e(Object object) {
        C1346t.f(object, "object");
        return -2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T9.u, android.view.View, java.lang.Object] */
    public Object h(ViewGroup container, int position) {
        String photoImageUrl;
        String previewVideoUrl;
        final Uri uri;
        String downloadImageUrl;
        C1346t.f(container, "container");
        PhotoItem photoItem = this.photos.get(position);
        final ?? uVar = new u(this.context, null, 0, 6, null);
        uVar.setId(photoItem.p());
        if (photoItem.y()) {
            uVar.getThumbnail().setImageResource(R.drawable.img_photo_op_large_in_preparation);
            ImageView thumbnail = uVar.getThumbnail();
            J.a(thumbnail, new b(thumbnail, this, photoItem));
        } else {
            if (C1346t.a(photoItem.getCancelRidePhotoLink(), Boolean.TRUE)) {
                photoImageUrl = photoItem.getFacilityImageUrl();
            } else {
                photoImageUrl = this.useWatermarkImage ? photoItem.getPhotoImageUrl() : photoItem.getPhotoImageWithoutWaterMarkUrl();
            }
            String str = photoImageUrl;
            if (!this.showPurchaseLabel && (downloadImageUrl = photoItem.getDownloadImageUrl()) != null && downloadImageUrl.length() > 0) {
                uri = Uri.parse(photoItem.getDownloadImageUrl());
                C1346t.c(uri);
                if (!l1.B(uri)) {
                    uri = null;
                }
            } else if (!this.showPurchaseLabel || (previewVideoUrl = photoItem.getPreviewVideoUrl()) == null || previewVideoUrl.length() <= 0) {
                uri = null;
            } else {
                uri = Uri.parse(photoItem.getPreviewVideoUrl());
            }
            if (uri != null) {
                uVar.setOnOpenAnimationFinished(new Ka.a() { // from class: T9.a
                    @Override // Ka.a
                    public final Object invoke() {
                        return d.z(uVar, uri);
                    }
                });
            }
            U7.J.i(uVar.getThumbnail(), str, R.drawable.img_photo_op_large_in_preparation, new f(uVar, this, photoItem), null, false, 8, null);
        }
        TextView purchasedMessage = uVar.getPurchasedMessage();
        String string = "";
        if (this.showPurchaseLabel) {
            Boolean boughtDownLoad = photoItem.getBoughtDownLoad();
            Boolean bool = Boolean.TRUE;
            if (C1346t.a(boughtDownLoad, bool) && C1346t.a(photoItem.getBoughtCd(), bool)) {
                string = uVar.getContext().getString(R.string.label_photo_buy_download_and_cd);
            } else if (C1346t.a(photoItem.getBoughtDownLoad(), bool)) {
                string = uVar.getContext().getString(R.string.label_photo_buy_download);
            } else if (C1346t.a(photoItem.getBoughtCd(), bool)) {
                string = uVar.getContext().getString(R.string.label_photo_buy_cd);
            }
        }
        purchasedMessage.setText(string);
        OlcCheckBox checkBox = uVar.getCheckBox();
        checkBox.setVisibility(this.isShowCheckBox ? 0 : 8);
        checkBox.setChecked(this.selectedPhotos.contains(photoItem));
        checkBox.setAvailable(photoItem.z());
        checkBox.setError(photoItem.q());
        checkBox.setOnClickListener(new c(checkBox, photoItem, this));
        FrameLayout videoLayout = uVar.getVideoLayout();
        videoLayout.setOnClickListener(new ViewOnClickListenerC0045d(videoLayout, uVar));
        TextView discardedPhotoText = uVar.getDiscardedPhotoText();
        Boolean cancelRidePhotoLink = photoItem.getCancelRidePhotoLink();
        Boolean bool2 = Boolean.TRUE;
        discardedPhotoText.setVisibility(C1346t.a(cancelRidePhotoLink, bool2) ? 0 : 8);
        uVar.getDiscardedVideoText().setVisibility(C1346t.a(photoItem.getCancelRidePhotoLink(), bool2) ? 0 : 8);
        if (C1346t.a(photoItem.getCancelRidePhotoLink(), bool2)) {
            ImageView thumbnail2 = uVar.getThumbnail();
            int i = R.color.black_alpha50;
            Context context = uVar.getContext();
            C1346t.e(context, "getContext(...)");
            thumbnail2.setColorFilter(P0.a(i, context));
            PlayerView video = uVar.getVideo();
            int i2 = R.color.black_alpha50;
            Context context2 = uVar.getContext();
            C1346t.e(context2, "getContext(...)");
            video.setForeground(P0.b(i2, context2));
        } else {
            uVar.getThumbnail().setColorFilter((ColorFilter) null);
            uVar.getVideo().setForeground(null);
        }
        uVar.setOnPhotoDragDown(this.onPhotoDragDownListener);
        uVar.setOnChangeDragDownDiffRate(this.onPhotoDragDownDiffRateListener);
        container.addView(uVar);
        return uVar;
    }

    public boolean i(View view, Object object) {
        C1346t.f(view, "view");
        C1346t.f(object, "object");
        return C1346t.a(view, object);
    }

    public void o(ViewGroup container, int position, Object object) {
        C1346t.f(container, "container");
        C1346t.f(object, "object");
        super.o(container, position, object);
        this.primaryView = (u) object;
        Integer num = this.latestPrimaryViewIndex;
        if (num == null) {
            this.latestPrimaryViewIndex = Integer.valueOf(position);
            u uVar = this.primaryView;
            this.latestPrimaryView = uVar;
            if (uVar == null || uVar.getIsPlayOpenAnimation()) {
                return;
            }
            uVar.getOnOpenAnimationFinished().invoke();
            return;
        }
        if (num != null && num.intValue() == position) {
            return;
        }
        u uVar2 = this.latestPrimaryView;
        if (uVar2 != null && uVar2.getVideo().getVisibility() == 0) {
            A player = uVar2.getVideo().getPlayer();
            if (player != null) {
                player.stop();
            }
            u.V(uVar2, false, 1, null);
            ConstraintLayout parent = uVar2.getVideoLayout().getParent();
            C1346t.d(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            ConstraintLayout constraintLayout = parent;
            FrameLayout videoLayout = uVar2.getVideoLayout();
            ConstraintLayout.b layoutParams = videoLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar = layoutParams;
            bVar.I = "h, 999:1";
            bVar.i = -1;
            bVar.j = constraintLayout.getId();
            videoLayout.setLayoutParams(bVar);
            uVar2.getVideo().setVisibility(8);
            uVar2.getVideoLayout().setVisibility(8);
            uVar2.getThumbnail().setVisibility(0);
            uVar2.getThumbnailLayout().setVisibility(0);
        }
        this.latestPrimaryViewIndex = Integer.valueOf(position);
        u uVar3 = this.primaryView;
        this.latestPrimaryView = uVar3;
        if (uVar3 != null) {
            uVar3.getOnOpenAnimationFinished().invoke();
        }
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final N getPhotoItemListener() {
        return this.photoItemListener;
    }

    public final List<PhotoItem> x() {
        return this.photos;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final u getPrimaryView() {
        return this.primaryView;
    }
}
