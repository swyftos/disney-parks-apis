package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.CircleScaleImageView;

/* JADX INFO: compiled from: CustomFacilityDetailTopBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class A1 extends AbstractC5120z1 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f51906E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f51907F;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final View f51908C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f51909D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51907F = sparseIntArray;
        sparseIntArray.put(R$id.image, 5);
        sparseIntArray.put(R$id.thumbnail, 6);
    }

    public A1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 7, f51906E, f51907F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f51909D = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51909D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51909D = 1L;
        }
        y();
    }

    private A1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (CircleScaleImageView) objArr[5], (FrameLayout) objArr[1], (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[2], (CircleScaleImageView) objArr[6]);
        this.f51909D = -1L;
        this.f54416x.setTag(null);
        View view = (View) objArr[0];
        this.f51908C = view;
        view.setTag(null);
        this.f54417y.setTag(null);
        this.f54418z.setTag(null);
        this.f54413A.setTag(null);
        C(viewArr);
        r();
    }
}
