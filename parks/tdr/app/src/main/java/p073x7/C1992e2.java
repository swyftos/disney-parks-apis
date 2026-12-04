package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;
import ya.M;

/* JADX INFO: renamed from: x7.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInGuideBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1992e2 extends AbstractC1983d2 {
    private static final SparseIntArray A = null;
    private static final ViewDataBinding.i z = null;
    private long y;

    public C1992e2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 2, z, A));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.y;
            this.y = 0L;
        }
        if ((j & 1) != 0) {
            M.e(this.x, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.y = 1L;
        }
        y();
    }

    private C1992e2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (OlcWebViewErrorView) objArr[1], (WebView) objArr[0]);
        this.y = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        C(viewArr);
        r();
    }
}
