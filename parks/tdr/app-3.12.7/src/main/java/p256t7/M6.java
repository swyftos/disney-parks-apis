package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ListItemBottomSheetCategorySelectViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class M6 extends L6 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f52432C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f52433D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ConstraintLayout f52434A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f52435B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52433D = sparseIntArray;
        sparseIntArray.put(R$id.constraint_layout, 1);
        sparseIntArray.put(R$id.title, 2);
        sparseIntArray.put(R$id.category_icon, 3);
        sparseIntArray.put(R$id.border, 4);
    }

    public M6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f52432C, f52433D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52435B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52435B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52435B = 1L;
        }
        y();
    }

    private M6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (View) objArr[4], (ImageView) objArr[3], (ConstraintLayout) objArr[1], (TextView) objArr[2]);
        this.f52435B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52434A = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
