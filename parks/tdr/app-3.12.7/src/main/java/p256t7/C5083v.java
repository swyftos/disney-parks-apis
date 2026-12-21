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

/* JADX INFO: renamed from: t7.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFastpassCancelBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5083v extends AbstractC5074u {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f54167C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f54168D;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f54169B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54168D = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.description, 4);
    }

    public C5083v(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f54167C, f54168D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54169B;
            this.f54169B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f54135y, true);
            N.h(this.f54136z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54169B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54169B = 1L;
        }
        y();
    }

    private C5083v(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (TextView) objArr[4], (TextView) objArr[2], (RecyclerView) objArr[1], (OlcToolbar) objArr[3]);
        this.f54169B = -1L;
        this.f54133w.setTag(null);
        this.f54135y.setTag(null);
        this.f54136z.setTag(null);
        B(view);
        r();
    }
}
