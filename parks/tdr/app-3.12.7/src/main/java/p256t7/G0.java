package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebView;
import p311xa.N;

/* JADX INFO: compiled from: ActivityTpsWebViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class G0 extends F0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f52095C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f52096D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final G6 f52097A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f52098B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52096D = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.progress_bar, 4);
    }

    public G0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f52095C, f52096D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52098B;
            this.f52098B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52072z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52098B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52098B = 1L;
        }
        y();
    }

    private G0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (RelativeLayout) objArr[0], (ProgressBar) objArr[4], (OlcToolbar) objArr[3], (TpsWebView) objArr[1]);
        this.f52098B = -1L;
        this.f52069w.setTag(null);
        Object obj = objArr[2];
        this.f52097A = obj != null ? G6.a((View) obj) : null;
        this.f52072z.setTag(null);
        B(view);
        r();
    }
}
