package com.disney.wdpro.hybrid_framework.ui.fragment;

import android.os.Bundle;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.hybrid_framework.ui.MultiTermsAndConditionsAdapter;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.ListTagHandler;
import com.google.android.material.R$id;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class TermsAndConditionsFragment extends BottomSheetDialogFragment {
    private static final String KEY_ARG_EXTRA_BUTTON = "key_arg_extra_button";
    private static final String KEY_ARG_EXTRA_MULTI_T_AND_C = "key_arg_extra_multi_t_and_c";
    private static final String KEY_ARG_EXTRA_TERMS_ACCEPTED = "key_arg_extra_terms_accepted";
    private static final String KEY_ARG_EXTRA_TERMS_CONTENTS = "key_arg_extra_terms_contents";
    private static final String KEY_ARG_EXTRA_TERMS_TITLE = "key_arg_extra_terms_title";
    private Button acceptTermsButton;
    private TermsAndConditionsFragmentAction actions;
    private BottomSheetBehavior behavior;
    private boolean hasReachedBottom;
    private boolean isShoppingCart;
    private ArrayList<Map<String, String>> multiTandCList;
    private RecyclerView multiTermsAndConditionsView;
    private TextView termsAndConditionsText;
    private ScrollView termsAndConditionsView;
    private String termsContents;
    private String termsTitle;
    private TextView titleText;
    private boolean hasTermsAndConditionsBeenAccepted = false;
    private BottomSheetBehavior.BottomSheetCallback mBottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.TermsAndConditionsFragment.1
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(View view, int i) {
            if (i == 1) {
                TermsAndConditionsFragment.this.behavior.setState(3);
            }
        }
    };
    private final View.OnTouchListener reachBottomListener = new View.OnTouchListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.TermsAndConditionsFragment.2
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TermsAndConditionsFragment.this.termsAndConditionsView.requestDisallowInterceptTouchEvent(TermsAndConditionsFragment.this.termsAndConditionsView.canScrollVertically(-1));
            TermsAndConditionsFragment.this.evaluateHasReachedBottomOfScreen();
            if (!TermsAndConditionsFragment.this.hasReachedBottom) {
                return false;
            }
            TermsAndConditionsFragment.this.acceptTermsButton.setBackgroundResource(R.drawable.shdr_mulan_btn_enabled);
            return false;
        }
    };

    /* JADX INFO: renamed from: $r8$lambda$Ni-oOcTIUneru6sDMmrDKkwZHMQ, reason: not valid java name */
    public static /* synthetic */ void m2312$r8$lambda$NioOcTIUneru6sDMmrDKkwZHMQ(TermsAndConditionsFragment termsAndConditionsFragment, View view) {
        termsAndConditionsFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        termsAndConditionsFragment.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private void displayMultiTermsContents() {
        this.termsAndConditionsText.setVisibility(8);
        this.titleText.setTextSize(0, getResources().getDimension(R.dimen.font_size_20));
        this.multiTermsAndConditionsView.setVisibility(0);
        this.multiTermsAndConditionsView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.multiTermsAndConditionsView.setAdapter(new MultiTermsAndConditionsAdapter(this.multiTandCList));
    }

    private void displayTermsContents() {
        this.titleText.setText(this.termsTitle);
        if (this.isShoppingCart && !this.multiTandCList.isEmpty()) {
            displayMultiTermsContents();
            return;
        }
        this.termsAndConditionsText.setMovementMethod(LinkMovementMethod.getInstance());
        Spanned spannedFromHtml = Html.fromHtml(this.termsContents, null, new ListTagHandler());
        this.termsAndConditionsText.setText(new SpannableStringBuilder(spannedFromHtml));
        this.termsAndConditionsText.setText(spannedFromHtml);
        this.multiTermsAndConditionsView.setNestedScrollingEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void evaluateHasReachedBottomOfScreen() {
        if (this.hasReachedBottom) {
            return;
        }
        this.hasReachedBottom = this.termsAndConditionsView.getChildAt(0).getHeight() - this.termsAndConditionsView.getHeight() == this.termsAndConditionsView.getScrollY();
    }

    public static TermsAndConditionsFragment newInstance(boolean z, String str, String str2, ArrayList<Map<String, String>> arrayList) {
        TermsAndConditionsFragment termsAndConditionsFragment = new TermsAndConditionsFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(KEY_ARG_EXTRA_TERMS_ACCEPTED, z);
        bundle.putString(KEY_ARG_EXTRA_TERMS_TITLE, str);
        bundle.putString(KEY_ARG_EXTRA_TERMS_CONTENTS, str2);
        bundle.putSerializable(KEY_ARG_EXTRA_MULTI_T_AND_C, arrayList);
        termsAndConditionsFragment.setArguments(bundle);
        return termsAndConditionsFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        ArrayList<Map<String, String>> arrayList;
        super.onActivityCreated(bundle);
        if (getTargetFragment() != null) {
            this.actions = (TermsAndConditionsFragmentAction) getTargetFragment();
        }
        if (TextUtils.isEmpty(this.termsContents) && ((arrayList = this.multiTandCList) == null || arrayList.isEmpty())) {
            return;
        }
        displayTermsContents();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        boolean z = false;
        if (bundle != null) {
            this.hasTermsAndConditionsBeenAccepted = bundle.getBoolean(KEY_ARG_EXTRA_TERMS_ACCEPTED, false);
            this.termsTitle = bundle.getString(KEY_ARG_EXTRA_TERMS_TITLE, "");
            this.termsContents = bundle.getString(KEY_ARG_EXTRA_TERMS_CONTENTS, "");
            this.multiTandCList = (ArrayList) bundle.getSerializable(KEY_ARG_EXTRA_MULTI_T_AND_C);
        } else if (arguments != null) {
            this.hasTermsAndConditionsBeenAccepted = arguments.getBoolean(KEY_ARG_EXTRA_TERMS_ACCEPTED, false);
            this.termsTitle = arguments.getString(KEY_ARG_EXTRA_TERMS_TITLE, "");
            this.termsContents = arguments.getString(KEY_ARG_EXTRA_TERMS_CONTENTS, "");
            this.multiTandCList = (ArrayList) arguments.getSerializable(KEY_ARG_EXTRA_MULTI_T_AND_C);
        }
        ArrayList<Map<String, String>> arrayList = this.multiTandCList;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = true;
        }
        this.isShoppingCart = z;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.hybrid_framework.R.layout.fragment_terms_and_conditions, (ViewGroup) null);
        ScrollView scrollView = (ScrollView) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.scroll_view_accept_terms_and_condition);
        this.termsAndConditionsView = scrollView;
        if (!this.isShoppingCart) {
            scrollView.setOnTouchListener(this.reachBottomListener);
        }
        this.titleText = (TextView) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.text_terms_and_condition_title);
        this.termsAndConditionsText = (TextView) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.text_terms_and_condition);
        this.acceptTermsButton = (Button) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.btn_accept_terms_and_condition);
        ((LinearLayout) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.img_pulldown_button)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.TermsAndConditionsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TermsAndConditionsFragment.m2312$r8$lambda$NioOcTIUneru6sDMmrDKkwZHMQ(this.f$0, view);
            }
        });
        this.multiTermsAndConditionsView = (RecyclerView) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.multiTermsAndConditions);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(KEY_ARG_EXTRA_TERMS_ACCEPTED, this.hasTermsAndConditionsBeenAccepted);
        bundle.putString(KEY_ARG_EXTRA_TERMS_TITLE, this.termsTitle);
        bundle.putString(KEY_ARG_EXTRA_TERMS_CONTENTS, this.termsContents);
        bundle.putSerializable(KEY_ARG_EXTRA_MULTI_T_AND_C, this.multiTandCList);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        if (getDialog() != null) {
            getDialog().getWindow().setWindowAnimations(R.style.banner_animation);
            ((View) getView().getParent()).setBackgroundColor(0);
            if (this.behavior == null) {
                this.behavior = BottomSheetBehavior.from(((BottomSheetDialog) getDialog()).getDelegate().findViewById(R$id.design_bottom_sheet));
            }
            this.behavior.setSkipCollapsed(true);
            this.behavior.setState(3);
            this.behavior.setBottomSheetCallback(this.mBottomSheetCallback);
        }
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        if (isAdded() || isVisible()) {
            return;
        }
        if (getActivity() == null || !getActivity().isFinishing()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this, str);
            fragmentTransactionBeginTransaction.commit();
        }
    }
}
