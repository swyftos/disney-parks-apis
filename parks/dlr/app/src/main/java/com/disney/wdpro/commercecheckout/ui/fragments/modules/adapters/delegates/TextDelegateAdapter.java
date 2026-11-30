package com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters.delegates;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters.delegates.TextDelegateAdapter.TextAlertViewHolder;
import com.disney.wdpro.commercecheckout.ui.model.TextItem;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class TextDelegateAdapter<VH extends TextAlertViewHolder, T extends TextItem> implements c<VH, T> {
    private int layoutId;
    private int textViewId;

    public class TextAlertViewHolder extends f.a {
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

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public VH onCreateViewHolder(ViewGroup viewGroup) {
        return (VH) new TextAlertViewHolder(viewGroup, this.layoutId, null);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(VH vh, T t) {
        vh.getTextView().setText(t.getText());
    }
}
