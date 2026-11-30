package com.disney.wdpro.secommerce.ui.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.ui.model.EventDateItem;
import com.disney.wdpro.support.accessibility.e;
import com.disney.wdpro.support.accessibility.f;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class EventDateDelegateAdapter implements com.disney.wdpro.commons.adapter.c<EventDateViewHolder, EventDateItem> {
    private e<EventDateItem> accessibilityProvider;
    private EventDateListener listener;

    public interface EventDateListener {
        void onEventDateSelected(int i);
    }

    public class EventDateViewHolder extends RecyclerView.g0 {
        private final Context context;
        private TextView description;
        private RadioButton radioButton;

        public EventDateViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.se_item_event_dates, viewGroup, false));
            this.context = viewGroup.getContext();
            this.radioButton = (RadioButton) ((RecyclerView.g0) this).itemView.findViewById(R.id.radio_button_event_date);
            this.description = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.event_details);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.secommerce.ui.delegates.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$new$0(view);
                }
            };
            this.radioButton.setOnClickListener(onClickListener);
            ((RecyclerView.g0) this).itemView.setOnClickListener(onClickListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            int adapterPosition = getAdapterPosition();
            if (EventDateDelegateAdapter.this.listener == null || adapterPosition == -1 || !this.radioButton.isEnabled()) {
                return;
            }
            EventDateDelegateAdapter.this.listener.onEventDateSelected(adapterPosition);
        }

        public void setupContentDescription(EventDateItem eventDateItem) {
            String selectedString = eventDateItem.getSelectedString();
            String unselectedString = eventDateItem.getUnselectedString();
            String childLabelString = eventDateItem.getChildLabelString();
            String childLabelAccessibilityString = eventDateItem.getChildLabelAccessibilityString();
            String string = this.radioButton.getText().toString();
            String strReplace = this.description.getText().toString().replace(childLabelString, childLabelAccessibilityString);
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
            if (!eventDateItem.isSoldOut()) {
                if (!this.radioButton.isChecked()) {
                    selectedString = unselectedString;
                }
                dVar.m(selectedString).f(SpecialEventCommerceConstants.COMMA_SPACE_SEPARATOR);
            }
            dVar.f(string).m(strReplace).m(eventDateItem.getRadioButtonString()).f(SpecialEventCommerceConstants.COMMA_SPACE_SEPARATOR);
            f fVar = new f(EventDateDelegateAdapter.this.accessibilityProvider, eventDateItem);
            fVar.b(dVar.toString());
            com.disney.wdpro.facility.flex.b.z(((RecyclerView.g0) this).itemView, fVar.a(this.context));
        }
    }

    public EventDateDelegateAdapter(EventDateListener eventDateListener, e<EventDateItem> eVar) {
        this.listener = eventDateListener;
        this.accessibilityProvider = eVar;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public EventDateViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new EventDateViewHolder(viewGroup);
    }

    public void onBindViewHolder(EventDateViewHolder eventDateViewHolder, EventDateItem eventDateItem) {
        Context context = ((RecyclerView.g0) eventDateViewHolder).itemView.getContext();
        eventDateViewHolder.description.setText(eventDateItem.getDescription());
        eventDateViewHolder.radioButton.setText(eventDateItem.getTitle());
        eventDateViewHolder.radioButton.setChecked(eventDateItem.isSelected());
        ((RecyclerView.g0) eventDateViewHolder).itemView.setClickable(!eventDateItem.isSelected());
        eventDateViewHolder.radioButton.setEnabled(!eventDateItem.isSoldOut());
        ((RecyclerView.g0) eventDateViewHolder).itemView.setEnabled(!eventDateItem.isSoldOut());
        if (com.disney.wdpro.facility.flex.b.r(context).t()) {
            eventDateViewHolder.setupContentDescription(eventDateItem);
        }
    }
}
