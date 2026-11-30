package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryMustDosContainerBinding implements a {
    public final ConstraintLayout mustDosActivityType;
    public final TextView mustDosActivityTypeIcon;
    public final TextView mustDosActivityTypeTitle;
    public final LottieAnimationView mustDosContainerBackgroundImage;
    public final CardView mustDosContainerCardView;
    public final ConstraintLayout mustDosContainerHeader;
    public final TextView mustDosContainerSubtitle;
    public final TextView mustDosContainerTitle;
    public final ImageView mustDosContainerTitleImage;
    public final ConstraintLayout mustDosListToggle;
    public final TextView mustDosListToggleText;
    public final RecyclerView mustDosRvChild;
    public final TextView mustDosSubmenuLink;
    private final ConstraintLayout rootView;

    private ItineraryMustDosContainerBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, LottieAnimationView lottieAnimationView, CardView cardView, ConstraintLayout constraintLayout3, TextView textView3, TextView textView4, ImageView imageView, ConstraintLayout constraintLayout4, TextView textView5, RecyclerView recyclerView, TextView textView6) {
        this.rootView = constraintLayout;
        this.mustDosActivityType = constraintLayout2;
        this.mustDosActivityTypeIcon = textView;
        this.mustDosActivityTypeTitle = textView2;
        this.mustDosContainerBackgroundImage = lottieAnimationView;
        this.mustDosContainerCardView = cardView;
        this.mustDosContainerHeader = constraintLayout3;
        this.mustDosContainerSubtitle = textView3;
        this.mustDosContainerTitle = textView4;
        this.mustDosContainerTitleImage = imageView;
        this.mustDosListToggle = constraintLayout4;
        this.mustDosListToggleText = textView5;
        this.mustDosRvChild = recyclerView;
        this.mustDosSubmenuLink = textView6;
    }

    public static ItineraryMustDosContainerBinding bind(View view) {
        LottieAnimationView lottieAnimationViewA;
        CardView cardViewA;
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        RecyclerView recyclerViewA;
        int i = R.id.must_dos_activity_type;
        ConstraintLayout constraintLayoutA3 = b.a(view, i);
        if (constraintLayoutA3 != null) {
            i = R.id.must_dos_activity_type_icon;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.must_dos_activity_type_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (lottieAnimationViewA = b.a(view, (i = R.id.must_dos_container_background_image))) != null && (cardViewA = b.a(view, (i = R.id.must_dos_container_card_view))) != null && (constraintLayoutA = b.a(view, (i = R.id.must_dos_container_header))) != null) {
                    i = R.id.must_dos_container_subtitle;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.must_dos_container_title;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.must_dos_container_title_image;
                            ImageView imageView = (ImageView) b.a(view, i);
                            if (imageView != null && (constraintLayoutA2 = b.a(view, (i = R.id.must_dos_list_toggle))) != null) {
                                i = R.id.must_dos_list_toggle_text;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null && (recyclerViewA = b.a(view, (i = R.id.must_dos_rv_child))) != null) {
                                    i = R.id.must_dos_submenu_link;
                                    TextView textView6 = (TextView) b.a(view, i);
                                    if (textView6 != null) {
                                        return new ItineraryMustDosContainerBinding((ConstraintLayout) view, constraintLayoutA3, textView, textView2, lottieAnimationViewA, cardViewA, constraintLayoutA, textView3, textView4, imageView, constraintLayoutA2, textView5, recyclerViewA, textView6);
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

    public static ItineraryMustDosContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryMustDosContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_must_dos_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
