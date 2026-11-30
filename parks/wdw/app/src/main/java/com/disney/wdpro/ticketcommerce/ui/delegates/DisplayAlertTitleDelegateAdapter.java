package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.DisplayAlertTitleItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class DisplayAlertTitleDelegateAdapter implements com.disney.wdpro.commons.adapter.c<DisplayAlertViewHolder, DisplayAlertTitleItem> {
    protected int layoutId;

    public class DisplayAlertViewHolder extends RecyclerView.g0 {
        private TextView displayAlertText;

        public DisplayAlertViewHolder(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.displayAlertText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.display_alert_text);
        }
    }

    public DisplayAlertTitleDelegateAdapter(int i) {
        this.layoutId = i;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public DisplayAlertViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new DisplayAlertViewHolder(viewGroup, this.layoutId);
    }

    public void onBindViewHolder(DisplayAlertViewHolder displayAlertViewHolder, DisplayAlertTitleItem displayAlertTitleItem) {
        displayAlertViewHolder.displayAlertText.setText(displayAlertTitleItem.getText());
    }
}
