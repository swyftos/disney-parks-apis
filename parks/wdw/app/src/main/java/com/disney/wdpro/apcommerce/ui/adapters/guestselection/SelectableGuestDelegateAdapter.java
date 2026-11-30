package com.disney.wdpro.apcommerce.ui.adapters.guestselection;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.fragments.ReservationTransferScreenFragment;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestWithAgeItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.section.b;
import com.disney.wdpro.support.util.f;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class SelectableGuestDelegateAdapter implements c<SelectableGuestViewHolder, SelectableGuestItem> {
    private OnChangePassListener onChangePassListener;
    private OnSelectableGuestItemCheckedListener onSelectableGuestItemCheckedListener;
    private OnUpdateAgeListener onUpdateAgeListener;
    private final PassesResourceManager passesResourceManager;

    public interface OnChangePassListener {
        void onChangePassListener(int i);
    }

    public interface OnSelectableGuestItemCheckedListener {
        void onCheckedChanged(boolean z, int i);
    }

    public interface OnUpdateAgeListener {
        void onUpdateAgeListener(int i);
    }

    public class SelectableGuestViewHolder extends b {
        public TextView age;
        public TextView annualPassType;
        public ImageView avatarImage;
        public TextView changePass;
        public CheckBox checkBox;
        public TextView expireDate;
        public TextView passHolderName;
        public RelativeLayout passholderLayout;
        public TextView updateAgeCTA;
        public TextView valueApplied;

        public SelectableGuestViewHolder(ViewGroup viewGroup) {
            super(viewGroup, R.layout.item_guest);
            CheckBox checkBox = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(R.id.checkbox_select_user_item);
            this.checkBox = checkBox;
            checkBox.setOnCheckedChangeListener(null);
            final com.disney.wdpro.support.util.b bVarU = com.disney.wdpro.support.util.b.u(viewGroup.getContext());
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.guestselection.SelectableGuestDelegateAdapter.SelectableGuestViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!SelectableGuestViewHolder.this.checkBox.isChecked() || bVarU.x()) {
                        int adapterPosition = SelectableGuestViewHolder.this.getAdapterPosition();
                        if (SelectableGuestDelegateAdapter.this.onSelectableGuestItemCheckedListener == null || -1 == adapterPosition) {
                            return;
                        }
                        SelectableGuestDelegateAdapter.this.onSelectableGuestItemCheckedListener.onCheckedChanged(!SelectableGuestViewHolder.this.checkBox.isChecked(), SelectableGuestViewHolder.this.getAdapterPosition());
                    }
                }
            });
            this.checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.guestselection.SelectableGuestDelegateAdapter.SelectableGuestViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int adapterPosition = SelectableGuestViewHolder.this.getAdapterPosition();
                    if (SelectableGuestDelegateAdapter.this.onSelectableGuestItemCheckedListener == null || -1 == adapterPosition) {
                        return;
                    }
                    SelectableGuestDelegateAdapter.this.onSelectableGuestItemCheckedListener.onCheckedChanged(SelectableGuestViewHolder.this.checkBox.isChecked(), adapterPosition);
                }
            });
            this.avatarImage = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.image_avatar);
            this.passHolderName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_fullname);
            this.annualPassType = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_pass_type);
            this.expireDate = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_expire_date);
            TextView textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_change_pass);
            this.changePass = textView;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.guestselection.SelectableGuestDelegateAdapter.SelectableGuestViewHolder.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int adapterPosition;
                    if (SelectableGuestDelegateAdapter.this.onChangePassListener == null || -1 == (adapterPosition = SelectableGuestViewHolder.this.getAdapterPosition())) {
                        return;
                    }
                    SelectableGuestDelegateAdapter.this.onChangePassListener.onChangePassListener(adapterPosition);
                }
            });
            this.valueApplied = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_value_applied);
            this.age = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_age);
            TextView textView2 = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_update_age);
            this.updateAgeCTA = textView2;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.guestselection.SelectableGuestDelegateAdapter.SelectableGuestViewHolder.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int adapterPosition;
                    if (SelectableGuestDelegateAdapter.this.onUpdateAgeListener == null || -1 == (adapterPosition = SelectableGuestViewHolder.this.getAdapterPosition())) {
                        return;
                    }
                    SelectableGuestDelegateAdapter.this.onUpdateAgeListener.onUpdateAgeListener(adapterPosition);
                }
            });
            this.passholderLayout = (RelativeLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.passholder_layout);
        }
    }

    public SelectableGuestDelegateAdapter(PassesResourceManager passesResourceManager) {
        this.passesResourceManager = passesResourceManager;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void setOnChangePassListener(OnChangePassListener onChangePassListener) {
        this.onChangePassListener = onChangePassListener;
    }

    public void setOnSelectableGuestItemCheckedListener(OnSelectableGuestItemCheckedListener onSelectableGuestItemCheckedListener) {
        this.onSelectableGuestItemCheckedListener = onSelectableGuestItemCheckedListener;
    }

    public void setOnUpdateAgeListener(OnUpdateAgeListener onUpdateAgeListener) {
        this.onUpdateAgeListener = onUpdateAgeListener;
    }

    public SelectableGuestViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new SelectableGuestViewHolder(viewGroup);
    }

    public void onBindViewHolder(SelectableGuestViewHolder selectableGuestViewHolder, SelectableGuestItem selectableGuestItem) {
        String strReplace;
        Context context = ((RecyclerView.g0) selectableGuestViewHolder).itemView.getContext();
        boolean zIsLoggedInUser = selectableGuestItem.getGuest().isLoggedInUser();
        String avatarURL = selectableGuestItem.getGuest().getAvatarURL();
        int i = 8;
        if (selectableGuestItem.showAvatar()) {
            f.a(selectableGuestViewHolder.avatarImage, avatarURL, R.drawable.defaut_avatar_selector);
        } else {
            selectableGuestViewHolder.avatarImage.setVisibility(8);
            selectableGuestViewHolder.passholderLayout.setPadding(0, 0, 0, 0);
        }
        String fullName = selectableGuestItem.getGuest().getFullName();
        if (zIsLoggedInUser) {
            fullName = StringUtils.joinNonEmpty(APCommerceConstants.BLANK_SPACE, fullName, this.passesResourceManager.getCommon(PassesResourceConstants.CommonConstants.ME));
        }
        TextView textView = selectableGuestViewHolder.passHolderName;
        if (fullName.equals("")) {
            fullName = context.getString(R.string.ap_unassigned);
        }
        textView.setText(fullName);
        selectableGuestViewHolder.annualPassType.setText(selectableGuestItem.getProductInstanceName());
        String renewalsLanding = this.passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.EXPIRES);
        TextView textView2 = selectableGuestViewHolder.expireDate;
        if (y.b(renewalsLanding)) {
            strReplace = "";
        } else {
            strReplace = renewalsLanding.replace("[validityEndDate]", selectableGuestItem.getEndDate() == null ? "" : selectableGuestItem.getEndDate());
        }
        textView2.setText(strReplace);
        String upgradesPassesToUpgrade = this.passesResourceManager.getUpgradesPassesToUpgrade(PassesResourceConstants.UpgradesPassesToUpgradeConstants.VALUE_APPLIED);
        String brick = this.passesResourceManager.getBrick(PassesResourceConstants.BrickConstants.CURRENCY);
        if (!y.b(upgradesPassesToUpgrade) && !y.b(selectableGuestItem.getValueApplied())) {
            selectableGuestViewHolder.valueApplied.setText(brick + upgradesPassesToUpgrade.replace("[price]", selectableGuestItem.getValueApplied()));
        } else {
            selectableGuestViewHolder.valueApplied.setText("");
        }
        boolean z = selectableGuestItem instanceof SelectableGuestWithAgeItem;
        if (z) {
            SelectableGuestWithAgeItem selectableGuestWithAgeItem = (SelectableGuestWithAgeItem) selectableGuestItem;
            if (selectableGuestWithAgeItem.getAge() != null) {
                selectableGuestViewHolder.age.setVisibility(0);
                int iIntValue = Integer.valueOf(selectableGuestWithAgeItem.getAge()).intValue();
                String age = selectableGuestWithAgeItem.getAge();
                if (iIntValue < 2) {
                    selectableGuestViewHolder.age.setText(this.passesResourceManager.getCommon(PassesResourceConstants.CommonConstants.INFANT_LABEL));
                } else if (iIntValue >= 18) {
                    selectableGuestViewHolder.age.setText(this.passesResourceManager.getCommon(PassesResourceConstants.CommonConstants.TEEN_LABEL));
                } else {
                    String common = this.passesResourceManager.getCommon(PassesResourceConstants.CommonConstants.AGE_LABEL);
                    TextView textView3 = selectableGuestViewHolder.age;
                    if (!y.b(common)) {
                        age = common.replace(ReservationTransferScreenFragment.NUMBER_KEY, age);
                    }
                    textView3.setText(age);
                }
            }
        }
        selectableGuestViewHolder.annualPassType.setVisibility(selectableGuestItem.getProductInstanceName() == null ? 8 : 0);
        if (selectableGuestItem.isEnabled()) {
            selectableGuestViewHolder.checkBox.setVisibility(0);
            selectableGuestViewHolder.checkBox.setEnabled(true);
            selectableGuestViewHolder.checkBox.setChecked(selectableGuestItem.isChecked());
            selectableGuestViewHolder.checkBox.setButtonDrawable(R.drawable.selector_check_box);
            ((RecyclerView.g0) selectableGuestViewHolder).itemView.setClickable(true);
            selectableGuestViewHolder.changePass.setVisibility((!selectableGuestItem.shouldShowChangePass() || z) ? 8 : 0);
            selectableGuestViewHolder.changePass.setText(this.passesResourceManager.getRenewalsLanding("changePass"));
            selectableGuestViewHolder.valueApplied.setVisibility(selectableGuestItem.getValueApplied() == null ? 8 : 0);
            selectableGuestViewHolder.expireDate.setVisibility((selectableGuestItem.getEndDate() == null || selectableGuestItem.shouldShowChangePass()) ? 8 : 0);
            if (selectableGuestItem.getValueApplied() != null && selectableGuestItem.shouldShowChangePass()) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) selectableGuestViewHolder.changePass.getLayoutParams();
                layoutParams.addRule(3, R.id.textview_value_applied);
                selectableGuestViewHolder.changePass.setLayoutParams(layoutParams);
            }
            selectableGuestViewHolder.updateAgeCTA.setVisibility(8);
            return;
        }
        selectableGuestViewHolder.checkBox.setVisibility(!z ? 8 : 0);
        selectableGuestViewHolder.checkBox.setEnabled(false);
        selectableGuestViewHolder.checkBox.setChecked(false);
        selectableGuestViewHolder.checkBox.setButtonDrawable(R.drawable.ic_checkbox_disabled);
        ((RecyclerView.g0) selectableGuestViewHolder).itemView.setClickable(false);
        selectableGuestViewHolder.expireDate.setVisibility(selectableGuestItem.getEndDate() == null ? 8 : 0);
        selectableGuestViewHolder.changePass.setVisibility(8);
        selectableGuestViewHolder.valueApplied.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) selectableGuestViewHolder.avatarImage.getLayoutParams();
        layoutParams2.setMargins(0, context.getResources().getDimensionPixelOffset(R.dimen.margin_normal), 0, 0);
        selectableGuestViewHolder.avatarImage.setLayoutParams(layoutParams2);
        TextView textView4 = selectableGuestViewHolder.updateAgeCTA;
        if (z && ((SelectableGuestWithAgeItem) selectableGuestItem).shouldShowUpdateAge()) {
            i = 0;
        }
        textView4.setVisibility(i);
        if (selectableGuestViewHolder.updateAgeCTA.getVisibility() == 0) {
            selectableGuestViewHolder.updateAgeCTA.setText(this.passesResourceManager.getSalesAssignGuests(PassesResourceConstants.SalesAssignGuestsConstants.UPDATE_AGE));
        }
    }
}
