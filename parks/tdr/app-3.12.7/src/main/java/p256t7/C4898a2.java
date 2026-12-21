package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInAssignLayout;

/* JADX INFO: renamed from: t7.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInGroupToolbarBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4898a2 extends Z1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f53134A = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f53135z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f53136y;

    public C4898a2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 2, f53135z, f53134A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53136y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53136y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53136y = 1L;
        }
        y();
    }

    private C4898a2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (OnlineCheckInAssignLayout) objArr[1], (OlcToolbar) objArr[0]);
        this.f53136y = -1L;
        this.f53090w.setTag(null);
        this.f53091x.setTag(null);
        C(viewArr);
        r();
    }
}
