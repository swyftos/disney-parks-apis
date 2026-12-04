package W9;

import S9.N;
import S9.PhotoItem;
import S9.V0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: LargeThumbnailRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0015\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R*\u0010/\u001a\u00020+2\u0006\u0010,\u001a\u00020+8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R6\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001c032\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001c038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R6\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001c032\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001c038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00105\u001a\u0004\b<\u00107\"\u0004\b=\u00109R\"\u0010B\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010.\u001a\u0004\b@\u00100\"\u0004\bA\u00102R\"\u0010F\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010.\u001a\u0004\bD\u00100\"\u0004\bE\u00102¨\u0006H"}, d2 = {"LW9/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "LW9/c;", "Landroid/content/Context;", "context", "LS9/N;", "photoItemListener", "<init>", "(Landroid/content/Context;LS9/N;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "(Landroid/view/ViewGroup;I)LW9/c;", "getItemCount", "()I", "holder", "position", "", "", "payloads", "Lza/G;", "m", "(LW9/c;ILjava/util/List;)V", "viewHolder", "l", "(LW9/c;I)V", "LS9/M;", "photo", "Landroidx/recyclerview/widget/RecyclerView;", "attachedRecyclerView", "LS9/V0;", "j", "(LS9/M;Landroidx/recyclerview/widget/RecyclerView;)LS9/V0;", "o", "(LS9/M;Landroidx/recyclerview/widget/RecyclerView;)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "LS9/N;", "", "value", "c", "Z", "isSelectMode", "()Z", "q", "(Z)V", "", "d", "Ljava/util/List;", "k", "()Ljava/util/List;", "p", "(Ljava/util/List;)V", "photos", "e", "getSelectedPhotos", "r", "selectedPhotos", "f", "getShowPurchaseLabel", "s", "showPurchaseLabel", "g", "getUseWatermarkImage", "t", "useWatermarkImage", "h", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b extends RecyclerView.h<W9.c> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final N photoItemListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isSelectMode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List<PhotoItem> selectedPhotos;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean showPurchaseLabel;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean useWatermarkImage;

    /* JADX INFO: renamed from: W9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class ViewOnClickListenerC0054b implements View.OnClickListener {
        final /* synthetic */ W9.c a;
        final /* synthetic */ V0 b;
        final /* synthetic */ b c;

        public ViewOnClickListenerC0054b(W9.c cVar, V0 v0, b bVar) {
            this.a = cVar;
            this.b = v0;
            this.c = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.getPhotoItemListener().a(this.b.getThumbnail(), this.c.k().get(this.a.getAdapterPosition()));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ W9.c a;
        final /* synthetic */ V0 b;
        final /* synthetic */ b c;

        public c(W9.c cVar, V0 v0, b bVar) {
            this.a = cVar;
            this.b = v0;
            this.c = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.getPhotoItemListener().b(this.b.getCheckBox().e(), this.c.k().get(this.a.getAdapterPosition()));
        }
    }

    public b(Context context, N photoItemListener) {
        C1346t.f(context, "context");
        C1346t.f(photoItemListener, "photoItemListener");
        this.context = context;
        this.photoItemListener = photoItemListener;
        this.photos = C1321q.k();
        this.selectedPhotos = C1321q.k();
    }

    public int getItemCount() {
        return this.photos.size();
    }

    public final V0 j(PhotoItem photo, RecyclerView attachedRecyclerView) {
        C1346t.f(photo, "photo");
        C1346t.f(attachedRecyclerView, "attachedRecyclerView");
        RecyclerView.F fI0 = attachedRecyclerView.i0(this.photos.indexOf(photo));
        if (fI0 instanceof W9.c) {
            return ((W9.c) fI0).getView();
        }
        return null;
    }

    public final List<PhotoItem> k() {
        return this.photos;
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(W9.c viewHolder, int position) {
        C1346t.f(viewHolder, "viewHolder");
        viewHolder.f(this.photos.get(position), this.isSelectMode, this.selectedPhotos, this.showPurchaseLabel, this.useWatermarkImage);
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(W9.c holder, int position, List<Object> payloads) {
        C1346t.f(holder, "holder");
        C1346t.f(payloads, "payloads");
        if (!C1321q.X(payloads)) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        Iterator<T> it = payloads.iterator();
        while (it.hasNext()) {
            if (C1346t.a(it.next(), "payload_selected_photo")) {
                PhotoItem photoItem = this.photos.get(position);
                holder.g(this.selectedPhotos.contains(photoItem), photoItem);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [S9.V0, android.view.View] */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public W9.c onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        W9.c cVar = new W9.c(new V0(this.context, null, 0, 6, null), this.photoItemListener);
        ?? view = cVar.getView();
        view.setLayoutParams(new RecyclerView.q(-1, -1));
        view.setOnClickListener(new ViewOnClickListenerC0054b(cVar, view, this));
        view.getCheckBox().setOnClickListener(new c(cVar, view, this));
        return cVar;
    }

    public final void o(PhotoItem photo, RecyclerView attachedRecyclerView) {
        C1346t.f(photo, "photo");
        C1346t.f(attachedRecyclerView, "attachedRecyclerView");
        attachedRecyclerView.C1(this.photos.indexOf(photo));
    }

    public final void p(List<PhotoItem> value) {
        C1346t.f(value, "value");
        this.photos = value;
        notifyDataSetChanged();
    }

    public final void q(boolean z) {
        if (this.isSelectMode == z) {
            return;
        }
        this.isSelectMode = z;
        notifyDataSetChanged();
    }

    public final void r(List<PhotoItem> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.selectedPhotos, value)) {
            return;
        }
        this.selectedPhotos = value;
        notifyItemRangeChanged(0, getItemCount(), "payload_selected_photo");
    }

    public final void s(boolean z) {
        this.showPurchaseLabel = z;
    }

    public final void t(boolean z) {
        this.useWatermarkImage = z;
    }
}
