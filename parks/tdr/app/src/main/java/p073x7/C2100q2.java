package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: x7.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOrderContentConfirmationDownloadBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2100q2 extends AbstractC2091p2 {
    private static final ViewDataBinding.i H = null;
    private static final SparseIntArray I = null;
    private final View F;
    private long G;

    public C2100q2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 10, H, I));
    }

    protected void h() {
        synchronized (this) {
            this.G = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.G = 1L;
        }
        y();
    }

    private C2100q2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[0], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[1], (TextView) objArr[7]);
        this.G = -1L;
        View view = (View) objArr[9];
        this.F = view;
        view.setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        C(viewArr);
        r();
    }
}
