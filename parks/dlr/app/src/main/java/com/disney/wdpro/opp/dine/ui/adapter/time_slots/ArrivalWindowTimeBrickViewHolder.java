package com.disney.wdpro.opp.dine.ui.adapter.time_slots;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class ArrivalWindowTimeBrickViewHolder extends RecyclerView.g0 {
    private MobileOrderArrivalWindowTimeBrickModel arrivalWindowTimeBrickModel;
    private final TextView endTimeTextView;
    private final TextView startTimeTextView;

    public interface ArrivalWindowViewHolderActions {
        void onArrivalWindowSelected(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel);

        default void scrollToItem(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        }
    }

    public ArrivalWindowTimeBrickViewHolder(ViewGroup viewGroup, final ArrivalWindowViewHolderActions arrivalWindowViewHolderActions) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_dine_time_slot, viewGroup, false));
        this.startTimeTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_dine_time_slot_from);
        this.endTimeTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_dine_time_slot_to);
        ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.adapter.time_slots.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$new$0(arrivalWindowViewHolderActions, view);
            }
        });
        ((RecyclerView.g0) this).itemView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeBrickViewHolder.1
            @Override // android.view.View.AccessibilityDelegate
            public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup2, View view, AccessibilityEvent accessibilityEvent) {
                if (accessibilityEvent.getEventType() == 128) {
                    arrivalWindowViewHolderActions.scrollToItem(ArrivalWindowTimeBrickViewHolder.this.arrivalWindowTimeBrickModel);
                }
                return super.onRequestSendAccessibilityEvent(viewGroup2, view, accessibilityEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ArrivalWindowViewHolderActions arrivalWindowViewHolderActions, View view) {
        if (arrivalWindowViewHolderActions != null) {
            arrivalWindowViewHolderActions.onArrivalWindowSelected(this.arrivalWindowTimeBrickModel);
            arrivalWindowViewHolderActions.scrollToItem(this.arrivalWindowTimeBrickModel);
        }
    }

    private void setTimeSlotSelected(boolean z) {
        ((RecyclerView.g0) this).itemView.setSelected(z);
    }

    public void bind(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        this.arrivalWindowTimeBrickModel = mobileOrderArrivalWindowTimeBrickModel;
        this.startTimeTextView.setText(mobileOrderArrivalWindowTimeBrickModel.getStartTime());
        this.endTimeTextView.setText(mobileOrderArrivalWindowTimeBrickModel.getEndTime());
        setTimeSlotSelected(mobileOrderArrivalWindowTimeBrickModel.isSelected());
    }
}
