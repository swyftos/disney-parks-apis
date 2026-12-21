package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcTabLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListAnchorTextView;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListRecyclerView;
import p311xa.N;

/* JADX INFO: compiled from: FragmentPhotoListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class U5 extends T5 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f52906F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f52907G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f52908E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52907G = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.scroll_out_container, 4);
        sparseIntArray.put(R$id.photo_tab_layout, 5);
        sparseIntArray.put(R$id.refresh, 6);
        sparseIntArray.put(R$id.photo_layout_change, 7);
    }

    public U5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f52906F, f52907G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52908E;
            this.f52908E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52877w, true);
            N.h(this.f52873A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52908E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52908E = 1L;
        }
        y();
    }

    private U5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (PhotoListAnchorTextView) objArr[2], (ImageView) objArr[7], (FrameLayout) objArr[0], (OlcTabLayout) objArr[5], (PhotoListRecyclerView) objArr[1], (SwipeRefreshLayout) objArr[6], (FrameLayout) objArr[4], (OlcToolbar) objArr[3]);
        this.f52908E = -1L;
        this.f52877w.setTag(null);
        this.f52879y.setTag(null);
        this.f52873A.setTag(null);
        B(view);
        r();
    }
}
