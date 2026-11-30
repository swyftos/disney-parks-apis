package com.disney.wdpro.opp.dine.atw.order_limit_reached;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.di.ArrivalWindowOrderLimitReachedSubComponent;
import com.disney.wdpro.opp.dine.common.OPPBaseFragment;
import com.disney.wdpro.opp.dine.ui.util.FadeTransitionAnimation;
import com.google.common.base.s;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class ArrivalWindowOrderLimitReachedFragment extends OPPBaseFragment implements ArrivalWindowOrderLimitReachedView {
    public static final String TAG = "ArrivalWindowOrderLimitReachedFragment";
    private TextView detailView;
    private Listener listener;
    private TextView titleView;

    public interface Listener {
        ArrivalWindowOrderLimitReachedSubComponent createArrivalWindowOrderLimitReachedComponent();
    }

    public static FragmentNavigationEntry createNavigationEntry() {
        return createNavigationEntry(false);
    }

    public static FragmentNavigationEntry createNavigationEntryNoPush() {
        return createNavigationEntry(true);
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    protected int getContentViewResId() {
        return R.layout.opp_dine_arrival_windows_order_limit_reached_fragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof Listener, "Activity must implement " + Listener.class.getName());
        this.listener = (Listener) context;
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_arrival_windows_order_limit_reached_fragment, viewGroup, false);
        this.titleView = (TextView) viewInflate.findViewById(R.id.opp_dine_error_msg_title);
        this.detailView = (TextView) viewInflate.findViewById(R.id.opp_dine_error_msg_text);
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((ArrivalWindowOrderLimitReachedPresenter) getPresenter()).initViews();
    }

    @Override // com.disney.wdpro.opp.dine.atw.order_limit_reached.ArrivalWindowOrderLimitReachedView
    public void updateView(String str, String str2) {
        this.titleView.setText(str);
        this.detailView.setText(y.e(str2));
    }

    private static FragmentNavigationEntry createNavigationEntry(boolean z) {
        FragmentNavigationEntry.b bVarWithAnimations = new FragmentNavigationEntry.b(new ArrivalWindowOrderLimitReachedFragment()).p(TAG).withAnimations(new FadeTransitionAnimation());
        if (z) {
            bVarWithAnimations.m();
        }
        return bVarWithAnimations.k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public ArrivalWindowOrderLimitReachedPresenter createPresenter() {
        return this.listener.createArrivalWindowOrderLimitReachedComponent().getArrivalWindowOrderLimitReachedPresenter();
    }
}
