package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.go.disney.disneycruise.chat.model.ChatContact;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class BaseMinorViewHolder extends RecyclerView.ViewHolder {
    protected final TextView name;

    public BaseMinorViewHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R$layout.minor_activation_view, parent, false));
        this.name = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.name);
    }

    public void bind(final ChatContact contact) {
        this.name.setText(contact.getNickname());
    }
}
