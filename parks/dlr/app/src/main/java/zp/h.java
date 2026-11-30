package zp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.widget.SnowballHeader;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class h implements z9.a {
    public final b locationLoadingLayout;
    public final c locationServicesDisabledLayout;
    public final d locationTooFarAwayLayout;
    public final ConstraintLayout locationValidatorFragmentContainer;
    public final SnowballHeader locationValidatorHeader;
    public final e preciseLocationDisabledLayout;
    private final ConstraintLayout rootView;

    private h(ConstraintLayout constraintLayout, b bVar, c cVar, d dVar, ConstraintLayout constraintLayout2, SnowballHeader snowballHeader, e eVar) {
        this.rootView = constraintLayout;
        this.locationLoadingLayout = bVar;
        this.locationServicesDisabledLayout = cVar;
        this.locationTooFarAwayLayout = dVar;
        this.locationValidatorFragmentContainer = constraintLayout2;
        this.locationValidatorHeader = snowballHeader;
        this.preciseLocationDisabledLayout = eVar;
    }

    public static h a(View view) {
        View viewA;
        int i = com.disney.wdpro.fnb.commons.f.location_loading_layout;
        View viewA2 = z9.b.a(view, i);
        if (viewA2 != null) {
            b bVarA = b.a(viewA2);
            i = com.disney.wdpro.fnb.commons.f.location_services_disabled_layout;
            View viewA3 = z9.b.a(view, i);
            if (viewA3 != null) {
                c cVarA = c.a(viewA3);
                i = com.disney.wdpro.fnb.commons.f.location_too_far_away_layout;
                View viewA4 = z9.b.a(view, i);
                if (viewA4 != null) {
                    d dVarA = d.a(viewA4);
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = com.disney.wdpro.fnb.commons.f.location_validator_header;
                    SnowballHeader snowballHeaderA = z9.b.a(view, i);
                    if (snowballHeaderA != null && (viewA = z9.b.a(view, (i = com.disney.wdpro.fnb.commons.f.precise_location_disabled_layout))) != null) {
                        return new h(constraintLayout, bVarA, cVarA, dVarA, constraintLayout, snowballHeaderA, e.a(viewA));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static h c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static h d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.fnb.commons.g.fragment_location_validator, viewGroup, false);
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
