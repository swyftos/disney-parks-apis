package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: x7.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInImageRoomNumberBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2028i2 extends AbstractC2019h2 {
    private static final SparseIntArray A = null;
    private static final ViewDataBinding.i z = null;
    private long y;

    public C2028i2(e eVar, View[] viewArr) {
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

    private C2028i2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (LinearLayoutCompat) objArr[0], (TextView) objArr[1]);
        this.y = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        C(viewArr);
        r();
    }
}
