package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;

/* JADX INFO: compiled from: CustomUserIdEditLayoutBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class Q3 extends P3 {
    private static final SparseIntArray A = null;
    private static final ViewDataBinding.i z = null;
    private long y;

    public Q3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 2, z, A));
    }

    protected void h() {
        synchronized (this) {
            this.y = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.y = 1L;
        }
        y();
    }

    private Q3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ClearEditTextView) objArr[1], (TextView) objArr[0]);
        this.y = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        C(viewArr);
        r();
    }
}
