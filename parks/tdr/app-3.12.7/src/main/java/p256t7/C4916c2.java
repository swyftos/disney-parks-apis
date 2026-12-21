package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;
import p311xa.N;

/* JADX INFO: renamed from: t7.c2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInGuideBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4916c2 extends AbstractC4907b2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f53216A = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f53217z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f53218y;

    public C4916c2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 2, f53217z, f53216A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53218y;
            this.f53218y = 0L;
        }
        if ((j10 & 1) != 0) {
            N.e(this.f53172x, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53218y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53218y = 1L;
        }
        y();
    }

    private C4916c2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (OlcWebViewErrorView) objArr[1], (WebView) objArr[0]);
        this.f53218y = -1L;
        this.f53171w.setTag(null);
        this.f53172x.setTag(null);
        C(viewArr);
        r();
    }
}
