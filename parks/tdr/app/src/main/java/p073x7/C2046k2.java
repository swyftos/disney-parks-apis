package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import ya.M;

/* JADX INFO: renamed from: x7.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInInformationListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2046k2 extends AbstractC2037j2 {
    private static final ViewDataBinding.i A = null;
    private static final SparseIntArray B = null;
    private long z;

    public C2046k2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 3, A, B));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.z;
            this.z = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.w, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.z = 1L;
        }
        y();
    }

    private C2046k2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (RecyclerView) objArr[1], (SwipeRefreshLayout) objArr[0], (TextView) objArr[2]);
        this.z = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        C(viewArr);
        r();
    }
}
