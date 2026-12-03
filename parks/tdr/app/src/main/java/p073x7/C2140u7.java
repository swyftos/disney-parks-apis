package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: x7.u7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemMinimumAttendRouteListSubHeaderBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2140u7 extends AbstractC2131t7 {
    private static final ViewDataBinding.i D = null;
    private static final SparseIntArray E;
    private final ConstraintLayout B;
    private long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R$id.header_layout, 1);
        sparseIntArray.put(R$id.route_title_text, 2);
        sparseIntArray.put(R$id.route_type_text, 3);
        sparseIntArray.put(R$id.sticky_layout, 4);
        sparseIntArray.put(R$id.route_type_sticky_text, 5);
    }

    public C2140u7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, D, E));
    }

    protected void h() {
        synchronized (this) {
            this.C = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.C = 1L;
        }
        y();
    }

    private C2140u7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[1], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[3], (ConstraintLayout) objArr[4]);
        this.C = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.B = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
