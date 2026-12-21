package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.webview.BrazeWebView;
import p311xa.N;

/* JADX INFO: renamed from: t7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityBrazeWebViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4940f extends AbstractC4931e {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f53351C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f53352D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ConstraintLayout f53353A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f53354B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53352D = sparseIntArray;
        sparseIntArray.put(R$id.error_container, 2);
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.progress_bar, 4);
    }

    public C4940f(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f53351C, f53352D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53354B;
            this.f53354B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53321z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53354B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53354B = 1L;
        }
        y();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private C4940f(e eVar, View view, Object[] objArr) {
        Object obj = objArr[2];
        super(eVar, view, 0, obj != null ? G6.a((View) obj) : null, (ProgressBar) objArr[4], (OlcToolbar) objArr[3], (BrazeWebView) objArr[1]);
        this.f53354B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53353A = constraintLayout;
        constraintLayout.setTag(null);
        this.f53321z.setTag(null);
        B(view);
        r();
    }
}
