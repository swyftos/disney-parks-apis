package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DashboardKeepUpToDateDelegate implements Delegate<ViewHolder, Void> {
    private GoToSettingsListener goToSettingsListener;

    public interface GoToSettingsListener {
        void onGoToSettingsClicked();
    }

    public DashboardKeepUpToDateDelegate(GoToSettingsListener goToSettingsListener) {
        this.goToSettingsListener = goToSettingsListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.keep_up_to_date, parent, false));
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Void aVoid) {
        holder.goToSettingsButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.DashboardKeepUpToDateDelegate.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DashboardKeepUpToDateDelegate.this.goToSettingsListener.onGoToSettingsClicked();
            }
        });
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private Button goToSettingsButton;

        public ViewHolder(View itemView) {
            super(itemView);
            this.goToSettingsButton = (Button) itemView.findViewById(R.id.btn_primary);
        }
    }
}
