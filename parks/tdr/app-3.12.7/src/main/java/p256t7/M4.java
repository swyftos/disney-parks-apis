package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: compiled from: FragmentDeliveryTimeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class M4 extends L4 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f52422C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f52423D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ScrollView f52424A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f52425B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f52426z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52423D = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.radio_group_delivery_time, 4);
    }

    public M4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f52422C, f52423D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52425B;
            this.f52425B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52358w, true);
            N.h(this.f52424A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52425B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52425B = 1L;
        }
        y();
    }

    private M4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[2], (RadioGroup) objArr[4], (OlcToolbar) objArr[3]);
        this.f52425B = -1L;
        this.f52358w.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52426z = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.f52424A = scrollView;
        scrollView.setTag(null);
        B(view);
        r();
    }
}
