package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: t7.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomStandbyPassTimeSelectItemBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5060s3 extends AbstractC5051r3 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f54046A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f54047B = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f54048z;

    public C5060s3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 3, f54046A, f54047B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54048z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54048z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54048z = 1L;
        }
        y();
    }

    private C5060s3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (RecyclerView) objArr[2], (TextView) objArr[0], (TextView) objArr[1]);
        this.f54048z = -1L;
        this.f53979w.setTag(null);
        this.f53980x.setTag(null);
        this.f53981y.setTag(null);
        C(viewArr);
        r();
    }
}
