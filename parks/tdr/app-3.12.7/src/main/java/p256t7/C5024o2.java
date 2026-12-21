package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: t7.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOrderContentConfirmationDownloadBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5024o2 extends AbstractC5015n2 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final ViewDataBinding.i f53828H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final SparseIntArray f53829I = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final View f53830F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f53831G;

    public C5024o2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 10, f53828H, f53829I));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53831G = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53831G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53831G = 1L;
        }
        y();
    }

    private C5024o2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[0], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[1], (TextView) objArr[7]);
        this.f53831G = -1L;
        View view = (View) objArr[9];
        this.f53830F = view;
        view.setTag(null);
        this.f53771w.setTag(null);
        this.f53772x.setTag(null);
        this.f53773y.setTag(null);
        this.f53774z.setTag(null);
        this.f53766A.setTag(null);
        this.f53767B.setTag(null);
        this.f53768C.setTag(null);
        this.f53769D.setTag(null);
        this.f53770E.setTag(null);
        C(viewArr);
        r();
    }
}
