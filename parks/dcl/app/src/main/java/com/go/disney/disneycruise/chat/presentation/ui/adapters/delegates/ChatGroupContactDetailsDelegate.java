package com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.model.ChatGroupContactDetails;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: classes5.dex */
public class ChatGroupContactDetailsDelegate implements Delegate<ViewHolder, ChatGroupContactDetails> {
    private int listSize;

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, ChatGroupContactDetails chatGroupContactDetails) {
        holder.bind(chatGroupContactDetails);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView nickname;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_chat_group_member_list_item, parent, false));
            this.nickname = (TextView) this.itemView.findViewById(R$id.chat_group_members_list_item);
        }

        public void bind(ChatGroupContactDetails chatGroupContactDetails) {
            this.nickname.setText(chatGroupContactDetails.getNickname());
            this.nickname.setTextColor(chatGroupContactDetails.isJoinedGroupStatus() ? this.itemView.getContext().getResources().getColor(R$color.luxlite_active_dark_blue) : this.itemView.getResources().getColor(R$color.chat_gray_color));
            this.nickname.setContentDescription(this.itemView.getResources().getString(R$string.accessibility_chat_group_contact_details_list, chatGroupContactDetails.getNickname(), Integer.valueOf(getAdapterPosition() + 1), Integer.valueOf(ChatGroupContactDetailsDelegate.this.listSize)));
        }
    }

    public void setListSize(int size) {
        this.listSize = size;
    }
}
