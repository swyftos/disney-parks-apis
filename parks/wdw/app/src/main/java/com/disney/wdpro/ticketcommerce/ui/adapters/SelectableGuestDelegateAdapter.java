package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectableGuestItem;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class SelectableGuestDelegateAdapter implements com.disney.wdpro.commons.adapter.c<SelectableGuestViewHolder, SelectableGuestItem> {
    private final CouchbaseResourceManager couchbaseResourceManager;
    private final boolean isTicketUpgrade;
    private OnSelectableGuestItemCheckedListener onSelectableGuestItemCheckedListener;

    public interface OnSelectableGuestItemCheckedListener {
        void onCheckedChanged(boolean z, int i);
    }

    public class SelectableGuestViewHolder extends com.disney.wdpro.support.section.b {
        private TextView age;
        private ImageView avatarImage;
        private CheckBox checkBox;
        private View fadeView;
        private RelativeLayout itemGuestLayout;
        private TextView passHolderName;
        private RelativeLayout passholderLayout;

        public SelectableGuestViewHolder(ViewGroup viewGroup) {
            super(viewGroup, R.layout.item_guest_party_select);
            this.itemGuestLayout = (RelativeLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_guest_layout);
            CheckBox checkBox = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(R.id.checkbox_select_user_item);
            this.checkBox = checkBox;
            checkBox.setOnCheckedChangeListener(null);
            this.checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$new$0(view);
                }
            });
            final com.disney.wdpro.support.util.b bVarU = com.disney.wdpro.support.util.b.u(viewGroup.getContext());
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$new$1(bVarU, view);
                }
            });
            this.avatarImage = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.image_avatar);
            this.passHolderName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_fullname);
            this.age = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_age);
            this.passholderLayout = (RelativeLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.passholder_layout);
            this.fadeView = ((RecyclerView.g0) this).itemView.findViewById(R.id.fade_view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            int adapterPosition = getAdapterPosition();
            if (SelectableGuestDelegateAdapter.this.onSelectableGuestItemCheckedListener == null || -1 == adapterPosition) {
                return;
            }
            SelectableGuestDelegateAdapter.this.onSelectableGuestItemCheckedListener.onCheckedChanged(this.checkBox.isChecked(), adapterPosition);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$1(com.disney.wdpro.support.util.b bVar, View view) {
            if (!this.checkBox.isChecked() || bVar.x()) {
                int adapterPosition = getAdapterPosition();
                if (SelectableGuestDelegateAdapter.this.onSelectableGuestItemCheckedListener == null || -1 == adapterPosition) {
                    return;
                }
                SelectableGuestDelegateAdapter.this.onSelectableGuestItemCheckedListener.onCheckedChanged(!this.checkBox.isChecked(), getAdapterPosition());
            }
        }
    }

    public SelectableGuestDelegateAdapter(CouchbaseResourceManager couchbaseResourceManager, boolean z) {
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.isTicketUpgrade = z;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void setOnSelectableGuestItemCheckedListener(OnSelectableGuestItemCheckedListener onSelectableGuestItemCheckedListener) {
        this.onSelectableGuestItemCheckedListener = onSelectableGuestItemCheckedListener;
    }

    public SelectableGuestViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new SelectableGuestViewHolder(viewGroup);
    }

    public void onBindViewHolder(SelectableGuestViewHolder selectableGuestViewHolder, SelectableGuestItem selectableGuestItem) {
        String partySelectString;
        Context context = ((RecyclerView.g0) selectableGuestViewHolder).itemView.getContext();
        boolean zIsLoggedInUser = selectableGuestItem.isLoggedInUser();
        String avatarURL = selectableGuestItem.getAvatarURL();
        if (selectableGuestItem.isShowAvatar()) {
            com.disney.wdpro.support.util.f.a(selectableGuestViewHolder.avatarImage, avatarURL, R.drawable.defaut_avatar_selector);
        } else {
            selectableGuestViewHolder.avatarImage.setVisibility(8);
            selectableGuestViewHolder.passholderLayout.setPadding(0, 0, 0, 0);
        }
        String fullName = selectableGuestItem.getFullName();
        if (zIsLoggedInUser) {
            fullName = StringUtils.join(" ", Arrays.asList(fullName, this.couchbaseResourceManager.getPartySelectString(CouchbaseResourceConstants.ME, this.isTicketUpgrade)));
        }
        TextView textView = selectableGuestViewHolder.passHolderName;
        if (fullName.equals("")) {
            fullName = context.getString(R.string.ticket_sales_unassigned);
        }
        textView.setText(fullName);
        if (AgeGroup.fromString(selectableGuestItem.getAge()) == AgeGroup.CHILD) {
            partySelectString = this.couchbaseResourceManager.getPartySelectString(CouchbaseResourceConstants.CHILD_AGE, this.isTicketUpgrade);
        } else {
            partySelectString = this.couchbaseResourceManager.getPartySelectString(CouchbaseResourceConstants.ADULT_AGE, this.isTicketUpgrade);
        }
        selectableGuestViewHolder.age.setText(partySelectString);
        selectableGuestViewHolder.checkBox.setEnabled(true);
        selectableGuestViewHolder.checkBox.setChecked(selectableGuestItem.isChecked());
        selectableGuestViewHolder.checkBox.setButtonDrawable(R.drawable.selector_checkbox_btn);
        selectableGuestViewHolder.passholderLayout.setEnabled(selectableGuestItem.isEnabled());
        if (selectableGuestItem.isShowFade()) {
            selectableGuestViewHolder.fadeView.setVisibility(0);
            selectableGuestViewHolder.passholderLayout.setClickable(false);
        } else {
            selectableGuestViewHolder.fadeView.setVisibility(8);
            selectableGuestViewHolder.passholderLayout.setClickable(true);
        }
    }
}
