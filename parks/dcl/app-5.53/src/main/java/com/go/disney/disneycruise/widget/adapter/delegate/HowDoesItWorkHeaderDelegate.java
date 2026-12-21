package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.HowDoesItWorkTitleSectionItem;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class HowDoesItWorkHeaderDelegate implements Delegate<ViewHolder, HowDoesItWorkTitleSectionItem> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, HowDoesItWorkTitleSectionItem howDoesItWorkTitleSectionItem) {
        viewHolder.bind(howDoesItWorkTitleSectionItem);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView description;
        private final TextView title;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_how_does_it_work_header_section, viewGroup, false));
            this.title = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_title);
            this.description = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_description);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(HowDoesItWorkTitleSectionItem howDoesItWorkTitleSectionItem) {
            if (howDoesItWorkTitleSectionItem != null) {
                this.title.setText(howDoesItWorkTitleSectionItem.getTitle());
                this.description.setText(howDoesItWorkTitleSectionItem.getDescription());
            }
        }
    }
}
