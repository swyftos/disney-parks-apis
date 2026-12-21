package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcLxIndicatorGroup;
import p311xa.N;

/* JADX INFO: compiled from: CustomTutorialBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class K3 extends J3 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f52307F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f52308G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f52309E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52308G = sparseIntArray;
        sparseIntArray.put(R$id.indicator_tutorial, 4);
        sparseIntArray.put(R$id.button_skip, 5);
        sparseIntArray.put(R$id.button_login, 6);
        sparseIntArray.put(R$id.button_login_later, 7);
    }

    public K3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 8, f52307F, f52308G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52309E;
            this.f52309E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52260z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52309E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52309E = 1L;
        }
        y();
    }

    private K3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (Button) objArr[6], (TextView) objArr[7], (TextView) objArr[5], (ConstraintLayout) objArr[3], (OlcLxIndicatorGroup) objArr[4], (TextView) objArr[2], (TextView) objArr[1], (ViewPager) objArr[0]);
        this.f52309E = -1L;
        this.f52260z.setTag(null);
        this.f52254B.setTag(null);
        this.f52255C.setTag(null);
        this.f52256D.setTag(null);
        C(viewArr);
        r();
    }
}
