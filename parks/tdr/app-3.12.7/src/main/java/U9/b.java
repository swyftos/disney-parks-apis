package U9;

import Ka.l;
import R9.L;
import R9.N;
import R9.O0;
import R9.PhotoItem;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.PhotoCardView;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: EmptyPhotoListRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \r2\u00020\u0001:\u0004\\]^_B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010,\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u00102\u001a\u00020-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010A\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010F\u001a\u00020B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bC\u0010ER\u001a\u0010K\u001a\u00020G8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bH\u0010JR\u001a\u0010N\u001a\u0002038\u0016X\u0096D¢\u0006\f\n\u0004\bL\u00105\u001a\u0004\bM\u00107R\u001a\u0010P\u001a\u0002038\u0016X\u0096D¢\u0006\f\n\u0004\b*\u00105\u001a\u0004\bO\u00107R\u001a\u0010S\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bL\u0010\u0017R.\u0010[\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00110T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z¨\u0006`"}, d2 = {"LU9/b;", "LR9/O0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "position", "", "LR9/M;", "o", "(I)Ljava/util/List;", "photo", "p", "(LR9/M;)I", "Landroidx/recyclerview/widget/RecyclerView;", "attachedRecyclerView", "Lza/G;", "w", "(LR9/M;Landroidx/recyclerview/widget/RecyclerView;)V", "v", "(Landroidx/recyclerview/widget/RecyclerView;)V", "getItemCount", "()I", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "Landroidx/recyclerview/widget/RecyclerView$F;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "viewHolder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "e", "Landroid/content/Context;", "C", "()Landroid/content/Context;", "LR9/N;", "f", "LR9/N;", "m", "()LR9/N;", "photoItemListener", "LR9/L;", "g", "LR9/L;", "getPhotoGroupListener", "()LR9/L;", "photoGroupListener", "", "h", "Z", "u", "()Z", "y", "(Z)V", "isSelectMode", "i", "Ljava/util/List;", "getPhotos", "()Ljava/util/List;", "setPhotos", "(Ljava/util/List;)V", "photos", "Landroidx/recyclerview/widget/RecyclerView$o;", "j", "Landroidx/recyclerview/widget/RecyclerView$o;", "()Landroidx/recyclerview/widget/RecyclerView$o;", "decoration", "Landroidx/recyclerview/widget/RecyclerView$t;", "k", "Landroidx/recyclerview/widget/RecyclerView$t;", "()Landroidx/recyclerview/widget/RecyclerView$t;", "headerTouchListener", "l", "r", "showPurchaseLabel", "t", "useWatermarkImage", "n", "I", "headersHeight", "Lkotlin/Function1;", "LU9/c;", "LKa/l;", "D", "()LKa/l;", "F", "(LKa/l;)V", "onClickPhotoCard", "a", "d", "c", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends O0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final N photoItemListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final L photoGroupListener;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isSelectMode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final RecyclerView.o decoration;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final RecyclerView.t headerTouchListener;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean showPurchaseLabel;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final boolean useWatermarkImage;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final int headersHeight;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private l<? super U9.c, G> onClickPhotoCard;

    /* JADX INFO: compiled from: EmptyPhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LU9/b$c;", "LR9/L;", "<init>", "()V", "", "isChecked", "", "LR9/M;", "photos", "Lza/G;", "a", "(ZLjava/util/List;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c implements L {
        @Override // R9.L
        public void a(boolean isChecked, List<PhotoItem> photos) {
            C4448t.f(photos, "photos");
        }
    }

    /* JADX INFO: compiled from: EmptyPhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LU9/b$d;", "LR9/N;", "<init>", "()V", "LR9/M;", "photoItem", "Lza/G;", "c", "(LR9/M;)V", "", "isChecked", "b", "(ZLR9/M;)V", "Landroid/view/View;", "view", "a", "(Landroid/view/View;LR9/M;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class d implements N {
        @Override // R9.N
        public void a(View view, PhotoItem photoItem) {
            C4448t.f(view, "view");
            C4448t.f(photoItem, "photoItem");
        }

        @Override // R9.N
        public void b(boolean isChecked, PhotoItem photoItem) {
            C4448t.f(photoItem, "photoItem");
        }

        @Override // R9.N
        public void c(PhotoItem photoItem) {
            C4448t.f(photoItem, "photoItem");
        }
    }

    /* JADX INFO: compiled from: EmptyPhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"U9/b$e", "Landroidx/recyclerview/widget/RecyclerView$o;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends RecyclerView.o {
        e() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f11795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f11796b;

        public f(int i10, b bVar) {
            this.f11795a = i10;
            this.f11796b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f11796b.D().invoke(U9.c.values()[this.f11795a]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        C4448t.f(context, "context");
        this.context = context;
        this.photoItemListener = new d();
        this.photoGroupListener = new c();
        this.photos = C4423q.k();
        this.decoration = new e();
        this.headerTouchListener = new C0134b();
        this.onClickPhotoCard = new l() { // from class: U9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.E((c) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(U9.c it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final l<U9.c, G> D() {
        return this.onClickPhotoCard;
    }

    public final void F(l<? super U9.c, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickPhotoCard = lVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return U9.c.values().length;
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: j, reason: from getter */
    public RecyclerView.o getDecoration() {
        return this.decoration;
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: k, reason: from getter */
    public RecyclerView.t getHeaderTouchListener() {
        return this.headerTouchListener;
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: l, reason: from getter */
    public int getHeadersHeight() {
        return this.headersHeight;
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: m, reason: from getter */
    public N getPhotoItemListener() {
        return this.photoItemListener;
    }

    @Override // R9.O0
    public List<PhotoItem> o(int position) {
        return C4423q.k();
    }

    @Override // R9.O0, androidx.recyclerview.widget.RecyclerView.h
    public void onBindViewHolder(RecyclerView.F viewHolder, int position) {
        C4448t.f(viewHolder, "viewHolder");
        if (viewHolder instanceof U9.d) {
            ((U9.d) viewHolder).g(U9.c.values()[position]);
        }
    }

    @Override // R9.O0, androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        U9.d dVar = new U9.d(parent);
        PhotoCardView photoCard = dVar.f().f52186w;
        C4448t.e(photoCard, "photoCard");
        photoCard.setOnClickListener(new f(viewType, this));
        return dVar;
    }

    @Override // R9.O0
    public int p(PhotoItem photo) {
        C4448t.f(photo, "photo");
        return -1;
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: r, reason: from getter */
    public boolean getShowPurchaseLabel() {
        return this.showPurchaseLabel;
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: t, reason: from getter */
    public boolean getUseWatermarkImage() {
        return this.useWatermarkImage;
    }

    @Override // R9.O0
    /* JADX INFO: renamed from: u, reason: from getter */
    public boolean getIsSelectMode() {
        return this.isSelectMode;
    }

    @Override // R9.O0
    public void v(RecyclerView attachedRecyclerView) {
        C4448t.f(attachedRecyclerView, "attachedRecyclerView");
    }

    @Override // R9.O0
    public void w(PhotoItem photo, RecyclerView attachedRecyclerView) {
        C4448t.f(photo, "photo");
        C4448t.f(attachedRecyclerView, "attachedRecyclerView");
    }

    @Override // R9.O0
    public void y(boolean z10) {
        this.isSelectMode = z10;
    }

    /* JADX INFO: renamed from: U9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmptyPhotoListRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LU9/b$b;", "Landroidx/recyclerview/widget/RecyclerView$t;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "view", "Landroid/view/MotionEvent;", "ev", "Lza/G;", "a", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "", "c", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "bool", "e", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class C0134b implements RecyclerView.t {
        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView view, MotionEvent ev) {
            C4448t.f(view, "view");
            C4448t.f(ev, "ev");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public boolean c(RecyclerView view, MotionEvent ev) {
            C4448t.f(view, "view");
            C4448t.f(ev, "ev");
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void e(boolean bool) {
        }
    }

    @Override // R9.O0, androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int position) {
        return position;
    }
}
