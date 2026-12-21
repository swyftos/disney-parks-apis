package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: CustomTimeSelectHeaderBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class I3 extends H3 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f52203B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f52204C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f52205A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f52206z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52204C = sparseIntArray;
        sparseIntArray.put(R$id.facility_icon, 1);
        sparseIntArray.put(R$id.border, 2);
        sparseIntArray.put(R$id.title_text, 3);
    }

    public I3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f52203B, f52204C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52205A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52205A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52205A = 1L;
        }
        y();
    }

    private I3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (View) objArr[2], (FacilityIconView) objArr[1], (TextView) objArr[3]);
        this.f52205A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52206z = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
