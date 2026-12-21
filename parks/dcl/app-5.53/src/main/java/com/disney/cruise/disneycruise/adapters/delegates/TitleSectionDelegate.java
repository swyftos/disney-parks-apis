package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.model.DashboardTitleItem;
import com.disney.wdpro.commons.adapter.DelegateAdapter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class TitleSectionDelegate implements DelegateAdapter<ViewHolder, DashboardTitleItem> {
    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, DashboardTitleItem text) {
        holder.bind(text);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView titleTextView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.dashboard_title_item, parent, false));
            this.titleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.dashboard_title);
        }

        public void bind(final DashboardTitleItem title) {
            this.titleTextView.setText(title.getText());
            ((RecyclerView.ViewHolder) this).itemView.setBackgroundColor(title.getBackgroundColor());
            ViewCompat.setAccessibilityDelegate(this.titleTextView, new AccessibilityDelegateCompat() { // from class: com.disney.cruise.disneycruise.adapters.delegates.TitleSectionDelegate.ViewHolder.1
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setHeading(title.isMarkTitleAsHeading());
                }
            });
        }
    }
}
