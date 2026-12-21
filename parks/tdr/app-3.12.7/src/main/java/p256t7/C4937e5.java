package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentEntryRequestTimeSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4937e5 extends AbstractC4928d5 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f53341B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f53342C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f53343A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53342C = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
    }

    public C4937e5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f53341B, f53342C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53343A;
            this.f53343A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53304x, true);
            N.h(this.f53305y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53343A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53343A = 1L;
        }
        y();
    }

    private C4937e5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (TextView) objArr[2], (RecyclerView) objArr[1], (OlcToolbar) objArr[3]);
        this.f53343A = -1L;
        this.f53303w.setTag(null);
        this.f53304x.setTag(null);
        this.f53305y.setTag(null);
        B(view);
        r();
    }
}
