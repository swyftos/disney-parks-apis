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
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListFacilitySmallIconView;
import v0.a;

/* JADX INFO: compiled from: ListItemPhotoListSubHeaderBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class Q7 extends P7 {
    private static final ViewDataBinding.i E = null;
    private static final SparseIntArray F;
    private final ConstraintLayout C;
    private long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R$id.facility_icon, 3);
    }

    public Q7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, E, F));
    }

    @Override // p073x7.P7
    public void D(Boolean bool) {
        this.B = bool;
        synchronized (this) {
            this.D |= 2;
        }
        a(1);
        super.y();
    }

    @Override // p073x7.P7
    public void E(String str) {
        this.z = str;
        synchronized (this) {
            this.D |= 1;
        }
        a(3);
        super.y();
    }

    @Override // p073x7.P7
    public void F(Boolean bool) {
        this.A = bool;
        synchronized (this) {
            this.D |= 4;
        }
        a(4);
        super.y();
    }

    protected void h() {
        long j;
        String string;
        Resources resources;
        int i;
        synchronized (this) {
            j = this.D;
            this.D = 0L;
        }
        String str = this.z;
        Boolean bool = this.B;
        Boolean bool2 = this.A;
        long j2 = j & 10;
        if (j2 != 0) {
            boolean z = ViewDataBinding.z(bool);
            if (j2 != 0) {
                j |= z ? 128L : 64L;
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
        long j3 = j & 12;
        int i2 = 0;
        if (j3 != 0) {
            boolean z2 = ViewDataBinding.z(bool2);
            if (j3 != 0) {
                j |= z2 ? 32L : 16L;
            }
            if (!z2) {
                i2 = 8;
            }
        }
        if ((9 & j) != 0) {
            a.b(this.x, str);
        }
        if ((j & 10) != 0) {
            a.b(this.y, string);
        }
        if ((j & 12) != 0) {
            this.y.setVisibility(i2);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.D = 8L;
        }
        y();
    }

    private Q7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (PhotoListFacilitySmallIconView) objArr[3], (TextView) objArr[1], (TextView) objArr[2]);
        this.D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        B(view);
        r();
    }
}
