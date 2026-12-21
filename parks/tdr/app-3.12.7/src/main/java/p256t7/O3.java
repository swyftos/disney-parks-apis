package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;

/* JADX INFO: compiled from: CustomUserIdEditLayoutBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class O3 extends N3 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f52602A = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f52603z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f52604y;

    public O3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 2, f52603z, f52602A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52604y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52604y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52604y = 1L;
        }
        y();
    }

    private O3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ClearEditTextView) objArr[1], (TextView) objArr[0]);
        this.f52604y = -1L;
        this.f52499w.setTag(null);
        this.f52500x.setTag(null);
        C(viewArr);
        r();
    }
}
