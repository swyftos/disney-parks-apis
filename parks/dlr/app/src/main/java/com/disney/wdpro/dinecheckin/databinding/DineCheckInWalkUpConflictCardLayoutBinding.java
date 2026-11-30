package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInWalkUpConflictCardLayoutBinding implements a {
    public final ImageView conflictImageView;
    public final TextView estimatedWaitLabelTextView;
    public final TextView locationNameTextView;
    public final Group partySizeGroup;
    public final TextView partySizeLabelTextView;
    public final TextView partySizeTextView;
    private final CardView rootView;
    public final TextView waitTimeDisclaimerTextView;
    public final Group waitTimeGroup;
    public final TextView waitTimeTextView;

    private DineCheckInWalkUpConflictCardLayoutBinding(CardView cardView, ImageView imageView, TextView textView, TextView textView2, Group group, TextView textView3, TextView textView4, TextView textView5, Group group2, TextView textView6) {
        this.rootView = cardView;
        this.conflictImageView = imageView;
        this.estimatedWaitLabelTextView = textView;
        this.locationNameTextView = textView2;
        this.partySizeGroup = group;
        this.partySizeLabelTextView = textView3;
        this.partySizeTextView = textView4;
        this.waitTimeDisclaimerTextView = textView5;
        this.waitTimeGroup = group2;
        this.waitTimeTextView = textView6;
    }

    public static DineCheckInWalkUpConflictCardLayoutBinding bind(View view) {
        Group groupA;
        Group groupA2;
        int i = R.id.conflictImageView;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.estimatedWaitLabelTextView;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.locationNameTextView;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (groupA = b.a(view, (i = R.id.partySizeGroup))) != null) {
                    i = R.id.partySizeLabelTextView;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.partySizeTextView;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.waitTimeDisclaimerTextView;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null && (groupA2 = b.a(view, (i = R.id.waitTimeGroup))) != null) {
                                i = R.id.waitTimeTextView;
                                TextView textView6 = (TextView) b.a(view, i);
                                if (textView6 != null) {
                                    return new DineCheckInWalkUpConflictCardLayoutBinding((CardView) view, imageView, textView, textView2, groupA, textView3, textView4, textView5, groupA2, textView6);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInWalkUpConflictCardLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInWalkUpConflictCardLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_walk_up_conflict_card_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
