package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$plurals;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ContactListAutoCompleteAdapter extends ArrayAdapter {
    private static final long ACCESSIBILITY_DELAY = TimeUnit.SECONDS.toMillis(1);
    private Handler accessibilityHandler;
    private AccessibilityManager accessibilityManager;
    private Runnable accessibilityRunnable;
    private final ChatViewModel chatViewModel;
    private List<Contact> contactList;
    private int itemLayout;
    private ListFilter listFilter;
    private int resultCount;
    private String userInput;

    public ContactListAutoCompleteAdapter(Context context, int resource, ChatViewModel chatViewModel) {
        super(context, resource);
        this.accessibilityHandler = new Handler();
        this.accessibilityRunnable = new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.ContactListAutoCompleteAdapter.1
            @Override // java.lang.Runnable
            public void run() {
                String string;
                if (ContactListAutoCompleteAdapter.this.resultCount > 0) {
                    string = ContactListAutoCompleteAdapter.this.getContext().getResources().getQuantityString(R$plurals.chat_contact_list_with_results_accessibility, ContactListAutoCompleteAdapter.this.resultCount, ContactListAutoCompleteAdapter.this.userInput, Integer.valueOf(ContactListAutoCompleteAdapter.this.resultCount));
                } else {
                    string = ContactListAutoCompleteAdapter.this.getContext().getString(R$string.chat_contact_list_no_result_accessibility, ContactListAutoCompleteAdapter.this.userInput);
                }
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(16384);
                accessibilityEventObtain.getText().add(string);
                ContactListAutoCompleteAdapter.this.accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
            }
        };
        this.itemLayout = resource;
        this.chatViewModel = chatViewModel;
        this.contactList = new ArrayList();
        this.listFilter = new ListFilter();
        this.accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.contactList.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public Contact getItem(int position) {
        return this.contactList.get(position);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        String string;
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(this.itemLayout, parent, false);
        }
        TextView textView = (TextView) convertView.findViewById(R$id.contact_nickname);
        textView.setTextAppearance(getContext(), R$style.TextAppearance_LuxLite_C_4_DB);
        Contact item = getItem(position);
        if (item != null) {
            string = item.getNickname();
        } else {
            string = getContext().getString(R$string.chat_search_no_data_found_message);
        }
        textView.setText(string);
        if (item == null) {
            textView.setClickable(false);
            textView.setTextAppearance(getContext(), R$style.TextAppearance_LuxLite_F_4_DB);
            return convertView;
        }
        textView.setContentDescription(getContext().getString(R$string.chat_contact_list_button_format_accessibility, item.getNickname()));
        if (item.isContactActive()) {
            setStatus(textView, true, R$color.luxlite_active_dark_blue);
            return convertView;
        }
        setStatus(textView, false, R$color.snowball_grey_default);
        return convertView;
    }

    private void setStatus(TextView view, boolean enable, int colorResId) {
        view.setClickable(!enable);
        view.setEnabled(enable);
        view.setTextColor(ContextCompat.getColor(getContext(), colorResId));
    }

    @Override // android.widget.ArrayAdapter, android.widget.Filterable
    public Filter getFilter() {
        return this.listFilter;
    }

    private class ListFilter extends Filter {
        private ListFilter() {
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence input) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (input != null) {
                List<Contact> contactsSearchResult = ContactListAutoCompleteAdapter.this.chatViewModel.getContactsSearchResult(input.toString());
                filterResults.values = contactsSearchResult;
                filterResults.count = contactsSearchResult.size();
            }
            return filterResults;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            Object obj = filterResults.values;
            if (obj != null) {
                ContactListAutoCompleteAdapter.this.contactList = (ArrayList) obj;
                ContactListAutoCompleteAdapter.this.userInput = charSequence.toString();
                ContactListAutoCompleteAdapter.this.resultCount = filterResults.count;
                ContactListAutoCompleteAdapter.this.sendAccessibilityEvent();
                if ((!TextUtils.isDigitsOnly(charSequence) || charSequence.length() >= 6) && ContactListAutoCompleteAdapter.this.contactList.size() == 0) {
                    ContactListAutoCompleteAdapter.this.contactList.add(null);
                }
            }
            ContactListAutoCompleteAdapter.this.notifyDataSetChanged();
        }

        @Override // android.widget.Filter
        public CharSequence convertResultToString(Object resultValue) {
            if (resultValue != null) {
                return ((Contact) resultValue).getNickname();
            }
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendAccessibilityEvent() {
        if (this.accessibilityManager.isEnabled()) {
            this.accessibilityHandler.removeCallbacks(this.accessibilityRunnable);
            this.accessibilityHandler.postDelayed(this.accessibilityRunnable, ACCESSIBILITY_DELAY);
        }
    }
}
