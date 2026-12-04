package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestVideoFrameLayout;
import ya.M;

/* JADX INFO: compiled from: FragmentEntryRequestConfirmBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class S4 extends R4 {
    private static final ViewDataBinding.i p0 = null;
    private static final SparseIntArray q0;
    private final ScrollView n0;
    private long o0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        q0 = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 4);
        sparseIntArray.put(R$id.show_title_layout, 5);
        sparseIntArray.put(R$id.show_image, 6);
        sparseIntArray.put(R$id.show_name_text, 7);
        sparseIntArray.put(R$id.view_border_1, 8);
        sparseIntArray.put(R$id.show_info_group, 9);
        sparseIntArray.put(R$id.show_venue_title_text, 10);
        sparseIntArray.put(R$id.show_venue_text, 11);
        sparseIntArray.put(R$id.view_border_2, 12);
        sparseIntArray.put(R$id.performance_time_title_text, 13);
        sparseIntArray.put(R$id.performance_time_text, 14);
        sparseIntArray.put(R$id.view_border_3, 15);
        sparseIntArray.put(R$id.open_time_title_text, 16);
        sparseIntArray.put(R$id.open_time_text, 17);
        sparseIntArray.put(R$id.view_border_4, 18);
        sparseIntArray.put(R$id.curtain_time_title_text, 19);
        sparseIntArray.put(R$id.curtain_time_text, 20);
        sparseIntArray.put(R$id.curtain_time_area_text, 21);
        sparseIntArray.put(R$id.curtain_time_reception_title_text, 22);
        sparseIntArray.put(R$id.curtain_time_reception_time_text, 23);
        sparseIntArray.put(R$id.entry_request_info_group, 24);
        sparseIntArray.put(R$id.return_time_title_text, 25);
        sparseIntArray.put(R$id.return_time_text, 26);
        sparseIntArray.put(R$id.area_name_text, 27);
        sparseIntArray.put(R$id.entry_request_time_title_text, 28);
        sparseIntArray.put(R$id.entry_request_time_text, 29);
        sparseIntArray.put(R$id.view_border_5, 30);
        sparseIntArray.put(R$id.person_num_title_text, 31);
        sparseIntArray.put(R$id.person_num_text, 32);
        sparseIntArray.put(R$id.child_ticket_group, 33);
        sparseIntArray.put(R$id.persons_have_ticket, 34);
        sparseIntArray.put(R$id.child_count, 35);
        sparseIntArray.put(R$id.person_num_note_text, 36);
        sparseIntArray.put(R$id.view_border_6, 37);
        sparseIntArray.put(R$id.use_tickets_title, 38);
        sparseIntArray.put(R$id.use_tickets_container, 39);
        sparseIntArray.put(R$id.view_border_7, 40);
        sparseIntArray.put(R$id.entry_request_note_text, 41);
        sparseIntArray.put(R$id.entry_request_video_frame_layout, 42);
        sparseIntArray.put(R$id.entry_request_result_image, 43);
    }

    public S4(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 44, p0, q0));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.o0;
            this.o0 = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.I, true);
            M.g(this.J, true);
            M.h(this.n0, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.o0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.o0 = 1L;
        }
        y();
    }

    private S4(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[27], (TextView) objArr[35], (Group) objArr[33], (ConstraintLayout) objArr[0], (TextView) objArr[21], (TextView) objArr[23], (TextView) objArr[22], (TextView) objArr[20], (TextView) objArr[19], (Group) objArr[24], (TextView) objArr[41], (ImageView) objArr[43], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[29], (TextView) objArr[28], (EntryRequestVideoFrameLayout) objArr[42], (TextView) objArr[17], (TextView) objArr[16], (TextView) objArr[14], (TextView) objArr[13], (TextView) objArr[36], (TextView) objArr[32], (TextView) objArr[31], (TextView) objArr[34], (TextView) objArr[26], (TextView) objArr[25], (FacilityIconView) objArr[6], (Group) objArr[9], (TextView) objArr[7], (LinearLayoutCompat) objArr[5], (TextView) objArr[11], (TextView) objArr[10], (OlcToolbar) objArr[4], (LinearLayout) objArr[39], (TextView) objArr[38], (View) objArr[8], (View) objArr[12], (View) objArr[15], (View) objArr[18], (View) objArr[30], (View) objArr[37], (View) objArr[40]);
        this.o0 = -1L;
        this.z.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.n0 = scrollView;
        scrollView.setTag(null);
        B(view);
        r();
    }
}
