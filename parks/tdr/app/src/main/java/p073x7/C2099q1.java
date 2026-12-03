package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: x7.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomDateSelectListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2099q1 extends AbstractC2090p1 {
    private static final SparseIntArray A = null;
    private static final ViewDataBinding.i z = null;
    private long y;

    public C2099q1(e eVar, View[] viewArr) {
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

    private C2099q1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageView) objArr[0], (TextView) objArr[1]);
        this.y = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        C(viewArr);
        r();
    }
}
