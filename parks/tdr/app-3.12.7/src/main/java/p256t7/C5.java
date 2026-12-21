package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcTabLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information.OnlineCheckInInformationListView;

/* JADX INFO: compiled from: FragmentOnlineCheckInInformationBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5 extends B5 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f51981B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f51982C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f51983A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51982C = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 1);
        sparseIntArray.put(R$id.tab_information, 2);
        sparseIntArray.put(R$id.information_list_view, 3);
    }

    public C5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f51981B, f51982C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f51983A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51983A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51983A = 1L;
        }
        y();
    }

    private C5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (OnlineCheckInInformationListView) objArr[3], (OlcTabLayout) objArr[2], (OlcToolbar) objArr[1]);
        this.f51983A = -1L;
        this.f51952w.setTag(null);
        B(view);
        r();
    }
}
