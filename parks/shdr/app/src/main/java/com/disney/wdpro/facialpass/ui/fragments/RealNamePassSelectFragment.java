package com.disney.wdpro.facialpass.ui.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.FacialAnalyticsUtils;
import com.disney.wdpro.facialpass.service.models.AnnualPass;
import com.disney.wdpro.facialpass.service.models.guava.GuavaHelper;
import com.disney.wdpro.facialpass.ui.views.OrderSummaryView;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.common.base.Preconditions;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class RealNamePassSelectFragment extends BaseFragment {
    private String confirmationId;
    private ContinueActionCallback continueAction;
    private Button continueButton;
    private boolean isAllPassActived;
    private View lineView;
    private PassesAdapter passAdapter;
    private List<AnnualPass> passList;
    private RecyclerView passRecyclerView;
    private TextView selectPassStartTextView;

    @NBSInstrumented
    private class AllPassActiveAdapter extends PassesAdapter {
        private AllPassActiveAdapter() {
            super();
        }

        @Override // com.disney.wdpro.facialpass.ui.fragments.RealNamePassSelectFragment.PassesAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i);
            AnnualPass annualPass = (AnnualPass) RealNamePassSelectFragment.this.passList.get(i);
            PassSelectHolder passSelectHolder = (PassSelectHolder) viewHolder;
            passSelectHolder.splitLine.setVisibility(8);
            if (i > 0) {
                passSelectHolder.splitActivatedTextView.setVisibility(((AnnualPass) RealNamePassSelectFragment.this.passList.get(i + (-1))).isActive() == annualPass.isActive() ? 8 : 0);
            } else {
                passSelectHolder.splitActivatedTextView.setVisibility(0);
            }
            passSelectHolder.passCategoryTextView.setText(annualPass.getUserName());
            passSelectHolder.passDescriptionTextView.setText(RealNamePassSelectFragment.this.getResources().getString(R.string.id_ending) + annualPass.getIdEndNumber());
            passSelectHolder.ticketSelectCheckbox.setVisibility(8);
        }
    }

    public interface ContinueActionCallback {
        void continueButtonClick(List<AnnualPass> list);
    }

    private class PassSelectHolder extends RecyclerView.ViewHolder {
        TextView passCategoryTextView;
        TextView passDescriptionTextView;
        TextView splitActivatedTextView;
        View splitLine;
        CheckBox ticketSelectCheckbox;

        public PassSelectHolder(View view) {
            super(view);
            this.ticketSelectCheckbox = (CheckBox) view.findViewById(R.id.ticket_select_check_box);
            this.passCategoryTextView = (TextView) view.findViewById(R.id.pass_category_text_view);
            this.passDescriptionTextView = (TextView) view.findViewById(R.id.pass_description_text_view);
            this.splitLine = view.findViewById(R.id.split_line_view);
            this.splitActivatedTextView = (TextView) view.findViewById(R.id.split_activated_text_view);
        }
    }

    @NBSInstrumented
    private class PassesAdapter extends RecyclerView.Adapter {
        public PassesAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (RealNamePassSelectFragment.this.passList == null) {
                return 0;
            }
            return RealNamePassSelectFragment.this.passList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i);
            final AnnualPass annualPass = (AnnualPass) RealNamePassSelectFragment.this.passList.get(i);
            final PassSelectHolder passSelectHolder = (PassSelectHolder) viewHolder;
            if (i > 0) {
                boolean zIsActive = ((AnnualPass) RealNamePassSelectFragment.this.passList.get(i - 1)).isActive();
                passSelectHolder.splitLine.setVisibility(zIsActive == annualPass.isActive() ? 8 : 0);
                passSelectHolder.splitActivatedTextView.setVisibility(zIsActive != annualPass.isActive() ? 0 : 8);
            } else {
                passSelectHolder.splitLine.setVisibility(8);
                passSelectHolder.splitActivatedTextView.setVisibility(8);
            }
            if (annualPass.isActive()) {
                passSelectHolder.passCategoryTextView.setText(annualPass.getUserName());
                passSelectHolder.passDescriptionTextView.setText(RealNamePassSelectFragment.this.getResources().getString(R.string.id_ending) + annualPass.getIdEndNumber());
            } else {
                passSelectHolder.passCategoryTextView.setText(annualPass.getPassName());
                passSelectHolder.passDescriptionTextView.setText(annualPass.getAgeGroupName());
            }
            RealNamePassSelectFragment.this.setCheckboxStatus(passSelectHolder.ticketSelectCheckbox, annualPass.isActive());
            passSelectHolder.itemView.setOnClickListener(new DebouncedOnClickListener(1000L) { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassSelectFragment.PassesAdapter.1
                @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
                public void onDebouncedClick(View view) {
                    if (annualPass.isActive()) {
                        return;
                    }
                    boolean z = !annualPass.isChecked();
                    passSelectHolder.ticketSelectCheckbox.setChecked(z);
                    annualPass.setChecked(z);
                    RealNamePassSelectFragment.this.setContinueButtonEnable();
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return RealNamePassSelectFragment.this.new PassSelectHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pass_select_item, viewGroup, false));
        }
    }

    private int getInactivePassesSize() {
        ImmutableList list = FluentIterable.from(this.passList).filter(GuavaHelper.predicateByInactive).toList();
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<AnnualPass> getSelectedPasses() {
        return FluentIterable.from(this.passList).filter(GuavaHelper.predicateByChecked).toList();
    }

    public static RealNamePassSelectFragment newInstance(String str, List<AnnualPass> list, boolean z) {
        Preconditions.checkNotNull(str, "confirmationId cannot be null.");
        Preconditions.checkArgument(!list.isEmpty(), "passes cannot be empty.");
        RealNamePassSelectFragment realNamePassSelectFragment = new RealNamePassSelectFragment();
        Bundle bundle = new Bundle();
        bundle.putString(FacialPassConstants.EXTRA_CONFIRMATION_ID, str);
        bundle.putParcelableArrayList(FacialPassConstants.EXTRA_PASS_LIST, (ArrayList) list);
        bundle.putBoolean(FacialPassConstants.EXTRA_ALL_PASS_ACTIVATES, z);
        realNamePassSelectFragment.setArguments(bundle);
        return realNamePassSelectFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckboxStatus(CheckBox checkBox, boolean z) {
        checkBox.setEnabled(!z);
        checkBox.setChecked(!z);
        checkBox.setVisibility(z ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContinueButtonEnable() {
        if (getSelectedPasses().isEmpty()) {
            this.continueButton.setBackgroundColor(getResources().getColor(com.disney.wdpro.support.R.color.snowball_inactive_blue));
            this.continueButton.setEnabled(false);
        } else {
            this.continueButton.setBackgroundColor(getResources().getColor(com.disney.wdpro.support.R.color.disney_blue));
            this.continueButton.setEnabled(true);
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.continueAction = (ContinueActionCallback) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement " + ContinueActionCallback.class.getSimpleName());
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.confirmationId = arguments.getString(FacialPassConstants.EXTRA_CONFIRMATION_ID);
            this.passList = arguments.getParcelableArrayList(FacialPassConstants.EXTRA_PASS_LIST);
            this.isAllPassActived = arguments.getBoolean(FacialPassConstants.EXTRA_ALL_PASS_ACTIVATES);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(R.layout.pass_select_fragment, viewGroup, false);
        OrderSummaryView orderSummaryView = (OrderSummaryView) viewInflate.findViewById(R.id.order_summary_view);
        orderSummaryView.setConfirmationId(this.confirmationId);
        orderSummaryView.setPassInfoVisibility(false);
        this.selectPassStartTextView = (TextView) viewInflate.findViewById(R.id.select_pass_start_text_view);
        this.lineView = viewInflate.findViewById(R.id.select_pass_start_line_view);
        this.continueButton = (Button) viewInflate.findViewById(R.id.continue_button);
        this.passRecyclerView = (RecyclerView) viewInflate.findViewById(R.id.pass_recycler_view);
        this.passRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        if (this.isAllPassActived) {
            this.selectPassStartTextView.setVisibility(8);
            this.lineView.setVisibility(8);
            this.passAdapter = new AllPassActiveAdapter();
        } else {
            this.selectPassStartTextView.setVisibility(0);
            this.lineView.setVisibility(0);
            this.passAdapter = new PassesAdapter();
        }
        this.passRecyclerView.setAdapter(this.passAdapter);
        setContinueButtonEnable();
        this.continueButton.setOnClickListener(new DebouncedOnClickListener(1000L) { // from class: com.disney.wdpro.facialpass.ui.fragments.RealNamePassSelectFragment.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                RealNamePassSelectFragment.this.continueAction.continueButtonClick(RealNamePassSelectFragment.this.getSelectedPasses());
            }
        });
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

    public void trackAction(List<AnnualPass> list) {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        defaultContext.put("&&products", FacialAnalyticsUtils.getAnalyticsProductsString(list));
        defaultContext.put("link.category", FacialAnalyticsUtils.APACTIVATION);
        defaultContext.put(FacialAnalyticsUtils.ANALYTICS_SEARCH_PARTY_SIZE, String.valueOf(list.size()));
        defaultContext.put(FacialAnalyticsUtils.ANALYTICS_TOTAL_PARTY_SIZE, String.valueOf(getInactivePassesSize()));
        this.analyticsHelper.trackAction(FacialAnalyticsUtils.ACTION_PARTY_CONTINUE, defaultContext);
    }
}
