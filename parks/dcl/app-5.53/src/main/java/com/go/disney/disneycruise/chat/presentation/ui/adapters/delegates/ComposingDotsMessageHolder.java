package com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ComposingDotsMessageHolder extends RecyclerView.ViewHolder {
    TextView textView;

    public ComposingDotsMessageHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R$layout.chat_composing_message_view, parent, false));
        this.textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.dots);
    }

    public void bind(ChatItemMessage message) {
        if (TextUtils.isEmpty(message.getMessage())) {
            return;
        }
        this.textView.setText(message.getMessage());
    }
}
