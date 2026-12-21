package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.main.my.ExperienceShareView;

/* JADX INFO: compiled from: ListItemExperienceShareBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Y6 extends X6 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final ViewDataBinding.i f53076y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final SparseIntArray f53077z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f53078x;

    public Y6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 1, f53076y, f53077z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53078x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53078x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53078x = 1L;
        }
        y();
    }

    private Y6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ExperienceShareView) objArr[0]);
        this.f53078x = -1L;
        this.f53045w.setTag(null);
        B(view);
        r();
    }
}
