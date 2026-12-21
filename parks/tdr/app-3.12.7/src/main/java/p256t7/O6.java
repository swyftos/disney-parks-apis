package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: ListItemCardAttractionBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class O6 extends N6 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ViewDataBinding.i f52613F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final SparseIntArray f52614G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f52615E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52614G = sparseIntArray;
        sparseIntArray.put(R$id.container, 1);
        sparseIntArray.put(R$id.facility_icon, 2);
        sparseIntArray.put(R$id.title, 3);
        sparseIntArray.put(R$id.premier_access_status, 4);
        sparseIntArray.put(R$id.text_priority_pass_ticketing_status, 5);
        sparseIntArray.put(R$id.text_special_ticketing_status, 6);
        sparseIntArray.put(R$id.operation, 7);
    }

    public O6(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 8, f52613F, f52614G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52615E = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52615E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52615E = 1L;
        }
        y();
    }

    private O6(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (CardView) objArr[0], (ConstraintLayout) objArr[1], (FacilityIconView) objArr[2], (TextView) objArr[7], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[3]);
        this.f52615E = -1L;
        this.f52574w.setTag(null);
        C(viewArr);
        r();
    }
}
