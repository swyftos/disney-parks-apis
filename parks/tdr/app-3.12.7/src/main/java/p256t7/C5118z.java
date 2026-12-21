package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFastpassNonstandardDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5118z extends AbstractC5110y {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final ViewDataBinding.i f54406b0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final SparseIntArray f54407c0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private long f54408a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54407c0 = sparseIntArray;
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

    public C5118z(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 30, f54406b0, f54407c0));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54408a0;
            this.f54408a0 = 0L;
        }
        if ((j10 & 1) != 0) {
            N.j(this.f54353C, true);
            N.h(this.f54360J, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54408a0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54408a0 = 1L;
        }
        y();
    }

    private C5118z(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (View) objArr[26], (TextView) objArr[15], (ImageButton) objArr[29], (Button) objArr[8], (Button) objArr[9], (TextView) objArr[28], (FrameLayout) objArr[0], (TextView) objArr[6], (ReservationExplanationItemView) objArr[10], (ReservationExplanationItemView) objArr[27], (ImageView) objArr[3], (FrameLayout) objArr[2], (LinearLayout) objArr[7], (ScrollView) objArr[1], (TextView) objArr[4], (ConstraintLayout) objArr[16], (ImageView) objArr[18], (LinearLayout) objArr[20], (ExpandableLayout) objArr[19], (TextView) objArr[17], (ConstraintLayout) objArr[21], (ImageView) objArr[23], (LinearLayout) objArr[25], (ExpandableLayout) objArr[24], (TextView) objArr[22], (View) objArr[14], (TextView) objArr[12], (ReservationExplanationItemView) objArr[11], (LinearLayout) objArr[13], (TextView) objArr[5]);
        this.f54408a0 = -1L;
        this.f54353C.setTag(null);
        this.f54360J.setTag(null);
        B(view);
        r();
    }
}
