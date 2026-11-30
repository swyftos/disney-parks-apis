package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantDetailsTitleItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ImportantDetailsTitleDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ImportantDetailsTitleViewHolder, ImportantDetailsTitleItem>, com.disney.wdpro.commons.adapter.a<ImportantDetailsTitleViewHolder, ImportantDetailsTitleItem> {
    private ImportantDetailsTitleDelegateListener listener;

    public interface ImportantDetailsTitleDelegateListener {
        void onImportantDetailsTitleSelected();
    }

    public class ImportantDetailsTitleViewHolder extends RecyclerView.g0 {
        private TextView importantDetailsText;
        private LinearLayout importantDetailsTitleBtn;

        public ImportantDetailsTitleViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_important_details_title, viewGroup, false));
            this.importantDetailsTitleBtn = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.btn_important_details);
            this.importantDetailsText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.important_details_text);
            this.importantDetailsTitleBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.ImportantDetailsTitleDelegateAdapter.ImportantDetailsTitleViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int adapterPosition = ImportantDetailsTitleViewHolder.this.getAdapterPosition();
                    if (ImportantDetailsTitleDelegateAdapter.this.listener == null || adapterPosition == -1) {
                        return;
                    }
                    ImportantDetailsTitleDelegateAdapter.this.listener.onImportantDetailsTitleSelected();
                }
            });
        }
    }

    public ImportantDetailsTitleDelegateAdapter(ImportantDetailsTitleDelegateListener importantDetailsTitleDelegateListener) {
        this.listener = importantDetailsTitleDelegateListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(ImportantDetailsTitleViewHolder importantDetailsTitleViewHolder, ImportantDetailsTitleItem importantDetailsTitleItem) {
        com.disney.wdpro.support.util.b.h(importantDetailsTitleViewHolder.importantDetailsText, importantDetailsTitleItem.getText());
    }

    public ImportantDetailsTitleViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ImportantDetailsTitleViewHolder(viewGroup);
    }

    public void onBindViewHolder(ImportantDetailsTitleViewHolder importantDetailsTitleViewHolder, ImportantDetailsTitleItem importantDetailsTitleItem) {
        importantDetailsTitleViewHolder.importantDetailsText.setText(importantDetailsTitleItem.getText());
        importantDetailsTitleViewHolder.importantDetailsTitleBtn.setEnabled(importantDetailsTitleItem.isEnabled());
    }
}
