package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.common.ShowSeatExplanationItemView;

/* JADX INFO: renamed from: x7.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPremierAccessConfirmUseTimeAndTicketViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2144v2 extends ViewDataBinding {
    public final ReservationExplanationItemView A;
    public final LinearLayout B;
    public final TextView C;
    public final ReservationExplanationItemView D;
    public final ReservationExplanationItemView E;
    public final ReservationExplanationItemView w;
    public final ShowSeatExplanationItemView x;
    public final ReservationExplanationItemView y;
    public final ReservationExplanationItemView z;

    protected AbstractC2144v2(Object obj, View view, int i, ReservationExplanationItemView reservationExplanationItemView, ShowSeatExplanationItemView showSeatExplanationItemView, ReservationExplanationItemView reservationExplanationItemView2, ReservationExplanationItemView reservationExplanationItemView3, ReservationExplanationItemView reservationExplanationItemView4, LinearLayout linearLayout, TextView textView, ReservationExplanationItemView reservationExplanationItemView5, ReservationExplanationItemView reservationExplanationItemView6) {
        super(obj, view, i);
        this.w = reservationExplanationItemView;
        this.x = showSeatExplanationItemView;
        this.y = reservationExplanationItemView2;
        this.z = reservationExplanationItemView3;
        this.A = reservationExplanationItemView4;
        this.B = linearLayout;
        this.C = textView;
        this.D = reservationExplanationItemView5;
        this.E = reservationExplanationItemView6;
    }

    public static AbstractC2144v2 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2144v2 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2144v2) ViewDataBinding.q(layoutInflater, R$layout.custom_premier_access_confirm_use_time_and_ticket_view, viewGroup, z, obj);
    }
}
