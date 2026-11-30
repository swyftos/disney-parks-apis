package dv;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.widget.SnowballHeader;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements s9.a {
    public final a locationLoadingLayout;
    public final b locationServicesDisabledLayout;
    public final c locationTooFarAwayLayout;
    public final ConstraintLayout locationValidatorFragmentContainer;
    public final SnowballHeader locationValidatorHeader;
    public final d preciseLocationDisabledLayout;
    private final ConstraintLayout rootView;

    private f(ConstraintLayout constraintLayout, a aVar, b bVar, c cVar, ConstraintLayout constraintLayout2, SnowballHeader snowballHeader, d dVar) {
        this.rootView = constraintLayout;
        this.locationLoadingLayout = aVar;
        this.locationServicesDisabledLayout = bVar;
        this.locationTooFarAwayLayout = cVar;
        this.locationValidatorFragmentContainer = constraintLayout2;
        this.locationValidatorHeader = snowballHeader;
        this.preciseLocationDisabledLayout = dVar;
    }

    public static f a(View view) {
        View viewA;
        int i = pu.d.location_loading_layout;
        View viewA2 = s9.b.a(view, i);
        if (viewA2 != null) {
            a aVarA = a.a(viewA2);
            i = pu.d.location_services_disabled_layout;
            View viewA3 = s9.b.a(view, i);
            if (viewA3 != null) {
                b bVarA = b.a(viewA3);
                i = pu.d.location_too_far_away_layout;
                View viewA4 = s9.b.a(view, i);
                if (viewA4 != null) {
                    c cVarA = c.a(viewA4);
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = pu.d.location_validator_header;
                    SnowballHeader snowballHeaderA = s9.b.a(view, i);
                    if (snowballHeaderA != null && (viewA = s9.b.a(view, (i = pu.d.precise_location_disabled_layout))) != null) {
                        return new f(constraintLayout, aVarA, bVarA, cVarA, constraintLayout, snowballHeaderA, d.a(viewA));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static f c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static f d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(pu.e.fragment_location_validator, viewGroup, false);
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
