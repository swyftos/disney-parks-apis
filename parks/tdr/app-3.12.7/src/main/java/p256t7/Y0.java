package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import p311xa.N;

/* JADX INFO: compiled from: BottomSheetRouteSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Y0 extends X0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final ViewDataBinding.i f53053y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final SparseIntArray f53054z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f53055x;

    public Y0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 1, f53053y, f53054z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53055x;
            this.f53055x = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52999w, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53055x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53055x = 1L;
        }
        y();
    }

    private Y0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (RecyclerView) objArr[0]);
        this.f53055x = -1L;
        this.f52999w.setTag(null);
        B(view);
        r();
    }
}
