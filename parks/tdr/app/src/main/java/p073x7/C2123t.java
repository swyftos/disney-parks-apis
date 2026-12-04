package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFastPassInfoBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2123t extends AbstractC2114s {
    private static final ViewDataBinding.i D = null;
    private static final SparseIntArray E;
    private final NestedScrollView B;
    private long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R$id.pass_bottom_layout, 3);
        sparseIntArray.put(R$id.fast_pass_view_pager, 4);
        sparseIntArray.put(R$id.toolbar, 5);
    }

    public C2123t(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, D, E));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        if ((j & 1) != 0) {
            M.f(this.B, true);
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

    /* JADX WARN: Illegal instructions before constructor call */
    private C2123t(e eVar, View view, Object[] objArr) {
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        ViewPager viewPager = (ViewPager) objArr[4];
        Object obj = objArr[3];
        super(eVar, view, 0, constraintLayout, viewPager, obj != null ? H6.a((View) obj) : null, (ConstraintLayout) objArr[2], (OlcToolbar) objArr[5]);
        this.C = -1L;
        this.w.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.B = nestedScrollView;
        nestedScrollView.setTag(null);
        this.z.setTag(null);
        B(view);
        r();
    }
}
