package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: ListItemSnapphotoBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class S7 extends R7 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f52835C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f52836D;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f52837B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52836D = sparseIntArray;
        sparseIntArray.put(R$id.status, 1);
        sparseIntArray.put(R$id.snap_photo_status, 2);
        sparseIntArray.put(R$id.title, 3);
        sparseIntArray.put(R$id.facility_icon, 4);
    }

    public S7(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 5, f52835C, f52836D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52837B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52837B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52837B = 1L;
        }
        y();
    }

    private S7(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ConstraintLayout) objArr[0], (FacilityIconView) objArr[4], (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[3]);
        this.f52837B = -1L;
        this.f52801w.setTag(null);
        C(viewArr);
        r();
    }
}
