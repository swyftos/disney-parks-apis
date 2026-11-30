package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiViewItemReservationDetailConflictBinding implements a {
    public final ImageView conflictImageView;
    public final TextView conflictRestaurantNameText;
    private final FrameLayout rootView;
    public final TextView textviewReservationExperience;
    public final TextView tvConflictReservationAt;
    public final TextView tvConflictReservationFor;

    private DineUiViewItemReservationDetailConflictBinding(FrameLayout frameLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = frameLayout;
        this.conflictImageView = imageView;
        this.conflictRestaurantNameText = textView;
        this.textviewReservationExperience = textView2;
        this.tvConflictReservationAt = textView3;
        this.tvConflictReservationFor = textView4;
    }

    public static DineUiViewItemReservationDetailConflictBinding bind(View view) {
        int i = R.id.conflictImageView;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.conflictRestaurantNameText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.textview_reservation_experience;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.tv_conflict_reservation_at;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.tv_conflict_reservation_for;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            return new DineUiViewItemReservationDetailConflictBinding((FrameLayout) view, imageView, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiViewItemReservationDetailConflictBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiViewItemReservationDetailConflictBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_view_item_reservation_detail_conflict, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
