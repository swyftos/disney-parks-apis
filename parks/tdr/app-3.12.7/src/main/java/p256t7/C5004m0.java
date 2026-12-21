package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPhotoMapBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5004m0 extends AbstractC4995l0 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f53724B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f53725C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f53726A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53725C = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.nav_host_fragment, 3);
    }

    public C5004m0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f53724B, f53725C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53726A;
            this.f53726A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53647w, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53726A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53726A = 1L;
        }
        y();
    }

    private C5004m0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[1], (ConstraintLayout) objArr[0], (FragmentContainerView) objArr[3], (OlcToolbar) objArr[2]);
        this.f53726A = -1L;
        this.f53647w.setTag(null);
        this.f53648x.setTag(null);
        B(view);
        r();
    }
}
