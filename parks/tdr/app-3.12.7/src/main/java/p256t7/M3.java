package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: CustomUseTicketViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class M3 extends L3 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f52418D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f52419E;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ConstraintLayout f52420B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f52421C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52419E = sparseIntArray;
        sparseIntArray.put(R$id.name, 1);
        sparseIntArray.put(R$id.description, 2);
        sparseIntArray.put(R$id.ticket_no, 3);
        sparseIntArray.put(R$id.reason, 4);
        sparseIntArray.put(R$id.border_top, 5);
    }

    public M3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f52418D, f52419E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52421C = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52421C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52421C = 1L;
        }
        y();
    }

    private M3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (View) objArr[5], (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[4], (TextView) objArr[3]);
        this.f52421C = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52420B = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
