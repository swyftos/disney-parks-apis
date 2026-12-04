package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListAnchorTextView;
import jp.tokyodisneyresort.portalapp.ui.photo.list.detail.PhotoDetailViewPager;
import ya.M;

/* JADX INFO: renamed from: x7.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPhotoDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2135u2 extends AbstractC2126t2 {
    private static final ViewDataBinding.i B = null;
    private static final SparseIntArray C = null;
    private long A;

    public C2135u2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 4, B, C));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.w, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.A = 1L;
        }
        y();
    }

    private C2135u2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (PhotoListAnchorTextView) objArr[3], (View) objArr[1], (OlcToolbar) objArr[0], (PhotoDetailViewPager) objArr[2]);
        this.A = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        C(viewArr);
        r();
    }
}
