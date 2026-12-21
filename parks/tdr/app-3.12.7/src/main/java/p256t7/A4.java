package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: compiled from: FragmentAuthorizeWebViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class A4 extends AbstractC5123z4 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f51917B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f51918C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f51919A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f51920z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51918C = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.progress_bar, 3);
    }

    public A4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f51917B, f51918C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f51919A;
            this.f51919A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f54426y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51919A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51919A = 1L;
        }
        y();
    }

    private A4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ProgressBar) objArr[3], (OlcToolbar) objArr[2], (WebView) objArr[1]);
        this.f51919A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f51920z = constraintLayout;
        constraintLayout.setTag(null);
        this.f54426y.setTag(null);
        B(view);
        r();
    }
}
