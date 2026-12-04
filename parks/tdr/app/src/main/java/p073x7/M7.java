package p073x7;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import v0.a;

/* JADX INFO: compiled from: ListItemPhotoListHeaderBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class M7 extends L7 {
    private static final ViewDataBinding.i G = null;
    private static final SparseIntArray H;
    private final ConstraintLayout E;
    private long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R$id.view_border, 4);
    }

    public M7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, G, H));
    }

    @Override // p073x7.L7
    public void D(Boolean bool) {
        this.D = bool;
        synchronized (this) {
            this.F |= 2;
        }
        a(1);
        super.y();
    }

    @Override // p073x7.L7
    public void E(String str) {
        this.B = str;
        synchronized (this) {
            this.F |= 8;
        }
        a(2);
        super.y();
    }

    @Override // p073x7.L7
    public void F(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.F |= 4;
        }
        a(4);
        super.y();
    }

    @Override // p073x7.L7
    public void G(String str) {
        this.A = str;
        synchronized (this) {
            this.F |= 1;
        }
        a(5);
        super.y();
    }

    protected void h() {
        long j;
        String string;
        Resources resources;
        int i;
        synchronized (this) {
            j = this.F;
            this.F = 0L;
        }
        String str = this.A;
        Boolean bool = this.D;
        Boolean bool2 = this.C;
        String str2 = this.B;
        long j2 = j & 18;
        if (j2 != 0) {
            boolean z = ViewDataBinding.z(bool);
            if (j2 != 0) {
                j |= z ? 256L : 128L;
            }
            if (z) {
                resources = this.y.getResources();
                i = R$string.label_photo_list_deselect;
            } else {
                resources = this.y.getResources();
                i = R$string.label_photo_list_select;
            }
            string = resources.getString(i);
        } else {
            string = null;
        }
        long j3 = j & 20;
        int i2 = 0;
        if (j3 != 0) {
            boolean z2 = ViewDataBinding.z(bool2);
            if (j3 != 0) {
                j |= z2 ? 64L : 32L;
            }
            if (!z2) {
                i2 = 8;
            }
        }
        if ((24 & j) != 0) {
            a.b(this.w, str2);
        }
        if ((17 & j) != 0) {
            a.b(this.x, str);
        }
        if ((j & 18) != 0) {
            a.b(this.y, string);
        }
        if ((j & 20) != 0) {
            this.y.setVisibility(i2);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.F = 16L;
        }
        y();
    }

    private M7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[3], (View) objArr[4]);
        this.F = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        this.y.setTag(null);
        B(view);
        r();
    }
}
