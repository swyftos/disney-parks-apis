package com.disney.wdpro.opp.dine.ui.arrival_window.error_state;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OPPBaseFragment;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.di.ArrivalWindowErrorStateSubComponent;
import com.disney.wdpro.opp.dine.ui.util.FadeTransitionAnimation;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class ArrivalWindowErrorStateFragment extends OPPBaseFragment implements ArrivalWindowErrorStateView {
    private static final String EXTRA_ARGS_HEADER_TITLE = "extra_args_header_title";
    public static final String TAG = "ArrivalWindowErrorStateFragment";
    private Listener listener;
    private TextView messageTextView;
    private TextView refreshButton;

    public interface Listener {
        ArrivalWindowErrorStateSubComponent createAndGetArrivalWindowErrorStateComponent();

        void navigateOneStepBack();
    }

    public static FragmentNavigationEntry createNavigationEntry() {
        return new FragmentNavigationEntry.b(new ArrivalWindowErrorStateFragment()).withAnimations(new FadeTransitionAnimation()).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        ((ArrivalWindowErrorStatePresenter) getPresenter()).onRefreshButtonClicked();
    }

    public static ArrivalWindowErrorStateFragment newInstance(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_ARGS_HEADER_TITLE, str);
        ArrivalWindowErrorStateFragment arrivalWindowErrorStateFragment = new ArrivalWindowErrorStateFragment();
        arrivalWindowErrorStateFragment.setArguments(bundle);
        return arrivalWindowErrorStateFragment;
    }

    protected int getContentViewResId() {
        return R.layout.opp_dine_arrival_windows_error_state_fragment;
    }

    @Override // com.disney.wdpro.opp.dine.ui.arrival_window.error_state.ArrivalWindowErrorStateView
    public void navigateOneStepBack() {
        this.listener.navigateOneStepBack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof Listener, "activity must implement " + Listener.class.getName());
        this.listener = (Listener) context;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        TextView textView = (TextView) viewOnCreateView.findViewById(R.id.opp_dine_error_msg_text);
        this.messageTextView = textView;
        textView.setText(R.string.opp_dine_arrival_window_error_not_available_time);
        TextView textView2 = (TextView) viewOnCreateView.findViewById(R.id.opp_dine_error_msg_button);
        this.refreshButton = textView2;
        textView2.setText(R.string.opp_dine_arrival_window_refresh_button_text);
        this.refreshButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.arrival_window.error_state.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$0(view);
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(EXTRA_ARGS_HEADER_TITLE)) {
            SnowballHeader snowballHeaderFindViewById = viewOnCreateView.findViewById(R.id.snowball_header);
            snowballHeaderFindViewById.setHeaderTitle(arguments.getString(EXTRA_ARGS_HEADER_TITLE));
            cp.a.c(snowballHeaderFindViewById);
            snowballHeaderFindViewById.setVisibility(0);
        }
        return viewOnCreateView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ArrivalWindowErrorStatePresenter createPresenter() {
        return this.listener.createAndGetArrivalWindowErrorStateComponent().getArrivalWindowErrorStatePresenter();
    }
}
