package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import p311xa.N;

/* JADX INFO: compiled from: BottomSheetDateSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class W0 extends V0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final ViewDataBinding.i f52963y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final SparseIntArray f52964z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f52965x;

    public W0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 1, f52963y, f52964z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52965x;
            this.f52965x = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f52921w, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52965x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52965x = 1L;
        }
        y();
    }

    private W0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (RecyclerView) objArr[0]);
        this.f52965x = -1L;
        this.f52921w.setTag(null);
        B(view);
        r();
    }
}
