package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: renamed from: x7.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomContentFacilityViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2063m1 extends AbstractC2054l1 {
    private static final ViewDataBinding.i E = null;
    private static final SparseIntArray F;
    private final FrameLayout C;
    private long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R$id.attraction_icon, 1);
        sparseIntArray.put(R$id.title, 2);
        sparseIntArray.put(R$id.status_message, 3);
        sparseIntArray.put(R$id.height_limit, 4);
        sparseIntArray.put(R$id.show_running_time_text, 5);
        sparseIntArray.put(R$id.available_fastpass, 6);
    }

    public C2063m1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, E, F));
    }

    protected void h() {
        synchronized (this) {
            this.D = 0L;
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
            this.D = 1L;
        }
        y();
    }

    private C2063m1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (FacilityIconView) objArr[1], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[5], (BoldTimeTextView) objArr[3], (TextView) objArr[2]);
        this.D = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.C = frameLayout;
        frameLayout.setTag(null);
        B(view);
        r();
    }
}
