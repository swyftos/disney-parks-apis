package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;

/* JADX INFO: compiled from: LayoutGuideTimeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class G6 extends F6 {
    private static final ViewDataBinding.i D = null;
    private static final SparseIntArray E;
    private final ConstraintLayout B;
    private long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R$id.operation_time_layout, 1);
        sparseIntArray.put(R$id.show_line_cut_status_text, 2);
        sparseIntArray.put(R$id.guide_label_text, 3);
        sparseIntArray.put(R$id.text_premier_access, 4);
        sparseIntArray.put(R$id.text_entry_request, 5);
    }

    public G6(e eVar, View view) {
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

    private G6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[3], (OperationTimeLayoutView) objArr[1], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[4]);
        this.C = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.B = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
