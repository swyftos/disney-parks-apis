package b50;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class s implements s9.a {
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

    private s(ConstraintLayout constraintLayout, CardView cardView, Switch r3, ConstraintLayout constraintLayout2, LinearLayout linearLayout, ConstraintLayout constraintLayout3, Button button, ConstraintLayout constraintLayout4, View view, TextView textView, LinearLayout linearLayout2, CardView cardView2, Switch r13, ConstraintLayout constraintLayout5, VistaRadialLoader vistaRadialLoader, TextView textView2, TextView textView3, CardView cardView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, Group group, LinearLayout linearLayout3) {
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

    public static s a(View view) {
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        View viewA;
        CardView cardViewA;
        ConstraintLayout constraintLayoutA4;
        CardView cardViewA2;
        Group groupA;
        int i = b40.f.accessibility_container_cardview;
        CardView cardViewA3 = s9.b.a(view, i);
        if (cardViewA3 != null) {
            i = b40.f.accessibility_switch;
            Switch r6 = (Switch) s9.b.a(view, i);
            if (r6 != null && (constraintLayoutA = s9.b.a(view, (i = b40.f.accessibility_switch_container))) != null) {
                i = b40.f.accessibility_text;
                LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                if (linearLayout != null && (constraintLayoutA2 = s9.b.a(view, (i = b40.f.bounds))) != null) {
                    i = b40.f.continue_button;
                    Button button = (Button) s9.b.a(view, i);
                    if (button != null && (constraintLayoutA3 = s9.b.a(view, (i = b40.f.continue_button_container))) != null && (viewA = s9.b.a(view, (i = b40.f.continue_button_container_elevation_gradient))) != null) {
                        i = b40.f.continue_loader_text;
                        TextView textView = (TextView) s9.b.a(view, i);
                        if (textView != null) {
                            i = b40.f.height_considerations_container;
                            LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
                            if (linearLayout2 != null && (cardViewA = s9.b.a(view, (i = b40.f.height_container_cardview))) != null) {
                                i = b40.f.height_switch;
                                Switch r16 = (Switch) s9.b.a(view, i);
                                if (r16 != null && (constraintLayoutA4 = s9.b.a(view, (i = b40.f.height_switch_container))) != null) {
                                    i = b40.f.loader;
                                    VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) s9.b.a(view, i);
                                    if (vistaRadialLoader != null) {
                                        i = b40.f.preferences_accessibility_description;
                                        TextView textView2 = (TextView) s9.b.a(view, i);
                                        if (textView2 != null) {
                                            i = b40.f.preferences_accessibility_title;
                                            TextView textView3 = (TextView) s9.b.a(view, i);
                                            if (textView3 != null && (cardViewA2 = s9.b.a(view, (i = b40.f.preferences_cardview))) != null) {
                                                i = b40.f.preferences_height_description;
                                                TextView textView4 = (TextView) s9.b.a(view, i);
                                                if (textView4 != null) {
                                                    i = b40.f.preferences_height_title;
                                                    TextView textView5 = (TextView) s9.b.a(view, i);
                                                    if (textView5 != null) {
                                                        i = b40.f.preferences_page_description;
                                                        TextView textView6 = (TextView) s9.b.a(view, i);
                                                        if (textView6 != null) {
                                                            i = b40.f.preferences_page_title;
                                                            TextView textView7 = (TextView) s9.b.a(view, i);
                                                            if (textView7 != null && (groupA = s9.b.a(view, (i = b40.f.selection_group))) != null) {
                                                                i = b40.f.spinner_animation_view;
                                                                LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                                                                if (linearLayout3 != null) {
                                                                    return new s((ConstraintLayout) view, cardViewA3, r6, constraintLayoutA, linearLayout, constraintLayoutA2, button, constraintLayoutA3, viewA, textView, linearLayout2, cardViewA, r16, constraintLayoutA4, vistaRadialLoader, textView2, textView3, cardViewA2, textView4, textView5, textView6, textView7, groupA, linearLayout3);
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
