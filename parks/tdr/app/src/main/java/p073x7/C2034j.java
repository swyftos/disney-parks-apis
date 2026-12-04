package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.common.NoSwipeViewPager;

/* JADX INFO: renamed from: x7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityCreditcardInfoBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2034j extends AbstractC2025i {
    private static final ViewDataBinding.i y = null;
    private static final SparseIntArray z = null;
    private long x;

    public C2034j(e eVar, View view) {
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

    private C2034j(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (NoSwipeViewPager) objArr[0]);
        this.x = -1L;
        this.w.setTag(null);
        B(view);
        r();
    }
}
