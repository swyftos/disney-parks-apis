package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.disney.wdpro.support.widget.PeptasiaTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ViewCardResortBinding implements a {
    public final AnimatedImageView ivWaterParkIconImage;
    public final LinearLayout olciStatusContainer;
    private final LinearLayout rootView;
    public final TextView tvCardHeader;
    public final TextView tvResortName;
    public final TextView tvWaterParkCta;
    public final TextView tvWaterParkDetail;
    public final TextView tvWaterParkHeader;
    public final PeptasiaTextView tvWaterParkIconPeptasia;
    public final TextView tvWaterParkSubheader;
    public final TextView viewRoomDetailsTextView;
    public final CardView waterParkCard;

    private ViewCardResortBinding(LinearLayout linearLayout, AnimatedImageView animatedImageView, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, PeptasiaTextView peptasiaTextView, TextView textView6, TextView textView7, CardView cardView) {
        this.rootView = linearLayout;
        this.ivWaterParkIconImage = animatedImageView;
        this.olciStatusContainer = linearLayout2;
        this.tvCardHeader = textView;
        this.tvResortName = textView2;
        this.tvWaterParkCta = textView3;
        this.tvWaterParkDetail = textView4;
        this.tvWaterParkHeader = textView5;
        this.tvWaterParkIconPeptasia = peptasiaTextView;
        this.tvWaterParkSubheader = textView6;
        this.viewRoomDetailsTextView = textView7;
        this.waterParkCard = cardView;
    }

    public static ViewCardResortBinding bind(View view) {
        PeptasiaTextView peptasiaTextViewA;
        CardView cardViewA;
        int i = R.id.iv_water_park_icon_image;
        AnimatedImageView animatedImageViewA = b.a(view, i);
        if (animatedImageViewA != null) {
            i = R.id.olci_status_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.tv_card_header;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.tv_resort_name;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_water_park_cta;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.tv_water_park_detail;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.tv_water_park_header;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null && (peptasiaTextViewA = b.a(view, (i = R.id.tv_water_park_icon_peptasia))) != null) {
                                    i = R.id.tv_water_park_subheader;
                                    TextView textView6 = (TextView) b.a(view, i);
                                    if (textView6 != null) {
                                        i = R.id.view_room_details_text_view;
                                        TextView textView7 = (TextView) b.a(view, i);
                                        if (textView7 != null && (cardViewA = b.a(view, (i = R.id.water_park_card))) != null) {
                                            return new ViewCardResortBinding((LinearLayout) view, animatedImageViewA, linearLayout, textView, textView2, textView3, textView4, textView5, peptasiaTextViewA, textView6, textView7, cardViewA);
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

    public static ViewCardResortBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewCardResortBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_card_resort, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
