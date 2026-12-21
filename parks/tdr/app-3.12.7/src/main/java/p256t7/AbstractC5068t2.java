package p256t7;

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

/* JADX INFO: renamed from: t7.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPremierAccessConfirmUseTimeAndTicketViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5068t2 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ReservationExplanationItemView f54088A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final LinearLayout f54089B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f54090C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ReservationExplanationItemView f54091D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ReservationExplanationItemView f54092E;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ReservationExplanationItemView f54093w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ShowSeatExplanationItemView f54094x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ReservationExplanationItemView f54095y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ReservationExplanationItemView f54096z;

    protected AbstractC5068t2(Object obj, View view, int i10, ReservationExplanationItemView reservationExplanationItemView, ShowSeatExplanationItemView showSeatExplanationItemView, ReservationExplanationItemView reservationExplanationItemView2, ReservationExplanationItemView reservationExplanationItemView3, ReservationExplanationItemView reservationExplanationItemView4, LinearLayout linearLayout, TextView textView, ReservationExplanationItemView reservationExplanationItemView5, ReservationExplanationItemView reservationExplanationItemView6) {
        super(obj, view, i10);
        this.f54093w = reservationExplanationItemView;
        this.f54094x = showSeatExplanationItemView;
        this.f54095y = reservationExplanationItemView2;
        this.f54096z = reservationExplanationItemView3;
        this.f54088A = reservationExplanationItemView4;
        this.f54089B = linearLayout;
        this.f54090C = textView;
        this.f54091D = reservationExplanationItemView5;
        this.f54092E = reservationExplanationItemView6;
    }

    public static AbstractC5068t2 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5068t2 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5068t2) ViewDataBinding.q(layoutInflater, R$layout.custom_premier_access_confirm_use_time_and_ticket_view, viewGroup, z10, obj);
    }
}
