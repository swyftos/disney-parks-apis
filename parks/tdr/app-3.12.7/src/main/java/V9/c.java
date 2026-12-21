package V9;

import M3.h;
import N3.i;
import R9.N;
import R9.PhotoItem;
import R9.V0;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.GlideException;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.C4390t;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.K;
import p311xa.R0;
import p311xa.s1;

/* JADX INFO: compiled from: LargeThumbnailViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 #2\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"LV9/c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "LR9/V0;", "view", "LR9/N;", "photoItemListener", "<init>", "(LR9/V0;LR9/N;)V", "LR9/M;", "h", "()LR9/M;", "photoItem", "", "isShowCheckBox", "", "selectedPhotos", "showPurchaseLabel", "useWatermarkImage", "Lza/G;", "f", "(LR9/M;ZLjava/util/List;ZZ)V", "isCheck", "photo", "g", "(ZLR9/M;)V", "a", "LR9/V0;", "j", "()LR9/V0;", "b", "LR9/N;", "i", "()LR9/N;", "c", "LR9/M;", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c extends RecyclerView.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final V0 view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final N photoItemListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private PhotoItem photoItem;

    /* JADX INFO: compiled from: LargeThumbnailViewHolder.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"V9/c$b", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LN3/i;", "target", "", "isFirstResource", "d", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LN3/i;Z)Z", "resource", "Lw3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LN3/i;Lw3/a;Z)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements h<Drawable> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PhotoItem f12379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ V0 f12380c;

        b(PhotoItem photoItem, V0 v10) {
            this.f12379b = photoItem;
            this.f12380c = v10;
        }

        @Override // M3.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean b(Drawable resource, Object model, i<Drawable> target, p291w3.a dataSource, boolean isFirstResource) {
            C4448t.f(resource, "resource");
            C4448t.f(model, "model");
            C4448t.f(target, "target");
            C4448t.f(dataSource, "dataSource");
            PhotoItem photoItemH = c.this.h();
            if (!C4448t.a(photoItemH.p(), this.f12379b.p())) {
                return false;
            }
            photoItemH.C(true);
            this.f12380c.getCheckBox().setShowUnavailableCheck(C4448t.a(photoItemH.getCancelRidePhotoLink(), Boolean.TRUE));
            this.f12380c.getCheckBox().setAvailable(photoItemH.z());
            c.this.getPhotoItemListener().c(photoItemH);
            return false;
        }

        @Override // M3.h
        public boolean d(GlideException e10, Object model, i<Drawable> target, boolean isFirstResource) {
            C4448t.f(target, "target");
            PhotoItem photoItemH = c.this.h();
            if (!C4448t.a(photoItemH.p(), this.f12379b.p())) {
                return false;
            }
            c.this.getPhotoItemListener().c(photoItemH);
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(V0 view, N photoItemListener) {
        super(view);
        C4448t.f(view, "view");
        C4448t.f(photoItemListener, "photoItemListener");
        this.view = view;
        this.photoItemListener = photoItemListener;
        Context context = view.getContext();
        C4448t.e(context, "getContext(...)");
        int iC = (int) C4390t.c(context, 16);
        s1.q(view.getCheckBox(), 0, iC, iC, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhotoItem h() {
        PhotoItem photoItem = this.photoItem;
        if (photoItem != null) {
            return photoItem;
        }
        C4448t.w("photoItem");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0087  */
    public final void f(PhotoItem photoItem, boolean isShowCheckBox, List<PhotoItem> selectedPhotos, boolean showPurchaseLabel, boolean useWatermarkImage) {
        String photoImageUrl;
        boolean z10;
        C4448t.f(photoItem, "photoItem");
        C4448t.f(selectedPhotos, "selectedPhotos");
        this.photoItem = photoItem;
        V0 v10 = this.view;
        v10.setId(photoItem.p());
        if (photoItem.y()) {
            v10.getThumbnail().setImageResource(R$drawable.img_photo_op_large_in_preparation);
            this.photoItemListener.c(photoItem);
        } else {
            if (C4448t.a(photoItem.getCancelRidePhotoLink(), Boolean.TRUE)) {
                photoImageUrl = photoItem.getFacilityImageUrl();
            } else {
                photoImageUrl = useWatermarkImage ? photoItem.getPhotoImageUrl() : photoItem.getPhotoImageWithoutWaterMarkUrl();
            }
            K.i(v10.getThumbnail(), photoImageUrl, R$drawable.img_photo_op_large_in_preparation, new b(photoItem, v10), new M3.i().k0(R$drawable.img_photo_op_large_in_preparation), false, 16, null);
        }
        TextView purchasedText = v10.getPurchasedText();
        if (showPurchaseLabel) {
            Boolean boughtDownLoad = photoItem.getBoughtDownLoad();
            Boolean bool = Boolean.TRUE;
            if (C4448t.a(boughtDownLoad, bool) || C4448t.a(photoItem.getBoughtCd(), bool)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        purchasedText.setVisibility(z10 ? 0 : 8);
        TextView discardedPhotoText = v10.getDiscardedPhotoText();
        Boolean cancelRidePhotoLink = photoItem.getCancelRidePhotoLink();
        Boolean bool2 = Boolean.TRUE;
        discardedPhotoText.setVisibility(C4448t.a(cancelRidePhotoLink, bool2) ? 0 : 8);
        if (C4448t.a(photoItem.getCancelRidePhotoLink(), bool2)) {
            ImageView thumbnail = v10.getThumbnail();
            int i10 = R$color.black_alpha50;
            Context context = v10.getContext();
            C4448t.e(context, "getContext(...)");
            thumbnail.setColorFilter(R0.a(i10, context));
        } else {
            v10.getThumbnail().setColorFilter((ColorFilter) null);
        }
        OlcCheckBox checkBox = v10.getCheckBox();
        checkBox.setVisibility(isShowCheckBox ? 0 : 8);
        checkBox.setChecked(selectedPhotos.contains(photoItem));
        checkBox.setShowUnavailableCheck(C4448t.a(photoItem.getCancelRidePhotoLink(), bool2));
        checkBox.setAvailable(photoItem.z());
        checkBox.setError(photoItem.q());
    }

    public final void g(boolean isCheck, PhotoItem photo) {
        C4448t.f(photo, "photo");
        V0 v10 = this.view;
        v10.getCheckBox().setChecked(isCheck);
        v10.getCheckBox().setError(photo.q());
        v10.getCheckBox().setAvailable(photo.z());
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
