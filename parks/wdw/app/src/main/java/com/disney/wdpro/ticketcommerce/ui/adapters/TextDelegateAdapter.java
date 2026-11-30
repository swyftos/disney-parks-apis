package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.ui.adapters.TextDelegateAdapter.TextAlertViewHolder;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class TextDelegateAdapter<VH extends TextAlertViewHolder, T extends TextItem> implements com.disney.wdpro.commons.adapter.c<VH, T> {
    private int layoutId;
    private int textViewId;

    public class TextAlertViewHolder extends com.disney.wdpro.commons.adapter.f.a {
        private TextView textView;

        public TextAlertViewHolder(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
            super(viewGroup, i, onClickListener);
            this.textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(TextDelegateAdapter.this.textViewId);
        }

        public TextView getTextView() {
            return this.textView;
        }
    }

    public TextDelegateAdapter(int i, int i2) {
        this.layoutId = i;
        this.textViewId = i2;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public VH onCreateViewHolder(ViewGroup viewGroup) {
        return (VH) new TextAlertViewHolder(viewGroup, this.layoutId, null);
    }

    public void onBindViewHolder(VH vh, T t) {
        vh.getTextView().setText(t.getText());
    }
}
