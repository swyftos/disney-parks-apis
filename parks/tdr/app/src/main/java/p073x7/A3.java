package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.ui.common.PassPagerView;
import jp.tokyodisneyresort.portalapp.ui.main.ReloadButton;
import ya.M;

/* JADX INFO: compiled from: CustomTicketDetailListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class A3 extends AbstractC2181z3 {
    private static final ViewDataBinding.i B = null;
    private static final SparseIntArray C = null;
    private long A;

    public A3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 4, B, C));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.y, true);
            M.g(this.z, true);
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

    private A3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (ReloadButton) objArr[3], (PassPagerView) objArr[2], (ViewPager) objArr[0]);
        this.A = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        C(viewArr);
        r();
    }
}
