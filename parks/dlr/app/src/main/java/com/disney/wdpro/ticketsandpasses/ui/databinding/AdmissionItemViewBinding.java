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
public final class AdmissionItemViewBinding implements a {
    public final TextView admissionArrivalDate;
    public final TextView admissionDescription;
    public final ImageView admissionIcon;
    public final TextView admissionMissedDateIcon;
    public final TextView admissionMissedDateLabel;
    public final LinearLayout admissionMissedDateMarker;
    public final LinearLayout admissionStatus;
    public final LinearLayout admissionTextGroup;
    public final TextView admissionUsedDateIcon;
    public final TextView admissionUsedDateLabel;
    public final LinearLayout admissionUsedDateMarker;
    private final ConstraintLayout rootView;

    private AdmissionItemViewBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, ImageView imageView, TextView textView3, TextView textView4, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView5, TextView textView6, LinearLayout linearLayout4) {
        this.rootView = constraintLayout;
        this.admissionArrivalDate = textView;
        this.admissionDescription = textView2;
        this.admissionIcon = imageView;
        this.admissionMissedDateIcon = textView3;
        this.admissionMissedDateLabel = textView4;
        this.admissionMissedDateMarker = linearLayout;
        this.admissionStatus = linearLayout2;
        this.admissionTextGroup = linearLayout3;
        this.admissionUsedDateIcon = textView5;
        this.admissionUsedDateLabel = textView6;
        this.admissionUsedDateMarker = linearLayout4;
    }

    public static AdmissionItemViewBinding bind(View view) {
        int i = R.id.admission_arrival_date;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.admission_description;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.admission_icon;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.admission_missed_date_icon;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.admission_missed_date_label;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.admission_missed_date_marker;
                            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                            if (linearLayout != null) {
                                i = R.id.admission_status;
                                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                if (linearLayout2 != null) {
                                    i = R.id.admission_text_group;
                                    LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.admission_used_date_icon;
                                        TextView textView5 = (TextView) b.a(view, i);
                                        if (textView5 != null) {
                                            i = R.id.admission_used_date_label;
                                            TextView textView6 = (TextView) b.a(view, i);
                                            if (textView6 != null) {
                                                i = R.id.admission_used_date_marker;
                                                LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                                                if (linearLayout4 != null) {
                                                    return new AdmissionItemViewBinding((ConstraintLayout) view, textView, textView2, imageView, textView3, textView4, linearLayout, linearLayout2, linearLayout3, textView5, textView6, linearLayout4);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AdmissionItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AdmissionItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.admission_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
