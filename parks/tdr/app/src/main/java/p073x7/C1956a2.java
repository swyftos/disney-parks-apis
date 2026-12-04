package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: x7.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInExplanationViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1956a2 extends Z1 {
    private static final ViewDataBinding.i B = null;
    private static final SparseIntArray C = null;
    private long A;

    public C1956a2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 4, B, C));
    }

    protected void h() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.A = 1L;
        }
        y();
    }

    private C1956a2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageView) objArr[3], (TextView) objArr[2], (TextView) objArr[0], (TextView) objArr[1]);
        this.A = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        C(viewArr);
        r();
    }
}
