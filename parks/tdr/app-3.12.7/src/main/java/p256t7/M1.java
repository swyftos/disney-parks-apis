package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: CustomFastpassTicketViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class M1 extends L1 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f52411D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f52412E;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ConstraintLayout f52413B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f52414C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52412E = sparseIntArray;
        sparseIntArray.put(R$id.name, 1);
        sparseIntArray.put(R$id.description, 2);
        sparseIntArray.put(R$id.ticket_no, 3);
        sparseIntArray.put(R$id.redemption, 4);
        sparseIntArray.put(R$id.next_selection_time, 5);
    }

    public M1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f52411D, f52412E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52414C = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52414C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52414C = 1L;
        }
        y();
    }

    private M1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[3]);
        this.f52414C = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52413B = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
