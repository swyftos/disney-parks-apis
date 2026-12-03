package W9;

import N3.h;
import O3.i;
import S9.N;
import S9.PhotoItem;
import S9.V0;
import U7.J;
import U7.P0;
import U7.q1;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.GlideException;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.r;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: LargeThumbnailViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 #2\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"LW9/c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "LS9/V0;", "view", "LS9/N;", "photoItemListener", "<init>", "(LS9/V0;LS9/N;)V", "LS9/M;", "h", "()LS9/M;", "photoItem", "", "isShowCheckBox", "", "selectedPhotos", "showPurchaseLabel", "useWatermarkImage", "Lza/G;", "f", "(LS9/M;ZLjava/util/List;ZZ)V", "isCheck", "photo", "g", "(ZLS9/M;)V", "a", "LS9/V0;", "j", "()LS9/V0;", "b", "LS9/N;", "i", "()LS9/N;", "c", "LS9/M;", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c extends RecyclerView.F {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final V0 view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final N photoItemListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private PhotoItem photoItem;

    /* JADX INFO: compiled from: LargeThumbnailViewHolder.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"W9/c$b", "LN3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LO3/i;", "target", "", "isFirstResource", "k", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LO3/i;Z)Z", "resource", "Lx3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LO3/i;Lx3/a;Z)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements h<Drawable> {
        final /* synthetic */ PhotoItem b;
        final /* synthetic */ V0 c;

        b(PhotoItem photoItem, V0 v0) {
            this.b = photoItem;
            this.c = v0;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean f(Drawable resource, Object model, i<Drawable> target, x3.a dataSource, boolean isFirstResource) {
            C1346t.f(resource, "resource");
            C1346t.f(model, "model");
            C1346t.f(target, "target");
            C1346t.f(dataSource, "dataSource");
            PhotoItem photoItemH = c.this.h();
            if (!C1346t.a(photoItemH.p(), this.b.p())) {
                return false;
            }
            photoItemH.C(true);
            this.c.getCheckBox().setShowUnavailableCheck(C1346t.a(photoItemH.getCancelRidePhotoLink(), Boolean.TRUE));
            this.c.getCheckBox().setAvailable(photoItemH.z());
            c.this.getPhotoItemListener().c(photoItemH);
            return false;
        }

        public boolean k(GlideException e, Object model, i<Drawable> target, boolean isFirstResource) {
            C1346t.f(target, "target");
            PhotoItem photoItemH = c.this.h();
            if (!C1346t.a(photoItemH.p(), this.b.p())) {
                return false;
            }
            c.this.getPhotoItemListener().c(photoItemH);
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(V0 view, N photoItemListener) {
        super(view);
        C1346t.f(view, "view");
        C1346t.f(photoItemListener, "photoItemListener");
        this.view = view;
        this.photoItemListener = photoItemListener;
        Context context = view.getContext();
        C1346t.e(context, "getContext(...)");
        int iC = (int) r.c(context, 16);
        q1.q(view.getCheckBox(), 0, iC, iC, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhotoItem h() {
        PhotoItem photoItem = this.photoItem;
        if (photoItem != null) {
            return photoItem;
        }
        C1346t.w("photoItem");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0087  */
    /* JADX WARN: Type inference failed for: r0v2, types: [S9.V0, android.view.View] */
    public final void f(PhotoItem photoItem, boolean isShowCheckBox, List<PhotoItem> selectedPhotos, boolean showPurchaseLabel, boolean useWatermarkImage) {
        String photoImageUrl;
        boolean z;
        C1346t.f(photoItem, "photoItem");
        C1346t.f(selectedPhotos, "selectedPhotos");
        this.photoItem = photoItem;
        ?? r0 = this.view;
        r0.setId(photoItem.p());
        if (photoItem.y()) {
            r0.getThumbnail().setImageResource(R.drawable.img_photo_op_large_in_preparation);
            this.photoItemListener.c(photoItem);
        } else {
            if (C1346t.a(photoItem.getCancelRidePhotoLink(), Boolean.TRUE)) {
                photoImageUrl = photoItem.getFacilityImageUrl();
            } else {
                photoImageUrl = useWatermarkImage ? photoItem.getPhotoImageUrl() : photoItem.getPhotoImageWithoutWaterMarkUrl();
            }
            J.i(r0.getThumbnail(), photoImageUrl, R.drawable.img_photo_op_large_in_preparation, new b(photoItem, r0), new N3.i().k0(R.drawable.img_photo_op_large_in_preparation), false, 16, null);
        }
        TextView purchasedText = r0.getPurchasedText();
        if (showPurchaseLabel) {
            Boolean boughtDownLoad = photoItem.getBoughtDownLoad();
            Boolean bool = Boolean.TRUE;
            if (C1346t.a(boughtDownLoad, bool) || C1346t.a(photoItem.getBoughtCd(), bool)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        purchasedText.setVisibility(z ? 0 : 8);
        TextView discardedPhotoText = r0.getDiscardedPhotoText();
        Boolean cancelRidePhotoLink = photoItem.getCancelRidePhotoLink();
        Boolean bool2 = Boolean.TRUE;
        discardedPhotoText.setVisibility(C1346t.a(cancelRidePhotoLink, bool2) ? 0 : 8);
        if (C1346t.a(photoItem.getCancelRidePhotoLink(), bool2)) {
            ImageView thumbnail = r0.getThumbnail();
            int i = R.color.black_alpha50;
            Context context = r0.getContext();
            C1346t.e(context, "getContext(...)");
            thumbnail.setColorFilter(P0.a(i, context));
        } else {
            r0.getThumbnail().setColorFilter((ColorFilter) null);
        }
        OlcCheckBox checkBox = r0.getCheckBox();
        checkBox.setVisibility(isShowCheckBox ? 0 : 8);
        checkBox.setChecked(selectedPhotos.contains(photoItem));
        checkBox.setShowUnavailableCheck(C1346t.a(photoItem.getCancelRidePhotoLink(), bool2));
        checkBox.setAvailable(photoItem.z());
        checkBox.setError(photoItem.q());
    }

    public final void g(boolean isCheck, PhotoItem photo) {
        C1346t.f(photo, "photo");
        V0 v0 = this.view;
        v0.getCheckBox().setChecked(isCheck);
        v0.getCheckBox().setError(photo.q());
        v0.getCheckBox().setAvailable(photo.z());
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final N getPhotoItemListener() {
        return this.photoItemListener;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final V0 getView() {
        return this.view;
    }
}
