package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFastPassInfoBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5065t extends AbstractC5056s {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f54064D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f54065E;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final NestedScrollView f54066B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f54067C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54065E = sparseIntArray;
        sparseIntArray.put(R$id.pass_bottom_layout, 3);
        sparseIntArray.put(R$id.fast_pass_view_pager, 4);
        sparseIntArray.put(R$id.toolbar, 5);
    }

    public C5065t(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f54064D, f54065E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54067C;
            this.f54067C = 0L;
        }
        if ((j10 & 1) != 0) {
            N.f(this.f54066B, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54067C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54067C = 1L;
        }
        y();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private C5065t(e eVar, View view, Object[] objArr) {
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        ViewPager viewPager = (ViewPager) objArr[4];
        Object obj = objArr[3];
        super(eVar, view, 0, constraintLayout, viewPager, obj != null ? F6.a((View) obj) : null, (ConstraintLayout) objArr[2], (OlcToolbar) objArr[5]);
        this.f54067C = -1L;
        this.f54032w.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f54066B = nestedScrollView;
        nestedScrollView.setTag(null);
        this.f54035z.setTag(null);
        B(view);
        r();
    }
}
