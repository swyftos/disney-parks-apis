package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: t7.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomExperienceShareMemberListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5112y1 extends AbstractC5103x1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f54384A = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f54385z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f54386y;

    public C5112y1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 2, f54385z, f54384A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54386y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54386y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54386y = 1L;
        }
        y();
    }

    private C5112y1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (TextView) objArr[1], (RecyclerView) objArr[0]);
        this.f54386y = -1L;
        this.f54306w.setTag(null);
        this.f54307x.setTag(null);
        C(viewArr);
        r();
    }
}
