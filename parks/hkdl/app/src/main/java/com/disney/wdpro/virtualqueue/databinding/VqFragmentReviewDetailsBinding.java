package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqFragmentReviewDetailsBinding implements a {
    public final Button continueButton;
    public final FrameLayout continueContainer;
    public final RecyclerView groupList;
    public final FrameLayout groupParent;
    public final TextView heightRestrictions;
    public final LinearLayout howToEnter;
    public final TextView howToEnterDetail;
    public final TextView howToEnterTitle;
    public final RecyclerView ineligibleGroupList;
    public final FrameLayout ineligibleGroupParent;
    public final Button ineligibleHeaderCTAButton;
    public final LinearLayout ineligibleHeaderGroup;
    public final TextView ineligibleHeaderText;
    public final LinearLayout launchingContainer;
    public final VistaRadialLoader launchingLoader;
    public final TextView launchingMessage;
    public final VistaRadialLoader loader;
    public final FrameLayout loaderOverlay;
    public final TextView locatedAtTextView;
    public final LinearLayout partyGroup;
    public final Button partyHeaderCTAButton;
    public final PtrDisneyContainer pullToRefreshContainer;
    public final LinearLayout queueNameContainer;
    public final TextView queueParkTextView;
    public final TextView queueSubParkTextView;
    public final TextView queueTitle;
    public final Button refreshButton;
    public final TextView refreshMessage;
    public final ConstraintLayout reviewContainer;
    public final LinearLayout reviewDetailsScrollContainer;
    public final NestedScrollView reviewDetailsScrollview;
    private final ConstraintLayout rootView;
    public final LinearLayout subParkContainer;
    public final View underHowToEnterLine;
    public final View underYourPartyLine;
    public final ConstraintLayout updateScreenContainer;
    public final TextView updateScreenWarningIcon;
    public final TextView updateScreenWarningText;
    public final TextView updateScreenWarningTitle;
    public final TextView validOnText;
    public final TextView virtualQueueTitle;
    public final TextView yourPartyAlertIcon;
    public final TextView yourPartyAlertText;
    public final TextView yourPartyCountText;
    public final TextView yourPartyHeaderText;
    public final ConstraintLayout yourPartyWarningContainer;

    private VqFragmentReviewDetailsBinding(ConstraintLayout constraintLayout, Button button, FrameLayout frameLayout, RecyclerView recyclerView, FrameLayout frameLayout2, TextView textView, LinearLayout linearLayout, TextView textView2, TextView textView3, RecyclerView recyclerView2, FrameLayout frameLayout3, Button button2, LinearLayout linearLayout2, TextView textView4, LinearLayout linearLayout3, VistaRadialLoader vistaRadialLoader, TextView textView5, VistaRadialLoader vistaRadialLoader2, FrameLayout frameLayout4, TextView textView6, LinearLayout linearLayout4, Button button3, PtrDisneyContainer ptrDisneyContainer, LinearLayout linearLayout5, TextView textView7, TextView textView8, TextView textView9, Button button4, TextView textView10, ConstraintLayout constraintLayout2, LinearLayout linearLayout6, NestedScrollView nestedScrollView, LinearLayout linearLayout7, View view, View view2, ConstraintLayout constraintLayout3, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, ConstraintLayout constraintLayout4) {
        this.rootView = constraintLayout;
        this.continueButton = button;
        this.continueContainer = frameLayout;
        this.groupList = recyclerView;
        this.groupParent = frameLayout2;
        this.heightRestrictions = textView;
        this.howToEnter = linearLayout;
        this.howToEnterDetail = textView2;
        this.howToEnterTitle = textView3;
        this.ineligibleGroupList = recyclerView2;
        this.ineligibleGroupParent = frameLayout3;
        this.ineligibleHeaderCTAButton = button2;
        this.ineligibleHeaderGroup = linearLayout2;
        this.ineligibleHeaderText = textView4;
        this.launchingContainer = linearLayout3;
        this.launchingLoader = vistaRadialLoader;
        this.launchingMessage = textView5;
        this.loader = vistaRadialLoader2;
        this.loaderOverlay = frameLayout4;
        this.locatedAtTextView = textView6;
        this.partyGroup = linearLayout4;
        this.partyHeaderCTAButton = button3;
        this.pullToRefreshContainer = ptrDisneyContainer;
        this.queueNameContainer = linearLayout5;
        this.queueParkTextView = textView7;
        this.queueSubParkTextView = textView8;
        this.queueTitle = textView9;
        this.refreshButton = button4;
        this.refreshMessage = textView10;
        this.reviewContainer = constraintLayout2;
        this.reviewDetailsScrollContainer = linearLayout6;
        this.reviewDetailsScrollview = nestedScrollView;
        this.subParkContainer = linearLayout7;
        this.underHowToEnterLine = view;
        this.underYourPartyLine = view2;
        this.updateScreenContainer = constraintLayout3;
        this.updateScreenWarningIcon = textView11;
        this.updateScreenWarningText = textView12;
        this.updateScreenWarningTitle = textView13;
        this.validOnText = textView14;
        this.virtualQueueTitle = textView15;
        this.yourPartyAlertIcon = textView16;
        this.yourPartyAlertText = textView17;
        this.yourPartyCountText = textView18;
        this.yourPartyHeaderText = textView19;
        this.yourPartyWarningContainer = constraintLayout4;
    }

    public static VqFragmentReviewDetailsBinding bind(View view) {
        RecyclerView recyclerViewA;
        RecyclerView recyclerViewA2;
        NestedScrollView nestedScrollViewA;
        View viewA;
        View viewA2;
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        int i = R.id.continueButton;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.continueContainer;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (recyclerViewA = b.a(view, (i = R.id.groupList))) != null) {
                i = R.id.groupParent;
                FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                if (frameLayout2 != null) {
                    i = R.id.heightRestrictions;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.howToEnter;
                        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                        if (linearLayout != null) {
                            i = R.id.howToEnterDetail;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.howToEnterTitle;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null && (recyclerViewA2 = b.a(view, (i = R.id.ineligibleGroupList))) != null) {
                                    i = R.id.ineligibleGroupParent;
                                    FrameLayout frameLayout3 = (FrameLayout) b.a(view, i);
                                    if (frameLayout3 != null) {
                                        i = R.id.ineligibleHeaderCTAButton;
                                        Button button2 = (Button) b.a(view, i);
                                        if (button2 != null) {
                                            i = R.id.ineligibleHeaderGroup;
                                            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.ineligibleHeaderText;
                                                TextView textView4 = (TextView) b.a(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.launchingContainer;
                                                    LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                                    if (linearLayout3 != null) {
                                                        i = R.id.launchingLoader;
                                                        VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) b.a(view, i);
                                                        if (vistaRadialLoader != null) {
                                                            i = R.id.launchingMessage;
                                                            TextView textView5 = (TextView) b.a(view, i);
                                                            if (textView5 != null) {
                                                                i = R.id.loader;
                                                                VistaRadialLoader vistaRadialLoader2 = (VistaRadialLoader) b.a(view, i);
                                                                if (vistaRadialLoader2 != null) {
                                                                    i = R.id.loaderOverlay;
                                                                    FrameLayout frameLayout4 = (FrameLayout) b.a(view, i);
                                                                    if (frameLayout4 != null) {
                                                                        i = R.id.locatedAtTextView;
                                                                        TextView textView6 = (TextView) b.a(view, i);
                                                                        if (textView6 != null) {
                                                                            i = R.id.partyGroup;
                                                                            LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                                                                            if (linearLayout4 != null) {
                                                                                i = R.id.partyHeaderCTAButton;
                                                                                Button button3 = (Button) b.a(view, i);
                                                                                if (button3 != null) {
                                                                                    i = R.id.pullToRefreshContainer;
                                                                                    PtrDisneyContainer ptrDisneyContainer = (PtrDisneyContainer) b.a(view, i);
                                                                                    if (ptrDisneyContainer != null) {
                                                                                        i = R.id.queueNameContainer;
                                                                                        LinearLayout linearLayout5 = (LinearLayout) b.a(view, i);
                                                                                        if (linearLayout5 != null) {
                                                                                            i = R.id.queueParkTextView;
                                                                                            TextView textView7 = (TextView) b.a(view, i);
                                                                                            if (textView7 != null) {
                                                                                                i = R.id.queueSubParkTextView;
                                                                                                TextView textView8 = (TextView) b.a(view, i);
                                                                                                if (textView8 != null) {
                                                                                                    i = R.id.queueTitle;
                                                                                                    TextView textView9 = (TextView) b.a(view, i);
                                                                                                    if (textView9 != null) {
                                                                                                        i = R.id.refreshButton;
                                                                                                        Button button4 = (Button) b.a(view, i);
                                                                                                        if (button4 != null) {
                                                                                                            i = R.id.refreshMessage;
                                                                                                            TextView textView10 = (TextView) b.a(view, i);
                                                                                                            if (textView10 != null) {
                                                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                                                                                i = R.id.reviewDetailsScrollContainer;
                                                                                                                LinearLayout linearLayout6 = (LinearLayout) b.a(view, i);
                                                                                                                if (linearLayout6 != null && (nestedScrollViewA = b.a(view, (i = R.id.reviewDetailsScrollview))) != null) {
                                                                                                                    i = R.id.subParkContainer;
                                                                                                                    LinearLayout linearLayout7 = (LinearLayout) b.a(view, i);
                                                                                                                    if (linearLayout7 != null && (viewA = b.a(view, (i = R.id.underHowToEnterLine))) != null && (viewA2 = b.a(view, (i = R.id.underYourPartyLine))) != null && (constraintLayoutA = b.a(view, (i = R.id.updateScreenContainer))) != null) {
                                                                                                                        i = R.id.updateScreenWarningIcon;
                                                                                                                        TextView textView11 = (TextView) b.a(view, i);
                                                                                                                        if (textView11 != null) {
                                                                                                                            i = R.id.updateScreenWarningText;
                                                                                                                            TextView textView12 = (TextView) b.a(view, i);
                                                                                                                            if (textView12 != null) {
                                                                                                                                i = R.id.updateScreenWarningTitle;
                                                                                                                                TextView textView13 = (TextView) b.a(view, i);
                                                                                                                                if (textView13 != null) {
                                                                                                                                    i = R.id.validOnText;
                                                                                                                                    TextView textView14 = (TextView) b.a(view, i);
                                                                                                                                    if (textView14 != null) {
                                                                                                                                        i = R.id.virtualQueueTitle;
                                                                                                                                        TextView textView15 = (TextView) b.a(view, i);
                                                                                                                                        if (textView15 != null) {
                                                                                                                                            i = R.id.yourPartyAlertIcon;
                                                                                                                                            TextView textView16 = (TextView) b.a(view, i);
                                                                                                                                            if (textView16 != null) {
                                                                                                                                                i = R.id.yourPartyAlertText;
                                                                                                                                                TextView textView17 = (TextView) b.a(view, i);
                                                                                                                                                if (textView17 != null) {
                                                                                                                                                    i = R.id.yourPartyCountText;
                                                                                                                                                    TextView textView18 = (TextView) b.a(view, i);
                                                                                                                                                    if (textView18 != null) {
                                                                                                                                                        i = R.id.yourPartyHeaderText;
                                                                                                                                                        TextView textView19 = (TextView) b.a(view, i);
                                                                                                                                                        if (textView19 != null && (constraintLayoutA2 = b.a(view, (i = R.id.yourPartyWarningContainer))) != null) {
                                                                                                                                                            return new VqFragmentReviewDetailsBinding(constraintLayout, button, frameLayout, recyclerViewA, frameLayout2, textView, linearLayout, textView2, textView3, recyclerViewA2, frameLayout3, button2, linearLayout2, textView4, linearLayout3, vistaRadialLoader, textView5, vistaRadialLoader2, frameLayout4, textView6, linearLayout4, button3, ptrDisneyContainer, linearLayout5, textView7, textView8, textView9, button4, textView10, constraintLayout, linearLayout6, nestedScrollViewA, linearLayout7, viewA, viewA2, constraintLayoutA, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, constraintLayoutA2);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqFragmentReviewDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqFragmentReviewDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_fragment_review_details, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
