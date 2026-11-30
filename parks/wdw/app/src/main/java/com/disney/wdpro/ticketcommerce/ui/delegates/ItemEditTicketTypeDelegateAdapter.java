package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.Context;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener;
import com.disney.wdpro.ticketcommerce.ui.model.NoAgeGroupAddonItem;
import com.disney.wdpro.ticketcommerce.util.DescriptionUtil;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ItemEditTicketTypeDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ItemEditTicketTypeViewHolder, NoAgeGroupAddonItem>, com.disney.wdpro.commons.adapter.a<ItemEditTicketTypeViewHolder, NoAgeGroupAddonItem> {
    private com.disney.wdpro.support.accessibility.e<NoAgeGroupAddonItem> accessibilityProvider;
    private DescriptionSpannableListener clickableSpanListener;
    private ItemEditTicketTypeListener listener;

    public interface ItemEditTicketTypeListener {
        void onDescriptionSelected(GeneralDynamicDescription generalDynamicDescription);

        void onItemTicketTypeSelected(int i);
    }

    public class ItemEditTicketTypeViewHolder extends RecyclerView.g0 {
        private final TextView description;
        private final RadioButton radioButton;

        public ItemEditTicketTypeViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_edit_ticket_type, viewGroup, false));
            RadioButton radioButton = (RadioButton) ((RecyclerView.g0) this).itemView.findViewById(R.id.radio_button_addon_item);
            this.radioButton = radioButton;
            TextView textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.addon_item_description);
            this.description = textView;
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$new$0(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            int adapterPosition = getAdapterPosition();
            if (ItemEditTicketTypeDelegateAdapter.this.listener == null || adapterPosition == -1) {
                return;
            }
            ItemEditTicketTypeDelegateAdapter.this.listener.onItemTicketTypeSelected(adapterPosition);
        }
    }

    public ItemEditTicketTypeDelegateAdapter(ItemEditTicketTypeListener itemEditTicketTypeListener, com.disney.wdpro.support.accessibility.e<NoAgeGroupAddonItem> eVar) {
        this.listener = itemEditTicketTypeListener;
        this.accessibilityProvider = eVar;
    }

    private void addSpannableListener(ItemEditTicketTypeViewHolder itemEditTicketTypeViewHolder, final NoAgeGroupAddonItem noAgeGroupAddonItem) {
        final Context context = ((RecyclerView.g0) itemEditTicketTypeViewHolder).itemView.getContext();
        this.clickableSpanListener = new DescriptionSpannableListener(((RecyclerView.g0) itemEditTicketTypeViewHolder).itemView.getContext()) { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.ItemEditTicketTypeDelegateAdapter.1
            @Override // com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener
            protected void onClickDescriptionLink() {
                if (ItemEditTicketTypeDelegateAdapter.this.listener == null || !noAgeGroupAddonItem.isEligible()) {
                    return;
                }
                ItemEditTicketTypeDelegateAdapter.this.listener.onDescriptionSelected(noAgeGroupAddonItem.getGeneralDynamicDescription());
            }

            @Override // com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener, android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                if (noAgeGroupAddonItem.isEligible()) {
                    return;
                }
                textPaint.setColor(context.getResources().getColor(R.color.hyperion_cool_gray_400));
            }
        };
    }

    private void handleDescription(ItemEditTicketTypeViewHolder itemEditTicketTypeViewHolder, NoAgeGroupAddonItem noAgeGroupAddonItem) {
        Context context = ((RecyclerView.g0) itemEditTicketTypeViewHolder).itemView.getContext();
        if (y.b(noAgeGroupAddonItem.getDescription())) {
            itemEditTicketTypeViewHolder.description.setVisibility(8);
            return;
        }
        itemEditTicketTypeViewHolder.description.setVisibility(0);
        if (noAgeGroupAddonItem.isEligible()) {
            itemEditTicketTypeViewHolder.description.setTextColor(context.getColor(R.color.hyperion_slate_900));
        } else {
            itemEditTicketTypeViewHolder.description.setTextColor(context.getColor(R.color.hyperion_cool_gray_400));
        }
        addSpannableListener(itemEditTicketTypeViewHolder, noAgeGroupAddonItem);
        if (noAgeGroupAddonItem.getGeneralDynamicDescription() == null || y.b(noAgeGroupAddonItem.getGeneralDynamicDescription().getDescription())) {
            itemEditTicketTypeViewHolder.description.setText(noAgeGroupAddonItem.getDescription());
        } else {
            itemEditTicketTypeViewHolder.description.setText(DescriptionUtil.createSpannableString(noAgeGroupAddonItem.getGeneralDynamicDescription(), this.clickableSpanListener));
        }
    }

    private void handleRadioButton(ItemEditTicketTypeViewHolder itemEditTicketTypeViewHolder, NoAgeGroupAddonItem noAgeGroupAddonItem) {
        Context context = ((RecyclerView.g0) itemEditTicketTypeViewHolder).itemView.getContext();
        itemEditTicketTypeViewHolder.radioButton.setText(noAgeGroupAddonItem.getTitle());
        itemEditTicketTypeViewHolder.radioButton.setEnabled(noAgeGroupAddonItem.isEligible());
        if (noAgeGroupAddonItem.isEligible()) {
            itemEditTicketTypeViewHolder.radioButton.setChecked(noAgeGroupAddonItem.isSelected());
            itemEditTicketTypeViewHolder.radioButton.setTextColor(context.getColor(R.color.hyperion_slate_900));
        } else {
            itemEditTicketTypeViewHolder.radioButton.setChecked(false);
            itemEditTicketTypeViewHolder.radioButton.setTextColor(context.getColor(R.color.hyperion_cool_gray_400));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolderAccessibility$0(NoAgeGroupAddonItem noAgeGroupAddonItem, View view) {
        this.listener.onDescriptionSelected(noAgeGroupAddonItem.getGeneralDynamicDescription());
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(ItemEditTicketTypeViewHolder itemEditTicketTypeViewHolder, final NoAgeGroupAddonItem noAgeGroupAddonItem) {
        Context context = ((RecyclerView.g0) itemEditTicketTypeViewHolder).itemView.getContext();
        if (!com.disney.wdpro.support.util.b.u(context).w()) {
            itemEditTicketTypeViewHolder.description.setClickable(false);
            return;
        }
        if (noAgeGroupAddonItem.isSelected()) {
            itemEditTicketTypeViewHolder.radioButton.setAccessibilityDelegate(new KNoClickableItemAccessibilityDelegate());
        } else {
            itemEditTicketTypeViewHolder.radioButton.setAccessibilityDelegate(null);
        }
        com.disney.wdpro.support.accessibility.f fVar = new com.disney.wdpro.support.accessibility.f(this.accessibilityProvider, noAgeGroupAddonItem);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.m(itemEditTicketTypeViewHolder.radioButton.getText().toString()).m(fVar.a(context));
        itemEditTicketTypeViewHolder.radioButton.setContentDescription(dVar.toString());
        itemEditTicketTypeViewHolder.description.setContentDescription(itemEditTicketTypeViewHolder.description.getText().toString());
        itemEditTicketTypeViewHolder.description.setClickable(false);
        itemEditTicketTypeViewHolder.description.setLongClickable(false);
        if (noAgeGroupAddonItem.getGeneralDynamicDescription() == null || y.b(noAgeGroupAddonItem.getGeneralDynamicDescription().getDescription())) {
            itemEditTicketTypeViewHolder.description.setContentDescription(itemEditTicketTypeViewHolder.description.getText().toString());
        } else {
            itemEditTicketTypeViewHolder.description.setClickable(true);
            itemEditTicketTypeViewHolder.description.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolderAccessibility$0(noAgeGroupAddonItem, view);
                }
            });
            com.disney.wdpro.support.util.b.h(itemEditTicketTypeViewHolder.description, itemEditTicketTypeViewHolder.description.getText().toString());
        }
        if (noAgeGroupAddonItem.isRequestAccessibilityFocus()) {
            com.disney.wdpro.support.util.b.u(context).B(itemEditTicketTypeViewHolder.radioButton);
            noAgeGroupAddonItem.setRequestAccessibilityFocus(false);
        }
    }

    public ItemEditTicketTypeViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ItemEditTicketTypeViewHolder(viewGroup);
    }

    public void onBindViewHolder(ItemEditTicketTypeViewHolder itemEditTicketTypeViewHolder, NoAgeGroupAddonItem noAgeGroupAddonItem) {
        handleRadioButton(itemEditTicketTypeViewHolder, noAgeGroupAddonItem);
        handleDescription(itemEditTicketTypeViewHolder, noAgeGroupAddonItem);
    }
}
