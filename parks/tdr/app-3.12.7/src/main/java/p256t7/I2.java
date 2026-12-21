package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: compiled from: CustomReservationExplanationItemBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class I2 extends H2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f52200A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f52201B = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f52202z;

    public I2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 3, f52200A, f52201B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52202z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52202z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52202z = 1L;
        }
        y();
    }

    private I2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (LinearLayout) objArr[1], (TextView) objArr[2], (TextView) objArr[0]);
        this.f52202z = -1L;
        this.f52153w.setTag(null);
        this.f52154x.setTag(null);
        this.f52155y.setTag(null);
        C(viewArr);
        r();
    }
}
