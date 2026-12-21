package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomTicketDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5096w3 extends AbstractC5087v3 {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final ViewDataBinding.i f54284O = null;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final SparseIntArray f54285P;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final ConstraintLayout f54286M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private long f54287N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54285P = sparseIntArray;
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

    public C5096w3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 17, f54284O, f54285P));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54287N;
            this.f54287N = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f54204E, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54287N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54287N = 1L;
        }
        y();
    }

    private C5096w3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[5], (Button) objArr[16], (Button) objArr[15], (ImageView) objArr[8], (ImageView) objArr[7], (ImageView) objArr[3], (ImageView) objArr[4], (LinearLayout) objArr[14], (TextView) objArr[1], (ImageButton) objArr[6], (TextView) objArr[11], (BrightTextView) objArr[10], (TextView) objArr[13], (TextView) objArr[9], (TextView) objArr[12], (CardView) objArr[2]);
        this.f54287N = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f54286M = constraintLayout;
        constraintLayout.setTag(null);
        this.f54204E.setTag(null);
        C(viewArr);
        r();
    }
}
