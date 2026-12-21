package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Space;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: compiled from: ListItemOnlineCheckInRouteEmptyBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class G7 extends F7 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final ViewDataBinding.i f52121y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final SparseIntArray f52122z = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Space f52123w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f52124x;

    public G7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 1, f52121y, f52122z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52124x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52124x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52124x = 1L;
        }
        y();
    }

    private G7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0);
        this.f52124x = -1L;
        Space space = (Space) objArr[0];
        this.f52123w = space;
        space.setTag(null);
        B(view);
        r();
    }
}
