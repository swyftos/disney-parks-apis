package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcLxIndicatorGroup;
import ya.M;

/* JADX INFO: compiled from: CustomTutorialBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class M3 extends L3 {
    private static final ViewDataBinding.i F = null;
    private static final SparseIntArray G;
    private long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R$id.indicator_tutorial, 4);
        sparseIntArray.put(R$id.button_skip, 5);
        sparseIntArray.put(R$id.button_login, 6);
        sparseIntArray.put(R$id.button_login_later, 7);
    }

    public M3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 8, F, G));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.z, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.E = 1L;
        }
        y();
    }

    private M3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (Button) objArr[6], (TextView) objArr[7], (TextView) objArr[5], (ConstraintLayout) objArr[3], (OlcLxIndicatorGroup) objArr[4], (TextView) objArr[2], (TextView) objArr[1], (ViewPager) objArr[0]);
        this.E = -1L;
        this.z.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        C(viewArr);
        r();
    }
}
