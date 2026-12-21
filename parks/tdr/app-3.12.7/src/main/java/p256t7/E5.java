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

/* JADX INFO: compiled from: FragmentOnlineCheckInNoticeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class E5 extends D5 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final ViewDataBinding.i f52054G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final SparseIntArray f52055H;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final ConstraintLayout f52056E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f52057F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52055H = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.progress_bar, 3);
        sparseIntArray.put(R$id.layout_notice, 4);
        sparseIntArray.put(R$id.text_title, 5);
        sparseIntArray.put(R$id.text_updated_at, 6);
        sparseIntArray.put(R$id.border, 7);
        sparseIntArray.put(R$id.error_web_view, 8);
    }

    public E5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 9, f52054G, f52055H));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52057F;
            this.f52057F = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52016A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52057F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52057F = 1L;
        }
        y();
    }

    private E5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (View) objArr[7], (OlcWebViewErrorView) objArr[8], (LinearLayout) objArr[4], (ProgressBar) objArr[3], (NestedScrollView) objArr[1], (TextView) objArr[5], (TextView) objArr[6], (OlcToolbar) objArr[2]);
        this.f52057F = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52056E = constraintLayout;
        constraintLayout.setTag(null);
        this.f52016A.setTag(null);
        B(view);
        r();
    }
}
