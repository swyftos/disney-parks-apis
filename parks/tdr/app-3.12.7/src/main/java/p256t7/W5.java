package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.main.map.MainMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;
import p311xa.N;

/* JADX INFO: compiled from: FragmentPhotoMapBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class W5 extends V5 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f52981B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f52982C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f52983A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f52984z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52982C = sparseIntArray;
        sparseIntArray.put(R$id.map_view, 3);
    }

    public W5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f52981B, f52982C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52983A;
            this.f52983A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52950w, true);
            N.g(this.f52952y, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52983A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52983A = 1L;
        }
        y();
    }

    private W5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[1], (MainMapView) objArr[3], (FacilityCardListViewPager) objArr[2]);
        this.f52983A = -1L;
        this.f52950w.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52984z = constraintLayout;
        constraintLayout.setTag(null);
        this.f52952y.setTag(null);
        B(view);
        r();
    }
}
