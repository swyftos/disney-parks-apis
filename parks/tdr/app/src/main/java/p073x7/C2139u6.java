package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInRoomNumberView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGuideTabLayout;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.key.OnlineCheckInUnlockTutorialView;
import ya.M;

/* JADX INFO: renamed from: x7.u6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentSmartKeyBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2139u6 extends AbstractC2130t6 {
    private static final ViewDataBinding.i N = null;
    private static final SparseIntArray O;
    private long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(R$id.online_check_in_video, 5);
        sparseIntArray.put(R$id.toolbar_online_check_in_assign, 6);
        sparseIntArray.put(R$id.layout_room, 7);
        sparseIntArray.put(R$id.room_number, 8);
        sparseIntArray.put(R$id.text_guests_name, 9);
        sparseIntArray.put(R$id.text_period, 10);
        sparseIntArray.put(R$id.text_title, 11);
        sparseIntArray.put(R$id.unlock_button, 12);
        sparseIntArray.put(R$id.button_minimum_attendant, 13);
        sparseIntArray.put(R$id.view_unlock_tutorial, 14);
        sparseIntArray.put(R$id.view_unlock_tap, 15);
    }

    public C2139u6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 16, N, O));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.M;
            this.M = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.w, true);
            M.g(this.y, true);
            M.h(this.A, true);
            M.g(this.F, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.M = 1L;
        }
        y();
    }

    private C2139u6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Button) objArr[2], (Button) objArr[13], (Button) objArr[3], (ConstraintLayout) objArr[0], (OnlineCheckInGuideTabLayout) objArr[4], (LinearLayout) objArr[7], (OnlineCheckInVideoView) objArr[5], (OnlineCheckInRoomNumberView) objArr[8], (TextView) objArr[9], (TextView) objArr[1], (TextView) objArr[10], (TextView) objArr[11], (OnlineCheckInGroupToolbar) objArr[6], (Button) objArr[12], (View) objArr[15], (OnlineCheckInUnlockTutorialView) objArr[14]);
        this.M = -1L;
        this.w.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.F.setTag(null);
        B(view);
        r();
    }
}
