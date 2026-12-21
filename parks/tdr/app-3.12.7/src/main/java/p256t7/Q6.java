package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: ListItemCardGreetingBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Q6 extends P6 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f52736F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f52737G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f52738E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52737G = sparseIntArray;
        sparseIntArray.put(R$id.container, 1);
        sparseIntArray.put(R$id.facility_icon, 2);
        sparseIntArray.put(R$id.title, 3);
        sparseIntArray.put(R$id.icon_special_ticketing_status, 4);
        sparseIntArray.put(R$id.text_special_ticketing_status, 5);
        sparseIntArray.put(R$id.stand_by_time, 6);
        sparseIntArray.put(R$id.operation, 7);
    }

    public Q6(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 8, f52736F, f52737G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52738E = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52738E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52738E = 1L;
        }
        y();
    }

    private Q6(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (CardView) objArr[0], (ConstraintLayout) objArr[1], (FacilityIconView) objArr[2], (ImageView) objArr[4], (TextView) objArr[7], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[3]);
        this.f52738E = -1L;
        this.f52704w.setTag(null);
        C(viewArr);
        r();
    }
}
