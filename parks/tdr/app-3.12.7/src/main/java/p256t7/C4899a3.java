package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSelectAreaBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4899a3 extends Z2 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final ViewDataBinding.i f53137D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final SparseIntArray f53138E;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f53139C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53138E = sparseIntArray;
        sparseIntArray.put(R$id.radio_button, 1);
        sparseIntArray.put(R$id.disable_radio_image, 2);
        sparseIntArray.put(R$id.area_name_text, 3);
        sparseIntArray.put(R$id.per_price_text, 4);
        sparseIntArray.put(R$id.sold_out_text, 5);
    }

    public C4899a3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 6, f53137D, f53138E));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53139C = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53139C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53139C = 1L;
        }
        y();
    }

    private C4899a3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[3], (ConstraintLayout) objArr[0], (ImageView) objArr[2], (TextView) objArr[4], (RadioButton) objArr[1], (TextView) objArr[5]);
        this.f53139C = -1L;
        this.f53095x.setTag(null);
        B(view);
        r();
    }
}
