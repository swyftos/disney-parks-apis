package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.widget.LoadingSpinner;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ActivitySelfEncodeBinding implements a {
    public final ActivitySelfEncodeErrorBinding includeSeError;
    public final ActivitySelfEncodeSuccessBinding includeSeOk;
    public final ActivitySelfEncodeStartBinding includeSeStart;
    public final LoadingSpinner loader;
    public final Group loaderGroup;
    public final AppCompatTextView loaderTitle;
    private final CoordinatorLayout rootView;
    public final LinearLayout seButtonGroup;
    public final Button sePrimaryBtn;
    public final Button seSecondaryBtn;
    public final SnowballHeader seToolbar;
    public final AppBarLayout toolbarContainer;

    private ActivitySelfEncodeBinding(CoordinatorLayout coordinatorLayout, ActivitySelfEncodeErrorBinding activitySelfEncodeErrorBinding, ActivitySelfEncodeSuccessBinding activitySelfEncodeSuccessBinding, ActivitySelfEncodeStartBinding activitySelfEncodeStartBinding, LoadingSpinner loadingSpinner, Group group, AppCompatTextView appCompatTextView, LinearLayout linearLayout, Button button, Button button2, SnowballHeader snowballHeader, AppBarLayout appBarLayout) {
        this.rootView = coordinatorLayout;
        this.includeSeError = activitySelfEncodeErrorBinding;
        this.includeSeOk = activitySelfEncodeSuccessBinding;
        this.includeSeStart = activitySelfEncodeStartBinding;
        this.loader = loadingSpinner;
        this.loaderGroup = group;
        this.loaderTitle = appCompatTextView;
        this.seButtonGroup = linearLayout;
        this.sePrimaryBtn = button;
        this.seSecondaryBtn = button2;
        this.seToolbar = snowballHeader;
        this.toolbarContainer = appBarLayout;
    }

    public static ActivitySelfEncodeBinding bind(View view) {
        Group groupA;
        AppCompatTextView appCompatTextViewA;
        SnowballHeader snowballHeaderA;
        AppBarLayout appBarLayoutA;
        int i = R.id.include_se_error;
        View viewA = b.a(view, i);
        if (viewA != null) {
            ActivitySelfEncodeErrorBinding activitySelfEncodeErrorBindingBind = ActivitySelfEncodeErrorBinding.bind(viewA);
            i = R.id.include_se_ok;
            View viewA2 = b.a(view, i);
            if (viewA2 != null) {
                ActivitySelfEncodeSuccessBinding activitySelfEncodeSuccessBindingBind = ActivitySelfEncodeSuccessBinding.bind(viewA2);
                i = R.id.include_se_start;
                View viewA3 = b.a(view, i);
                if (viewA3 != null) {
                    ActivitySelfEncodeStartBinding activitySelfEncodeStartBindingBind = ActivitySelfEncodeStartBinding.bind(viewA3);
                    i = R.id.loader;
                    LoadingSpinner loadingSpinnerA = b.a(view, i);
                    if (loadingSpinnerA != null && (groupA = b.a(view, (i = R.id.loader_group))) != null && (appCompatTextViewA = b.a(view, (i = R.id.loader_title))) != null) {
                        i = R.id.se_button_group;
                        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                        if (linearLayout != null) {
                            i = R.id.se_primary_btn;
                            Button button = (Button) b.a(view, i);
                            if (button != null) {
                                i = R.id.se_secondary_btn;
                                Button button2 = (Button) b.a(view, i);
                                if (button2 != null && (snowballHeaderA = b.a(view, (i = R.id.se_toolbar))) != null && (appBarLayoutA = b.a(view, (i = R.id.toolbar_container))) != null) {
                                    return new ActivitySelfEncodeBinding((CoordinatorLayout) view, activitySelfEncodeErrorBindingBind, activitySelfEncodeSuccessBindingBind, activitySelfEncodeStartBindingBind, loadingSpinnerA, groupA, appCompatTextViewA, linearLayout, button, button2, snowballHeaderA, appBarLayoutA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivitySelfEncodeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySelfEncodeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_self_encode, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
