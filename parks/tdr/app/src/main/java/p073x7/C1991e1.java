package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.google.android.material.tabs.TabLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.main.ModeSwitchView;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.MarkerAppearAnimationView;
import ya.M;

/* JADX INFO: renamed from: x7.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomAppearAnimationViewBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1991e1 extends AbstractC1982d1 {
    private static final ViewDataBinding.i E = null;
    private static final SparseIntArray F;
    private final RelativeLayout C;
    private long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R$id.list_item_user_name, 4);
        sparseIntArray.put(R$id.marker_animation_view, 5);
        sparseIntArray.put(R$id.tabs, 6);
    }

    public C1991e1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 7, E, F));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.D;
            this.D = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.z, true);
            M.g(this.A, true);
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

    /* JADX WARN: Illegal instructions before constructor call */
    private C1991e1(e eVar, View view, Object[] objArr) {
        LinearLayout linearLayout = (LinearLayout) objArr[3];
        Object obj = objArr[4];
        super(eVar, view, 0, linearLayout, obj != null ? X7.a((View) obj) : null, (MarkerAppearAnimationView) objArr[5], (ImageButton) objArr[1], (ModeSwitchView) objArr[2], (TabLayout) objArr[6]);
        this.D = -1L;
        this.w.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.C = relativeLayout;
        relativeLayout.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        B(view);
        r();
    }
}
