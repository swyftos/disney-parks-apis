package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.model.DashboardSubtitleItem;
import com.disney.wdpro.commons.adapter.DelegateAdapter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SubtitleSectionDelegate implements DelegateAdapter<ViewHolder, DashboardSubtitleItem> {
    private SubtitleClickListener clickListener;

    public interface SubtitleClickListener {
        void onSubtitleClicked(String subtitle);
    }

    public SubtitleSectionDelegate(SubtitleClickListener listener) {
        this.clickListener = listener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, DashboardSubtitleItem text) {
        holder.bind(text);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView subtitleTextView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.dashboard_subtitle_item, parent, false));
            this.subtitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.dashboard_subtitle);
        }

        public void bind(final DashboardSubtitleItem subtitle) {
            this.subtitleTextView.setText(subtitle.getText());
            ((RecyclerView.ViewHolder) this).itemView.setBackgroundColor(subtitle.getBackgroundColor());
            this.subtitleTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.SubtitleSectionDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(subtitle, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(DashboardSubtitleItem dashboardSubtitleItem, View view) {
            if (SubtitleSectionDelegate.this.clickListener != null) {
                SubtitleSectionDelegate.this.clickListener.onSubtitleClicked(dashboardSubtitleItem.getText());
            }
        }
    }
}
