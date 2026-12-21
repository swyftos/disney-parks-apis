package V9;

import R9.N;
import R9.PhotoItem;
import R9.V0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: LargeThumbnailRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0015\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R*\u0010/\u001a\u00020+2\u0006\u0010,\u001a\u00020+8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R6\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001c032\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001c038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R6\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001c032\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001c038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00105\u001a\u0004\b<\u00107\"\u0004\b=\u00109R\"\u0010B\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010.\u001a\u0004\b@\u00100\"\u0004\bA\u00102R\"\u0010F\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010.\u001a\u0004\bD\u00100\"\u0004\bE\u00102¨\u0006H"}, d2 = {"LV9/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "LV9/c;", "Landroid/content/Context;", "context", "LR9/N;", "photoItemListener", "<init>", "(Landroid/content/Context;LR9/N;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "(Landroid/view/ViewGroup;I)LV9/c;", "getItemCount", "()I", "holder", "position", "", "", "payloads", "Lza/G;", "m", "(LV9/c;ILjava/util/List;)V", "viewHolder", "l", "(LV9/c;I)V", "LR9/M;", "photo", "Landroidx/recyclerview/widget/RecyclerView;", "attachedRecyclerView", "LR9/V0;", "j", "(LR9/M;Landroidx/recyclerview/widget/RecyclerView;)LR9/V0;", "o", "(LR9/M;Landroidx/recyclerview/widget/RecyclerView;)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "LR9/N;", "", "value", "c", "Z", "isSelectMode", "()Z", "q", "(Z)V", "", "d", "Ljava/util/List;", "k", "()Ljava/util/List;", "p", "(Ljava/util/List;)V", "photos", "e", "getSelectedPhotos", "r", "selectedPhotos", "f", "getShowPurchaseLabel", "s", "showPurchaseLabel", "g", "getUseWatermarkImage", "t", "useWatermarkImage", "h", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends RecyclerView.h<V9.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final N photoItemListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isSelectMode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<PhotoItem> selectedPhotos;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean showPurchaseLabel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean useWatermarkImage;

    /* JADX INFO: renamed from: V9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class ViewOnClickListenerC0137b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ V9.c f12368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ V0 f12369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f12370c;

        public ViewOnClickListenerC0137b(V9.c cVar, V0 v10, b bVar) {
            this.f12368a = cVar;
            this.f12369b = v10;
            this.f12370c = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f12368a.getPhotoItemListener().a(this.f12369b.getThumbnail(), this.f12370c.k().get(this.f12368a.getAdapterPosition()));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ V9.c f12371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ V0 f12372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f12373c;

        public c(V9.c cVar, V0 v10, b bVar) {
            this.f12371a = cVar;
            this.f12372b = v10;
            this.f12373c = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f12371a.getPhotoItemListener().b(this.f12372b.getCheckBox().e(), this.f12373c.k().get(this.f12371a.getAdapterPosition()));
        }
    }

    public b(Context context, N photoItemListener) {
        C4448t.f(context, "context");
        C4448t.f(photoItemListener, "photoItemListener");
        this.context = context;
        this.photoItemListener = photoItemListener;
        this.photos = C4423q.k();
        this.selectedPhotos = C4423q.k();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return this.photos.size();
    }

    public final V0 j(PhotoItem photo, RecyclerView attachedRecyclerView) {
        C4448t.f(photo, "photo");
        C4448t.f(attachedRecyclerView, "attachedRecyclerView");
        RecyclerView.F fL0 = attachedRecyclerView.l0(this.photos.indexOf(photo));
        if (fL0 instanceof V9.c) {
            return ((V9.c) fL0).getView();
        }
        return null;
    }

    public final List<PhotoItem> k() {
        return this.photos;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(V9.c viewHolder, int position) {
        C4448t.f(viewHolder, "viewHolder");
        viewHolder.f(this.photos.get(position), this.isSelectMode, this.selectedPhotos, this.showPurchaseLabel, this.useWatermarkImage);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(V9.c holder, int position, List<Object> payloads) {
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        if (!C4423q.X(payloads)) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        Iterator<T> it = payloads.iterator();
        while (it.hasNext()) {
            if (C4448t.a(it.next(), "payload_selected_photo")) {
                PhotoItem photoItem = this.photos.get(position);
                holder.g(this.selectedPhotos.contains(photoItem), photoItem);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public V9.c onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        V9.c cVar = new V9.c(new V0(this.context, null, 0, 6, null), this.photoItemListener);
        V0 v0J = cVar.getView();
        v0J.setLayoutParams(new RecyclerView.q(-1, -1));
        v0J.setOnClickListener(new ViewOnClickListenerC0137b(cVar, v0J, this));
        v0J.getCheckBox().setOnClickListener(new c(cVar, v0J, this));
        return cVar;
    }

    public final void o(PhotoItem photo, RecyclerView attachedRecyclerView) {
        C4448t.f(photo, "photo");
        C4448t.f(attachedRecyclerView, "attachedRecyclerView");
        attachedRecyclerView.C1(this.photos.indexOf(photo));
    }

    public final void p(List<PhotoItem> value) {
        C4448t.f(value, "value");
        this.photos = value;
        notifyDataSetChanged();
    }

    public final void q(boolean z10) {
        if (this.isSelectMode == z10) {
            return;
        }
        this.isSelectMode = z10;
        notifyDataSetChanged();
    }

    public final void r(List<PhotoItem> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.selectedPhotos, value)) {
            return;
        }
        this.selectedPhotos = value;
        notifyItemRangeChanged(0, getGlobalSize(), "payload_selected_photo");
    }

    public final void s(boolean z10) {
        this.showPurchaseLabel = z10;
    }

    public final void t(boolean z10) {
        this.useWatermarkImage = z10;
    }
}
