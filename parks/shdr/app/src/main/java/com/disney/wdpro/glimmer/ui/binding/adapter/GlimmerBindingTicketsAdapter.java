package com.disney.wdpro.glimmer.ui.binding.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.glimmer.R$drawable;
import com.disney.wdpro.glimmer.R$string;
import com.disney.wdpro.glimmer.databinding.ItemAvailableTicketsBinding;
import com.disney.wdpro.glimmer.databinding.ItemAvailableTicketsTitleBinding;
import com.disney.wdpro.glimmer.databinding.ItemLinkedTicketsBinding;
import com.disney.wdpro.glimmer.databinding.ItemListTitleBinding;
import com.disney.wdpro.glimmer.databinding.ItemUnavailableTicketsBinding;
import com.disney.wdpro.glimmer.databinding.ItemUnavailableTicketsTitleBinding;
import com.disney.wdpro.glimmer.ui.binding.model.CreatePartyViewTypeWrapper;
import com.disney.wdpro.glimmer.ui.binding.model.ErrorMessageTypes;
import com.disney.wdpro.glimmer.ui.binding.model.GlimmerPartyMember;
import com.disney.wdpro.glimmer.ui.binding.model.GlimmerTicketListItem;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerBindingTicketsAdapter extends RecyclerView.Adapter {
    private ACPUtils acpUtils;
    private List<GlimmerTicketListItem> dataList = new ArrayList();

    public final class ItemAvailableTicketHolder extends RecyclerView.ViewHolder {
        private final ItemAvailableTicketsBinding binding;
        private final List<GlimmerTicketListItem> dataList;
        final /* synthetic */ GlimmerBindingTicketsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemAvailableTicketHolder(GlimmerBindingTicketsAdapter glimmerBindingTicketsAdapter, ItemAvailableTicketsBinding binding, List dataList) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            this.this$0 = glimmerBindingTicketsAdapter;
            this.binding = binding;
            this.dataList = dataList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1$lambda$0(ItemAvailableTicketHolder itemAvailableTicketHolder, GlimmerTicketListItem.AvailableTicket availableTicket, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            itemAvailableTicketHolder.resetAllSelectStatus(itemAvailableTicketHolder.dataList);
            availableTicket.setSelected(!availableTicket.isSelected());
            RecyclerView.Adapter bindingAdapter = itemAvailableTicketHolder.getBindingAdapter();
            if (bindingAdapter != null) {
                bindingAdapter.notifyDataSetChanged();
            }
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        private final void resetAllSelectStatus(List list) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                GlimmerTicketListItem glimmerTicketListItem = (GlimmerTicketListItem) it.next();
                if (glimmerTicketListItem instanceof GlimmerTicketListItem.AvailableTicket) {
                    GlimmerTicketListItem.AvailableTicket availableTicket = (GlimmerTicketListItem.AvailableTicket) glimmerTicketListItem;
                    if (availableTicket.isSelected()) {
                        availableTicket.setSelected(false);
                        RecyclerView.Adapter bindingAdapter = getBindingAdapter();
                        if (bindingAdapter != null) {
                            bindingAdapter.notifyItemChanged(i);
                        }
                    }
                }
                i = i2;
            }
        }

        public final void bind(final GlimmerTicketListItem.AvailableTicket item) {
            Intrinsics.checkNotNullParameter(item, "item");
            GlimmerBindingTicketsAdapter glimmerBindingTicketsAdapter = this.this$0;
            this.binding.rootView.setBackgroundResource(item.isSelected() ? R$drawable.bg_avalible_ticket_select_item : R$drawable.bg_avalible_ticket_unselect_item);
            this.binding.checkbox.setImageResource(item.isSelected() ? R$drawable.ic_check_select : R$drawable.ic_check_unselect);
            ItemAvailableTicketsBinding itemAvailableTicketsBinding = this.binding;
            MaterialTextView materialTextView = itemAvailableTicketsBinding.ticketTimeTextView;
            Context context = itemAvailableTicketsBinding.rootView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            materialTextView.setText(glimmerBindingTicketsAdapter.getBindTicketTime(context, item.getSourceData()));
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.ui.binding.adapter.GlimmerBindingTicketsAdapter$ItemAvailableTicketHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GlimmerBindingTicketsAdapter.ItemAvailableTicketHolder.bind$lambda$1$lambda$0(this.f$0, item, view);
                }
            });
            GlimmerPartyMember sourceData = item.getSourceData();
            ACPUtils aCPUtils = null;
            Boolean boolValueOf = sourceData != null ? Boolean.valueOf(sourceData.getAnnualPass()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                Glide.with(this.itemView.getContext()).load(item.getImgUrl()).placeholder(R$drawable.bg_default_annual_pass).into(this.binding.cardImageView);
                MaterialTextView materialTextView2 = this.binding.cardTypeTextView;
                ACPUtils aCPUtils2 = glimmerBindingTicketsAdapter.acpUtils;
                if (aCPUtils2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
                    aCPUtils2 = null;
                }
                materialTextView2.setText(aCPUtils2.getGlimmerBinding().getTicketsListAnnualPassID());
            } else {
                this.binding.cardImageView.setImageResource(R$drawable.glimmer_placeholder_ticket_card);
                MaterialTextView materialTextView3 = this.binding.cardTypeTextView;
                ACPUtils aCPUtils3 = glimmerBindingTicketsAdapter.acpUtils;
                if (aCPUtils3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
                    aCPUtils3 = null;
                }
                materialTextView3.setText(aCPUtils3.getGlimmerBinding().getTicketsListTicketID());
            }
            this.binding.cardNameTextView.setText(item.getTicketOrPassName());
            String guestName = item.getGuestName();
            if ((guestName == null || guestName.length() == 0) && item.getOriginalVid().length() > 4) {
                MaterialTextView materialTextView4 = this.binding.guestNameTextView;
                ACPUtils aCPUtils4 = glimmerBindingTicketsAdapter.acpUtils;
                if (aCPUtils4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
                } else {
                    aCPUtils = aCPUtils4;
                }
                String ticketsListTicketIDEnd = aCPUtils.getGlimmerBinding().getTicketsListTicketIDEnd();
                String strSubstring = item.getOriginalVid().substring(item.getOriginalVid().length() - 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                materialTextView4.setText(ticketsListTicketIDEnd + strSubstring);
            } else {
                this.binding.guestNameTextView.setText(item.getGuestName());
            }
            this.binding.cardNumberTextView.setText(glimmerBindingTicketsAdapter.insertSpacesEveryFiveCharacters(item.getId()));
        }
    }

    public static final class ItemAvailableTicketTitleHolder extends RecyclerView.ViewHolder {
        private final ItemAvailableTicketsTitleBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemAvailableTicketTitleHolder(ItemAvailableTicketsTitleBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind(GlimmerTicketListItem.AvailableTicketTitle item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.cardNameTextView.setText(item.getTitle());
        }
    }

    public final class ItemLinkedTicketHolder extends RecyclerView.ViewHolder {
        private final ItemLinkedTicketsBinding binding;
        final /* synthetic */ GlimmerBindingTicketsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemLinkedTicketHolder(GlimmerBindingTicketsAdapter glimmerBindingTicketsAdapter, ItemLinkedTicketsBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = glimmerBindingTicketsAdapter;
            this.binding = binding;
        }

        public final void bind(GlimmerTicketListItem.LinkedTicket item) {
            Intrinsics.checkNotNullParameter(item, "item");
            GlimmerBindingTicketsAdapter glimmerBindingTicketsAdapter = this.this$0;
            GlimmerPartyMember sourceData = item.getSourceData();
            ACPUtils aCPUtils = null;
            Boolean boolValueOf = sourceData != null ? Boolean.valueOf(sourceData.getAnnualPass()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                Intrinsics.checkNotNull(Glide.with(this.itemView.getContext()).load(item.getImgUrl()).placeholder(R$drawable.bg_default_annual_pass).into(this.binding.cardImageView));
            } else {
                this.binding.cardImageView.setImageResource(R$drawable.glimmer_placeholder_ticket_card);
            }
            ItemLinkedTicketsBinding itemLinkedTicketsBinding = this.binding;
            MaterialTextView materialTextView = itemLinkedTicketsBinding.ticketTimeTextView;
            Context context = itemLinkedTicketsBinding.cardImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            materialTextView.setText(glimmerBindingTicketsAdapter.getBindTicketTime(context, item.getSourceData()));
            this.binding.cardTypeTextView.setText(item.getTicketOrPassName());
            String guestName = item.getGuestName();
            if ((guestName == null || guestName.length() == 0) && item.getOriginalVid().length() > 4) {
                MaterialTextView materialTextView2 = this.binding.guestNameTextView;
                ACPUtils aCPUtils2 = glimmerBindingTicketsAdapter.acpUtils;
                if (aCPUtils2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
                } else {
                    aCPUtils = aCPUtils2;
                }
                String ticketsListTicketIDEnd = aCPUtils.getGlimmerBinding().getTicketsListTicketIDEnd();
                String strSubstring = item.getOriginalVid().substring(item.getOriginalVid().length() - 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                materialTextView2.setText(ticketsListTicketIDEnd + strSubstring);
            } else {
                this.binding.guestNameTextView.setText(item.getGuestName());
            }
            this.binding.cardNumberTextView.setText(glimmerBindingTicketsAdapter.insertSpacesEveryFiveCharacters(item.getId()));
        }
    }

    public static final class ItemListTitleHolder extends RecyclerView.ViewHolder {
        private final ItemListTitleBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemListTitleHolder(ItemListTitleBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind(GlimmerTicketListItem.ListTitle item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.titleTipsTextView.setText(item.getTitle());
        }
    }

    public final class ItemUnAvailableTicketHolder extends RecyclerView.ViewHolder {
        private final ItemUnavailableTicketsBinding binding;
        final /* synthetic */ GlimmerBindingTicketsAdapter this$0;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ErrorMessageTypes.values().length];
                try {
                    iArr[ErrorMessageTypes.INVALID_TICKET.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ErrorMessageTypes.USED_TICKET_TODAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ErrorMessageTypes.IN_BLACKLIST.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ErrorMessageTypes.ALREADY_BOUND_TICKET.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemUnAvailableTicketHolder(GlimmerBindingTicketsAdapter glimmerBindingTicketsAdapter, ItemUnavailableTicketsBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = glimmerBindingTicketsAdapter;
            this.binding = binding;
        }

        private final String getErrorMsg(ErrorMessageTypes errorMessageTypes) {
            int i = errorMessageTypes == null ? -1 : WhenMappings.$EnumSwitchMapping$0[errorMessageTypes.ordinal()];
            ACPUtils aCPUtils = null;
            if (i == 1) {
                ACPUtils aCPUtils2 = this.this$0.acpUtils;
                if (aCPUtils2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
                } else {
                    aCPUtils = aCPUtils2;
                }
                return aCPUtils.getGlimmerBinding().getInvalidTicketText();
            }
            if (i == 2) {
                ACPUtils aCPUtils3 = this.this$0.acpUtils;
                if (aCPUtils3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
                } else {
                    aCPUtils = aCPUtils3;
                }
                return aCPUtils.getGlimmerBinding().getUsedTicketTodayText();
            }
            if (i == 3) {
                ACPUtils aCPUtils4 = this.this$0.acpUtils;
                if (aCPUtils4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
                } else {
                    aCPUtils = aCPUtils4;
                }
                return aCPUtils.getGlimmerBinding().getInBlacklistText();
            }
            if (i != 4) {
                return "";
            }
            ACPUtils aCPUtils5 = this.this$0.acpUtils;
            if (aCPUtils5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
            } else {
                aCPUtils = aCPUtils5;
            }
            return aCPUtils.getGlimmerBinding().getAlreadBoundText();
        }

        public final void bind(GlimmerTicketListItem.UnAvailableTicket item) {
            Intrinsics.checkNotNullParameter(item, "item");
            GlimmerBindingTicketsAdapter glimmerBindingTicketsAdapter = this.this$0;
            GlimmerPartyMember sourceData = item.getSourceData();
            ACPUtils aCPUtils = null;
            Boolean boolValueOf = sourceData != null ? Boolean.valueOf(sourceData.getAnnualPass()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                Glide.with(this.itemView.getContext()).load(item.getImgUrl()).placeholder(R$drawable.bg_default_annual_pass).into(this.binding.cardImageView);
                MaterialTextView materialTextView = this.binding.cardTypeTextView;
                ACPUtils aCPUtils2 = glimmerBindingTicketsAdapter.acpUtils;
                if (aCPUtils2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
                    aCPUtils2 = null;
                }
                materialTextView.setText(aCPUtils2.getGlimmerBinding().getTicketsListAnnualPassID());
            } else {
                this.binding.cardImageView.setImageResource(R$drawable.glimmer_placeholder_ticket_card);
                MaterialTextView materialTextView2 = this.binding.cardTypeTextView;
                ACPUtils aCPUtils3 = glimmerBindingTicketsAdapter.acpUtils;
                if (aCPUtils3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
                    aCPUtils3 = null;
                }
                materialTextView2.setText(aCPUtils3.getGlimmerBinding().getTicketsListTicketID());
            }
            ItemUnavailableTicketsBinding itemUnavailableTicketsBinding = this.binding;
            MaterialTextView materialTextView3 = itemUnavailableTicketsBinding.ticketTimeTextView;
            Context context = itemUnavailableTicketsBinding.cardImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            materialTextView3.setText(glimmerBindingTicketsAdapter.getBindTicketTime(context, item.getSourceData()));
            this.binding.cardNameTextView.setText(item.getTicketOrPassName());
            String guestName = item.getGuestName();
            if ((guestName == null || guestName.length() == 0) && item.getOriginalVid().length() > 4) {
                MaterialTextView materialTextView4 = this.binding.guestNameTextView;
                ACPUtils aCPUtils4 = glimmerBindingTicketsAdapter.acpUtils;
                if (aCPUtils4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
                } else {
                    aCPUtils = aCPUtils4;
                }
                String ticketsListTicketIDEnd = aCPUtils.getGlimmerBinding().getTicketsListTicketIDEnd();
                String strSubstring = item.getOriginalVid().substring(item.getOriginalVid().length() - 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                materialTextView4.setText(ticketsListTicketIDEnd + strSubstring);
            } else {
                this.binding.guestNameTextView.setText(item.getGuestName());
            }
            this.binding.cardNumberTextView.setText(glimmerBindingTicketsAdapter.insertSpacesEveryFiveCharacters(item.getId()));
            this.binding.cardReasonTextView.setText(getErrorMsg(item.getSourceData().getMessage()));
        }
    }

    public static final class ItemUnAvailableTicketTitleHolder extends RecyclerView.ViewHolder {
        private final ItemUnavailableTicketsTitleBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemUnAvailableTicketTitleHolder(ItemUnavailableTicketsTitleBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind(GlimmerTicketListItem.UnAvailableTicketTitle item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.cardNameTextView.setText(item.getTitle());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBindTicketTime(Context context, GlimmerPartyMember glimmerPartyMember) {
        String str;
        Date validEndDate;
        String str2;
        Date validStartDate;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(context.getString(R$string.glimmer_valid_date_format), Locale.getDefault(Locale.Category.FORMAT));
        String str3 = "";
        if (glimmerPartyMember == null || (validStartDate = glimmerPartyMember.getValidStartDate()) == null || (str = simpleDateFormat.format(validStartDate)) == null) {
            str = "";
        }
        if (glimmerPartyMember != null && (validEndDate = glimmerPartyMember.getValidEndDate()) != null && (str2 = simpleDateFormat.format(validEndDate)) != null) {
            str3 = str2;
        }
        if (str.length() == 0) {
            return str3;
        }
        if (str3.length() == 0) {
            return str;
        }
        return str + " - " + str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String insertSpacesEveryFiveCharacters(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (i > 0 && i % 5 == 0) {
                sb.append(" ");
            }
            sb.append(str.charAt(i));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dataList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        GlimmerTicketListItem glimmerTicketListItem = this.dataList.get(i);
        if (glimmerTicketListItem instanceof GlimmerTicketListItem.ListTitle) {
            return CreatePartyViewTypeWrapper.ListTitle.getValue();
        }
        if (glimmerTicketListItem instanceof GlimmerTicketListItem.AvailableTicketTitle) {
            return CreatePartyViewTypeWrapper.AvailableTicketTitle.getValue();
        }
        if (glimmerTicketListItem instanceof GlimmerTicketListItem.AvailableTicket) {
            return CreatePartyViewTypeWrapper.AvailableTicket.getValue();
        }
        if (glimmerTicketListItem instanceof GlimmerTicketListItem.UnAvailableTicket) {
            return CreatePartyViewTypeWrapper.UnAvailableTicket.getValue();
        }
        if (glimmerTicketListItem instanceof GlimmerTicketListItem.UnAvailableTicketTitle) {
            return CreatePartyViewTypeWrapper.UnAvailableTicketTitle.getValue();
        }
        if (glimmerTicketListItem instanceof GlimmerTicketListItem.LinkedTicket) {
            return CreatePartyViewTypeWrapper.LinkedTicket.getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String getSelectedTicketVid() {
        for (GlimmerTicketListItem glimmerTicketListItem : this.dataList) {
            if (glimmerTicketListItem instanceof GlimmerTicketListItem.AvailableTicket) {
                GlimmerTicketListItem.AvailableTicket availableTicket = (GlimmerTicketListItem.AvailableTicket) glimmerTicketListItem;
                if (availableTicket.isSelected()) {
                    return availableTicket.getOriginalVid();
                }
            }
        }
        return "";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        NBSActionInstrumentation.setRowTagForList(holder, i);
        Intrinsics.checkNotNullParameter(holder, "holder");
        GlimmerTicketListItem glimmerTicketListItem = this.dataList.get(i);
        if (holder instanceof ItemListTitleHolder) {
            Intrinsics.checkNotNull(glimmerTicketListItem, "null cannot be cast to non-null type com.disney.wdpro.glimmer.ui.binding.model.GlimmerTicketListItem.ListTitle");
            ((ItemListTitleHolder) holder).bind((GlimmerTicketListItem.ListTitle) glimmerTicketListItem);
            return;
        }
        if (holder instanceof ItemAvailableTicketTitleHolder) {
            Intrinsics.checkNotNull(glimmerTicketListItem, "null cannot be cast to non-null type com.disney.wdpro.glimmer.ui.binding.model.GlimmerTicketListItem.AvailableTicketTitle");
            ((ItemAvailableTicketTitleHolder) holder).bind((GlimmerTicketListItem.AvailableTicketTitle) glimmerTicketListItem);
            return;
        }
        if (holder instanceof ItemAvailableTicketHolder) {
            Intrinsics.checkNotNull(glimmerTicketListItem, "null cannot be cast to non-null type com.disney.wdpro.glimmer.ui.binding.model.GlimmerTicketListItem.AvailableTicket");
            ((ItemAvailableTicketHolder) holder).bind((GlimmerTicketListItem.AvailableTicket) glimmerTicketListItem);
            return;
        }
        if (holder instanceof ItemUnAvailableTicketTitleHolder) {
            Intrinsics.checkNotNull(glimmerTicketListItem, "null cannot be cast to non-null type com.disney.wdpro.glimmer.ui.binding.model.GlimmerTicketListItem.UnAvailableTicketTitle");
            ((ItemUnAvailableTicketTitleHolder) holder).bind((GlimmerTicketListItem.UnAvailableTicketTitle) glimmerTicketListItem);
        } else if (holder instanceof ItemUnAvailableTicketHolder) {
            Intrinsics.checkNotNull(glimmerTicketListItem, "null cannot be cast to non-null type com.disney.wdpro.glimmer.ui.binding.model.GlimmerTicketListItem.UnAvailableTicket");
            ((ItemUnAvailableTicketHolder) holder).bind((GlimmerTicketListItem.UnAvailableTicket) glimmerTicketListItem);
        } else if (holder instanceof ItemLinkedTicketHolder) {
            Intrinsics.checkNotNull(glimmerTicketListItem, "null cannot be cast to non-null type com.disney.wdpro.glimmer.ui.binding.model.GlimmerTicketListItem.LinkedTicket");
            ((ItemLinkedTicketHolder) holder).bind((GlimmerTicketListItem.LinkedTicket) glimmerTicketListItem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i == CreatePartyViewTypeWrapper.ListTitle.getValue()) {
            ItemListTitleBinding itemListTitleBindingInflate = ItemListTitleBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemListTitleBindingInflate, "inflate(...)");
            return new ItemListTitleHolder(itemListTitleBindingInflate);
        }
        if (i == CreatePartyViewTypeWrapper.AvailableTicketTitle.getValue()) {
            ItemAvailableTicketsTitleBinding itemAvailableTicketsTitleBindingInflate = ItemAvailableTicketsTitleBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemAvailableTicketsTitleBindingInflate, "inflate(...)");
            return new ItemAvailableTicketTitleHolder(itemAvailableTicketsTitleBindingInflate);
        }
        if (i == CreatePartyViewTypeWrapper.AvailableTicket.getValue()) {
            ItemAvailableTicketsBinding itemAvailableTicketsBindingInflate = ItemAvailableTicketsBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemAvailableTicketsBindingInflate, "inflate(...)");
            return new ItemAvailableTicketHolder(this, itemAvailableTicketsBindingInflate, this.dataList);
        }
        if (i == CreatePartyViewTypeWrapper.UnAvailableTicketTitle.getValue()) {
            ItemUnavailableTicketsTitleBinding itemUnavailableTicketsTitleBindingInflate = ItemUnavailableTicketsTitleBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemUnavailableTicketsTitleBindingInflate, "inflate(...)");
            return new ItemUnAvailableTicketTitleHolder(itemUnavailableTicketsTitleBindingInflate);
        }
        if (i == CreatePartyViewTypeWrapper.UnAvailableTicket.getValue()) {
            ItemUnavailableTicketsBinding itemUnavailableTicketsBindingInflate = ItemUnavailableTicketsBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemUnavailableTicketsBindingInflate, "inflate(...)");
            return new ItemUnAvailableTicketHolder(this, itemUnavailableTicketsBindingInflate);
        }
        if (i == CreatePartyViewTypeWrapper.LinkedTicket.getValue()) {
            ItemLinkedTicketsBinding itemLinkedTicketsBindingInflate = ItemLinkedTicketsBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemLinkedTicketsBindingInflate, "inflate(...)");
            return new ItemLinkedTicketHolder(this, itemLinkedTicketsBindingInflate);
        }
        throw new IllegalArgumentException("unknown item type：" + i);
    }

    public final void setData(final List newData, ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.acpUtils = acpUtils;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: com.disney.wdpro.glimmer.ui.binding.adapter.GlimmerBindingTicketsAdapter$setData$diffResult$1
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areContentsTheSame(int i, int i2) {
                return Intrinsics.areEqual(this.this$0.dataList.get(i), newData.get(i2));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areItemsTheSame(int i, int i2) {
                return Intrinsics.areEqual(this.this$0.dataList.get(i), newData.get(i2));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getNewListSize() {
                return newData.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getOldListSize() {
                return this.this$0.dataList.size();
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.dataList.clear();
        this.dataList.addAll(newData);
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }
}
