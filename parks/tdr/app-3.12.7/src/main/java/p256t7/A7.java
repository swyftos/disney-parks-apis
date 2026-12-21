package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ListItemOnlineCheckInInformationNoticeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class A7 extends z7 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f51928B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f51929C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f51930A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51929C = sparseIntArray;
        sparseIntArray.put(R$id.new_icon, 1);
        sparseIntArray.put(R$id.text_title, 2);
        sparseIntArray.put(R$id.text_updated_at, 3);
    }

    public A7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f51928B, f51929C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f51930A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51930A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51930A = 1L;
        }
        y();
    }

    private A7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (View) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.f51930A = -1L;
        this.f54444w.setTag(null);
        B(view);
        r();
    }
}
