package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.ContinueButtonItem;
import com.disney.wdpro.ticketcommerce.ui.util.DelayedClickListener;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ContinueButtonDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ContinueButtonViewHolder, ContinueButtonItem>, com.disney.wdpro.commons.adapter.a<ContinueButtonViewHolder, ContinueButtonItem> {
    private ContinueButtonDelegateListener listener;

    public interface ContinueButtonDelegateListener {
        void onContinueButtonSelected(int i);
    }

    public class ContinueButtonViewHolder extends RecyclerView.g0 {
        private static final long TIME_TO_REACTIVATE = 2000;
        private TextView button;

        public ContinueButtonViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_cta_continue_button, viewGroup, false));
            TextView textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.btn_continue);
            this.button = textView;
            textView.setOnClickListener(new DelayedClickListener(2000L) { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.ContinueButtonDelegateAdapter.ContinueButtonViewHolder.1
                @Override // com.disney.wdpro.ticketcommerce.ui.util.DelayedClickListener
                protected void fireAction(View view) {
                    int adapterPosition = ContinueButtonViewHolder.this.getAdapterPosition();
                    if (ContinueButtonDelegateAdapter.this.listener == null || adapterPosition == -1) {
                        return;
                    }
                    ContinueButtonDelegateAdapter.this.listener.onContinueButtonSelected(ContinueButtonViewHolder.this.getAdapterPosition());
                }
            });
        }
    }

    public ContinueButtonDelegateAdapter(ContinueButtonDelegateListener continueButtonDelegateListener) {
        this.listener = continueButtonDelegateListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(ContinueButtonViewHolder continueButtonViewHolder, ContinueButtonItem continueButtonItem) {
        com.disney.wdpro.support.util.b.h(continueButtonViewHolder.button, continueButtonItem.getText());
    }

    public ContinueButtonViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ContinueButtonViewHolder(viewGroup);
    }

    public void onBindViewHolder(ContinueButtonViewHolder continueButtonViewHolder, ContinueButtonItem continueButtonItem) {
        continueButtonViewHolder.button.setText(continueButtonItem.getText());
        continueButtonViewHolder.button.setEnabled(continueButtonItem.isEnabled());
    }
}
