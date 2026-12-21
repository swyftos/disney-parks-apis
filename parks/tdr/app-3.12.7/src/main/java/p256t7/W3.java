package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.LoadingAnimationView;

/* JADX INFO: compiled from: DialogLoadingBlurBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class W3 extends V3 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f52972A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f52973B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ConstraintLayout f52974y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f52975z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52973B = sparseIntArray;
        sparseIntArray.put(R$id.container, 1);
        sparseIntArray.put(R$id.loading_view, 2);
    }

    public W3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, f52972A, f52973B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52975z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52975z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52975z = 1L;
        }
        y();
    }

    private W3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (RealtimeBlurView) objArr[1], (LoadingAnimationView) objArr[2]);
        this.f52975z = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52974y = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
