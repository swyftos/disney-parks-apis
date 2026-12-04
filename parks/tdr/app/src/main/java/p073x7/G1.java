package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: compiled from: CustomFacilitySuspensionsBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class G1 extends F1 {
    private static final ViewDataBinding.i A = null;
    private static final SparseIntArray B = null;
    private final TextView y;
    private long z;

    public G1(e eVar, View[] viewArr) {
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

    private G1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (LinearLayout) objArr[2], (TextView) objArr[1]);
        this.z = -1L;
        this.w.setTag(null);
        TextView textView = (TextView) objArr[0];
        this.y = textView;
        textView.setTag(null);
        this.x.setTag(null);
        C(viewArr);
        r();
    }
}
