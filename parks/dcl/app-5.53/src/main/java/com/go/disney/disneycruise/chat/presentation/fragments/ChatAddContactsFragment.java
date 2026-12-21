package com.go.disney.disneycruise.chat.presentation.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.ChatContactsAdapter;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatContactDelegate;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatAddContactsViewModel;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatAddContactsFragment extends DclFragment implements ChatContactDelegate.OnContactSelectedListener {
    private ChatContactsAdapter adapter;
    private ChatAddContactsViewModel chatAddContactsViewModel;
    private RecyclerView contactsRecyclerView;
    private Button doneButton;
    private TextView emptyState;

    public static ChatAddContactsFragment newInstance() {
        return new ChatAddContactsFragment();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.adapter = new ChatContactsAdapter(this);
        this.chatAddContactsViewModel = (ChatAddContactsViewModel) ViewModelProviders.of(this, ((ChatComponentProvider) getActivity().getApplication()).getChatComponent().provideChatAddContactsViewModelFactory()).get(ChatAddContactsViewModel.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_chat_add_contacts, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.chat_contacts_recycler_view);
        this.contactsRecyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        this.contactsRecyclerView.setAdapter(this.adapter);
        this.emptyState = (TextView) view.findViewById(R$id.chat_contacts_empty_state);
        this.doneButton = (Button) view.findViewById(R$id.done_button);
        view.findViewById(R$id.done_button).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatAddContactsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$0(view2);
            }
        });
        this.chatAddContactsViewModel.getContactsLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.ChatAddContactsFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$1((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        this.chatAddContactsViewModel.storeSelectedContacts();
        getActivity().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(List list) {
        this.adapter.setItems(list, this.chatAddContactsViewModel.getSelectedContacts());
        this.emptyState.setVisibility(list.isEmpty() ? 0 : 8);
        this.doneButton.setVisibility(list.isEmpty() ? 8 : 0);
        this.contactsRecyclerView.setVisibility(list.isEmpty() ? 8 : 0);
    }

    @Override // com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatContactDelegate.OnContactSelectedListener
    public void onContactSelected(Contact contact) {
        this.chatAddContactsViewModel.onContactSelected(contact);
    }

    @Override // com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.ChatContactDelegate.OnContactSelectedListener
    public void onContactDeselected(Contact contact) {
        this.chatAddContactsViewModel.onContactDeselected(contact);
    }
}
