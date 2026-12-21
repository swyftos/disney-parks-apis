package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;

/* JADX INFO: renamed from: t7.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInImageRoomNumberBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4952g2 extends AbstractC4943f2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final SparseIntArray f53418A = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ViewDataBinding.i f53419z = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f53420y;

    public C4952g2(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 2, f53419z, f53418A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53420y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53420y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53420y = 1L;
        }
        y();
    }

    private C4952g2(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (LinearLayoutCompat) objArr[0], (TextView) objArr[1]);
        this.f53420y = -1L;
        this.f53366w.setTag(null);
        this.f53367x.setTag(null);
        C(viewArr);
        r();
    }
}
