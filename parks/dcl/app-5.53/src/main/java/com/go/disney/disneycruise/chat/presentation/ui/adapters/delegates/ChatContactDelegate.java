package com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatContactDelegate implements Delegate<ViewHolder, Contact> {
    private int inStateroomContactsCount;
    private OnContactSelectedListener listener;
    private int notInStateroomContactsCount;
    private List<Contact> selectedContacts;

    public interface OnContactSelectedListener {
        void onContactDeselected(Contact contact);

        void onContactSelected(Contact contact);
    }

    public ChatContactDelegate(OnContactSelectedListener listener) {
        this.listener = listener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Contact contact) {
        holder.bind(contact);
    }

    public void setContactsCount(int inStateroomCount, int notInStateRoomCount) {
        this.inStateroomContactsCount = inStateroomCount;
        this.notInStateroomContactsCount = notInStateRoomCount;
    }

    public void setSelectedContacts(List<Contact> selectedContacts) {
        this.selectedContacts = selectedContacts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isContactSelected(Contact contact) {
        List<Contact> list = this.selectedContacts;
        return list != null && list.contains(contact);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView contactNicknameTextView;
        private CheckBox contactSelectedCheckBox;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_chat_contact_delegate, parent, false));
            this.contactNicknameTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.nickname_text_view);
            this.contactSelectedCheckBox = (CheckBox) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.contact_selected_checkbox);
        }

        public void bind(final Contact contact) {
            this.contactNicknameTextView.setText(contact.getNickname());
            this.contactSelectedCheckBox.setEnabled(contact.isContactActive());
            this.contactSelectedCheckBox.setChecked(ChatContactDelegate.this.isContactSelected(contact));
            this.contactSelectedCheckBox.setClickable(false);
            this.contactSelectedCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatContactDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    this.f$0.lambda$bind$0(contact, compoundButton, z);
                }
            });
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatContactDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$1(view);
                }
            });
            initAccessibility(contact);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(Contact contact, CompoundButton compoundButton, boolean z) {
            if (ChatContactDelegate.this.listener != null) {
                if (z) {
                    ChatContactDelegate.this.listener.onContactSelected(contact);
                } else {
                    ChatContactDelegate.this.listener.onContactDeselected(contact);
                }
            }
            this.contactSelectedCheckBox.sendAccessibilityEvent(32768);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1(View view) {
            if (this.contactSelectedCheckBox.isEnabled()) {
                CheckBox checkBox = this.contactSelectedCheckBox;
                checkBox.setChecked(!checkBox.isChecked());
            }
        }

        private void initAccessibility(Contact contact) {
            int adapterPosition;
            int i;
            ((RecyclerView.ViewHolder) this).itemView.setImportantForAccessibility(2);
            if (contact.getStateroom() != 0) {
                adapterPosition = getAdapterPosition() + 1;
                i = ChatContactDelegate.this.inStateroomContactsCount;
            } else {
                adapterPosition = getAdapterPosition() - ChatContactDelegate.this.inStateroomContactsCount;
                i = ChatContactDelegate.this.notInStateroomContactsCount;
            }
            this.contactSelectedCheckBox.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.accessibility_chat_add_contacts_contact, contact.getNickname(), Integer.valueOf(adapterPosition), Integer.valueOf(i)));
        }
    }
}
