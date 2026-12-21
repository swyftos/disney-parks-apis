package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ListItemStandbyPassTimeSelectItemTimeRangeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class U7 extends T7 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f52913A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f52914B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ConstraintLayout f52915y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f52916z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52914B = sparseIntArray;
        sparseIntArray.put(R$id.time_selected_radio_button, 1);
        sparseIntArray.put(R$id.time_range, 2);
    }

    public U7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, f52913A, f52914B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52916z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52916z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52916z = 1L;
        }
        y();
    }

    private U7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[2], (RadioButton) objArr[1]);
        this.f52916z = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52915y = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
