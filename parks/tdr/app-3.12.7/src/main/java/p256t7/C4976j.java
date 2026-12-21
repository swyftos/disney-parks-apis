package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.common.NoSwipeViewPager;

/* JADX INFO: renamed from: t7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityCreditcardInfoBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4976j extends AbstractC4967i {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final ViewDataBinding.i f53517y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final SparseIntArray f53518z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f53519x;

    public C4976j(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 1, f53517y, f53518z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53519x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53519x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53519x = 1L;
        }
        y();
    }

    private C4976j(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (NoSwipeViewPager) objArr[0]);
        this.f53519x = -1L;
        this.f53486w.setTag(null);
        B(view);
        r();
    }
}
