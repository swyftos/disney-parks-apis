package com.disney.wdpro.ma.support.review_selection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.review_selection.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaReviewSelectionExperienceDetailsPriceBinding implements a {
    public final ConstraintLayout clPriceContainer;
    private final ConstraintLayout rootView;
    public final TextView tvExperienceName;
    public final TextView tvExperienceProductType;
    public final TextView tvGuestsPrice;
    public final TextView tvHeight;
    public final TextView tvParkName;
    public final TextView tvSeeImportantDetails;
    public final TextView tvTotalPriceDollars;
    public final TextView tvValidOn;

    private MaReviewSelectionExperienceDetailsPriceBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        this.rootView = constraintLayout;
        this.clPriceContainer = constraintLayout2;
        this.tvExperienceName = textView;
        this.tvExperienceProductType = textView2;
        this.tvGuestsPrice = textView3;
        this.tvHeight = textView4;
        this.tvParkName = textView5;
        this.tvSeeImportantDetails = textView6;
        this.tvTotalPriceDollars = textView7;
        this.tvValidOn = textView8;
    }

    public static MaReviewSelectionExperienceDetailsPriceBinding bind(View view) {
        int i = R.id.cl_price_container;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null) {
            i = R.id.tv_experience_name;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.tv_experience_product_type;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.tv_guests_price;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.tv_height;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.tv_park_name;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null) {
                                i = R.id.tv_see_important_details;
                                TextView textView6 = (TextView) b.a(view, i);
                                if (textView6 != null) {
                                    i = R.id.tv_total_price_dollars;
                                    TextView textView7 = (TextView) b.a(view, i);
                                    if (textView7 != null) {
                                        i = R.id.tv_valid_on;
                                        TextView textView8 = (TextView) b.a(view, i);
                                        if (textView8 != null) {
                                            return new MaReviewSelectionExperienceDetailsPriceBinding((ConstraintLayout) view, constraintLayoutA, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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

    public static MaReviewSelectionExperienceDetailsPriceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaReviewSelectionExperienceDetailsPriceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_review_selection_experience_details_price, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
