package jp.tokyodisneyresort.portalapp.ui.photo.list;

import S9.O0;
import S9.PhotoItem;
import S9.V0;
import S9.W0;
import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListRecyclerView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PhotoListRecyclerView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 02\u00020\u0001:\u00011B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016R.\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0016R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010'\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\"8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0013\u0010)\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b(\u0010\u001bR$\u0010/\u001a\u00020*2\u0006\u0010\u0017\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "position", "LS9/M;", "W1", "(I)LS9/M;", "Lza/G;", "Y1", "()V", "photo", "LS9/V0;", "X1", "(LS9/M;)LS9/V0;", "Z1", "(LS9/M;)V", "value", "h1", "LS9/M;", "getFocusedPhoto", "()LS9/M;", "setFocusedPhoto", "focusedPhoto", "Ljava/lang/Runnable;", "i1", "Ljava/lang/Runnable;", "invisibleRunnable", "Landroidx/recyclerview/widget/RecyclerView$o;", "getDecor", "()Landroidx/recyclerview/widget/RecyclerView$o;", "setDecor", "(Landroidx/recyclerview/widget/RecyclerView$o;)V", "decor", "getInferredSeeingPhoto", "inferredSeeingPhoto", "LS9/O0;", "getPhotoListAdapter", "()LS9/O0;", "setPhotoListAdapter", "(LS9/O0;)V", "photoListAdapter", "j1", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PhotoListRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: h1, reason: from kotlin metadata */
    private PhotoItem focusedPhoto;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    private Runnable invisibleRunnable;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoListRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V1(PhotoListRecyclerView photoListRecyclerView, PhotoItem photoItem) {
        photoListRecyclerView.invisibleRunnable = null;
        ConstraintLayout constraintLayoutX1 = photoListRecyclerView.X1(photoItem);
        if (constraintLayoutX1 != null) {
            constraintLayoutX1.setVisibility(4);
        }
    }

    private final PhotoItem W1(int position) {
        W0 w0I0 = i0(position);
        if (w0I0 != null) {
            return w0I0.a(getPhotoListAdapter().l());
        }
        return null;
    }

    private final RecyclerView.o getDecor() {
        RecyclerView.o oVarY0 = y0(0);
        C1346t.e(oVarY0, "getItemDecorationAt(...)");
        return oVarY0;
    }

    private final void setDecor(RecyclerView.o oVar) {
        if (getItemDecorationCount() > 0) {
            q1(y0(0));
        }
        o(oVar, 0);
    }

    public final V0 X1(PhotoItem photo) {
        C1346t.f(photo, "photo");
        return getPhotoListAdapter().n(photo, this);
    }

    public final void Y1() {
        getPhotoListAdapter().v(this);
    }

    public final void Z1(PhotoItem photo) {
        C1346t.f(photo, "photo");
        getPhotoListAdapter().w(photo, this);
    }

    public final PhotoItem getFocusedPhoto() {
        return this.focusedPhoto;
    }

    public final PhotoItem getInferredSeeingPhoto() {
        LinearLayoutManager layoutManager = getLayoutManager();
        C1346t.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iI2 = layoutManager.i2();
        PhotoItem photoItemW1 = W1(iI2);
        return photoItemW1 == null ? W1(iI2 + 1) : photoItemW1;
    }

    public final O0 getPhotoListAdapter() {
        RecyclerView.h adapter = getAdapter();
        C1346t.d(adapter, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListRecyclerAdapter");
        return (O0) adapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setFocusedPhoto(final PhotoItem photoItem) {
        PhotoItem photoItem2 = this.focusedPhoto;
        if (photoItem2 != null) {
            Runnable runnable = this.invisibleRunnable;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            ConstraintLayout constraintLayoutX1 = X1(photoItem2);
            if (constraintLayoutX1 != null) {
                constraintLayoutX1.setVisibility(0);
            }
        }
        this.focusedPhoto = photoItem;
        if (photoItem != null) {
            Runnable runnable2 = new Runnable() { // from class: S9.P0
                @Override // java.lang.Runnable
                public final void run() {
                    PhotoListRecyclerView.V1(this.a, photoItem);
                }
            };
            this.invisibleRunnable = runnable2;
            postDelayed(runnable2, 200L);
        }
    }

    public final void setPhotoListAdapter(O0 value) {
        C1346t.f(value, "value");
        if (getAdapter() instanceof O0) {
            s1(getPhotoListAdapter().k());
        }
        setAdapter(value);
        setDecor(value.j());
        q(value.k());
    }

    public /* synthetic */ PhotoListRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoListRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        setHasFixedSize(true);
    }
}
