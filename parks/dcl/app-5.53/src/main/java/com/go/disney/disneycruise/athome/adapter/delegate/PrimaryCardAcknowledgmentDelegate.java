package com.go.disney.disneycruise.athome.adapter.delegate;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PrimaryCardAcknowledgmentDelegate implements Delegate<ViewHolder, PrimaryCardModel> {
    private Item item;
    private PrimaryCardAcknowledgmentListener primaryCardAcknowledgmentListener;
    private List<ResProfile> profiles;

    public interface PrimaryCardAcknowledgmentListener {
        void onOLCIClicked(String actionText);

        void onViewSummaryClicked(Item item, List<ResProfile> profileArray, String actionText);
    }

    public PrimaryCardAcknowledgmentDelegate(Item itemData, List<ResProfile> profiles, PrimaryCardAcknowledgmentListener primaryCardAcknowledgmentListener) {
        this.item = itemData;
        this.profiles = profiles;
        this.primaryCardAcknowledgmentListener = primaryCardAcknowledgmentListener;
    }

    public Item getItem() {
        return this.item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.acknowledged_card, parent, false));
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(final ViewHolder holder, final PrimaryCardModel model) {
        String string;
        String string2 = ((RecyclerView.ViewHolder) holder).itemView.getContext().getString(model.getTitle());
        int titleStatus = model.getTitleStatus();
        if (titleStatus == PrimaryCardModel.EMPTY) {
            string = "";
        } else {
            string2 = string2 + ":";
            string = ((RecyclerView.ViewHolder) holder).itemView.getContext().getString(titleStatus);
        }
        holder.title.setText(Html.fromHtml("<a><font color=\"#253B56\">" + string2 + "</font><font color=\"#253B56\"> <b>" + string + "</b></font><a>"));
        if (model.cardType() == 11) {
            if (model.getActionStrings().length > 0) {
                holder.actionText.setVisibility(0);
                holder.actionText.setText(model.getActionStrings()[0]);
                holder.actionText.setContentDescription(String.format("%s %s", holder.actionText.getContext().getString(model.getActionStrings()[0]), holder.actionText.getContext().getString(R.string.button)));
            } else {
                holder.actionText.setVisibility(8);
            }
        } else {
            holder.actionText.setText(model.getActionStringText());
            holder.actionText.setContentDescription(String.format("%s %s", holder.actionText.getContext().getString(model.getActionStringText()), holder.actionText.getContext().getString(R.string.button)));
        }
        holder.actionText.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardAcknowledgmentDelegate$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onBindViewHolder$0(model, holder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(PrimaryCardModel primaryCardModel, ViewHolder viewHolder, View view) {
        PrimaryCardAcknowledgmentListener primaryCardAcknowledgmentListener;
        if (primaryCardModel.cardType() == 9) {
            PrimaryCardAcknowledgmentListener primaryCardAcknowledgmentListener2 = this.primaryCardAcknowledgmentListener;
            if (primaryCardAcknowledgmentListener2 != null) {
                primaryCardAcknowledgmentListener2.onViewSummaryClicked(this.item, this.profiles, viewHolder.actionText.getText().toString());
                return;
            }
            return;
        }
        if (primaryCardModel.cardType() != 11 || (primaryCardAcknowledgmentListener = this.primaryCardAcknowledgmentListener) == null) {
            return;
        }
        primaryCardAcknowledgmentListener.onOLCIClicked(viewHolder.actionText.getText().toString());
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView actionText;
        private final TextView title;

        public ViewHolder(View itemView) {
            super(itemView);
            this.title = (TextView) itemView.findViewById(R.id.title);
            this.actionText = (TextView) itemView.findViewById(R.id.action_text);
        }
    }
}
