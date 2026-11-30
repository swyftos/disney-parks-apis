package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonViewHolder;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.util.DelayedClickListener;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ButtonDelegateAdapter<VH extends ButtonViewHolder, T extends ButtonItem> implements com.disney.wdpro.commons.adapter.c<VH, T>, com.disney.wdpro.commons.adapter.a<VH, T> {
    protected ButtonAdapterListener buttonAdapterListener;
    protected int buttonId;
    protected long delayTime;
    protected int layoutId;

    public interface ButtonAdapterListener {
        void onButtonSelected();
    }

    public static class ButtonViewHolder extends RecyclerView.g0 {
        protected long delayTime;
        protected ButtonAdapterListener listener;
        protected View.OnClickListener onClickListener;

        public ButtonViewHolder(ViewGroup viewGroup, int i, ButtonAdapterListener buttonAdapterListener, int i2, long j) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.listener = buttonAdapterListener;
            this.delayTime = j;
            if (i2 == 0) {
                ((RecyclerView.g0) this).itemView.setOnClickListener(getOnClickListener());
            } else {
                ((RecyclerView.g0) this).itemView.findViewById(i2).setOnClickListener(getOnClickListener());
            }
        }

        private View.OnClickListener getOnClickListener() {
            long j = this.delayTime;
            return j > 0 ? new DelayedClickListener(j) { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter.ButtonViewHolder.1
                @Override // com.disney.wdpro.ticketcommerce.ui.util.DelayedClickListener
                protected void fireAction(View view) {
                    ButtonAdapterListener buttonAdapterListener = ButtonViewHolder.this.listener;
                    if (buttonAdapterListener != null) {
                        buttonAdapterListener.onButtonSelected();
                    }
                }
            } : new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$getOnClickListener$0(view);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$getOnClickListener$0(View view) {
            ButtonAdapterListener buttonAdapterListener = this.listener;
            if (buttonAdapterListener != null) {
                buttonAdapterListener.onButtonSelected();
            }
        }
    }

    public ButtonDelegateAdapter(int i, ButtonAdapterListener buttonAdapterListener) {
        this(i, -1, buttonAdapterListener);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ButtonDelegateAdapter(int i, int i2, ButtonAdapterListener buttonAdapterListener) {
        this.layoutId = i;
        this.buttonId = i2;
        this.buttonAdapterListener = buttonAdapterListener;
    }

    public void onBindViewHolderAccessibility(VH vh, T t) {
        int i = this.buttonId;
        if (i != -1) {
            com.disney.wdpro.support.util.b.h(((RecyclerView.g0) vh).itemView.findViewById(i), t.getText());
        }
    }

    public VH onCreateViewHolder(ViewGroup viewGroup) {
        return (VH) new ButtonViewHolder(viewGroup, this.layoutId, this.buttonAdapterListener, this.buttonId, this.delayTime);
    }

    public void onBindViewHolder(VH vh, T t) {
        ((RecyclerView.g0) vh).itemView.setEnabled(t.isEnable());
        ((RecyclerView.g0) vh).itemView.setVisibility(t.isVisible() ? 0 : 8);
        int i = this.buttonId;
        if (i != -1) {
            ((TextView) ((RecyclerView.g0) vh).itemView.findViewById(i)).setText(t.getText());
            ((TextView) ((RecyclerView.g0) vh).itemView.findViewById(this.buttonId)).setEnabled(t.isEnable());
        }
    }

    public ButtonDelegateAdapter(int i, int i2, ButtonAdapterListener buttonAdapterListener, long j) {
        this(i, i2, buttonAdapterListener);
        this.delayTime = j;
    }
}
