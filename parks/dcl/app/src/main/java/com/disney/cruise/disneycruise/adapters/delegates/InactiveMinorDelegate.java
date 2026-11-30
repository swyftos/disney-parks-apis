package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.utils.AccessibilityUtils;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: classes3.dex */
public class InactiveMinorDelegate implements Delegate<ViewHolder, ChatContact> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, ChatContact contact) {
        holder.bind(contact);
    }

    public static class ViewHolder extends BaseMinorViewHolder {
        private final TextView permissionPin;

        public ViewHolder(ViewGroup parent) {
            super(parent);
            this.permissionPin = (TextView) this.itemView.findViewById(R$id.permission_pin);
            this.itemView.findViewById(R$id.permission_pin_container).setVisibility(0);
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
