package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: t7.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOperatingHoursBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4988k2 extends AbstractC4979j2 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f53617C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f53618D = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final View f53619A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f53620B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final TextView f53621z;

    public C4988k2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 5, f53617C, f53618D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53620B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53620B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53620B = 1L;
        }
        y();
    }

    private C4988k2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[3]);
        this.f53620B = -1L;
        TextView textView = (TextView) objArr[0];
        this.f53621z = textView;
        textView.setTag(null);
        View view = (View) objArr[4];
        this.f53619A = view;
        view.setTag(null);
        this.f53532w.setTag(null);
        this.f53533x.setTag(null);
        this.f53534y.setTag(null);
        C(viewArr);
        r();
    }
}
