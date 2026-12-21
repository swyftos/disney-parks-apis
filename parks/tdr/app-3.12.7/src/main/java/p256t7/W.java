package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebView;
import p311xa.N;

/* JADX INFO: compiled from: ActivityMobileOrderWebViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class W extends V {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f52959C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f52960D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ConstraintLayout f52961A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f52962B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52960D = sparseIntArray;
        sparseIntArray.put(R$id.error_container, 3);
        sparseIntArray.put(R$id.toolbar, 4);
    }

    public W(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f52959C, f52960D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52962B;
            this.f52962B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.j(this.f52918x, true);
            N.e(this.f52920z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52962B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52962B = 1L;
        }
        y();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private W(e eVar, View view, Object[] objArr) {
        Object obj = objArr[3];
        super(eVar, view, 0, obj != null ? G6.a((View) obj) : null, (ProgressBar) objArr[2], (OlcToolbar) objArr[4], (MobileOrderWebView) objArr[1]);
        this.f52962B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52961A = constraintLayout;
        constraintLayout.setTag(null);
        this.f52918x.setTag(null);
        this.f52920z.setTag(null);
        B(view);
        r();
    }
}
