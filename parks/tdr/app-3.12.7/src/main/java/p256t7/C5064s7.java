package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.s7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemMinimumAttendRouteListSubHeaderBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5064s7 extends AbstractC5055r7 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f54060D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f54061E;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ConstraintLayout f54062B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f54063C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54061E = sparseIntArray;
        sparseIntArray.put(R$id.header_layout, 1);
        sparseIntArray.put(R$id.route_title_text, 2);
        sparseIntArray.put(R$id.route_type_text, 3);
        sparseIntArray.put(R$id.sticky_layout, 4);
        sparseIntArray.put(R$id.route_type_sticky_text, 5);
    }

    public C5064s7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f54060D, f54061E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54063C = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54063C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54063C = 1L;
        }
        y();
    }

    private C5064s7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[1], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[3], (ConstraintLayout) objArr[4]);
        this.f54063C = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f54062B = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
