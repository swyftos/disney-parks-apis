package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ListItemOnlineCheckInRouteBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class E7 extends D7 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f52062C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f52063D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ConstraintLayout f52064A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f52065B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52063D = sparseIntArray;
        sparseIntArray.put(R$id.direction_image, 1);
        sparseIntArray.put(R$id.supplementary_message_text, 2);
        sparseIntArray.put(R$id.detail_image, 3);
        sparseIntArray.put(R$id.floor_level_text, 4);
    }

    public E7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f52062C, f52063D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52065B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52065B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52065B = 1L;
        }
        y();
    }

    private E7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageView) objArr[3], (ImageView) objArr[1], (TextView) objArr[4], (TextView) objArr[2]);
        this.f52065B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52064A = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
