package com.disney.wdpro.apcommerce.ui.adapters.addoptions;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.PriceUtils;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.google.common.base.s;
import com.google.common.base.y;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnsGuestSelectionAdapter extends RecyclerView.h<AddonSelectableGuestViewHolder> implements com.disney.wdpro.support.accessibility.e<SelectableGuestItem> {
    private final String addonId;
    private final String addonName;
    private final APCommerceResourceProvider apCommerceResourceProvider;
    private boolean isLoggedInUser;
    private final boolean isUpgrade;
    private final OnCheckSelectableGuestAddonItemListener onCheckSelectableGuestAddonItemListener;
    private final PassesResourceManager passesResourceManager;
    private final List<SelectableGuestItem> selectableGuestWithAddonsList;

    static class AddonSelectableGuestViewHolder extends com.disney.wdpro.support.section.b {
        public final ImageView avatarImage;
        public final CheckBox checkBox;
        public final TextView passHolderName;
        public final TextView valueApplied;

        AddonSelectableGuestViewHolder(ViewGroup viewGroup) {
            super(viewGroup, R.layout.item_guest_with_add_on);
            this.checkBox = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(R.id.checkbox_select_user_item);
            this.avatarImage = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.image_avatar);
            this.passHolderName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_fullname);
            this.valueApplied = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_value_applied);
        }
    }

    public interface OnCheckSelectableGuestAddonItemListener {
        void onAddonUpdated(String str, Set<String> set);
    }

    public AddOnsGuestSelectionAdapter(String str, String str2, List<SelectableGuestItem> list, OnCheckSelectableGuestAddonItemListener onCheckSelectableGuestAddonItemListener, APCommerceResourceProvider aPCommerceResourceProvider, PassesResourceManager passesResourceManager, boolean z) {
        s.e(!y.b(str), "AddonId cannot be null or empty");
        s.e(!y.b(str2), "AddonName cannot be null or empty");
        s.t(list, "SelectableGuestItemList cannot be null");
        s.t(aPCommerceResourceProvider, "APCommerceResourceProvider cannot be null");
        s.t(passesResourceManager, "PassesResourceManager cannot be null");
        this.addonId = str;
        this.addonName = str2;
        this.selectableGuestWithAddonsList = list;
        this.onCheckSelectableGuestAddonItemListener = onCheckSelectableGuestAddonItemListener;
        this.apCommerceResourceProvider = aPCommerceResourceProvider;
        this.passesResourceManager = passesResourceManager;
        this.isUpgrade = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(AddonSelectableGuestViewHolder addonSelectableGuestViewHolder, SelectableGuestItem selectableGuestItem, View view) {
        CheckBox checkBox = addonSelectableGuestViewHolder.checkBox;
        checkBox.setChecked(!checkBox.isChecked());
        selectableGuestItem.updateProductAddonIds(Boolean.valueOf(addonSelectableGuestViewHolder.checkBox.isChecked()), this.addonId);
        this.onCheckSelectableGuestAddonItemListener.onAddonUpdated(selectableGuestItem.getVisualId(), selectableGuestItem.getProductAddonIds());
        updateAccessibility(addonSelectableGuestViewHolder, selectableGuestItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$1(SelectableGuestItem selectableGuestItem, AddonSelectableGuestViewHolder addonSelectableGuestViewHolder, View view) {
        selectableGuestItem.updateProductAddonIds(Boolean.valueOf(addonSelectableGuestViewHolder.checkBox.isChecked()), this.addonId);
        this.onCheckSelectableGuestAddonItemListener.onAddonUpdated(selectableGuestItem.getVisualId(), selectableGuestItem.getProductAddonIds());
        updateAccessibility(addonSelectableGuestViewHolder, selectableGuestItem);
    }

    private void updateAccessibility(AddonSelectableGuestViewHolder addonSelectableGuestViewHolder, SelectableGuestItem selectableGuestItem) {
        Context context = ((RecyclerView.g0) addonSelectableGuestViewHolder).itemView.getContext();
        boolean zIsLoggedInUser = selectableGuestItem.getGuest().isLoggedInUser();
        com.disney.wdpro.support.accessibility.d dVarF = new com.disney.wdpro.support.accessibility.d(context).f(selectableGuestItem.getGuest().getFullName());
        if (zIsLoggedInUser) {
            dVarF.a(R.string.ap_guest_selection_me_accessibility_suffix);
        }
        if (addonSelectableGuestViewHolder.valueApplied.getVisibility() == 0) {
            dVarF.m(addonSelectableGuestViewHolder.valueApplied.getText().toString());
        }
        dVarF.m(String.format("%s %s", this.isUpgrade ? this.passesResourceManager.getUpgradesAddOptions("addLabel") : this.passesResourceManager.getRenewalsAddOptions("addLabel"), this.addonName));
        dVarF.k(addonSelectableGuestViewHolder.checkBox.isChecked() ? R.string.accessibility_checkbox_checked : R.string.accessibility_checkbox_unchecked);
        ((RecyclerView.g0) addonSelectableGuestViewHolder).itemView.setContentDescription(dVarF.toString());
        if (((RecyclerView.g0) addonSelectableGuestViewHolder).itemView.isEnabled()) {
            com.disney.wdpro.support.util.b.u(context).m(((RecyclerView.g0) addonSelectableGuestViewHolder).itemView, new com.disney.wdpro.support.accessibility.f(this, selectableGuestItem));
        }
    }

    public int getItemCount() {
        return this.selectableGuestWithAddonsList.size();
    }

    public void onBindViewHolder(final AddonSelectableGuestViewHolder addonSelectableGuestViewHolder, int i) {
        final SelectableGuestItem selectableGuestItem = this.selectableGuestWithAddonsList.get(i);
        String avatarURL = selectableGuestItem.getGuest().getAvatarURL();
        if (selectableGuestItem.showAvatar()) {
            com.disney.wdpro.support.util.f.a(addonSelectableGuestViewHolder.avatarImage, avatarURL, R.drawable.defaut_avatar_selector);
        } else {
            addonSelectableGuestViewHolder.avatarImage.setVisibility(8);
        }
        this.isLoggedInUser = selectableGuestItem.getGuest().isLoggedInUser();
        addonSelectableGuestViewHolder.checkBox.setChecked(selectableGuestItem.isChecked());
        if (this.isLoggedInUser) {
            addonSelectableGuestViewHolder.passHolderName.setText(selectableGuestItem.getGuest().getFullName() + APCommerceConstants.BLANK_SPACE + this.passesResourceManager.getCommon(PassesResourceConstants.CommonConstants.ME));
        } else {
            addonSelectableGuestViewHolder.passHolderName.setText(selectableGuestItem.getGuest().getFullName());
        }
        if (y.b(selectableGuestItem.getValueApplied())) {
            addonSelectableGuestViewHolder.valueApplied.setVisibility(8);
        } else {
            addonSelectableGuestViewHolder.valueApplied.setVisibility(0);
            PriceUtils.setPriceWithTemplate(this.passesResourceManager.getRenewalsAddOptions("pricePerPass"), selectableGuestItem.getValueApplied(), addonSelectableGuestViewHolder.valueApplied, "[price]");
        }
        if (!this.isUpgrade || selectableGuestItem.isEnabled()) {
            addonSelectableGuestViewHolder.checkBox.setEnabled(true);
            addonSelectableGuestViewHolder.checkBox.setButtonDrawable(R.drawable.selector_check_box);
            ((RecyclerView.g0) addonSelectableGuestViewHolder).itemView.setClickable(true);
            ((RecyclerView.g0) addonSelectableGuestViewHolder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.addoptions.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolder$0(addonSelectableGuestViewHolder, selectableGuestItem, view);
                }
            });
            addonSelectableGuestViewHolder.checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.addoptions.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolder$1(selectableGuestItem, addonSelectableGuestViewHolder, view);
                }
            });
        } else {
            addonSelectableGuestViewHolder.checkBox.setChecked(true);
            addonSelectableGuestViewHolder.checkBox.setEnabled(false);
            addonSelectableGuestViewHolder.checkBox.setButtonDrawable(R.drawable.ic_checkbox_selected_disabled);
            ((RecyclerView.g0) addonSelectableGuestViewHolder).itemView.setClickable(false);
            ((RecyclerView.g0) addonSelectableGuestViewHolder).itemView.setOnClickListener(null);
            addonSelectableGuestViewHolder.checkBox.setOnClickListener(null);
        }
        updateAccessibility(addonSelectableGuestViewHolder, selectableGuestItem);
    }

    public AddonSelectableGuestViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new AddonSelectableGuestViewHolder(viewGroup);
    }

    public int positionInGroup(SelectableGuestItem selectableGuestItem) {
        return this.selectableGuestWithAddonsList.indexOf(selectableGuestItem) + 1;
    }

    public int size(SelectableGuestItem selectableGuestItem) {
        return this.selectableGuestWithAddonsList.size();
    }
}
