package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class FragmentFacilityListBinding implements a {
    public final RecyclerView facilitiesList;
    public final VistaRadialLoader fragmentLoader;
    public final Guideline guideline;
    private final FrameLayout rootView;
    public final ConstraintLayout viewNoResults;
    public final ImageView viewNoResultsImage;
    public final GlueTextView viewNoResultsTitle;

    private FragmentFacilityListBinding(FrameLayout frameLayout, RecyclerView recyclerView, VistaRadialLoader vistaRadialLoader, Guideline guideline, ConstraintLayout constraintLayout, ImageView imageView, GlueTextView glueTextView) {
        this.rootView = frameLayout;
        this.facilitiesList = recyclerView;
        this.fragmentLoader = vistaRadialLoader;
        this.guideline = guideline;
        this.viewNoResults = constraintLayout;
        this.viewNoResultsImage = imageView;
        this.viewNoResultsTitle = glueTextView;
    }

    public static FragmentFacilityListBinding bind(View view) {
        VistaRadialLoader vistaRadialLoaderA;
        Guideline guidelineA;
        ConstraintLayout constraintLayoutA;
        GlueTextView glueTextViewA;
        int i = R.id.facilities_list;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null && (vistaRadialLoaderA = b.a(view, (i = R.id.fragment_loader))) != null && (guidelineA = b.a(view, (i = R.id.guideline))) != null && (constraintLayoutA = b.a(view, (i = R.id.view_no_results))) != null) {
            i = R.id.view_no_results_image;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null && (glueTextViewA = b.a(view, (i = R.id.view_no_results_title))) != null) {
                return new FragmentFacilityListBinding((FrameLayout) view, recyclerViewA, vistaRadialLoaderA, guidelineA, constraintLayoutA, imageView, glueTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentFacilityListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFacilityListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_facility_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
