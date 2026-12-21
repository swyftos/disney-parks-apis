package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;
import p311xa.N;

/* JADX INFO: compiled from: ActivityNewsDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Y extends X {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f53050F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f53051G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f53052E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53051G = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.progress_bar, 3);
        sparseIntArray.put(R$id.title, 4);
        sparseIntArray.put(R$id.start_at, 5);
        sparseIntArray.put(R$id.news_layout, 6);
        sparseIntArray.put(R$id.error_web_view, 7);
    }

    public Y(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f53050F, f53051G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53052E;
            this.f53052E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52997y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53052E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53052E = 1L;
        }
        y();
    }

    private Y(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (OlcWebViewErrorView) objArr[7], (NestedScrollView) objArr[1], (LinearLayout) objArr[6], (ProgressBar) objArr[3], (TextView) objArr[5], (TextView) objArr[4], (OlcToolbar) objArr[2]);
        this.f53052E = -1L;
        this.f52995w.setTag(null);
        this.f52997y.setTag(null);
        B(view);
        r();
    }
}
