package com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.feature.R;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FooterSectionDelegate implements Delegate<ViewHolder, Void> {
    private OnInteractionListener listener;

    public interface OnInteractionListener {
        void onHelpButtonClicked();

        void onPrivacyLegalButtonClicked();
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Void ignore) {
    }

    public void setOnInteractionListener(OnInteractionListener listener) {
        this.listener = listener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final Button helpButton;
        private final Button privacyLegalButton;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_dashboard_footer_section, parent, false));
            Button button = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.helpButton);
            this.helpButton = button;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter.FooterSectionDelegate.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (FooterSectionDelegate.this.listener != null) {
                        FooterSectionDelegate.this.listener.onHelpButtonClicked();
                    }
                }
            });
            Button button2 = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.privacyLegalButton);
            this.privacyLegalButton = button2;
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter.FooterSectionDelegate.ViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (FooterSectionDelegate.this.listener != null) {
                        FooterSectionDelegate.this.listener.onPrivacyLegalButtonClicked();
                    }
                }
            });
        }
    }
}
