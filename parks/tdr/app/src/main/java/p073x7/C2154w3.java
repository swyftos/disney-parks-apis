package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import ya.M;

/* JADX INFO: renamed from: x7.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomTicketDetailBackBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2154w3 extends AbstractC2145v3 {
    private static final ViewDataBinding.i M = null;
    private static final SparseIntArray N;
    private long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R$id.text_ticket_type, 2);
        sparseIntArray.put(R$id.text_ticket_no, 3);
        sparseIntArray.put(R$id.park_enter_security_image, 4);
        sparseIntArray.put(R$id.text_buyer_name_title, 5);
        sparseIntArray.put(R$id.text_buyer_name, 6);
        sparseIntArray.put(R$id.use_date_and_selected_park, 7);
        sparseIntArray.put(R$id.text_use_date_title, 8);
        sparseIntArray.put(R$id.layout_available_park, 9);
        sparseIntArray.put(R$id.text_ticket_price_title, 10);
        sparseIntArray.put(R$id.text_ticket_price, 11);
        sparseIntArray.put(R$id.text_use_valid_date_title, 12);
        sparseIntArray.put(R$id.text_use_valid_date, 13);
        sparseIntArray.put(R$id.web_view_annotation, 14);
    }

    public C2154w3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 15, M, N));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.L;
            this.L = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.x, true);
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

    private C2154w3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (ScrollView) objArr[0], (TableLayout) objArr[9], (ImageView) objArr[4], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[11], (TextView) objArr[10], (TextView) objArr[2], (TextView) objArr[8], (TextView) objArr[13], (TextView) objArr[12], (ConstraintLayout) objArr[7], (WebView) objArr[14]);
        this.L = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        C(viewArr);
        r();
    }
}
