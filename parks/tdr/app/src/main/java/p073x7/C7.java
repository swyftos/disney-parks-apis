package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: ListItemOnlineCheckInInformationNoticeBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C7 extends B7 {
    private static final ViewDataBinding.i B = null;
    private static final SparseIntArray C;
    private long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R$id.new_icon, 1);
        sparseIntArray.put(R$id.text_title, 2);
        sparseIntArray.put(R$id.text_updated_at, 3);
    }

    public C7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, B, C));
    }

    protected void h() {
        synchronized (this) {
            this.A = 0L;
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

    private C7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (View) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.A = -1L;
        this.w.setTag(null);
        B(view);
        r();
    }
}
