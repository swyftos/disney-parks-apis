package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListAnchorTextView;
import jp.tokyodisneyresort.portalapp.ui.photo.list.detail.PhotoDetailViewPager;
import p311xa.N;

/* JADX INFO: renamed from: t7.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPhotoDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5059s2 extends AbstractC5050r2 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f54043B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f54044C = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f54045A;

    public C5059s2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 4, f54043B, f54044C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54045A;
            this.f54045A = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f53975w, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54045A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54045A = 1L;
        }
        y();
    }

    private C5059s2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (PhotoListAnchorTextView) objArr[3], (View) objArr[1], (OlcToolbar) objArr[0], (PhotoDetailViewPager) objArr[2]);
        this.f54045A = -1L;
        this.f53975w.setTag(null);
        this.f53976x.setTag(null);
        this.f53977y.setTag(null);
        this.f53978z.setTag(null);
        C(viewArr);
        r();
    }
}
