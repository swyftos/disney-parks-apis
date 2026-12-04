package V9;

import Ka.l;
import S9.L;
import S9.N;
import S9.O0;
import S9.PhotoItem;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: EmptyPhotoListRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \r2\u00020\u0001:\u0004\\]^_B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010,\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u00102\u001a\u00020-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010A\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010F\u001a\u00020B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bC\u0010ER\u001a\u0010K\u001a\u00020G8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bH\u0010JR\u001a\u0010N\u001a\u0002038\u0016X\u0096D¢\u0006\f\n\u0004\bL\u00105\u001a\u0004\bM\u00107R\u001a\u0010P\u001a\u0002038\u0016X\u0096D¢\u0006\f\n\u0004\b*\u00105\u001a\u0004\bO\u00107R\u001a\u0010S\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bL\u0010\u0017R.\u0010[\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00110T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z¨\u0006`"}, d2 = {"LV9/b;", "LS9/O0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "position", "", "LS9/M;", "o", "(I)Ljava/util/List;", "photo", "p", "(LS9/M;)I", "Landroidx/recyclerview/widget/RecyclerView;", "attachedRecyclerView", "Lza/G;", "w", "(LS9/M;Landroidx/recyclerview/widget/RecyclerView;)V", "v", "(Landroidx/recyclerview/widget/RecyclerView;)V", "getItemCount", "()I", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "Landroidx/recyclerview/widget/RecyclerView$F;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "viewHolder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "e", "Landroid/content/Context;", "C", "()Landroid/content/Context;", "LS9/N;", "f", "LS9/N;", "m", "()LS9/N;", "photoItemListener", "LS9/L;", "g", "LS9/L;", "getPhotoGroupListener", "()LS9/L;", "photoGroupListener", "", "h", "Z", "u", "()Z", "y", "(Z)V", "isSelectMode", "i", "Ljava/util/List;", "getPhotos", "()Ljava/util/List;", "setPhotos", "(Ljava/util/List;)V", "photos", "Landroidx/recyclerview/widget/RecyclerView$o;", "j", "Landroidx/recyclerview/widget/RecyclerView$o;", "()Landroidx/recyclerview/widget/RecyclerView$o;", "decoration", "Landroidx/recyclerview/widget/RecyclerView$t;", "k", "Landroidx/recyclerview/widget/RecyclerView$t;", "()Landroidx/recyclerview/widget/RecyclerView$t;", "headerTouchListener", "l", "r", "showPurchaseLabel", "t", "useWatermarkImage", "n", "I", "headersHeight", "Lkotlin/Function1;", "LV9/c;", "LKa/l;", "D", "()LKa/l;", "F", "(LKa/l;)V", "onClickPhotoCard", "a", "d", "c", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b extends O0 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final N photoItemListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final L photoGroupListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isSelectMode;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final RecyclerView.o decoration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final RecyclerView.t headerTouchListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean showPurchaseLabel;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final boolean useWatermarkImage;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final int headersHeight;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private l<? super V9.c, G> onClickPhotoCard;

    /* JADX INFO: compiled from: EmptyPhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LV9/b$c;", "LS9/L;", "<init>", "()V", "", "isChecked", "", "LS9/M;", "photos", "Lza/G;", "a", "(ZLjava/util/List;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private static final class c implements L {
        @Override // S9.L
        public void a(boolean isChecked, List<PhotoItem> photos) {
            C1346t.f(photos, "photos");
        }
    }

    /* JADX INFO: compiled from: EmptyPhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LV9/b$d;", "LS9/N;", "<init>", "()V", "LS9/M;", "photoItem", "Lza/G;", "c", "(LS9/M;)V", "", "isChecked", "b", "(ZLS9/M;)V", "Landroid/view/View;", "view", "a", "(Landroid/view/View;LS9/M;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private static final class d implements N {
        @Override // S9.N
        public void a(View view, PhotoItem photoItem) {
            C1346t.f(view, "view");
            C1346t.f(photoItem, "photoItem");
        }

        @Override // S9.N
        public void b(boolean isChecked, PhotoItem photoItem) {
            C1346t.f(photoItem, "photoItem");
        }

        @Override // S9.N
        public void c(PhotoItem photoItem) {
            C1346t.f(photoItem, "photoItem");
        }
    }

    /* JADX INFO: compiled from: EmptyPhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"V9/b$e", "Landroidx/recyclerview/widget/RecyclerView$o;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e extends RecyclerView.o {
        e() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ int a;
        final /* synthetic */ b b;

        public f(int i, b bVar) {
            this.a = i;
            this.b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.D().invoke(V9.c.values()[this.a]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        C1346t.f(context, "context");
        this.context = context;
        this.photoItemListener = new d();
        this.photoGroupListener = new c();
        this.photos = C1321q.k();
        this.decoration = new e();
        this.headerTouchListener = new C0051b();
        this.onClickPhotoCard = new l() { // from class: V9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.E((c) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(V9.c it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final l<V9.c, G> D() {
        return this.onClickPhotoCard;
    }

    public final void F(l<? super V9.c, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickPhotoCard = lVar;
    }

    public int getItemCount() {
        return V9.c.values().length;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: j, reason: from getter */
    public RecyclerView.o getDecoration() {
        return this.decoration;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: k, reason: from getter */
    public RecyclerView.t getHeaderTouchListener() {
        return this.headerTouchListener;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: l, reason: from getter */
    public int getHeadersHeight() {
        return this.headersHeight;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: m, reason: from getter */
    public N getPhotoItemListener() {
        return this.photoItemListener;
    }

    @Override // S9.O0
    public List<PhotoItem> o(int position) {
        return C1321q.k();
    }

    @Override // S9.O0
    public void onBindViewHolder(RecyclerView.F viewHolder, int position) {
        C1346t.f(viewHolder, "viewHolder");
        if (viewHolder instanceof V9.d) {
            ((V9.d) viewHolder).g(V9.c.values()[position]);
        }
    }

    @Override // S9.O0
    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        V9.d dVar = new V9.d(parent);
        CardView photoCard = dVar.f().w;
        C1346t.e(photoCard, "photoCard");
        photoCard.setOnClickListener(new f(viewType, this));
        return dVar;
    }

    @Override // S9.O0
    public int p(PhotoItem photo) {
        C1346t.f(photo, "photo");
        return -1;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: r, reason: from getter */
    public boolean getShowPurchaseLabel() {
        return this.showPurchaseLabel;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: t, reason: from getter */
    public boolean getUseWatermarkImage() {
        return this.useWatermarkImage;
    }

    @Override // S9.O0
    /* JADX INFO: renamed from: u, reason: from getter */
    public boolean getIsSelectMode() {
        return this.isSelectMode;
    }

    @Override // S9.O0
    public void v(RecyclerView attachedRecyclerView) {
        C1346t.f(attachedRecyclerView, "attachedRecyclerView");
    }

    @Override // S9.O0
    public void w(PhotoItem photo, RecyclerView attachedRecyclerView) {
        C1346t.f(photo, "photo");
        C1346t.f(attachedRecyclerView, "attachedRecyclerView");
    }

    @Override // S9.O0
    public void y(boolean z) {
        this.isSelectMode = z;
    }

    /* JADX INFO: renamed from: V9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmptyPhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LV9/b$b;", "Landroidx/recyclerview/widget/RecyclerView$t;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "view", "Landroid/view/MotionEvent;", "ev", "Lza/G;", "a", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "", "c", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "bool", "e", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private static final class C0051b implements RecyclerView.t {
        public void a(RecyclerView view, MotionEvent ev) {
            C1346t.f(view, "view");
            C1346t.f(ev, "ev");
        }

        public boolean c(RecyclerView view, MotionEvent ev) {
            C1346t.f(view, "view");
            C1346t.f(ev, "ev");
            return false;
        }

        public void e(boolean bool) {
        }
    }

    @Override // S9.O0
    public int getItemViewType(int position) {
        return position;
    }
}
