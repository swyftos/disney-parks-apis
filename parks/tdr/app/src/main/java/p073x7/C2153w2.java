package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.common.ShowSeatExplanationItemView;

/* JADX INFO: renamed from: x7.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPremierAccessConfirmUseTimeAndTicketViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2153w2 extends AbstractC2144v2 {
    private static final ViewDataBinding.i G = null;
    private static final SparseIntArray H = null;
    private long F;

    public C2153w2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 9, G, H));
    }

    protected void h() {
        synchronized (this) {
            this.F = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.F = 1L;
        }
        y();
    }

    private C2153w2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ReservationExplanationItemView) objArr[6], (ShowSeatExplanationItemView) objArr[4], (ReservationExplanationItemView) objArr[3], (ReservationExplanationItemView) objArr[2], (ReservationExplanationItemView) objArr[1], (LinearLayout) objArr[8], (TextView) objArr[7], (ReservationExplanationItemView) objArr[5], (ReservationExplanationItemView) objArr[0]);
        this.F = -1L;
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
