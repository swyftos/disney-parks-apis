package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: compiled from: LayoutFaciltySuspensionsBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C6 extends B6 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ViewDataBinding.i f51984A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final SparseIntArray f51985B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final LinearLayout f51986y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f51987z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f51985B = sparseIntArray;
        sparseIntArray.put(R$id.facility_type_text, 1);
        sparseIntArray.put(R$id.facility_suspensions_layout, 2);
    }

    public C6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 3, f51984A, f51985B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f51987z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f51987z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f51987z = 1L;
        }
        y();
    }

    private C6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (LinearLayout) objArr[2], (TextView) objArr[1]);
        this.f51987z = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f51986y = linearLayout;
        linearLayout.setTag(null);
        B(view);
        r();
    }
}
