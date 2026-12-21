package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityAvatarSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4904b extends AbstractC4895a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f53156A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f53157B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f53158z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53157B = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
    }

    public C4904b(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, f53156A, f53157B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53158z;
            this.f53158z = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53125x, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53158z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53158z = 1L;
        }
        y();
    }

    private C4904b(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (RecyclerView) objArr[1], (OlcToolbar) objArr[2]);
        this.f53158z = -1L;
        this.f53124w.setTag(null);
        this.f53125x.setTag(null);
        B(view);
        r();
    }
}
