package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ListItemDateSelectBottomSheetBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class W6 extends V6 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f52985A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f52986B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ConstraintLayout f52987y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f52988z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52986B = sparseIntArray;
        sparseIntArray.put(R$id.text_description, 1);
        sparseIntArray.put(R$id.image_check, 2);
    }

    public W6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, f52985A, f52986B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52988z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52988z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52988z = 1L;
        }
        y();
    }

    private W6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageView) objArr[2], (AppCompatTextView) objArr[1]);
        this.f52988z = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52987y = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
