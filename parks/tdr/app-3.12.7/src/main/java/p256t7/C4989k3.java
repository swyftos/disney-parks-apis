package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: t7.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomShowSeatExplanationItemBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4989k3 extends AbstractC4980j3 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f53622B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f53623C = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f53624A;

    public C4989k3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 4, f53622B, f53623C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53624A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53624A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53624A = 1L;
        }
        y();
    }

    private C4989k3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (LinearLayout) objArr[1], (LinearLayout) objArr[3], (ImageView) objArr[2], (TextView) objArr[0]);
        this.f53624A = -1L;
        this.f53535w.setTag(null);
        this.f53536x.setTag(null);
        this.f53537y.setTag(null);
        this.f53538z.setTag(null);
        C(viewArr);
        r();
    }
}
