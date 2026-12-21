package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.utils.AccessibilityUtils;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class InactiveMinorDelegate implements Delegate<ViewHolder, ChatContact> {
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, ChatContact contact) {
        holder.bind(contact);
    }

    public static class ViewHolder extends BaseMinorViewHolder {
        private final TextView permissionPin;

        public ViewHolder(ViewGroup parent) {
            super(parent);
            this.permissionPin = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.permission_pin);
            ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.permission_pin_container).setVisibility(0);
        }

        @Override // com.disney.cruise.disneycruise.adapters.delegates.BaseMinorViewHolder
        public void bind(final ChatContact contact) {
            super.bind(contact);
            String string = contact.getPin() != null ? contact.getPin().toString() : "0";
            this.permissionPin.setContentDescription(AccessibilityUtils.splitIntoCharacters(string));
            this.permissionPin.setText(string);
        }
    }
}
