package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.HubModuleItem;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class HubModuleDelegateAdapter implements com.disney.wdpro.commons.adapter.c<HubModuleTitleViewHolder, HubModuleItem>, com.disney.wdpro.commons.adapter.a<HubModuleTitleViewHolder, HubModuleItem> {
    private String accessibilityEditButtonName;
    private HubModuleEditButtonDelegateListener listener;

    public interface HubModuleEditButtonDelegateListener {
        void onHubModuleEditButtonClicked(int i);
    }

    public class HubModuleTitleViewHolder extends RecyclerView.g0 {
        private TextView currentSelection;
        private TextView currentSelectionTitle;
        private TextView editIcon;
        private TextView hubModuleIcon;
        private TextView previousSelection;
        private TextView previousSelectionTitle;
        private TextView title;
        private TextView unavailable;

        public HubModuleTitleViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_hub_module, viewGroup, false));
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.hub_title);
            TextView textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.hub_module_edit_icon);
            this.editIcon = textView;
            textView.setTypeface(l4.h.h(viewGroup.getContext(), R.font.peptasia));
            this.hubModuleIcon = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.hub_module_icon);
            this.currentSelectionTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.hub_module_current_selection_title);
            this.currentSelection = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.hub_module_current_selection_textview);
            this.previousSelectionTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.hub_module_previous_selection_title);
            this.previousSelection = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.hub_module_previous_selection_textview);
            this.unavailable = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.hub_module_option_unavailable_textview);
        }
    }

    public HubModuleDelegateAdapter(HubModuleEditButtonDelegateListener hubModuleEditButtonDelegateListener, String str) {
        this.listener = hubModuleEditButtonDelegateListener;
        this.accessibilityEditButtonName = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(HubModuleItem hubModuleItem, View view) {
        HubModuleEditButtonDelegateListener hubModuleEditButtonDelegateListener = this.listener;
        if (hubModuleEditButtonDelegateListener != null) {
            hubModuleEditButtonDelegateListener.onHubModuleEditButtonClicked(hubModuleItem.getViewType());
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(HubModuleTitleViewHolder hubModuleTitleViewHolder, HubModuleItem hubModuleItem) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) hubModuleTitleViewHolder).itemView.getContext());
        String contentDescription = hubModuleItem.getContentDescription();
        if (contentDescription != null) {
            dVar.f(contentDescription);
        } else {
            dVar.f(this.accessibilityEditButtonName);
        }
        hubModuleTitleViewHolder.title.setContentDescription(hubModuleTitleViewHolder.title.getResources().getString(R.string.accessibility_heading_format, hubModuleTitleViewHolder.title.getText()));
        com.disney.wdpro.support.util.b.h(hubModuleTitleViewHolder.editIcon, dVar.toString());
    }

    public HubModuleTitleViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new HubModuleTitleViewHolder(viewGroup);
    }

    public void onBindViewHolder(HubModuleTitleViewHolder hubModuleTitleViewHolder, final HubModuleItem hubModuleItem) {
        hubModuleTitleViewHolder.title.setText(hubModuleItem.getTitle());
        hubModuleTitleViewHolder.editIcon.setVisibility(hubModuleItem.isEditButtonVisible() ? 0 : 8);
        hubModuleTitleViewHolder.editIcon.setEnabled(hubModuleItem.isEditButtonEnabled());
        hubModuleTitleViewHolder.editIcon.setText(hubModuleItem.getEditButtonIcon());
        hubModuleTitleViewHolder.hubModuleIcon.setText(hubModuleItem.getHubModuleIcon());
        hubModuleTitleViewHolder.currentSelectionTitle.setText(hubModuleItem.getCurrentSelectionTitle());
        hubModuleTitleViewHolder.currentSelection.setText(hubModuleItem.getCurrentSelection());
        hubModuleTitleViewHolder.previousSelectionTitle.setText(hubModuleItem.getPreviousSelectionTitle());
        hubModuleTitleViewHolder.previousSelection.setText(hubModuleItem.getPreviousSelection());
        hubModuleTitleViewHolder.unavailable.setText(hubModuleItem.getOptionUnavailable());
        boolean zB = y.b(hubModuleItem.getPreviousSelection());
        hubModuleTitleViewHolder.currentSelectionTitle.setVisibility((!zB || hubModuleItem.isCurrentSelectionTitleVisible()) ? 0 : 8);
        hubModuleTitleViewHolder.previousSelectionTitle.setVisibility(!zB ? 0 : 8);
        hubModuleTitleViewHolder.previousSelection.setVisibility(!zB ? 0 : 8);
        hubModuleTitleViewHolder.unavailable.setVisibility(hubModuleItem.isOptionUnavailableVisible() ? 0 : 8);
        hubModuleTitleViewHolder.editIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onBindViewHolder$0(hubModuleItem, view);
            }
        });
    }
}
