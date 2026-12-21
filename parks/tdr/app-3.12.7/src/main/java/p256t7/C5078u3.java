package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomTicketDetailBackBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5078u3 extends AbstractC5069t3 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final ViewDataBinding.i f54147M = null;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final SparseIntArray f54148N;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f54149L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54148N = sparseIntArray;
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

    public C5078u3(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 15, f54147M, f54148N));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54149L;
            this.f54149L = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f54109x, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54149L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54149L = 1L;
        }
        y();
    }

    private C5078u3(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (ImageButton) objArr[1], (ScrollView) objArr[0], (TableLayout) objArr[9], (ImageView) objArr[4], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[11], (TextView) objArr[10], (TextView) objArr[2], (TextView) objArr[8], (TextView) objArr[13], (TextView) objArr[12], (ConstraintLayout) objArr[7], (WebView) objArr[14]);
        this.f54149L = -1L;
        this.f54108w.setTag(null);
        this.f54109x.setTag(null);
        C(viewArr);
        r();
    }
}
