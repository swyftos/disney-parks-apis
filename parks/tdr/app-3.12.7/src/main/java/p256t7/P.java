package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: compiled from: ActivityMessageDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class P extends O {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f52620F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f52621G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f52622E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52621G = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.title, 4);
        sparseIntArray.put(R$id.start_at_text_view, 5);
        sparseIntArray.put(R$id.border_view, 6);
        sparseIntArray.put(R$id.details_text_view, 7);
    }

    public P(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 8, f52620F, f52621G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52622E;
            this.f52622E = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52590y, true);
            N.h(this.f52584A, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52622E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52622E = 1L;
        }
        y();
    }

    private P(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (View) objArr[6], (ConstraintLayout) objArr[0], (Button) objArr[2], (TextView) objArr[7], (NestedScrollView) objArr[1], (TextView) objArr[5], (TextView) objArr[4], (OlcToolbar) objArr[3]);
        this.f52622E = -1L;
        this.f52589x.setTag(null);
        this.f52590y.setTag(null);
        this.f52584A.setTag(null);
        B(view);
        r();
    }
}
