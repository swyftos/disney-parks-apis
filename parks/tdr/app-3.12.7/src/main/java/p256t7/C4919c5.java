package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentEntryRequestTicketSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4919c5 extends AbstractC4910b5 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f53227D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f53228E;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ConstraintLayout f53229B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f53230C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53228E = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.tab_location, 4);
        sparseIntArray.put(R$id.swipe_container, 5);
    }

    public C4919c5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f53227D, f53228E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53230C;
            this.f53230C = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53184w, true);
            N.h(this.f53187z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53230C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53230C = 1L;
        }
        y();
    }

    private C4919c5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[2], (SwipeRefreshLayout) objArr[5], (LocationTabLayoutView) objArr[4], (RecyclerView) objArr[1], (OlcToolbar) objArr[3]);
        this.f53230C = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53229B = constraintLayout;
        constraintLayout.setTag(null);
        this.f53184w.setTag(null);
        this.f53187z.setTag(null);
        B(view);
        r();
    }
}
