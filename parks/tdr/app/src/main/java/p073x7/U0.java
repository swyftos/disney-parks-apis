package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import ya.M;

/* JADX INFO: compiled from: BottomSheetCategorySelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class U0 extends T0 {
    private static final ViewDataBinding.i y = null;
    private static final SparseIntArray z = null;
    private long x;

    public U0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 1, y, z));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.w, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.x = 1L;
        }
        y();
    }

    private U0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (RecyclerView) objArr[0]);
        this.x = -1L;
        this.w.setTag(null);
        B(view);
        r();
    }
}
