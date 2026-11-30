package com.disney.wdpro.park.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.park.R;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class LegalDetailViewFragment extends BaseFragment {
    public static final String CONTENT_EXTRA_KEY = "contentResourceId";
    public static final String TITLE_EXTRA_KEY = "titleResourceId";

    public static LegalDetailViewFragment newInstance() {
        LegalDetailViewFragment legalDetailViewFragment = new LegalDetailViewFragment();
        legalDetailViewFragment.setArguments(new Bundle());
        return legalDetailViewFragment;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_privacy_and_legal_detail_view, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(com.disney.wdpro.support.R.id.txt_screen_name);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.txt_detail_content);
        Intent intent = getActivity().getIntent();
        textView.setText(intent.getIntExtra(TITLE_EXTRA_KEY, 0));
        textView2.setText(Html.fromHtml(getActivity().getString(intent.getIntExtra(CONTENT_EXTRA_KEY, 0))));
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
