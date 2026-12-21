package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: CustomUserPasswordEditLayoutBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Q3 extends P3 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f52725B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f52726C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f52727A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52726C = sparseIntArray;
        sparseIntArray.put(R$id.edit_text, 2);
        sparseIntArray.put(R$id.password_visibility_text, 3);
    }

    public Q3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 4, f52725B, f52726C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52727A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52727A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52727A = 1L;
        }
        y();
    }

    private Q3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ConstraintLayout) objArr[1], (EditText) objArr[2], (TextView) objArr[3], (TextView) objArr[0]);
        this.f52727A = -1L;
        this.f52636w.setTag(null);
        this.f52639z.setTag(null);
        C(viewArr);
        r();
    }
}
