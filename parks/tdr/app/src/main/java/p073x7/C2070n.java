package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;
import ya.M;

/* JADX INFO: renamed from: x7.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityDetailMapBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2070n extends AbstractC2061m {
    private static final ViewDataBinding.i B = null;
    private static final SparseIntArray C;
    private long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.map_view, 3);
    }

    public C2070n(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, B, C));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.w, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.A = 1L;
        }
        y();
    }

    private C2070n(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityCardListViewPager) objArr[1], (LinearLayout) objArr[0], (DetailMapView) objArr[3], (OlcToolbar) objArr[2]);
        this.A = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        B(view);
        r();
    }
}
