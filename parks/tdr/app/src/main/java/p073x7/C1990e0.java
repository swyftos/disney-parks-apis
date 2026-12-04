package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import ya.M;

/* JADX INFO: renamed from: x7.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityNotificationSettingsBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1990e0 extends AbstractC1981d0 {
    private static final ViewDataBinding.i M = null;
    private static final SparseIntArray N;
    private final NestedScrollView K;
    private long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.top_space, 3);
        sparseIntArray.put(R$id.device_setting_off_message, 4);
        sparseIntArray.put(R$id.bg_app_permission_message, 5);
        sparseIntArray.put(R$id.app_permission_message, 6);
        sparseIntArray.put(R$id.app_permission_setting, 7);
        sparseIntArray.put(R$id.app_permission_group, 8);
        sparseIntArray.put(R$id.recommend_info_title, 9);
        sparseIntArray.put(R$id.description, 10);
        sparseIntArray.put(R$id.barrier_recommend_switch, 11);
        sparseIntArray.put(R$id.notification_switch, 12);
        sparseIntArray.put(R$id.guideline_start, 13);
        sparseIntArray.put(R$id.guideline_end, 14);
    }

    public C1990e0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 15, M, N));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.L;
            this.L = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.K, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.L = 1L;
        }
        y();
    }

    private C1990e0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Group) objArr[8], (TextView) objArr[6], (TextView) objArr[7], (Barrier) objArr[11], (View) objArr[5], (ConstraintLayout) objArr[0], (TextView) objArr[10], (TextView) objArr[4], (Guideline) objArr[14], (Guideline) objArr[13], (SwitchCompat) objArr[12], (TextView) objArr[9], (OlcToolbar) objArr[2], (Space) objArr[3]);
        this.L = -1L;
        this.B.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.K = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
