package p256t7;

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
import p311xa.N;

/* JADX INFO: compiled from: FragmentOnlineCheckInGuideBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class A5 extends AbstractC5124z5 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f51921D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f51922E;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f51923C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51922E = sparseIntArray;
        sparseIntArray.put(R$id.pager_description, 2);
        sparseIntArray.put(R$id.indicator_description, 3);
        sparseIntArray.put(R$id.button_ok, 4);
        sparseIntArray.put(R$id.toolbar, 5);
    }

    public A5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f51921D, f51922E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f51923C;
            this.f51923C = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f54431y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51923C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51923C = 1L;
        }
        y();
    }

    private A5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[4], (ConstraintLayout) objArr[0], (FrameLayout) objArr[1], (OlcLxIndicatorGroup) objArr[3], (ViewPager) objArr[2], (OlcToolbar) objArr[5]);
        this.f51923C = -1L;
        this.f54430x.setTag(null);
        this.f54431y.setTag(null);
        B(view);
        r();
    }
}
