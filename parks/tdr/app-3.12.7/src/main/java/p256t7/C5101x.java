package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.common.ShowPlaceSeatExplanationItemView;
import p311xa.N;

/* JADX INFO: renamed from: t7.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFastpassDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5101x extends AbstractC5092w {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final ViewDataBinding.i f54301V = null;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final SparseIntArray f54302W;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long f54303U;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54302W = sparseIntArray;
        sparseIntArray.put(R$id.detail_top, 2);
        sparseIntArray.put(R$id.menu_button_container, 3);
        sparseIntArray.put(R$id.button_map, 4);
        sparseIntArray.put(R$id.button_fast_pass, 5);
        sparseIntArray.put(R$id.button_fast_pass_cancel, 6);
        sparseIntArray.put(R$id.ride_shot_layout, 7);
        sparseIntArray.put(R$id.ride_shot_title, 8);
        sparseIntArray.put(R$id.ride_shot_message, 9);
        sparseIntArray.put(R$id.ride_shot_setting, 10);
        sparseIntArray.put(R$id.use_time, 11);
        sparseIntArray.put(R$id.show_start_time_item_view, 12);
        sparseIntArray.put(R$id.show_running_time_item_view, 13);
        sparseIntArray.put(R$id.show_place_name_item_view, 14);
        sparseIntArray.put(R$id.show_area_item_view, 15);
        sparseIntArray.put(R$id.seat_info_item_view, 16);
        sparseIntArray.put(R$id.ticket_num, 17);
        sparseIntArray.put(R$id.number_of_people, 18);
        sparseIntArray.put(R$id.ticket_list_label, 19);
        sparseIntArray.put(R$id.tickets_container, 20);
        sparseIntArray.put(R$id.ticket_list_divider, 21);
        sparseIntArray.put(R$id.caution, 22);
        sparseIntArray.put(R$id.button_back, 23);
    }

    public C5101x(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 24, f54301V, f54302W));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f54303U;
            this.f54303U = 0L;
        }
        if ((j10 & 1) != 0) {
            N.j(this.f54251B, true);
            N.h(this.f54259J, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54303U != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54303U = 1L;
        }
        y();
    }

    private C5101x(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[23], (Button) objArr[5], (Button) objArr[6], (Button) objArr[4], (TextView) objArr[22], (FrameLayout) objArr[0], (FacilityDetailTopView) objArr[2], (LinearLayout) objArr[3], (ReservationExplanationItemView) objArr[18], (LinearLayout) objArr[7], (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[8], (ScrollView) objArr[1], (ReservationExplanationItemView) objArr[16], (ShowPlaceSeatExplanationItemView) objArr[15], (ReservationExplanationItemView) objArr[14], (ReservationExplanationItemView) objArr[13], (ReservationExplanationItemView) objArr[12], (View) objArr[21], (TextView) objArr[19], (ReservationExplanationItemView) objArr[17], (LinearLayout) objArr[20], (ReservationExplanationItemView) objArr[11]);
        this.f54303U = -1L;
        this.f54251B.setTag(null);
        this.f54259J.setTag(null);
        B(view);
        r();
    }
}
