package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.ui.main.my.ExperienceShareView;

/* JADX INFO: renamed from: x7.a7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemExperienceShareBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1961a7 extends Z6 {
    private static final ViewDataBinding.i y = null;
    private static final SparseIntArray z = null;
    private long x;

    public C1961a7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 1, y, z));
    }

    protected void h() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.x = 1L;
        }
        y();
    }

    private C1961a7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ExperienceShareView) objArr[0]);
        this.x = -1L;
        this.w.setTag(null);
        B(view);
        r();
    }
}
