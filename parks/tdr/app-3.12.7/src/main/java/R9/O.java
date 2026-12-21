package R9;

import K8.AbstractC0970a;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.photo.list.largethumbnail.LargeThumbnailRecyclerView;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p256t7.L7;

/* JADX INFO: compiled from: PhotoLargeViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJC\u0010\u0013\u001a\u00020\u00122\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006!"}, d2 = {"LR9/O;", "LK8/a;", "Lt7/L7;", "LR9/W0;", "Landroid/view/ViewGroup;", "parent", "LR9/N;", "photoItemListener", "<init>", "(Landroid/view/ViewGroup;LR9/N;)V", "", "LR9/M;", "photos", "", "isShowCheckBox", "selectedPhotos", "showPurchaseLabel", "useWatermarkImage", "Lza/G;", "b", "(Ljava/util/List;ZLjava/util/List;ZZ)V", "d", "(Ljava/util/List;)V", "c", "(Z)V", "", "headersHeight", "a", "(I)LR9/M;", "Landroidx/recyclerview/widget/u;", "Landroidx/recyclerview/widget/u;", "snapHelper", "Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class O extends AbstractC0970a<L7> implements W0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final androidx.recyclerview.widget.u snapHelper;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(ViewGroup parent, N photoItemListener) {
        super(parent, R$layout.list_item_photo_list_large);
        C4448t.f(parent, "parent");
        C4448t.f(photoItemListener, "photoItemListener");
        androidx.recyclerview.widget.u uVar = new androidx.recyclerview.widget.u();
        this.snapHelper = uVar;
        LargeThumbnailRecyclerView largeThumbnailRecyclerView = f().f52399x;
        Context context = parent.getContext();
        C4448t.e(context, "getContext(...)");
        largeThumbnailRecyclerView.setPhotoLargeAdapter(new V9.b(context, photoItemListener));
        largeThumbnailRecyclerView.o(new V9.a());
        int i10 = Resources.getSystem().getDisplayMetrics().widthPixels;
        int i11 = R$dimen.photo_list_large_item_margin;
        Context context2 = parent.getContext();
        C4448t.e(context2, "getContext(...)");
        largeThumbnailRecyclerView.getLayoutParams().width = i10 + (p311xa.R0.c(i11, context2) * 2);
        uVar.b(f().f52399x);
        f().f52398w.d(f().f52399x);
    }

    @Override // R9.W0
    public PhotoItem a(int headersHeight) {
        View viewF;
        List<PhotoItem> list = null;
        if (this.itemView.getTop() + f().f52399x.getHeight() <= headersHeight || (viewF = this.snapHelper.f(f().f52399x.getLayoutManager())) == null) {
            return null;
        }
        List<PhotoItem> list2 = this.photos;
        if (list2 == null) {
            C4448t.w("photos");
        } else {
            list = list2;
        }
        return (PhotoItem) C4423q.o0(list, f().f52399x.r0(viewF));
    }

    @Override // R9.W0
    public void b(List<PhotoItem> photos, boolean isShowCheckBox, List<PhotoItem> selectedPhotos, boolean showPurchaseLabel, boolean useWatermarkImage) {
        C4448t.f(photos, "photos");
        C4448t.f(selectedPhotos, "selectedPhotos");
        this.photos = photos;
        f().f52399x.C1(0);
        V9.b photoLargeAdapter = f().f52399x.getPhotoLargeAdapter();
        photoLargeAdapter.p(photos);
        photoLargeAdapter.q(isShowCheckBox);
        photoLargeAdapter.r(selectedPhotos);
        photoLargeAdapter.s(showPurchaseLabel);
        photoLargeAdapter.t(useWatermarkImage);
    }

    @Override // R9.W0
    public void c(boolean isShowCheckBox) {
        f().f52399x.getPhotoLargeAdapter().q(isShowCheckBox);
    }

    @Override // R9.W0
    public void d(List<PhotoItem> selectedPhotos) {
        C4448t.f(selectedPhotos, "selectedPhotos");
        f().f52399x.getPhotoLargeAdapter().r(selectedPhotos);
    }
}
