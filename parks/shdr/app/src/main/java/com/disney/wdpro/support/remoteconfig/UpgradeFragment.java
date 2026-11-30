package com.disney.wdpro.support.remoteconfig;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.Utils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class UpgradeFragment extends BaseFragment {
    private FrameLayout appStoreLayout;
    private TextView browserTextView;
    String forceUpgradeUrl;
    private UpgradeActions upgradeActions;
    private UpgradeViewHolder viewHolder;

    public interface UpgradeActions {
        void onAppStoreOpened();

        void onBrowserOpened();
    }

    public UpgradeFragment() {
    }

    public UpgradeFragment(String str) {
        this.forceUpgradeUrl = str;
    }

    private void initOpenBrowserText() {
        this.browserTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.remoteconfig.UpgradeFragment.2
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(UpgradeFragment.this.viewHolder.browserUrl));
                intent.addCategory("android.intent.category.BROWSABLE");
                UpgradeFragment.this.getActivity().startActivity(intent);
                if (UpgradeFragment.this.upgradeActions != null) {
                    UpgradeFragment.this.upgradeActions.onBrowserOpened();
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    private void initUpgradeButton() {
        this.appStoreLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.remoteconfig.UpgradeFragment.1
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                Utils.forwardToAppUpgrade(UpgradeFragment.this.getActivity(), UpgradeFragment.this.forceUpgradeUrl);
                if (UpgradeFragment.this.upgradeActions != null) {
                    UpgradeFragment.this.upgradeActions.onAppStoreOpened();
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    private void initView(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        linearLayout.removeAllViews();
        linearLayout.addView(this.viewHolder.upgradeLayoutView);
        UpgradeViewHolder upgradeViewHolder = this.viewHolder;
        this.appStoreLayout = upgradeViewHolder.appStoreLayout;
        this.browserTextView = upgradeViewHolder.browserTextView;
    }

    public static final UpgradeFragment newInstance() {
        return new UpgradeFragment();
    }

    public static final UpgradeFragment newInstance(String str) {
        return new UpgradeFragment(str);
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.upgradeActions = (UpgradeActions) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement UpgradeActions");
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_upgrade, viewGroup, false);
        if (this.viewHolder != null) {
            initView(viewInflate);
            initUpgradeButton();
            initOpenBrowserText();
        }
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

    public void setViewHolder(UpgradeViewHolder upgradeViewHolder) {
        this.viewHolder = upgradeViewHolder;
    }
}
