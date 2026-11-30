package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.search.MapSearchLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentFinderBinding implements ViewBinding {
    public final CoordinatorLayout bottomSheetContainer;
    public final TextView exitTitle;
    public final CoordinatorLayout filterBottomSheetContainer;
    public final FrameLayout filterContainer;
    public final FrameLayout finderContent;
    public final FrameLayout listContainer;
    public final LottieAnimationView listUpliftLottieView;
    public final MapSearchLayout mapSearchLayout;
    public final RelativeLayout menuBar;
    private final RelativeLayout rootView;
    public final AppCompatImageView searchBarBackIv;
    public final TextView searchBarCancelTv;
    public final LinearLayoutCompat searchBarLL;
    public final TextView searchBarTextTv;
    public final ImageView searchIcon;
    public final ViewStub staticMapStub;
    public final LinearLayout viewMapButtons;

    private FragmentFinderBinding(RelativeLayout relativeLayout, CoordinatorLayout coordinatorLayout, TextView textView, CoordinatorLayout coordinatorLayout2, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, LottieAnimationView lottieAnimationView, MapSearchLayout mapSearchLayout, RelativeLayout relativeLayout2, AppCompatImageView appCompatImageView, TextView textView2, LinearLayoutCompat linearLayoutCompat, TextView textView3, ImageView imageView, ViewStub viewStub, LinearLayout linearLayout) {
        this.rootView = relativeLayout;
        this.bottomSheetContainer = coordinatorLayout;
        this.exitTitle = textView;
        this.filterBottomSheetContainer = coordinatorLayout2;
        this.filterContainer = frameLayout;
        this.finderContent = frameLayout2;
        this.listContainer = frameLayout3;
        this.listUpliftLottieView = lottieAnimationView;
        this.mapSearchLayout = mapSearchLayout;
        this.menuBar = relativeLayout2;
        this.searchBarBackIv = appCompatImageView;
        this.searchBarCancelTv = textView2;
        this.searchBarLL = linearLayoutCompat;
        this.searchBarTextTv = textView3;
        this.searchIcon = imageView;
        this.staticMapStub = viewStub;
        this.viewMapButtons = linearLayout;
    }

    public static FragmentFinderBinding bind(View view) {
        int i = R.id.bottomSheetContainer;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ViewBindings.findChildViewById(view, i);
        if (coordinatorLayout != null) {
            i = R.id.exitTitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.filterBottomSheetContainer;
                CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) ViewBindings.findChildViewById(view, i);
                if (coordinatorLayout2 != null) {
                    i = R.id.filterContainer;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.finderContent;
                        FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout2 != null) {
                            i = R.id.listContainer;
                            FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout3 != null) {
                                i = R.id.listUpliftLottieView;
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                if (lottieAnimationView != null) {
                                    i = R.id.mapSearchLayout;
                                    MapSearchLayout mapSearchLayout = (MapSearchLayout) ViewBindings.findChildViewById(view, i);
                                    if (mapSearchLayout != null) {
                                        i = R.id.menuBar;
                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                        if (relativeLayout != null) {
                                            i = R.id.searchBarBackIv;
                                            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                            if (appCompatImageView != null) {
                                                i = R.id.searchBarCancelTv;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView2 != null) {
                                                    i = R.id.searchBarLL;
                                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayoutCompat != null) {
                                                        i = R.id.searchBarTextTv;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView3 != null) {
                                                            i = R.id.searchIcon;
                                                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView != null) {
                                                                i = R.id.staticMapStub;
                                                                ViewStub viewStub = (ViewStub) ViewBindings.findChildViewById(view, i);
                                                                if (viewStub != null) {
                                                                    i = R.id.viewMapButtons;
                                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (linearLayout != null) {
                                                                        return new FragmentFinderBinding((RelativeLayout) view, coordinatorLayout, textView, coordinatorLayout2, frameLayout, frameLayout2, frameLayout3, lottieAnimationView, mapSearchLayout, relativeLayout, appCompatImageView, textView2, linearLayoutCompat, textView3, imageView, viewStub, linearLayout);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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

    public static FragmentFinderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFinderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_finder, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
