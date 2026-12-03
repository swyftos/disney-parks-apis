package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: x7.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOrderContentConfirmationCdBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2082o2 extends AbstractC2073n2 {
    private static final ViewDataBinding.i L = null;
    private static final SparseIntArray M = null;
    private final View J;
    private long K;

    public C2082o2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 14, L, M));
    }

    protected void h() {
        synchronized (this) {
            this.K = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.K = 1L;
        }
        y();
    }

    private C2082o2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (View) objArr[10], (ImageView) objArr[12], (TextView) objArr[11], (TextView) objArr[2], (TextView) objArr[8], (ImageView) objArr[5], (TextView) objArr[4], (ImageView) objArr[6], (TextView) objArr[3], (TextView) objArr[0], (TextView) objArr[9], (TextView) objArr[7], (TextView) objArr[1]);
        this.K = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        View view = (View) objArr[13];
        this.J = view;
        view.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        C(viewArr);
        r();
    }
}
