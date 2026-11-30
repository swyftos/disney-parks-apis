package com.disney.wdpro.base_sales_ui_lib.views;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketAssignModel;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TicketEditTextAssignViewItem extends TicketAssignViewItem {
    private final Context context;
    private final SelectedTicketProducts selectedTicket;
    private final EditText ticketAssignEditText;
    private final TextView ticketAssignEditTextLabel;
    private final TicketAssignModel ticketAssignModel;
    private final TicketAssignViewItem.TicketAssignViewItemActions ticketAssignViewItemActions;
    private final TextView ticketTitleForAssignment;

    @Deprecated
    public TicketEditTextAssignViewItem(Context context, AttributeSet attributeSet, TicketSalesConfigManager ticketSalesConfigManager, TicketAssignModel ticketAssignModel, TicketAssignViewItem.TicketAssignViewItemActions ticketAssignViewItemActions, SelectedTicketProducts selectedTicketProducts) {
        super(context, attributeSet, ticketSalesConfigManager);
        this.context = context;
        this.ticketAssignModel = ticketAssignModel;
        this.ticketAssignViewItemActions = ticketAssignViewItemActions;
        this.selectedTicket = selectedTicketProducts;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ticket_sales_edit_text_assign_item_view, (ViewGroup) this, true);
        this.ticketTitleForAssignment = (TextView) viewInflate.findViewById(R.id.ticket_title_for_assignment);
        this.ticketAssignEditTextLabel = (TextView) viewInflate.findViewById(R.id.ticket_assign_edit_text_label);
        EditText editText = (EditText) viewInflate.findViewById(R.id.ticket_assign_ticket_edit_text);
        this.ticketAssignEditText = editText;
        editText.setInputType(532576);
        populate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isCharacterAllowed(char c) {
        return Character.isLetter((int) c) || Character.isSpaceChar(c) || '\'' == c || '-' == c;
    }

    private void populate() {
        populateTicketTitleForAssignment(this.ticketTitleForAssignment, this.ticketAssignModel, (DisplayNames) this.selectedTicket.getTicketDisplayNames().c());
        this.ticketAssignEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(56), new InputFilter() { // from class: com.disney.wdpro.base_sales_ui_lib.views.TicketEditTextAssignViewItem.1
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                if (charSequence instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
                    for (int i5 = i2 - 1; i5 >= i; i5--) {
                        if (!TicketEditTextAssignViewItem.isCharacterAllowed(charSequence.charAt(i5))) {
                            spannableStringBuilder.delete(i5, i5 + 1);
                        }
                    }
                    return charSequence;
                }
                StringBuilder sb = new StringBuilder();
                while (i < i2) {
                    Character chValueOf = Character.valueOf(charSequence.charAt(i));
                    if (TicketEditTextAssignViewItem.isCharacterAllowed(charSequence.charAt(i))) {
                        sb.append(chValueOf);
                    }
                    i++;
                }
                return sb.toString();
            }
        }});
        this.ticketAssignEditText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.base_sales_ui_lib.views.TicketEditTextAssignViewItem.2
            private int textLengthBeforeChange;

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String strTrim = editable.toString().trim();
                TicketEditTextAssignViewItem.this.ticketAssignEditTextLabel.setTextColor(strTrim.length() >= 2 ? TicketEditTextAssignViewItem.this.context.getResources().getColor(R.color.disney_blue) : TicketEditTextAssignViewItem.this.context.getResources().getColor(R.color.orange));
                TicketEditTextAssignViewItem.this.ticketAssignModel.getUserDataContainer().getPersonName().setGuestName(strTrim);
                if (strTrim.length() >= 2) {
                    TicketEditTextAssignViewItem.this.ticketAssignViewItemActions.onNameAdded(TicketEditTextAssignViewItem.this.ticketAssignModel);
                } else if (this.textLengthBeforeChange >= 2 && strTrim.length() < 2) {
                    TicketEditTextAssignViewItem.this.ticketAssignViewItemActions.onNameRemoved(TicketEditTextAssignViewItem.this.ticketAssignModel);
                }
                String string = strTrim.length() >= 2 ? TicketEditTextAssignViewItem.this.getContext().getString(R.string.ticket_sales_cd_ticket_assigned_ticket_to, TicketEditTextAssignViewItem.this.ticketTitleForAssignment.getText()) : TicketEditTextAssignViewItem.this.getContext().getString(R.string.ticket_sales_cd_assign_ticket_to, TicketEditTextAssignViewItem.this.ticketTitleForAssignment.getText());
                TicketEditTextAssignViewItem ticketEditTextAssignViewItem = TicketEditTextAssignViewItem.this;
                TicketEditTextAssignViewItem.this.ticketTitleForAssignment.setContentDescription(ticketEditTextAssignViewItem.getUpdatedContentDescriptionString(ticketEditTextAssignViewItem.ticketAssignModel.getAgeGroup(), string));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.textLengthBeforeChange = charSequence.toString().length();
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        if (!this.ticketAssignModel.getUserDataContainer().getPersonName().getFirstName().d() || this.ticketAssignModel.getUserDataContainer().getPersonName().getGuestName().d()) {
            this.ticketAssignEditText.setText((CharSequence) this.ticketAssignModel.getUserDataContainer().getPersonName().getGuestName().g(""));
        } else {
            this.ticketAssignEditText.setText(getName(this.ticketAssignModel.getUserDataContainer()));
        }
    }
}
