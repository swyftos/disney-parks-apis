package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FragmentPreferencesBinding implements a {
    public final CardView accessibilityContainerCardview;
    public final Switch accessibilitySwitch;
    public final ConstraintLayout accessibilitySwitchContainer;
    public final LinearLayout accessibilityText;
    public final ConstraintLayout bounds;
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient;
    public final TextView continueLoaderText;
    public final LinearLayout heightConsiderationsContainer;
    public final CardView heightContainerCardview;
    public final Switch heightSwitch;
    public final ConstraintLayout heightSwitchContainer;
    public final VistaRadialLoader loader;
    public final TextView preferencesAccessibilityDescription;
    public final TextView preferencesAccessibilityTitle;
    public final CardView preferencesCardview;
    public final TextView preferencesHeightDescription;
    public final TextView preferencesHeightTitle;
    public final TextView preferencesPageDescription;
    public final TextView preferencesPageTitle;
    private final ConstraintLayout rootView;
    public final Group selectionGroup;
    public final LinearLayout spinnerAnimationView;

    private FragmentPreferencesBinding(ConstraintLayout constraintLayout, CardView cardView, Switch r3, ConstraintLayout constraintLayout2, LinearLayout linearLayout, ConstraintLayout constraintLayout3, Button button, ConstraintLayout constraintLayout4, View view, TextView textView, LinearLayout linearLayout2, CardView cardView2, Switch r13, ConstraintLayout constraintLayout5, VistaRadialLoader vistaRadialLoader, TextView textView2, TextView textView3, CardView cardView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, Group group, LinearLayout linearLayout3) {
        this.rootView = constraintLayout;
        this.accessibilityContainerCardview = cardView;
        this.accessibilitySwitch = r3;
        this.accessibilitySwitchContainer = constraintLayout2;
        this.accessibilityText = linearLayout;
        this.bounds = constraintLayout3;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout4;
        this.continueButtonContainerElevationGradient = view;
        this.continueLoaderText = textView;
        this.heightConsiderationsContainer = linearLayout2;
        this.heightContainerCardview = cardView2;
        this.heightSwitch = r13;
        this.heightSwitchContainer = constraintLayout5;
        this.loader = vistaRadialLoader;
        this.preferencesAccessibilityDescription = textView2;
        this.preferencesAccessibilityTitle = textView3;
        this.preferencesCardview = cardView3;
        this.preferencesHeightDescription = textView4;
        this.preferencesHeightTitle = textView5;
        this.preferencesPageDescription = textView6;
        this.preferencesPageTitle = textView7;
        this.selectionGroup = group;
        this.spinnerAnimationView = linearLayout3;
    }

    public static FragmentPreferencesBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        View viewA;
        CardView cardViewA;
        ConstraintLayout constraintLayoutA4;
        VistaRadialLoader vistaRadialLoaderA;
        CardView cardViewA2;
        Group groupA;
        int i = R.id.accessibility_container_cardview;
        CardView cardViewA3 = b.a(view, i);
        if (cardViewA3 != null) {
            i = R.id.accessibility_switch;
            Switch r6 = (Switch) b.a(view, i);
            if (r6 != null && (constraintLayoutA = b.a(view, (i = R.id.accessibility_switch_container))) != null) {
                i = R.id.accessibility_text;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null && (constraintLayoutA2 = b.a(view, (i = R.id.bounds))) != null) {
                    i = R.id.continue_button;
                    Button button = (Button) b.a(view, i);
                    if (button != null && (constraintLayoutA3 = b.a(view, (i = R.id.continue_button_container))) != null && (viewA = b.a(view, (i = R.id.continue_button_container_elevation_gradient))) != null) {
                        i = R.id.continue_loader_text;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            i = R.id.height_considerations_container;
                            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                            if (linearLayout2 != null && (cardViewA = b.a(view, (i = R.id.height_container_cardview))) != null) {
                                i = R.id.height_switch;
                                Switch r16 = (Switch) b.a(view, i);
                                if (r16 != null && (constraintLayoutA4 = b.a(view, (i = R.id.height_switch_container))) != null && (vistaRadialLoaderA = b.a(view, (i = R.id.loader))) != null) {
                                    i = R.id.preferences_accessibility_description;
                                    TextView textView2 = (TextView) b.a(view, i);
                                    if (textView2 != null) {
                                        i = R.id.preferences_accessibility_title;
                                        TextView textView3 = (TextView) b.a(view, i);
                                        if (textView3 != null && (cardViewA2 = b.a(view, (i = R.id.preferences_cardview))) != null) {
                                            i = R.id.preferences_height_description;
                                            TextView textView4 = (TextView) b.a(view, i);
                                            if (textView4 != null) {
                                                i = R.id.preferences_height_title;
                                                TextView textView5 = (TextView) b.a(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.preferences_page_description;
                                                    TextView textView6 = (TextView) b.a(view, i);
                                                    if (textView6 != null) {
                                                        i = R.id.preferences_page_title;
                                                        TextView textView7 = (TextView) b.a(view, i);
                                                        if (textView7 != null && (groupA = b.a(view, (i = R.id.selection_group))) != null) {
                                                            i = R.id.spinner_animation_view;
                                                            LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                                            if (linearLayout3 != null) {
                                                                return new FragmentPreferencesBinding((ConstraintLayout) view, cardViewA3, r6, constraintLayoutA, linearLayout, constraintLayoutA2, button, constraintLayoutA3, viewA, textView, linearLayout2, cardViewA, r16, constraintLayoutA4, vistaRadialLoaderA, textView2, textView3, cardViewA2, textView4, textView5, textView6, textView7, groupA, linearLayout3);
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

    public static FragmentPreferencesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPreferencesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_preferences, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
