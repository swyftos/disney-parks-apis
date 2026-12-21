package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ListItemRouteSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Q7 extends P7 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f52739A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f52740B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ConstraintLayout f52741y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f52742z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52740B = sparseIntArray;
        sparseIntArray.put(R$id.route_text, 1);
        sparseIntArray.put(R$id.check_image, 2);
    }

    public Q7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, f52739A, f52740B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52742z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52742z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52742z = 1L;
        }
        y();
    }

    private Q7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageView) objArr[2], (TextView) objArr[1]);
        this.f52742z = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52741y = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
