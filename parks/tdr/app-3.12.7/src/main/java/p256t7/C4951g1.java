package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: renamed from: t7.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomCalendarListBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4951g1 extends AbstractC4942f1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f53415A = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f53416z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f53417y;

    public C4951g1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 2, f53416z, f53415A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53417y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53417y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53417y = 1L;
        }
        y();
    }

    private C4951g1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ViewPager) objArr[1], (TextView) objArr[0]);
        this.f53417y = -1L;
        this.f53364w.setTag(null);
        this.f53365x.setTag(null);
        C(viewArr);
        r();
    }
}
