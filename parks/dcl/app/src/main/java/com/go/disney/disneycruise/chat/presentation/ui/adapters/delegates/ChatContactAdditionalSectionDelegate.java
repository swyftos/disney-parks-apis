package com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$plurals;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: classes5.dex */
public class ChatContactAdditionalSectionDelegate implements Delegate<ViewHolder, Boolean> {
    private int notInStateroomContactsCount;

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Boolean showDivider) {
        holder.bind(showDivider.booleanValue());
    }

    public void setContactsCount(int count) {
        this.notInStateroomContactsCount = count;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private View dividerView;
        private TextView titleTextView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_chat_contact_section_header_delegate, parent, false));
            this.titleTextView = (TextView) this.itemView.findViewById(R$id.title_text_view);
            this.dividerView = this.itemView.findViewById(R$id.divider_view);
        }

        public void bind(boolean showDivider) {
            this.titleTextView.setText(R$string.chat_add_contacts_additional_section_title);
            this.dividerView.setVisibility(showDivider ? 0 : 8);
            initAccessibility();
        }

        private void initAccessibility() {
            this.titleTextView.setContentDescription(this.itemView.getContext().getResources().getQuantityString(R$plurals.accessibility_chat_add_contacts_additional_contacts_header, ChatContactAdditionalSectionDelegate.this.notInStateroomContactsCount, Integer.valueOf(ChatContactAdditionalSectionDelegate.this.notInStateroomContactsCount)));
        }
    }
}
