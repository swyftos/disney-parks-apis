package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.CircleScaleImageView;

/* JADX INFO: compiled from: CustomFacilityDetailTopBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1 extends B1 {
    private static final ViewDataBinding.i E = null;
    private static final SparseIntArray F;
    private final View C;
    private long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R$id.image, 5);
        sparseIntArray.put(R$id.thumbnail, 6);
    }

    public C1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 7, E, F));
    }

    protected void h() {
        synchronized (this) {
            this.D = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.D = 1L;
        }
        y();
    }

    private C1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (CircleScaleImageView) objArr[5], (FrameLayout) objArr[1], (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[2], (CircleScaleImageView) objArr[6]);
        this.D = -1L;
        this.x.setTag(null);
        View view = (View) objArr[0];
        this.C = view;
        view.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        C(viewArr);
        r();
    }
}
