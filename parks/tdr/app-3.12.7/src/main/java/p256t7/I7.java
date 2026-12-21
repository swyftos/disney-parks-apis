package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.PhotoCardView;

/* JADX INFO: compiled from: ListItemPhotoListCardBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class I7 extends H7 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f52219A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f52220z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final FrameLayout f52221x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f52222y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52219A = sparseIntArray;
        sparseIntArray.put(R$id.photo_card, 1);
    }

    public I7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 2, f52220z, f52219A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52222y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52222y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52222y = 1L;
        }
        y();
    }

    private I7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (PhotoCardView) objArr[1]);
        this.f52222y = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f52221x = frameLayout;
        frameLayout.setTag(null);
        B(view);
        r();
    }
}
