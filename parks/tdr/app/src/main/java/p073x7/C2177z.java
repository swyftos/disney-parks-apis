package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import net.cachapa.expandablelayout.ExpandableLayout;
import ya.M;

/* JADX INFO: renamed from: x7.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFastpassNonstandardDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2177z extends AbstractC2168y {
    private static final ViewDataBinding.i b0 = null;
    private static final SparseIntArray c0;
    private long a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c0 = sparseIntArray;
        sparseIntArray.put(R$id.image_frame, 2);
        sparseIntArray.put(R$id.image, 3);
        sparseIntArray.put(R$id.service_name, 4);
        sparseIntArray.put(R$id.title, 5);
        sparseIntArray.put(R$id.description, 6);
        sparseIntArray.put(R$id.menu_button_container, 7);
        sparseIntArray.put(R$id.button_fastpass, 8);
        sparseIntArray.put(R$id.button_refund, 9);
        sparseIntArray.put(R$id.expiration_date, 10);
        sparseIntArray.put(R$id.ticket_num, 11);
        sparseIntArray.put(R$id.ticket_list_label, 12);
        sparseIntArray.put(R$id.tickets_container, 13);
        sparseIntArray.put(R$id.ticket_list_divider, 14);
        sparseIntArray.put(R$id.attraction_list_label, 15);
        sparseIntArray.put(R$id.tdl_attractions_container, 16);
        sparseIntArray.put(R$id.tdl_attractions_title, 17);
        sparseIntArray.put(R$id.tdl_attractions_icon, 18);
        sparseIntArray.put(R$id.tdl_attractions_list_container, 19);
        sparseIntArray.put(R$id.tdl_attractions_list, 20);
        sparseIntArray.put(R$id.tds_attractions_container, 21);
        sparseIntArray.put(R$id.tds_attractions_title, 22);
        sparseIntArray.put(R$id.tds_attractions_icon, 23);
        sparseIntArray.put(R$id.tds_attractions_list_container, 24);
        sparseIntArray.put(R$id.tds_attractions_list, 25);
        sparseIntArray.put(R$id.attraction_list_divider, 26);
        sparseIntArray.put(R$id.how_to_use, 27);
        sparseIntArray.put(R$id.caution, 28);
        sparseIntArray.put(R$id.button_back, 29);
    }

    public C2177z(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 30, b0, c0));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.a0;
            this.a0 = 0L;
        }
        if ((j & 1) != 0) {
            M.j(this.C, true);
            M.h(this.J, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.a0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.a0 = 1L;
        }
        y();
    }

    private C2177z(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (View) objArr[26], (TextView) objArr[15], (ImageButton) objArr[29], (Button) objArr[8], (Button) objArr[9], (TextView) objArr[28], (FrameLayout) objArr[0], (TextView) objArr[6], (ReservationExplanationItemView) objArr[10], (ReservationExplanationItemView) objArr[27], (ImageView) objArr[3], (FrameLayout) objArr[2], (LinearLayout) objArr[7], (ScrollView) objArr[1], (TextView) objArr[4], (ConstraintLayout) objArr[16], (ImageView) objArr[18], (LinearLayout) objArr[20], (ExpandableLayout) objArr[19], (TextView) objArr[17], (ConstraintLayout) objArr[21], (ImageView) objArr[23], (LinearLayout) objArr[25], (ExpandableLayout) objArr[24], (TextView) objArr[22], (View) objArr[14], (TextView) objArr[12], (ReservationExplanationItemView) objArr[11], (LinearLayout) objArr[13], (TextView) objArr[5]);
        this.a0 = -1L;
        this.C.setTag(null);
        this.J.setTag(null);
        B(view);
        r();
    }
}
