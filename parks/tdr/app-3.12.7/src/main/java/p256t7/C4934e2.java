package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInGuideTabBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4934e2 extends AbstractC4925d2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f53329A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f53330z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ConstraintLayout f53331x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f53332y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53329A = sparseIntArray;
        sparseIntArray.put(R$id.text_new_badge, 1);
    }

    public C4934e2(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 2, f53330z, f53329A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53332y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53332y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53332y = 1L;
        }
        y();
    }

    private C4934e2(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[1]);
        this.f53332y = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53331x = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
