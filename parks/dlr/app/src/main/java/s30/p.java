package s30;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.widget.SnowballHeader;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class p implements z9.a {
    public final LinearLayout privacyAndLegalElements;
    public final SnowballHeader privacyAndLegalSnowballHeader;
    private final ConstraintLayout rootView;

    private p(ConstraintLayout constraintLayout, LinearLayout linearLayout, SnowballHeader snowballHeader) {
        this.rootView = constraintLayout;
        this.privacyAndLegalElements = linearLayout;
        this.privacyAndLegalSnowballHeader = snowballHeader;
    }

    public static p a(View view) {
        SnowballHeader snowballHeaderA;
        int i = w6.privacyAndLegalElements;
        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
        if (linearLayout == null || (snowballHeaderA = z9.b.a(view, (i = w6.privacyAndLegalSnowballHeader))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new p((ConstraintLayout) view, linearLayout, snowballHeaderA);
    }

    public static p c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(y6.fragment_privacy_and_legal_view, viewGroup, false);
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
