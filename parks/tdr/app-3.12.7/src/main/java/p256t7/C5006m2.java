package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: t7.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOrderContentConfirmationCdBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5006m2 extends AbstractC4997l2 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final ViewDataBinding.i f53730L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final SparseIntArray f53731M = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final View f53732J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f53733K;

    public C5006m2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 14, f53730L, f53731M));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53733K = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53733K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53733K = 1L;
        }
        y();
    }

    private C5006m2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (View) objArr[10], (ImageView) objArr[12], (TextView) objArr[11], (TextView) objArr[2], (TextView) objArr[8], (ImageView) objArr[5], (TextView) objArr[4], (ImageView) objArr[6], (TextView) objArr[3], (TextView) objArr[0], (TextView) objArr[9], (TextView) objArr[7], (TextView) objArr[1]);
        this.f53733K = -1L;
        this.f53671w.setTag(null);
        this.f53672x.setTag(null);
        this.f53673y.setTag(null);
        this.f53674z.setTag(null);
        this.f53662A.setTag(null);
        View view = (View) objArr[13];
        this.f53732J = view;
        view.setTag(null);
        this.f53663B.setTag(null);
        this.f53664C.setTag(null);
        this.f53665D.setTag(null);
        this.f53666E.setTag(null);
        this.f53667F.setTag(null);
        this.f53668G.setTag(null);
        this.f53669H.setTag(null);
        this.f53670I.setTag(null);
        C(viewArr);
        r();
    }
}
