package b50;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class y implements s9.a {
    public final ConstraintLayout confirmContainer;
    public final TextView confirmTitleTextView;
    public final RecyclerView expeditedAccessContent;
    public final RecyclerView geniePlusFeaturesContent;
    public final View hr;
    public final LottieAnimationView loaderAnimationView;
    public final TextView loaderText;
    public final LinearLayout lyContainer;
    public final RecyclerView partyContainer;
    public final ConstraintLayout pickDateContainer;
    public final TextView popupDialogActivitySubtitle;
    public final TextView popupDialogActivityTitle;
    public final LinearLayout popupSubmenuContainer;
    private final LinearLayout rootView;
    public final LinearLayout spinnerAnimationView;
    public final RecyclerView submenuContent;
    public final Button submenuPrimaryCta;
    public final TextView submessageContent;

    private y(LinearLayout linearLayout, ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, RecyclerView recyclerView2, View view, LottieAnimationView lottieAnimationView, TextView textView2, LinearLayout linearLayout2, RecyclerView recyclerView3, ConstraintLayout constraintLayout2, TextView textView3, TextView textView4, LinearLayout linearLayout3, LinearLayout linearLayout4, RecyclerView recyclerView4, Button button, TextView textView5) {
        this.rootView = linearLayout;
        this.confirmContainer = constraintLayout;
        this.confirmTitleTextView = textView;
        this.expeditedAccessContent = recyclerView;
        this.geniePlusFeaturesContent = recyclerView2;
        this.hr = view;
        this.loaderAnimationView = lottieAnimationView;
        this.loaderText = textView2;
        this.lyContainer = linearLayout2;
        this.partyContainer = recyclerView3;
        this.pickDateContainer = constraintLayout2;
        this.popupDialogActivitySubtitle = textView3;
        this.popupDialogActivityTitle = textView4;
        this.popupSubmenuContainer = linearLayout3;
        this.spinnerAnimationView = linearLayout4;
        this.submenuContent = recyclerView4;
        this.submenuPrimaryCta = button;
        this.submessageContent = textView5;
    }

    public static y a(View view) {
        RecyclerView recyclerViewA;
        RecyclerView recyclerViewA2;
        View viewA;
        LottieAnimationView lottieAnimationViewA;
        RecyclerView recyclerViewA3;
        ConstraintLayout constraintLayoutA;
        RecyclerView recyclerViewA4;
        int i = b40.f.confirm_container;
        ConstraintLayout constraintLayoutA2 = s9.b.a(view, i);
        if (constraintLayoutA2 != null) {
            i = b40.f.confirm_title_text_view;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null && (recyclerViewA = s9.b.a(view, (i = b40.f.expedited_access_content))) != null && (recyclerViewA2 = s9.b.a(view, (i = b40.f.genie_plus_features_content))) != null && (viewA = s9.b.a(view, (i = b40.f.hr))) != null && (lottieAnimationViewA = s9.b.a(view, (i = b40.f.loader_animation_view))) != null) {
                i = b40.f.loader_text;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    i = b40.f.ly_container;
                    LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                    if (linearLayout != null && (recyclerViewA3 = s9.b.a(view, (i = b40.f.party_container))) != null && (constraintLayoutA = s9.b.a(view, (i = b40.f.pick_date_container))) != null) {
                        i = b40.f.popup_dialog_activity_subtitle;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            i = b40.f.popup_dialog_activity_title;
                            TextView textView4 = (TextView) s9.b.a(view, i);
                            if (textView4 != null) {
                                LinearLayout linearLayout2 = (LinearLayout) view;
                                i = b40.f.spinner_animation_view;
                                LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                                if (linearLayout3 != null && (recyclerViewA4 = s9.b.a(view, (i = b40.f.submenu_content))) != null) {
                                    i = b40.f.submenu_primary_cta;
                                    Button button = (Button) s9.b.a(view, i);
                                    if (button != null) {
                                        i = b40.f.submessage_content;
                                        TextView textView5 = (TextView) s9.b.a(view, i);
                                        if (textView5 != null) {
                                            return new y(linearLayout2, constraintLayoutA2, textView, recyclerViewA, recyclerViewA2, viewA, lottieAnimationViewA, textView2, linearLayout, recyclerViewA3, constraintLayoutA, textView3, textView4, linearLayout2, linearLayout3, recyclerViewA4, button, textView5);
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
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
