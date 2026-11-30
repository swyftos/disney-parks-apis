package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FragmentWelcomeBinding implements a {
    public final LinearLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient;
    public final Button pauseButton;
    public final View placeholderAnimationView;
    public final Button primaryCtaButton;
    private final ConstraintLayout rootView;
    public final Button secondaryCtaButton;
    public final TextView welcomeBullet1Description;
    public final TextView welcomeBullet1Icon;
    public final LinearLayout welcomeBullet1Wrapper;
    public final TextView welcomeBullet2Description;
    public final TextView welcomeBullet2Icon;
    public final LinearLayout welcomeBullet2Wrapper;
    public final TextView welcomeBullet3Description;
    public final TextView welcomeBullet3Icon;
    public final LinearLayout welcomeBullet3Wrapper;
    public final CardView welcomeCardView;
    public final ConstraintLayout welcomeContent;
    public final TextView welcomeDescription;
    public final View welcomeGenieLamp;
    public final TextView welcomeHeader;
    public final ScrollView welcomeScrollview;
    public final ConstraintLayout welcomeScrollviewContainer;

    private FragmentWelcomeBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, View view, Button button, View view2, Button button2, Button button3, TextView textView, TextView textView2, LinearLayout linearLayout2, TextView textView3, TextView textView4, LinearLayout linearLayout3, TextView textView5, TextView textView6, LinearLayout linearLayout4, CardView cardView, ConstraintLayout constraintLayout2, TextView textView7, View view3, TextView textView8, ScrollView scrollView, ConstraintLayout constraintLayout3) {
        this.rootView = constraintLayout;
        this.continueButtonContainer = linearLayout;
        this.continueButtonContainerElevationGradient = view;
        this.pauseButton = button;
        this.placeholderAnimationView = view2;
        this.primaryCtaButton = button2;
        this.secondaryCtaButton = button3;
        this.welcomeBullet1Description = textView;
        this.welcomeBullet1Icon = textView2;
        this.welcomeBullet1Wrapper = linearLayout2;
        this.welcomeBullet2Description = textView3;
        this.welcomeBullet2Icon = textView4;
        this.welcomeBullet2Wrapper = linearLayout3;
        this.welcomeBullet3Description = textView5;
        this.welcomeBullet3Icon = textView6;
        this.welcomeBullet3Wrapper = linearLayout4;
        this.welcomeCardView = cardView;
        this.welcomeContent = constraintLayout2;
        this.welcomeDescription = textView7;
        this.welcomeGenieLamp = view3;
        this.welcomeHeader = textView8;
        this.welcomeScrollview = scrollView;
        this.welcomeScrollviewContainer = constraintLayout3;
    }

    public static FragmentWelcomeBinding bind(View view) {
        View viewA;
        View viewA2;
        CardView cardViewA;
        ConstraintLayout constraintLayoutA;
        View viewA3;
        ConstraintLayout constraintLayoutA2;
        int i = R.id.continue_button_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null && (viewA = b.a(view, (i = R.id.continue_button_container_elevation_gradient))) != null) {
            i = R.id.pause_button;
            Button button = (Button) b.a(view, i);
            if (button != null && (viewA2 = b.a(view, (i = R.id.placeholder_animation_view))) != null) {
                i = R.id.primary_cta_button;
                Button button2 = (Button) b.a(view, i);
                if (button2 != null) {
                    i = R.id.secondary_cta_button;
                    Button button3 = (Button) b.a(view, i);
                    if (button3 != null) {
                        i = R.id.welcome_bullet1Description;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            i = R.id.welcome_bullet1Icon;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.welcome_bullet1Wrapper;
                                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                if (linearLayout2 != null) {
                                    i = R.id.welcome_bullet2Description;
                                    TextView textView3 = (TextView) b.a(view, i);
                                    if (textView3 != null) {
                                        i = R.id.welcome_bullet2Icon;
                                        TextView textView4 = (TextView) b.a(view, i);
                                        if (textView4 != null) {
                                            i = R.id.welcome_bullet2Wrapper;
                                            LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.welcome_bullet3Description;
                                                TextView textView5 = (TextView) b.a(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.welcome_bullet3Icon;
                                                    TextView textView6 = (TextView) b.a(view, i);
                                                    if (textView6 != null) {
                                                        i = R.id.welcome_bullet3Wrapper;
                                                        LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                                                        if (linearLayout4 != null && (cardViewA = b.a(view, (i = R.id.welcome_card_view))) != null && (constraintLayoutA = b.a(view, (i = R.id.welcome_content))) != null) {
                                                            i = R.id.welcome_description;
                                                            TextView textView7 = (TextView) b.a(view, i);
                                                            if (textView7 != null && (viewA3 = b.a(view, (i = R.id.welcome_genie_lamp))) != null) {
                                                                i = R.id.welcome_header;
                                                                TextView textView8 = (TextView) b.a(view, i);
                                                                if (textView8 != null) {
                                                                    i = R.id.welcome_scrollview;
                                                                    ScrollView scrollView = (ScrollView) b.a(view, i);
                                                                    if (scrollView != null && (constraintLayoutA2 = b.a(view, (i = R.id.welcome_scrollview_container))) != null) {
                                                                        return new FragmentWelcomeBinding((ConstraintLayout) view, linearLayout, viewA, button, viewA2, button2, button3, textView, textView2, linearLayout2, textView3, textView4, linearLayout3, textView5, textView6, linearLayout4, cardViewA, constraintLayoutA, textView7, viewA3, textView8, scrollView, constraintLayoutA2);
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

    public static FragmentWelcomeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentWelcomeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_welcome, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
