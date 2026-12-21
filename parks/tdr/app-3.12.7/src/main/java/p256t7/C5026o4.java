package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import p311xa.N;

/* JADX INFO: renamed from: t7.o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogSortTypeSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5026o4 extends AbstractC5017n4 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f53835B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f53836C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f53837A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f53838z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53836C = sparseIntArray;
        sparseIntArray.put(R$id.button_close_sort_menu, 1);
        sparseIntArray.put(R$id.view_border, 2);
        sparseIntArray.put(R$id.sort_type_radio_group, 3);
    }

    public C5026o4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f53835B, f53836C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53837A;
            this.f53837A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53838z, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53837A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53837A = 1L;
        }
        y();
    }

    private C5026o4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[1], (RadioGroup) objArr[3], (View) objArr[2]);
        this.f53837A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53838z = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
