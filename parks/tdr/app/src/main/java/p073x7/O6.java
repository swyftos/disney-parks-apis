package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ListItemBottomSheetCategorySelectViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class O6 extends N6 {
    private static final ViewDataBinding.i C = null;
    private static final SparseIntArray D;
    private final ConstraintLayout A;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R$id.constraint_layout, 1);
        sparseIntArray.put(R$id.title, 2);
        sparseIntArray.put(R$id.category_icon, 3);
        sparseIntArray.put(R$id.border, 4);
    }

    public O6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, C, D));
    }

    protected void h() {
        synchronized (this) {
            this.B = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.B = 1L;
        }
        y();
    }

    private O6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (View) objArr[4], (ImageView) objArr[3], (ConstraintLayout) objArr[1], (TextView) objArr[2]);
        this.B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
