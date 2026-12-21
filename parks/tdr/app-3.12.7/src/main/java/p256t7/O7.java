package p256t7;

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
import p262u0.a;

/* JADX INFO: compiled from: ListItemPhotoListSubHeaderBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class O7 extends N7 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f52616E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f52617F;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final ConstraintLayout f52618C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f52619D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52617F = sparseIntArray;
        sparseIntArray.put(R$id.facility_icon, 3);
    }

    public O7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f52616E, f52617F));
    }

    @Override // p256t7.N7
    public void D(Boolean bool) {
        this.f52579B = bool;
        synchronized (this) {
            this.f52619D |= 2;
        }
        a(1);
        super.y();
    }

    @Override // p256t7.N7
    public void E(String str) {
        this.f52583z = str;
        synchronized (this) {
            this.f52619D |= 1;
        }
        a(3);
        super.y();
    }

    @Override // p256t7.N7
    public void F(Boolean bool) {
        this.f52578A = bool;
        synchronized (this) {
            this.f52619D |= 4;
        }
        a(4);
        super.y();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        String string;
        Resources resources;
        int i10;
        synchronized (this) {
            j10 = this.f52619D;
            this.f52619D = 0L;
        }
        String str = this.f52583z;
        Boolean bool = this.f52579B;
        Boolean bool2 = this.f52578A;
        long j11 = j10 & 10;
        if (j11 != 0) {
            boolean z10 = ViewDataBinding.z(bool);
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            if (z10) {
                resources = this.f52582y.getResources();
                i10 = R$string.label_photo_list_deselect;
            } else {
                resources = this.f52582y.getResources();
                i10 = R$string.label_photo_list_select;
            }
            string = resources.getString(i10);
        } else {
            string = null;
        }
        long j12 = j10 & 12;
        int i11 = 0;
        if (j12 != 0) {
            boolean z11 = ViewDataBinding.z(bool2);
            if (j12 != 0) {
                j10 |= z11 ? 32L : 16L;
            }
            if (!z11) {
                i11 = 8;
            }
        }
        if ((9 & j10) != 0) {
            a.b(this.f52581x, str);
        }
        if ((j10 & 10) != 0) {
            a.b(this.f52582y, string);
        }
        if ((j10 & 12) != 0) {
            this.f52582y.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52619D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52619D = 8L;
        }
        y();
    }

    private O7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (PhotoListFacilitySmallIconView) objArr[3], (TextView) objArr[1], (TextView) objArr[2]);
        this.f52619D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f52618C = constraintLayout;
        constraintLayout.setTag(null);
        this.f52581x.setTag(null);
        this.f52582y.setTag(null);
        B(view);
        r();
    }
}
