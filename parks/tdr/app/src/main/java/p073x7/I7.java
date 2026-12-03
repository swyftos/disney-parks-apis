package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Space;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: compiled from: ListItemOnlineCheckInRouteEmptyBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class I7 extends H7 {
    private static final ViewDataBinding.i y = null;
    private static final SparseIntArray z = null;
    private final Space w;
    private long x;

    public I7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 1, y, z));
    }

    protected void h() {
        synchronized (this) {
            this.x = 0L;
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

    private I7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0);
        this.x = -1L;
        Space space = (Space) objArr[0];
        this.w = space;
        space.setTag(null);
        B(view);
        r();
    }
}
