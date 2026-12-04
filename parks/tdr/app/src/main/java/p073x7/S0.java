package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import ya.M;

/* JADX INFO: compiled from: ActivityWinningEntryRequestDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class S0 extends R0 {
    private static final ViewDataBinding.i P = null;
    private static final SparseIntArray Q;
    private final FrameLayout N;
    private long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.view_facility_detail_top, 3);
        sparseIntArray.put(R$id.detail_action_menu_container, 4);
        sparseIntArray.put(R$id.menu_button_container, 5);
        sparseIntArray.put(R$id.button_map, 6);
        sparseIntArray.put(R$id.button_ticket, 7);
        sparseIntArray.put(R$id.explanation_item, 8);
        sparseIntArray.put(R$id.person_num_title, 9);
        sparseIntArray.put(R$id.person_num, 10);
        sparseIntArray.put(R$id.child_ticket_group, 11);
        sparseIntArray.put(R$id.persons_have_ticket, 12);
        sparseIntArray.put(R$id.child_count, 13);
        sparseIntArray.put(R$id.view_border_6, 14);
        sparseIntArray.put(R$id.used_tickets_title, 15);
        sparseIntArray.put(R$id.used_tickets_container, 16);
        sparseIntArray.put(R$id.button_back, 17);
    }

    public S0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 18, P, Q));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.O;
            this.O = 0L;
        }
        if ((j & 1) != 0) {
            M.j(this.N, true);
            M.h(this.I, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.O = 1L;
        }
        y();
    }

    private S0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[17], (Button) objArr[6], (Button) objArr[7], (TextView) objArr[13], (Group) objArr[11], (ConstraintLayout) objArr[2], (LinearLayout) objArr[4], (LinearLayout) objArr[8], (LinearLayout) objArr[5], (TextView) objArr[10], (TextView) objArr[9], (TextView) objArr[12], (ScrollView) objArr[1], (LinearLayout) objArr[16], (TextView) objArr[15], (View) objArr[14], (FacilityDetailTopView) objArr[3]);
        this.O = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.N = frameLayout;
        frameLayout.setTag(null);
        this.I.setTag(null);
        B(view);
        r();
    }
}
