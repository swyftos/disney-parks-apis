package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.ticket.BrightTextView;
import ya.M;

/* JADX INFO: renamed from: x7.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomTicketDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2172y3 extends AbstractC2163x3 {
    private static final ViewDataBinding.i O = null;
    private static final SparseIntArray P;
    private final ConstraintLayout M;
    private long N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R$id.ticket_detail_card_view, 2);
        sparseIntArray.put(R$id.image_ticket_character, 3);
        sparseIntArray.put(R$id.image_ticket_qr, 4);
        sparseIntArray.put(R$id.back_view_button, 5);
        sparseIntArray.put(R$id.notice_view_button, 6);
        sparseIntArray.put(R$id.image_tds_logo, 7);
        sparseIntArray.put(R$id.image_tdl_logo, 8);
        sparseIntArray.put(R$id.text_ticket_type, 9);
        sparseIntArray.put(R$id.text_nickname, 10);
        sparseIntArray.put(R$id.text_age_type, 11);
        sparseIntArray.put(R$id.text_use_date, 12);
        sparseIntArray.put(R$id.text_ticket_no, 13);
        sparseIntArray.put(R$id.menu_button_container, 14);
        sparseIntArray.put(R$id.change_nickname_button, 15);
        sparseIntArray.put(R$id.change_date_button, 16);
    }

    public C2172y3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 17, O, P));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.N;
            this.N = 0L;
        }
        if ((j & 1) != 0) {
            M.g(this.E, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.N = 1L;
        }
        y();
    }

    private C2172y3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[5], (Button) objArr[16], (Button) objArr[15], (ImageView) objArr[8], (ImageView) objArr[7], (ImageView) objArr[3], (ImageView) objArr[4], (LinearLayout) objArr[14], (TextView) objArr[1], (ImageButton) objArr[6], (TextView) objArr[11], (BrightTextView) objArr[10], (TextView) objArr[13], (TextView) objArr[9], (TextView) objArr[12], (CardView) objArr[2]);
        this.N = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.M = constraintLayout;
        constraintLayout.setTag(null);
        this.E.setTag(null);
        C(viewArr);
        r();
    }
}
