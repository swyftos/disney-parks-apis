package com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.feature.R;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class MyAccountSectionDelegate implements Delegate<ViewHolder, String> {
    private OnInteractionListener listener;

    public interface OnInteractionListener {
        void onMyAccountButtonClicked();
    }

    public void setOnInteractionListener(OnInteractionListener listener) {
        this.listener = listener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, String guestName) {
        holder.bind(guestName);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView guestNameTextView;
        private final Button myAccountButton;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_dashboard_my_account_section, parent, false));
            this.guestNameTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.guestNameTextView);
            Button button = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.myAccountButton);
            this.myAccountButton = button;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter.MyAccountSectionDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$0(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            if (MyAccountSectionDelegate.this.listener != null) {
                MyAccountSectionDelegate.this.listener.onMyAccountButtonClicked();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(String guestName) {
            this.guestNameTextView.setText(guestName);
        }
    }
}
