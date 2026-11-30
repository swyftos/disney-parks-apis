package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import java.util.Locale;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityWaitTimesAndFastPassReturnTimesDelegateAdapter implements DelegateAdapter<WaitTimeViewHolder, FinderDetailViewModel> {
    private static final String LANGUAGE_ZH = "zh";
    private final Context context;
    private final FacilityStatusRule facilityStatusRule;
    private final SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
    private final Time time;

    public class WaitTimeViewHolder extends RecyclerView.ViewHolder {
        TextView fastPassAvailabilityTextView;
        ViewGroup fastPassContainer;
        TextView fastPassErrorMessageTextView;
        TextView fastPassHeaderTextView;
        TextView fastPassTimesTextView;

        public WaitTimeViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finder_detail_module_wait_times_fast_pass_return_times, viewGroup, false));
            this.fastPassContainer = (ViewGroup) this.itemView.findViewById(R.id.finder_detail_fastpass_container);
            this.fastPassTimesTextView = (TextView) this.itemView.findViewById(R.id.finder_detail_fastpass_times);
            this.fastPassErrorMessageTextView = (TextView) this.itemView.findViewById(R.id.finder_detail_fastpass_error_message);
            this.fastPassHeaderTextView = (TextView) this.itemView.findViewById(R.id.finder_detail_fastpass_header);
            this.fastPassAvailabilityTextView = (TextView) this.itemView.findViewById(R.id.finder_detail_fastpass_subject_availability);
        }
    }

    @Inject
    public FacilityWaitTimesAndFastPassReturnTimesDelegateAdapter(Context context, FacilityStatusRule facilityStatusRule, Time time, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper) {
        this.context = context;
        this.facilityStatusRule = facilityStatusRule;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
        this.time = time;
    }

    private void displayFastPassNetworkFailureText(WaitTimeViewHolder waitTimeViewHolder, boolean z, boolean z2) {
        waitTimeViewHolder.fastPassErrorMessageTextView.setVisibility(0);
        waitTimeViewHolder.fastPassContainer.setVisibility(0);
        waitTimeViewHolder.fastPassTimesTextView.setVisibility(8);
        waitTimeViewHolder.fastPassAvailabilityTextView.setVisibility(8);
        if (z) {
            return;
        }
        if (z2) {
            waitTimeViewHolder.fastPassErrorMessageTextView.setText(this.context.getString(R.string.finder_detail_fastpass_network_error_for_standby_pass));
        } else {
            waitTimeViewHolder.fastPassErrorMessageTextView.setText(this.context.getString(R.string.finder_detail_fastpass_network_error));
        }
    }

    private void displayFastPassReturnTimes(WaitTimeViewHolder waitTimeViewHolder, CharSequence charSequence, boolean z, boolean z2) {
        waitTimeViewHolder.fastPassContainer.setVisibility(0);
        if (z2) {
            waitTimeViewHolder.fastPassErrorMessageTextView.setText(this.context.getString(R.string.finder_detail_fastpass_loading_fp_for_standby_pass));
        } else {
            waitTimeViewHolder.fastPassErrorMessageTextView.setText(this.context.getString(R.string.finder_detail_fastpass_loading_fp));
        }
        if (charSequence == null) {
            if (z2) {
                waitTimeViewHolder.fastPassErrorMessageTextView.setText(this.context.getString(R.string.finder_detail_fastpass_trouble_getting_fp_for_standby_pass));
                return;
            } else {
                waitTimeViewHolder.fastPassErrorMessageTextView.setText(this.context.getString(R.string.finder_detail_fastpass_trouble_getting_fp));
                return;
            }
        }
        String string = this.context.getString(R.string.finder_detail_fastpass_distributing);
        waitTimeViewHolder.fastPassHeaderTextView.setText(string);
        waitTimeViewHolder.fastPassTimesTextView.setText(charSequence);
        if (z2) {
            waitTimeViewHolder.fastPassAvailabilityTextView.setText(R.string.finder_detail_fastpass_header_errors_for_standby_pass);
        }
        waitTimeViewHolder.fastPassTimesTextView.setVisibility(0);
        waitTimeViewHolder.fastPassAvailabilityTextView.setVisibility(0);
        waitTimeViewHolder.fastPassErrorMessageTextView.setVisibility(8);
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(this.context);
        contentDescriptionBuilder.append(string);
        contentDescriptionBuilder.appendWithSeparator(charSequence.toString());
        contentDescriptionBuilder.appendWithSeparator(waitTimeViewHolder.fastPassAvailabilityTextView.getText().toString());
        waitTimeViewHolder.fastPassContainer.setContentDescription(contentDescriptionBuilder.build());
    }

    private void displayFastPassUnavailableText(WaitTimeViewHolder waitTimeViewHolder, boolean z) {
        waitTimeViewHolder.fastPassContainer.setVisibility(0);
        waitTimeViewHolder.fastPassHeaderTextView.setVisibility(0);
        waitTimeViewHolder.fastPassErrorMessageTextView.setVisibility(0);
        waitTimeViewHolder.fastPassAvailabilityTextView.setVisibility(8);
        waitTimeViewHolder.fastPassTimesTextView.setVisibility(8);
        if (z) {
            waitTimeViewHolder.fastPassHeaderTextView.setText(this.context.getString(R.string.finder_detail_fastpass_header_errors_for_standby_pass));
            waitTimeViewHolder.fastPassErrorMessageTextView.setText(this.context.getString(R.string.finder_detail_fastpass_not_available_for_standby_pass));
        } else {
            waitTimeViewHolder.fastPassHeaderTextView.setText(this.context.getString(R.string.finder_detail_fastpass_header_errors));
            waitTimeViewHolder.fastPassErrorMessageTextView.setText(this.context.getString(R.string.finder_detail_fastpass_not_available));
        }
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(WaitTimeViewHolder waitTimeViewHolder, FinderDetailViewModel finderDetailViewModel) {
        FinderItem finderItem = finderDetailViewModel.getFinderItem();
        boolean zIsStandbyPassFacility = PropertyUtil.isStandbyPassFacility(finderItem.getId(), waitTimeViewHolder.itemView.getContext());
        WaitTimesEvent waitTimesEvent = this.schedulesAndWaitTimesWrapper.getWaitTimesEvent();
        boolean zWaitTimeDisplayable = this.facilityStatusRule.waitTimeDisplayable(finderItem, waitTimesEvent, this.schedulesAndWaitTimesWrapper.getSchedulesEvent());
        if (waitTimesEvent != null && waitTimesEvent.isWaitTimesSuccess()) {
            boolean zIsFastPassDisplayable = waitTimesEvent.isFastPassDisplayable(finderItem);
            WaitTimeInfo waitTimeForFacility = waitTimesEvent.getWaitTimeForFacility(finderItem.getId());
            if (zIsFastPassDisplayable && waitTimeForFacility.isFastPassStartTimeNotAvailable()) {
                displayFastPassUnavailableText(waitTimeViewHolder, zIsStandbyPassFacility);
            } else if (zIsFastPassDisplayable) {
                displayFastPassReturnTimes(waitTimeViewHolder, waitTimesEvent.getFastPassStylizedTimes(this.context, this.time, finderItem.getId()), zWaitTimeDisplayable, zIsStandbyPassFacility);
            } else {
                waitTimeViewHolder.fastPassContainer.setVisibility(8);
            }
        } else if (finderItem.hasFastPass()) {
            displayFastPassNetworkFailureText(waitTimeViewHolder, waitTimesEvent == null, zIsStandbyPassFacility);
        }
        if (waitTimeViewHolder.fastPassHeaderTextView == null || !Locale.getDefault().getLanguage().equals("zh")) {
            return;
        }
        waitTimeViewHolder.fastPassHeaderTextView.setTypeface(Typeface.defaultFromStyle(1));
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public WaitTimeViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new WaitTimeViewHolder(viewGroup);
    }
}
