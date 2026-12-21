package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;
import p311xa.N;

/* JADX INFO: renamed from: t7.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityDetailMapBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5012n extends AbstractC5003m {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f53756B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f53757C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f53758A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53757C = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.map_view, 3);
    }

    public C5012n(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f53756B, f53757C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53758A;
            this.f53758A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53720w, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53758A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53758A = 1L;
        }
        y();
    }

    private C5012n(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityCardListViewPager) objArr[1], (LinearLayout) objArr[0], (DetailMapView) objArr[3], (OlcToolbar) objArr[2]);
        this.f53758A = -1L;
        this.f53720w.setTag(null);
        this.f53721x.setTag(null);
        B(view);
        r();
    }
}
