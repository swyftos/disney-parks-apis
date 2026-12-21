package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.data.primarycard.OLCICardModel;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PrimaryCardOLCIDelegate implements Delegate<ViewHolder, OLCICardModel> {
    private boolean isOlciUKEnabled;
    private PrimaryCardCheckInListener primaryCardCheckInListener;

    public interface PrimaryCardCheckInListener {
        void onOLCIClicked(String actionText);
    }

    public PrimaryCardOLCIDelegate(PrimaryCardCheckInListener primaryCardCheckInListener, boolean isOlciUKEnabled) {
        this.primaryCardCheckInListener = primaryCardCheckInListener;
        this.isOlciUKEnabled = isOlciUKEnabled;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.primary_card_check_in, parent, false));
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, OLCICardModel model) {
        holder.bind(model);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private Button checkInButton;
        private TextView desc;
        private TextView disclaimerDate;
        private TextView title;

        public ViewHolder(View itemView) {
            super(itemView);
            this.title = (TextView) itemView.findViewById(R.id.tv_title);
            this.desc = (TextView) itemView.findViewById(R.id.tv_description);
            this.disclaimerDate = (TextView) itemView.findViewById(R.id.tv_disclaimer_date);
            this.checkInButton = (Button) itemView.findViewById(R.id.button_check_in);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(OLCICardModel model) {
            this.title.setText(model.getTitle());
            String string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(model.getDescription());
            if (PrimaryCardOLCIDelegate.this.isOlciUKEnabled) {
                this.desc.setText(String.format(Locale.US, "%s", string));
            } else {
                this.desc.setText(String.format(Locale.US, "%s.", String.format("%s %s", string, model.getStartDate()).trim()));
            }
            this.disclaimerDate.setText(String.format("%s %s", ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.closes), model.getEndDate()));
            this.disclaimerDate.setVisibility(model.getEndDateTextVisibility());
            if (model.getActionStrings().length > 0) {
                this.checkInButton.setText(model.getActionStrings()[0]);
            }
            this.checkInButton.setVisibility(model.getButtonVisibility());
            this.checkInButton.setEnabled(model.isButtonEnabled());
            this.checkInButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardOLCIDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(View view) {
            if (PrimaryCardOLCIDelegate.this.primaryCardCheckInListener != null) {
                PrimaryCardOLCIDelegate.this.primaryCardCheckInListener.onOLCIClicked(this.checkInButton.getText().toString());
            }
        }
    }
}
