package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.OnDaySelectedListener;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.vo.DaySelectorItem;
import com.go.disney.disneycruise.onboard.content.widget.VoyageDayView;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DaySelectorItemDelegate implements Delegate<ViewHolder, DaySelectorItem> {
    private int listSize = 0;
    private OnDaySelectedListener listener;

    public void setOnDaySelectedListener(OnDaySelectedListener listener) {
        this.listener = listener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, DaySelectorItem daySelectorItem) {
        holder.bindData(daySelectorItem);
    }

    public void setListSize(int itemCount) {
        this.listSize = itemCount;
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private VoyageDayView voyageDayView;

        ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_day_selector_item, parent, false));
            this.voyageDayView = (VoyageDayView) ((RecyclerView.ViewHolder) this).itemView;
        }

        void bindData(final DaySelectorItem daySelectorItem) {
            this.voyageDayView.setPortImageUrl(daySelectorItem.getPortHeroImageUrl());
            this.voyageDayView.setPortName(daySelectorItem.getPortName());
            this.voyageDayView.setAdditionalInfo(daySelectorItem.getVoyageDayDay(), DaySelectorItemDelegate.this.listSize, daySelectorItem.getVoyageDayDate());
            this.voyageDayView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.adapter.DaySelectorItemDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bindData$0(daySelectorItem, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bindData$0(DaySelectorItem daySelectorItem, View view) {
            if (DaySelectorItemDelegate.this.listener != null) {
                DaySelectorItemDelegate.this.listener.onDaySelected(daySelectorItem);
            }
        }
    }
}
