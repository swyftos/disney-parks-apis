package S9;

import L8.AbstractC0360a;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import x7.N7;

/* JADX INFO: compiled from: PhotoLargeViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJC\u0010\u0013\u001a\u00020\u00122\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006!"}, d2 = {"LS9/O;", "LL8/a;", "Lx7/N7;", "LS9/W0;", "Landroid/view/ViewGroup;", "parent", "LS9/N;", "photoItemListener", "<init>", "(Landroid/view/ViewGroup;LS9/N;)V", "", "LS9/M;", "photos", "", "isShowCheckBox", "selectedPhotos", "showPurchaseLabel", "useWatermarkImage", "Lza/G;", "b", "(Ljava/util/List;ZLjava/util/List;ZZ)V", "d", "(Ljava/util/List;)V", "c", "(Z)V", "", "headersHeight", "a", "(I)LS9/M;", "Landroidx/recyclerview/widget/u;", "Landroidx/recyclerview/widget/u;", "snapHelper", "Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class O extends AbstractC0360a<N7> implements W0 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final androidx.recyclerview.widget.u snapHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, androidx.recyclerview.widget.RecyclerView, jp.tokyodisneyresort.portalapp.ui.photo.list.largethumbnail.LargeThumbnailRecyclerView] */
    public O(ViewGroup parent, N photoItemListener) {
        super(parent, R.layout.list_item_photo_list_large);
        C1346t.f(parent, "parent");
        C1346t.f(photoItemListener, "photoItemListener");
        androidx.recyclerview.widget.u uVar = new androidx.recyclerview.widget.u();
        this.snapHelper = uVar;
        ?? r1 = f().x;
        Context context = parent.getContext();
        C1346t.e(context, "getContext(...)");
        r1.setPhotoLargeAdapter(new W9.b(context, photoItemListener));
        r1.n(new W9.a());
        int i = Resources.getSystem().getDisplayMetrics().widthPixels;
        int i2 = R.dimen.photo_list_large_item_margin;
        Context context2 = parent.getContext();
        C1346t.e(context2, "getContext(...)");
        r1.getLayoutParams().width = i + (U7.P0.c(i2, context2) * 2);
        uVar.b(f().x);
        f().w.d(f().x);
    }

    @Override // S9.W0
    public PhotoItem a(int headersHeight) {
        View viewF;
        List<PhotoItem> list = null;
        if (((RecyclerView.F) this).itemView.getTop() + f().x.getHeight() <= headersHeight || (viewF = this.snapHelper.f(f().x.getLayoutManager())) == null) {
            return null;
        }
        List<PhotoItem> list2 = this.photos;
        if (list2 == null) {
            C1346t.w("photos");
        } else {
            list = list2;
        }
        return (PhotoItem) C1321q.o0(list, f().x.p0(viewF));
    }

    @Override // S9.W0
    public void b(List<PhotoItem> photos, boolean isShowCheckBox, List<PhotoItem> selectedPhotos, boolean showPurchaseLabel, boolean useWatermarkImage) {
        C1346t.f(photos, "photos");
        C1346t.f(selectedPhotos, "selectedPhotos");
        this.photos = photos;
        f().x.C1(0);
        W9.b photoLargeAdapter = f().x.getPhotoLargeAdapter();
        photoLargeAdapter.p(photos);
        photoLargeAdapter.q(isShowCheckBox);
        photoLargeAdapter.r(selectedPhotos);
        photoLargeAdapter.s(showPurchaseLabel);
        photoLargeAdapter.t(useWatermarkImage);
    }

    @Override // S9.W0
    public void c(boolean isShowCheckBox) {
        f().x.getPhotoLargeAdapter().q(isShowCheckBox);
    }

    @Override // S9.W0
    public void d(List<PhotoItem> selectedPhotos) {
        C1346t.f(selectedPhotos, "selectedPhotos");
        f().x.getPhotoLargeAdapter().r(selectedPhotos);
    }
}
