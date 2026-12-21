package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.main.list.FacilityRecyclerView;
import p311xa.N;

/* JADX INFO: compiled from: CustomListModeLayoutBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class S1 extends R1 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f52812D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f52813E;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f52814C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52813E = sparseIntArray;
        sparseIntArray.put(R$id.tab_layout, 2);
        sparseIntArray.put(R$id.tab_content_layout, 3);
        sparseIntArray.put(R$id.refresh, 4);
        sparseIntArray.put(R$id.button_sort_menu, 5);
    }

    public S1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f52812D, f52813E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52814C;
            this.f52814C = 0L;
        }
        if ((j10 & 1) != 0) {
            N.j(this.f52763x, true);
            N.h(this.f52764y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52814C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52814C = 1L;
        }
        y();
    }

    private S1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[5], (FrameLayout) objArr[0], (FacilityRecyclerView) objArr[1], (SwipeRefreshLayout) objArr[4], (ConstraintLayout) objArr[3], (LocationTabLayoutView) objArr[2]);
        this.f52814C = -1L;
        this.f52763x.setTag(null);
        this.f52764y.setTag(null);
        B(view);
        r();
    }
}
