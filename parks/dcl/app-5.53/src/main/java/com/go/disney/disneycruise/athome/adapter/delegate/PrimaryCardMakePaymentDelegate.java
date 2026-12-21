package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PrimaryCardMakePaymentDelegate implements Delegate<ViewHolder, PrimaryCardModel> {
    private CustomCardData cardData;
    private Item item;
    private PrimaryCardPaymentListener primaryCardPaymentListener;
    private List<ResProfile> profiles;

    public interface PrimaryCardPaymentListener {
        void onMakePaymentClicked();

        void onViewSummaryClicked(Item item, List<ResProfile> profileArray, String actionText);
    }

    public PrimaryCardMakePaymentDelegate(CustomCardData cardData, Item itemData, List<ResProfile> profiles, PrimaryCardPaymentListener primaryCardPaymentListener) {
        this.cardData = cardData;
        this.item = itemData;
        this.profiles = profiles;
        this.primaryCardPaymentListener = primaryCardPaymentListener;
    }

    public Item getItem() {
        return this.item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.primary_card_payment, parent, false));
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(final ViewHolder holder, PrimaryCardModel model) {
        if (this.cardData != null) {
            setMakePaymentData(holder, model);
        }
        holder.actionButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardMakePaymentDelegate$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onBindViewHolder$0(view);
            }
        });
        holder.actionText.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardMakePaymentDelegate$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onBindViewHolder$1(holder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(View view) {
        PrimaryCardPaymentListener primaryCardPaymentListener = this.primaryCardPaymentListener;
        if (primaryCardPaymentListener != null) {
            primaryCardPaymentListener.onMakePaymentClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$1(ViewHolder viewHolder, View view) {
        PrimaryCardPaymentListener primaryCardPaymentListener = this.primaryCardPaymentListener;
        if (primaryCardPaymentListener != null) {
            primaryCardPaymentListener.onViewSummaryClicked(this.item, this.profiles, viewHolder.actionText.getText().toString());
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private Button actionButton;
        private TextView actionText;
        private TextView desc;
        private TextView titleStatus;

        public ViewHolder(View itemView) {
            super(itemView);
            this.titleStatus = (TextView) itemView.findViewById(R.id.title_balance);
            this.actionText = (TextView) itemView.findViewById(R.id.view_payment_summary);
            this.actionButton = (Button) itemView.findViewById(R.id.make_payment);
            this.desc = (TextView) itemView.findViewById(R.id.copy);
        }
    }

    private void setMakePaymentData(ViewHolder holder, PrimaryCardModel model) {
        holder.actionButton.setVisibility(model.getButtonVisibility());
        if (model.getActionStrings().length > 0) {
            holder.actionButton.setText(model.getActionStrings()[0]);
        }
        String string = ((RecyclerView.ViewHolder) holder).itemView.getContext().getString(model.getTitle());
        holder.titleStatus.setText(string + ": " + ((RecyclerView.ViewHolder) holder).itemView.getContext().getString(model.getTitleStatus()) + model.getDueBalance());
        holder.actionText.setText(model.getActionStringText());
        holder.actionText.setContentDescription(String.format("%s %s", holder.actionText.getContext().getString(model.getActionStringText()), holder.actionText.getContext().getString(R.string.button)));
        String string2 = ((RecyclerView.ViewHolder) holder).itemView.getContext().getString(model.getDescription());
        holder.desc.setText(string2 + " " + model.getDueDate());
    }
}
