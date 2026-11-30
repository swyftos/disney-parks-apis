package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ParkReservationItemViewBinding implements a {
    public final TextView parkReservationArrivalDate;
    public final TextView parkReservationDescription;
    public final ImageView parkReservationIcon;
    public final LinearLayout parkReservationMissedDateMarker;
    public final TextView parkReservationMissedDateMarkerIcon;
    public final TextView parkReservationMissedDateMarkerLabel;
    public final LinearLayout parkReservationTextGroup;
    public final LinearLayout parkReservationUsedDateMarker;
    public final TextView parkReservationUsedDateMarkerIcon;
    public final TextView parkReservationUsedDateMarkerLabel;
    private final ConstraintLayout rootView;

    private ParkReservationItemViewBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, ImageView imageView, LinearLayout linearLayout, TextView textView3, TextView textView4, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView5, TextView textView6) {
        this.rootView = constraintLayout;
        this.parkReservationArrivalDate = textView;
        this.parkReservationDescription = textView2;
        this.parkReservationIcon = imageView;
        this.parkReservationMissedDateMarker = linearLayout;
        this.parkReservationMissedDateMarkerIcon = textView3;
        this.parkReservationMissedDateMarkerLabel = textView4;
        this.parkReservationTextGroup = linearLayout2;
        this.parkReservationUsedDateMarker = linearLayout3;
        this.parkReservationUsedDateMarkerIcon = textView5;
        this.parkReservationUsedDateMarkerLabel = textView6;
    }

    public static ParkReservationItemViewBinding bind(View view) {
        int i = R.id.park_reservation_arrival_date;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.park_reservation_description;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.park_reservation_icon;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.park_reservation_missed_date_marker;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.park_reservation_missed_date_marker_icon;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.park_reservation_missed_date_marker_label;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.park_reservation_text_group;
                                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                if (linearLayout2 != null) {
                                    i = R.id.park_reservation_used_date_marker;
                                    LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.park_reservation_used_date_marker_icon;
                                        TextView textView5 = (TextView) b.a(view, i);
                                        if (textView5 != null) {
                                            i = R.id.park_reservation_used_date_marker_label;
                                            TextView textView6 = (TextView) b.a(view, i);
                                            if (textView6 != null) {
                                                return new ParkReservationItemViewBinding((ConstraintLayout) view, textView, textView2, imageView, linearLayout, textView3, textView4, linearLayout2, linearLayout3, textView5, textView6);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ParkReservationItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ParkReservationItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.park_reservation_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
