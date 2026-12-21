package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import p311xa.N;

/* JADX INFO: renamed from: t7.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInInformationListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4970i2 extends AbstractC4961h2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f53493A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f53494B = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f53495z;

    public C4970i2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 3, f53493A, f53494B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53495z;
            this.f53495z = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53456w, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53495z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53495z = 1L;
        }
        y();
    }

    private C4970i2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (RecyclerView) objArr[1], (SwipeRefreshLayout) objArr[0], (TextView) objArr[2]);
        this.f53495z = -1L;
        this.f53456w.setTag(null);
        this.f53457x.setTag(null);
        this.f53458y.setTag(null);
        C(viewArr);
        r();
    }
}
