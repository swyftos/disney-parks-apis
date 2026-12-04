package p073x7;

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
import ya.M;

/* JADX INFO: compiled from: FragmentPhotoListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class W5 extends V5 {
    private static final ViewDataBinding.i F = null;
    private static final SparseIntArray G;
    private long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.scroll_out_container, 4);
        sparseIntArray.put(R$id.photo_tab_layout, 5);
        sparseIntArray.put(R$id.refresh, 6);
        sparseIntArray.put(R$id.photo_layout_change, 7);
    }

    public W5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, F, G));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.w, true);
            M.h(this.A, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.E = 1L;
        }
        y();
    }

    private W5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (PhotoListAnchorTextView) objArr[2], (ImageView) objArr[7], (FrameLayout) objArr[0], (OlcTabLayout) objArr[5], (PhotoListRecyclerView) objArr[1], (SwipeRefreshLayout) objArr[6], (FrameLayout) objArr[4], (OlcToolbar) objArr[3]);
        this.E = -1L;
        this.w.setTag(null);
        this.y.setTag(null);
        this.A.setTag(null);
        B(view);
        r();
    }
}
