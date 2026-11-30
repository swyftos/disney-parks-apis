package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.AssignTicketItem;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.AssignTicketsModulePresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView;
import com.disney.wdpro.commercecheckout.util.InputFilterDictionarySuggestion;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.squareup.picasso.Picasso;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes35.dex */
public class AssignTicketsModuleView implements ReviewAndPurchaseBaseView<AssignTicketsModulePresenter> {
    private static final int MAX_LENGTH_FOR_NAMES = 36;
    private LinearLayout assignTicketsLayout;
    private AssignTicketsModulePresenter assignTicketsModulePresenter;
    private View assignTicketsView;
    private CheckoutResourceManager checkoutResourceManager;
    private Context context;
    private String subHeaderTitle;

    public class AssignTicketViewItem {
        private final FloatLabelTextField assignTicketEditTextFirstName;
        private final FloatLabelTextField assignTicketEditTextLastName;
        private AssignTicketItem assignTicketItem;
        private final LinearLayout assignTicketModuleLayout;
        private final TextView assignTicketSubTitleView;
        private final TextView assignTicketTextView;
        private final TextView assignTicketTitleView;
        private final ImageView avatar;
        private final LinearLayout itemAssignTicketLayout;
        private final View itemView;

        private class AssignTicketTextWatcher implements TextWatcher {
            static final int FIRST_NAME = 2;
            static final int FULL_NAME = 1;
            static final int LAST_NAME = 3;
            private final int inputFieldType;
            private int textLengthBeforeChange;

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String strTrim = editable.toString().trim();
                AssignTicketViewItem.this.assignTicketSubTitleView.setTextColor(AssignTicketsModuleView.this.assignTicketsModulePresenter.getTicketSubTitleColor(strTrim));
                int i = this.inputFieldType;
                if (i == 1) {
                    AssignTicketsModuleView.this.assignTicketsModulePresenter.setFullNameToAssignedTicketItem(AssignTicketViewItem.this.assignTicketItem, strTrim, AssignTicketViewItem.this.assignTicketTextView.getText().toString(), this.textLengthBeforeChange);
                } else if (i == 2) {
                    AssignTicketViewItem.this.assignTicketItem.setFirstName(strTrim);
                } else if (i == 3) {
                    AssignTicketViewItem.this.assignTicketItem.setLastName(strTrim);
                }
                AssignTicketViewItem.this.assignTicketTitleView.setContentDescription(AssignTicketsModuleView.this.assignTicketsModulePresenter.getTicketTitleContentDescription(strTrim, AssignTicketViewItem.this.assignTicketTitleView.getText().toString(), AssignTicketViewItem.this.assignTicketItem.getAgeGroup()));
                AssignTicketsModuleView.this.assignTicketsModulePresenter.reloadView();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.textLengthBeforeChange = charSequence.toString().length();
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            private AssignTicketTextWatcher(int i) {
                this.inputFieldType = i;
            }
        }

        public AssignTicketViewItem(AssignTicketItem assignTicketItem) {
            this.assignTicketItem = assignTicketItem;
            View viewInflate = LayoutInflater.from(AssignTicketsModuleView.this.assignTicketsView.getContext()).inflate(R.layout.item_assign_ticket, (ViewGroup) null, false);
            this.itemView = viewInflate;
            this.assignTicketTitleView = (TextView) viewInflate.findViewById(R.id.assign_ticket_ticket_title);
            this.assignTicketSubTitleView = (TextView) viewInflate.findViewById(R.id.assign_ticket_sub_header);
            FloatLabelTextField floatLabelTextFieldFindViewById = viewInflate.findViewById(R.id.assign_ticket_edit_text_first_name);
            this.assignTicketEditTextFirstName = floatLabelTextFieldFindViewById;
            FloatLabelTextField floatLabelTextFieldFindViewById2 = viewInflate.findViewById(R.id.assign_ticket_edit_text_last_name);
            this.assignTicketEditTextLastName = floatLabelTextFieldFindViewById2;
            TextView textView = (TextView) viewInflate.findViewById(R.id.assign_ticket_text_view);
            this.assignTicketTextView = textView;
            this.assignTicketModuleLayout = (LinearLayout) viewInflate.findViewById(R.id.assign_ticket_layout);
            this.avatar = (ImageView) viewInflate.findViewById(R.id.avatar_image);
            this.itemAssignTicketLayout = (LinearLayout) viewInflate.findViewById(R.id.item_assign_ticket_layout);
            floatLabelTextFieldFindViewById.getEditText().addTextChangedListener(new AssignTicketTextWatcher(2));
            floatLabelTextFieldFindViewById2.getEditText().addTextChangedListener(new AssignTicketTextWatcher(3));
            textView.addTextChangedListener(new AssignTicketTextWatcher(1));
            bindView();
        }

        private void bindView() {
            if (AssignTicketsModuleView.this.assignTicketsModulePresenter.shouldShowAvatar()) {
                Picasso.get().load(this.assignTicketItem.getAvatarURL()).placeholder(com.disney.wdpro.family_and_friends_ui.R.drawable.default_avatar).error(com.disney.wdpro.family_and_friends_ui.R.drawable.default_avatar).fit().transform(new com.disney.wdpro.support.widget.b()).into(this.avatar);
                this.assignTicketItem.setWithFriendsAndFamily(true);
                setMarginsForItemAssignLinearLayoutWDW(AssignTicketsModuleView.this.context, true);
                this.assignTicketSubTitleView.setText(AssignTicketsModuleView.this.subHeaderTitle);
            } else {
                this.avatar.setVisibility(8);
                this.assignTicketModuleLayout.setPadding(0, 0, 0, 0);
                this.assignTicketItem.setWithFriendsAndFamily(false);
                setMarginsForItemAssignLinearLayoutWDW(AssignTicketsModuleView.this.context, false);
                this.assignTicketSubTitleView.setVisibility(8);
            }
            AssignTicketsModuleView.this.assignTicketsModulePresenter.generateAssignTicketTitle(this.assignTicketItem);
            this.assignTicketTitleView.setText(this.assignTicketItem.getTicketName());
            if (this.assignTicketItem.isWithFriendsAndFamily()) {
                this.assignTicketTextView.setFilters(getInputFilter());
                this.assignTicketTextView.setText(this.assignTicketItem.getFullName());
                this.assignTicketModuleLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$bindView$0(view);
                    }
                });
                return;
            }
            this.assignTicketTextView.setVisibility(8);
            this.assignTicketEditTextFirstName.setVisibility(0);
            this.assignTicketEditTextFirstName.getEditText().setFilters(getInputFilter());
            this.assignTicketEditTextFirstName.setText(this.assignTicketItem.getFirstName());
            this.assignTicketEditTextLastName.setVisibility(0);
            this.assignTicketEditTextLastName.setText(this.assignTicketItem.getLastName());
            this.assignTicketEditTextLastName.getEditText().setFilters(getInputFilter());
            this.assignTicketEditTextFirstName.setLabel(AssignTicketsModuleView.this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.FIRST_NAME_LABEL));
            this.assignTicketEditTextFirstName.setErrorMessage(AssignTicketsModuleView.this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.FIRST_NAME_ERROR_MESSAGE));
            this.assignTicketEditTextLastName.setLabel(AssignTicketsModuleView.this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.LAST_NAME_LABEL));
            this.assignTicketEditTextLastName.setErrorMessage(AssignTicketsModuleView.this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.LAST_NAME_ERROR_MESSAGE));
            this.assignTicketSubTitleView.setTextColor(AssignTicketsModuleView.this.assignTicketsModulePresenter.getTicketSubTitleColor(this.assignTicketItem.getFirstName() + " " + this.assignTicketItem.getLastName()));
        }

        private InputFilter[] getInputFilter() {
            return new InputFilter[]{new InputFilterDictionarySuggestion(), new InputFilter.LengthFilter(AssignTicketsModuleView.MAX_LENGTH_FOR_NAMES)};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bindView$0(View view) {
            AssignTicketsModuleView.this.assignTicketsModulePresenter.launchFriendsAndFamily(this.assignTicketItem);
        }

        private void setMarginsForItemAssignLinearLayoutWDW(Context context, boolean z) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (z) {
                layoutParams.setMargins((int) context.getResources().getDimension(R.dimen.margin_normal), (int) context.getResources().getDimension(R.dimen.margin_large), (int) context.getResources().getDimension(R.dimen.margin_normal), (int) context.getResources().getDimension(R.dimen.margin_normal));
                this.assignTicketModuleLayout.setPadding((int) context.getResources().getDimension(R.dimen.margin_large), 0, 0, 0);
            } else {
                layoutParams.setMargins(0, (int) context.getResources().getDimension(R.dimen.margin_normal), 0, 0);
            }
            this.itemAssignTicketLayout.setLayoutParams(layoutParams);
        }

        public View getItemView() {
            return this.itemView;
        }
    }

    private void addAssignTicket(AssignTicketItem assignTicketItem) {
        this.assignTicketsLayout.addView(new AssignTicketViewItem(assignTicketItem).getItemView());
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void hide() {
        this.assignTicketsView.setVisibility(8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void inflate(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        this.context = context;
        View viewFindViewById = LayoutInflater.from(context).inflate(R.layout.assign_tickets_module_view, viewGroup, true).findViewById(R.id.assign_tickets_module_view_container);
        this.assignTicketsView = viewFindViewById;
        this.assignTicketsLayout = (LinearLayout) viewFindViewById.findViewById(R.id.assign_tickets_layout);
        this.assignTicketsView.setVisibility(8);
        this.assignTicketsModulePresenter.onViewInflated();
    }

    public void setAssignTicketsHeader(String str) {
        ((TextView) this.assignTicketsView.findViewById(R.id.assign_tickets_header)).setText(str);
        TextView textView = (TextView) this.assignTicketsView.findViewById(R.id.assign_tickets_subtitle);
        if (this.assignTicketsModulePresenter.isShowDisclaimerUnderAssignTickets()) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    public void setAssignTicketsList(List<AssignTicketItem> list) {
        this.assignTicketsLayout.removeAllViews();
        Iterator<AssignTicketItem> it = list.iterator();
        while (it.hasNext()) {
            addAssignTicket(it.next());
        }
    }

    public void setAssignTicketsSubHeader(String str) {
        this.subHeaderTitle = str;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void show() {
        this.assignTicketsView.setVisibility(0);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void init(AssignTicketsModulePresenter assignTicketsModulePresenter, CheckoutResourceManager checkoutResourceManager) {
        this.assignTicketsModulePresenter = assignTicketsModulePresenter;
        this.checkoutResourceManager = checkoutResourceManager;
    }
}
