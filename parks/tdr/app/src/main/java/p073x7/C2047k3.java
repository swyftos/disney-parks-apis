package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: x7.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomShowPlaceSeatExplanationItemBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2047k3 extends AbstractC2038j3 {
    private static final ViewDataBinding.i A = null;
    private static final SparseIntArray B = null;
    private long z;

    public C2047k3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 3, A, B));
    }

    protected void h() {
        synchronized (this) {
            this.z = 0L;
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

    private C2047k3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (TextView) objArr[1], (ImageView) objArr[2], (TextView) objArr[0]);
        this.z = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        C(viewArr);
        r();
    }
}
