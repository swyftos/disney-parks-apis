package b50;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class j implements s9.a {
    public final CardView cardView;
    public final ConstraintLayout contentContainer;
    public final LinearLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient;
    public final View experienceDivider;
    public final Group geniePlusGroup;
    public final TextView headerDescription;
    public final TextView headerTitle;
    public final ConstraintLayout howToPurchaseConstraintContainer;
    public final LinearLayout howToPurchaseContainer;
    public final TextView howToPurchaseDescription;
    public final TextView howToPurchaseTitle;
    public final TextView price;
    public final ConstraintLayout priceAndTermsConstraintContainer;
    public final LinearLayout priceAndTermsContainer;
    public final Button purchaseButton;
    private final ConstraintLayout rootView;
    public final ImageView screenHeaderImage;
    public final ScrollView scrollview;
    public final ConstraintLayout scrollviewContainer;
    public final Button skipButton;
    public final TextView termsDescription;
    public final TextView termsLink;
    public final LinearLayout upsellBulletsContainerView;

    private j(ConstraintLayout constraintLayout, CardView cardView, ConstraintLayout constraintLayout2, LinearLayout linearLayout, View view, View view2, Group group, TextView textView, TextView textView2, ConstraintLayout constraintLayout3, LinearLayout linearLayout2, TextView textView3, TextView textView4, TextView textView5, ConstraintLayout constraintLayout4, LinearLayout linearLayout3, Button button, ImageView imageView, ScrollView scrollView, ConstraintLayout constraintLayout5, Button button2, TextView textView6, TextView textView7, LinearLayout linearLayout4) {
        this.rootView = constraintLayout;
        this.cardView = cardView;
        this.contentContainer = constraintLayout2;
        this.continueButtonContainer = linearLayout;
        this.continueButtonContainerElevationGradient = view;
        this.experienceDivider = view2;
        this.geniePlusGroup = group;
        this.headerDescription = textView;
        this.headerTitle = textView2;
        this.howToPurchaseConstraintContainer = constraintLayout3;
        this.howToPurchaseContainer = linearLayout2;
        this.howToPurchaseDescription = textView3;
        this.howToPurchaseTitle = textView4;
        this.price = textView5;
        this.priceAndTermsConstraintContainer = constraintLayout4;
        this.priceAndTermsContainer = linearLayout3;
        this.purchaseButton = button;
        this.screenHeaderImage = imageView;
        this.scrollview = scrollView;
        this.scrollviewContainer = constraintLayout5;
        this.skipButton = button2;
        this.termsDescription = textView6;
        this.termsLink = textView7;
        this.upsellBulletsContainerView = linearLayout4;
    }

    public static j a(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        View viewA2;
        Group groupA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        ConstraintLayout constraintLayoutA4;
        int i = b40.f.card_view;
        CardView cardViewA = s9.b.a(view, i);
        if (cardViewA != null && (constraintLayoutA = s9.b.a(view, (i = b40.f.content_container))) != null) {
            i = b40.f.continue_button_container;
            LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
            if (linearLayout != null && (viewA = s9.b.a(view, (i = b40.f.continue_button_container_elevation_gradient))) != null && (viewA2 = s9.b.a(view, (i = b40.f.experienceDivider))) != null && (groupA = s9.b.a(view, (i = b40.f.genie_plus_group))) != null) {
                i = b40.f.header_description;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null) {
                    i = b40.f.header_title;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null && (constraintLayoutA2 = s9.b.a(view, (i = b40.f.how_to_purchase_constraint_container))) != null) {
                        i = b40.f.how_to_purchase_container;
                        LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
                        if (linearLayout2 != null) {
                            i = b40.f.how_to_purchase_description;
                            TextView textView3 = (TextView) s9.b.a(view, i);
                            if (textView3 != null) {
                                i = b40.f.how_to_purchase_title;
                                TextView textView4 = (TextView) s9.b.a(view, i);
                                if (textView4 != null) {
                                    i = b40.f.price;
                                    TextView textView5 = (TextView) s9.b.a(view, i);
                                    if (textView5 != null && (constraintLayoutA3 = s9.b.a(view, (i = b40.f.price_and_terms_constraint_container))) != null) {
                                        i = b40.f.price_and_terms_container;
                                        LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                                        if (linearLayout3 != null) {
                                            i = b40.f.purchase_button;
                                            Button button = (Button) s9.b.a(view, i);
                                            if (button != null) {
                                                i = b40.f.screen_header_image;
                                                ImageView imageView = (ImageView) s9.b.a(view, i);
                                                if (imageView != null) {
                                                    i = b40.f.scrollview;
                                                    ScrollView scrollView = (ScrollView) s9.b.a(view, i);
                                                    if (scrollView != null && (constraintLayoutA4 = s9.b.a(view, (i = b40.f.scrollview_container))) != null) {
                                                        i = b40.f.skip_button;
                                                        Button button2 = (Button) s9.b.a(view, i);
                                                        if (button2 != null) {
                                                            i = b40.f.terms_description;
                                                            TextView textView6 = (TextView) s9.b.a(view, i);
                                                            if (textView6 != null) {
                                                                i = b40.f.terms_link;
                                                                TextView textView7 = (TextView) s9.b.a(view, i);
                                                                if (textView7 != null) {
                                                                    i = b40.f.upsell_bullets_container_view;
                                                                    LinearLayout linearLayout4 = (LinearLayout) s9.b.a(view, i);
                                                                    if (linearLayout4 != null) {
                                                                        return new j((ConstraintLayout) view, cardViewA, constraintLayoutA, linearLayout, viewA, viewA2, groupA, textView, textView2, constraintLayoutA2, linearLayout2, textView3, textView4, textView5, constraintLayoutA3, linearLayout3, button, imageView, scrollView, constraintLayoutA4, button2, textView6, textView7, linearLayout4);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
