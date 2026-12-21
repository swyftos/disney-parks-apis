package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: compiled from: CustomOlcWebViewErrorBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class U1 extends T1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f52892A = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f52893z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f52894y;

    public U1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 2, f52893z, f52892A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52894y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52894y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52894y = 1L;
        }
        y();
    }

    private U1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (Button) objArr[1], (TextView) objArr[0]);
        this.f52894y = -1L;
        this.f52840w.setTag(null);
        this.f52841x.setTag(null);
        C(viewArr);
        r();
    }
}
