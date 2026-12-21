package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.common.ShowSeatExplanationItemView;

/* JADX INFO: renamed from: t7.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPremierAccessConfirmUseTimeAndTicketViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5077u2 extends AbstractC5068t2 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final ViewDataBinding.i f54144G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final SparseIntArray f54145H = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f54146F;

    public C5077u2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 9, f54144G, f54145H));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54146F = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54146F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54146F = 1L;
        }
        y();
    }

    private C5077u2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ReservationExplanationItemView) objArr[6], (ShowSeatExplanationItemView) objArr[4], (ReservationExplanationItemView) objArr[3], (ReservationExplanationItemView) objArr[2], (ReservationExplanationItemView) objArr[1], (LinearLayout) objArr[8], (TextView) objArr[7], (ReservationExplanationItemView) objArr[5], (ReservationExplanationItemView) objArr[0]);
        this.f54146F = -1L;
        this.f54093w.setTag(null);
        this.f54094x.setTag(null);
        this.f54095y.setTag(null);
        this.f54096z.setTag(null);
        this.f54088A.setTag(null);
        this.f54089B.setTag(null);
        this.f54090C.setTag(null);
        this.f54091D.setTag(null);
        this.f54092E.setTag(null);
        C(viewArr);
        r();
    }
}
