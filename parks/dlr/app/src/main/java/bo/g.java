package bo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;

/* JADX INFO: loaded from: classes35.dex */
public final class g implements z9.a {
    public final View dividerDate;
    public final View dividerTitle;
    public final TextView fastPassAvailabilityDateFormated;
    public final TextView fastPassAvailabilityTitle;
    public final d listContainer;
    private final ConstraintLayout rootView;

    private g(ConstraintLayout constraintLayout, View view, View view2, TextView textView, TextView textView2, d dVar) {
        this.rootView = constraintLayout;
        this.dividerDate = view;
        this.dividerTitle = view2;
        this.fastPassAvailabilityDateFormated = textView;
        this.fastPassAvailabilityTitle = textView2;
        this.listContainer = dVar;
    }

    public static g a(View view) {
        View viewA;
        View viewA2;
        int i = j2.dividerDate;
        View viewA3 = z9.b.a(view, i);
        if (viewA3 != null && (viewA = z9.b.a(view, (i = j2.dividerTitle))) != null) {
            i = j2.fastPassAvailabilityDateFormated;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                i = j2.fastPassAvailabilityTitle;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null && (viewA2 = z9.b.a(view, (i = j2.listContainer))) != null) {
                    return new g((ConstraintLayout) view, viewA3, viewA, textView, textView2, d.a(viewA2));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static g c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(l2.fragment_fast_pass_availability, viewGroup, false);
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
