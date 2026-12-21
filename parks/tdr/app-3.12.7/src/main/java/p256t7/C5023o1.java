package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: t7.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomDateSelectListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5023o1 extends AbstractC5014n1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f53825A = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f53826z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f53827y;

    public C5023o1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 2, f53826z, f53825A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53827y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53827y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53827y = 1L;
        }
        y();
    }

    private C5023o1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageView) objArr[0], (TextView) objArr[1]);
        this.f53827y = -1L;
        this.f53764w.setTag(null);
        this.f53765x.setTag(null);
        C(viewArr);
        r();
    }
}
