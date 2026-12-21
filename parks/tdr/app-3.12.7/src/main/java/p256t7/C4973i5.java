package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.i5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentExperienceShareRoomKeyUserListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4973i5 extends AbstractC4964h5 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f53504C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f53505D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ConstraintLayout f53506A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f53507B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53505D = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.refresh, 4);
    }

    public C4973i5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f53504C, f53505D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53507B;
            this.f53507B = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53468w, true);
            N.h(this.f53469x, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53507B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53507B = 1L;
        }
        y();
    }

    private C4973i5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[2], (RecyclerView) objArr[1], (SwipeRefreshLayout) objArr[4], (OlcToolbar) objArr[3]);
        this.f53507B = -1L;
        this.f53468w.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53506A = constraintLayout;
        constraintLayout.setTag(null);
        this.f53469x.setTag(null);
        B(view);
        r();
    }
}
