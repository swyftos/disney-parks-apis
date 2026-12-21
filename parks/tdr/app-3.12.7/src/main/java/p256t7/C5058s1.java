package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: renamed from: t7.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntryRequestSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5058s1 extends AbstractC5049r1 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f54039C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f54040D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final FrameLayout f54041A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f54042B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54040D = sparseIntArray;
        sparseIntArray.put(R$id.facility_icon, 1);
        sparseIntArray.put(R$id.title, 2);
        sparseIntArray.put(R$id.show_performance_time_text, 3);
        sparseIntArray.put(R$id.entry_select_time_or_unavailable_text, 4);
    }

    public C5058s1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f54039C, f54040D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54042B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54042B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54042B = 1L;
        }
        y();
    }

    private C5058s1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[4], (FacilityIconView) objArr[1], (TextView) objArr[3], (TextView) objArr[2]);
        this.f54042B = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f54041A = frameLayout;
        frameLayout.setTag(null);
        B(view);
        r();
    }
}
