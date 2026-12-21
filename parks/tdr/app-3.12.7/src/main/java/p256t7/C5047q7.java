package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: renamed from: t7.q7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemGreetingBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5047q7 extends AbstractC5038p7 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f53962E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f53963F;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f53964D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53963F = sparseIntArray;
        sparseIntArray.put(R$id.facility_icon, 1);
        sparseIntArray.put(R$id.title, 2);
        sparseIntArray.put(R$id.icon_special_ticketing_status, 3);
        sparseIntArray.put(R$id.text_special_ticketing_status, 4);
        sparseIntArray.put(R$id.stand_by_time, 5);
        sparseIntArray.put(R$id.operation, 6);
    }

    public C5047q7(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 7, f53962E, f53963F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53964D = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53964D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53964D = 1L;
        }
        y();
    }

    private C5047q7(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ConstraintLayout) objArr[0], (FacilityIconView) objArr[1], (ImageView) objArr[3], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[2]);
        this.f53964D = -1L;
        this.f53929w.setTag(null);
        C(viewArr);
        r();
    }
}
