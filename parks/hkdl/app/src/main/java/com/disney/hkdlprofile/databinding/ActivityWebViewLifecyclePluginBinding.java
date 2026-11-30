package com.disney.hkdlprofile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Spinner;
import androidx.appcompat.widget.Toolbar;
import com.disney.hkdlprofile.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ActivityWebViewLifecyclePluginBinding implements a {
    public final LinearLayout mainView;
    public final Toolbar myToolbar;
    private final LinearLayout rootView;
    public final Spinner spinnerEntryPointID;
    public final FrameLayout webViewLifeCycleExample;

    private ActivityWebViewLifecyclePluginBinding(LinearLayout linearLayout, LinearLayout linearLayout2, Toolbar toolbar, Spinner spinner, FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.mainView = linearLayout2;
        this.myToolbar = toolbar;
        this.spinnerEntryPointID = spinner;
        this.webViewLifeCycleExample = frameLayout;
    }

    public static ActivityWebViewLifecyclePluginBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.my_toolbar;
        Toolbar toolbarA = b.a(view, i);
        if (toolbarA != null) {
            i = R.id.spinnerEntryPointID;
            Spinner spinner = (Spinner) b.a(view, i);
            if (spinner != null) {
                i = R.id.web_view_life_cycle_example;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null) {
                    return new ActivityWebViewLifecyclePluginBinding(linearLayout, linearLayout, toolbarA, spinner, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityWebViewLifecyclePluginBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityWebViewLifecyclePluginBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_web_view_lifecycle_plugin, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
