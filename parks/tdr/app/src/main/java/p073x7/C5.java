package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcLxIndicatorGroup;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: compiled from: FragmentOnlineCheckInGuideBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C5 extends B5 {
    private static final ViewDataBinding.i D = null;
    private static final SparseIntArray E;
    private long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R$id.pager_description, 2);
        sparseIntArray.put(R$id.indicator_description, 3);
        sparseIntArray.put(R$id.button_ok, 4);
        sparseIntArray.put(R$id.toolbar, 5);
    }

    public C5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, D, E));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.y, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.C = 1L;
        }
        y();
    }

    private C5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[4], (ConstraintLayout) objArr[0], (FrameLayout) objArr[1], (OlcLxIndicatorGroup) objArr[3], (ViewPager) objArr[2], (OlcToolbar) objArr[5]);
        this.C = -1L;
        this.x.setTag(null);
        this.y.setTag(null);
        B(view);
        r();
    }
}
