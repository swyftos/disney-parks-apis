package com.disney.wdpro.base_sales_ui_lib.ui.providers;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesActions;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.utils.DisplayPriceFormatter;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PricePerTicket;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;

/* JADX INFO: loaded from: classes34.dex */
public class ThemeParkPricePerTicketCreator implements PricePerTicketViewCreator {

    protected static final class PricePerTicketViewHolder {
        private TextView ticketAdultTextItem;
        private TextView ticketAllAgesTextItem;
        private TextView ticketChildTextItem;
        private TextView ticketSeniorTextItem;

        protected PricePerTicketViewHolder() {
        }
    }

    protected static void setTextIfPricePresent(TextView textView, Price price, int i, String str, StringBuilder sb) {
        if (price == null) {
            textView.setVisibility(8);
            return;
        }
        Context context = textView.getContext();
        String strValueOf = String.valueOf(i);
        SpannableString displayPrice = DisplayPriceFormatter.formatDisplayPrice(price);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) strValueOf);
        spannableStringBuilder.append((CharSequence) TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE);
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.append((CharSequence) TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) displayPrice);
        spannableStringBuilder.append((CharSequence) context.getString(R.string.ticket_sales_per_ticket));
        sb.append(context.getString(R.string.ticket_sales_cd_party_mix_brick, strValueOf, str.replace(context.getString(R.string.ticket_sales_cd_hyphen), context.getString(R.string.ticket_sales_cd_through)), displayPrice));
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, strValueOf.length(), 33);
        spannableStringBuilder.setSpan(new StyleSpan(1), length, displayPrice.length() + length, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.ui.providers.PricePerTicketViewCreator
    public View createView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ticket_brick_ticket_count, viewGroup, true);
        PricePerTicketViewHolder pricePerTicketViewHolder = new PricePerTicketViewHolder();
        pricePerTicketViewHolder.ticketAdultTextItem = (TextView) viewInflate.findViewById(R.id.ticket_adult_text_item);
        pricePerTicketViewHolder.ticketChildTextItem = (TextView) viewInflate.findViewById(R.id.ticket_child_text_item);
        pricePerTicketViewHolder.ticketSeniorTextItem = (TextView) viewInflate.findViewById(R.id.ticket_senior_text_item);
        pricePerTicketViewHolder.ticketAllAgesTextItem = (TextView) viewInflate.findViewById(R.id.ticket_all_ages_text_item);
        viewInflate.setTag(pricePerTicketViewHolder);
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.ui.providers.PricePerTicketViewCreator
    public void populateView(View view, TicketSalesConfigManager ticketSalesConfigManager, StringBuilder sb, SelectedTicketProducts selectedTicketProducts) {
        Context context = view.getContext();
        PricePerTicketViewHolder pricePerTicketViewHolder = (PricePerTicketViewHolder) view.getTag();
        PricePerTicket pricePerTicket = selectedTicketProducts.getPricePerTicket();
        DisplayNames.TicketTitle ticketTitle = (DisplayNames.TicketTitle) ((DisplayNames) selectedTicketProducts.getTicketDisplayNames().c()).getTicketTitle().c();
        DisplayNameMap.Type type = DisplayNameMap.Type.PLAIN_TEXT;
        sb.append(ticketTitle.getCaption(type));
        sb.append(context.getString(R.string.accessibility_label_separator));
        sb.append(((DisplayNames.TicketTitle) ((DisplayNames) selectedTicketProducts.getTicketDisplayNames().c()).getTicketTitle().c()).getTitle(type));
        sb.append(context.getString(R.string.accessibility_label_separator));
        TicketSalesActions ticketSalesActions = (TicketSalesActions) context;
        String ticketTextByAgeGroup = ticketSalesActions.getTicketTextByAgeGroup(AgeGroup.ADULT, ticketSalesConfigManager);
        String ticketTextByAgeGroup2 = ticketSalesActions.getTicketTextByAgeGroup(AgeGroup.CHILD, ticketSalesConfigManager);
        String ticketTextByAgeGroup3 = ticketSalesActions.getTicketTextByAgeGroup(AgeGroup.SENIOR, ticketSalesConfigManager);
        String ticketTextByAgeGroup4 = ticketSalesActions.getTicketTextByAgeGroup(AgeGroup.ALL_AGES, ticketSalesConfigManager);
        setTextIfPricePresent(pricePerTicketViewHolder.ticketAdultTextItem, (Price) pricePerTicket.getAdultPricePerTicket().h(), selectedTicketProducts.getNumberOfAdultTickets(), ticketTextByAgeGroup, sb);
        setTextIfPricePresent(pricePerTicketViewHolder.ticketChildTextItem, (Price) pricePerTicket.getChildPricePerTicket().h(), selectedTicketProducts.getNumberOfChildTickets(), ticketTextByAgeGroup2, sb);
        setTextIfPricePresent(pricePerTicketViewHolder.ticketSeniorTextItem, (Price) pricePerTicket.getSeniorPricePerTicket().h(), selectedTicketProducts.getNumberOfSeniorTickets(), ticketTextByAgeGroup3, sb);
        setTextIfPricePresent(pricePerTicketViewHolder.ticketAllAgesTextItem, (Price) pricePerTicket.getAllAgesPricePerTicket().h(), selectedTicketProducts.getNumberOfAllAgesTickets(), ticketTextByAgeGroup4, sb);
    }
}
