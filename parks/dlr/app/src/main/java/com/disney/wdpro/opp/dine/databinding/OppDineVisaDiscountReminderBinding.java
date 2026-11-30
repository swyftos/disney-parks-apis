package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.fnb.commons.views.DisneyVisaDiscountDisclaimerView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineVisaDiscountReminderBinding implements a {
    public final ConstraintLayout bannerLayoutContainer;
    public final ConstraintLayout oppReviewBannerContainer;
    public final OppDinePlanCartDividerViewBinding oppReviewBannerDivider;
    public final DisneyVisaDiscountDisclaimerView oppReviewDisclaimerView;
    private final ConstraintLayout rootView;

    private OppDineVisaDiscountReminderBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, OppDinePlanCartDividerViewBinding oppDinePlanCartDividerViewBinding, DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView) {
        this.rootView = constraintLayout;
        this.bannerLayoutContainer = constraintLayout2;
        this.oppReviewBannerContainer = constraintLayout3;
        this.oppReviewBannerDivider = oppDinePlanCartDividerViewBinding;
        this.oppReviewDisclaimerView = disneyVisaDiscountDisclaimerView;
    }

    public static OppDineVisaDiscountReminderBinding bind(View view) {
        int i = R.id.banner_layout_container;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.opp_review_banner_divider;
            View viewA = b.a(view, i);
            if (viewA != null) {
                OppDinePlanCartDividerViewBinding oppDinePlanCartDividerViewBindingBind = OppDinePlanCartDividerViewBinding.bind(viewA);
                i = R.id.opp_review_disclaimer_view;
                DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerViewA = b.a(view, i);
                if (disneyVisaDiscountDisclaimerViewA != null) {
                    return new OppDineVisaDiscountReminderBinding(constraintLayout, constraintLayoutA, constraintLayout, oppDinePlanCartDividerViewBindingBind, disneyVisaDiscountDisclaimerViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineVisaDiscountReminderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineVisaDiscountReminderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_visa_discount_reminder, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
