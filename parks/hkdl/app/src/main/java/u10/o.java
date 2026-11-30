package u10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.disney.wdpro.support.widget.SnowballHeader;
import w00.k6;
import w00.m6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class o implements s9.a {
    public final SwitchCompat googleMapPermissionToggle;
    public final TextView googleMapPermissionToggleLabel;
    public final Guideline guideline;
    private final ConstraintLayout rootView;
    public final SnowballHeader toolbar;
    public final TextView txtGoogleMapPermissionDescription;

    private o(ConstraintLayout constraintLayout, SwitchCompat switchCompat, TextView textView, Guideline guideline, SnowballHeader snowballHeader, TextView textView2) {
        this.rootView = constraintLayout;
        this.googleMapPermissionToggle = switchCompat;
        this.googleMapPermissionToggleLabel = textView;
        this.guideline = guideline;
        this.toolbar = snowballHeader;
        this.txtGoogleMapPermissionDescription = textView2;
    }

    public static o a(View view) {
        Guideline guidelineA;
        SnowballHeader snowballHeaderA;
        int i = k6.googleMapPermissionToggle;
        SwitchCompat switchCompatA = s9.b.a(view, i);
        if (switchCompatA != null) {
            i = k6.googleMapPermissionToggleLabel;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null && (guidelineA = s9.b.a(view, (i = k6.guideline))) != null && (snowballHeaderA = s9.b.a(view, (i = k6.toolbar))) != null) {
                i = k6.txtGoogleMapPermissionDescription;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    return new o((ConstraintLayout) view, switchCompatA, textView, guidelineA, snowballHeaderA, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static o c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(m6.fragment_map_permission, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
