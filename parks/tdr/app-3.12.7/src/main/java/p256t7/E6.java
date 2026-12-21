package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;

/* JADX INFO: compiled from: LayoutGuideTimeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class E6 extends D6 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f52058D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f52059E;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ConstraintLayout f52060B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f52061C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52059E = sparseIntArray;
        sparseIntArray.put(R$id.operation_time_layout, 1);
        sparseIntArray.put(R$id.show_line_cut_status_text, 2);
        sparseIntArray.put(R$id.guide_label_text, 3);
        sparseIntArray.put(R$id.text_premier_access, 4);
        sparseIntArray.put(R$id.text_entry_request, 5);
    }

    public E6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f52058D, f52059E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52061C = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52061C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52061C = 1L;
        }
        y();
    }

    private E6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[3], (OperationTimeLayoutView) objArr[1], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[4]);
        this.f52061C = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52060B = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
