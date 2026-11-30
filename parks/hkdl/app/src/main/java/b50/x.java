package b50;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class x implements s9.a {
    public final LinearLayout calendarMainBody;
    public final TextView dateNotAvailable;
    public final ConstraintLayout dateParkContent;
    public final ConstraintLayout dateParkSelectorCardview;
    public final ConstraintLayout dateSegment;
    public final ConstraintLayout errorSegment;
    public final View hr;
    public final TextView linkEntitlementsDeepLink;
    public final FrameLayout loadingAnimation;
    public final TextView popupDialogActivityTitle;
    public final LinearLayout popupSubmenuContainer;
    private final LinearLayout rootView;
    public final TextView selectDateDetails;

    private x(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, View view, TextView textView2, FrameLayout frameLayout, TextView textView3, LinearLayout linearLayout3, TextView textView4) {
        this.rootView = linearLayout;
        this.calendarMainBody = linearLayout2;
        this.dateNotAvailable = textView;
        this.dateParkContent = constraintLayout;
        this.dateParkSelectorCardview = constraintLayout2;
        this.dateSegment = constraintLayout3;
        this.errorSegment = constraintLayout4;
        this.hr = view;
        this.linkEntitlementsDeepLink = textView2;
        this.loadingAnimation = frameLayout;
        this.popupDialogActivityTitle = textView3;
        this.popupSubmenuContainer = linearLayout3;
        this.selectDateDetails = textView4;
    }

    public static x a(View view) {
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        ConstraintLayout constraintLayoutA4;
        View viewA;
        int i = b40.f.calendar_main_body;
        LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
        if (linearLayout != null) {
            i = b40.f.date_not_available_;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null && (constraintLayoutA = s9.b.a(view, (i = b40.f.date_park_content))) != null && (constraintLayoutA2 = s9.b.a(view, (i = b40.f.date_park_selector_cardview))) != null && (constraintLayoutA3 = s9.b.a(view, (i = b40.f.dateSegment))) != null && (constraintLayoutA4 = s9.b.a(view, (i = b40.f.errorSegment))) != null && (viewA = s9.b.a(view, (i = b40.f.hr))) != null) {
                i = b40.f.link_entitlements_deep_link;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    i = b40.f.loading_animation;
                    FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
                    if (frameLayout != null) {
                        i = b40.f.popup_dialog_activity_title;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            LinearLayout linearLayout2 = (LinearLayout) view;
                            i = b40.f.selectDateDetails;
                            TextView textView4 = (TextView) s9.b.a(view, i);
                            if (textView4 != null) {
                                return new x(linearLayout2, linearLayout, textView, constraintLayoutA, constraintLayoutA2, constraintLayoutA3, constraintLayoutA4, viewA, textView2, frameLayout, textView3, linearLayout2, textView4);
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
