package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: compiled from: CustomKeyAssignIconBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Q1 extends P1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f52719A = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f52720z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f52721y;

    public Q1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 2, f52720z, f52719A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52721y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52721y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52721y = 1L;
        }
        y();
    }

    private Q1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageView) objArr[0], (TextView) objArr[1]);
        this.f52721y = -1L;
        this.f52627w.setTag(null);
        this.f52628x.setTag(null);
        C(viewArr);
        r();
    }
}
