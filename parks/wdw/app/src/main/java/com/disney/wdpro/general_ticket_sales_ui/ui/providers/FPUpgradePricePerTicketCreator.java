package com.disney.wdpro.general_ticket_sales_ui.ui.providers;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.PricePerTicketViewCreator;
import com.disney.wdpro.base_sales_ui_lib.utils.DisplayPriceFormatter;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PricePerTicket;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;

/* JADX INFO: loaded from: classes4.dex */
public class FPUpgradePricePerTicketCreator implements PricePerTicketViewCreator {

    private static final class BundlePricePerTicketViewHolder {
        private TextView ticketAllAgesTextItem;

        private BundlePricePerTicketViewHolder() {
        }
    }

    private void setTextIfPricePresent(TextView textView, Price price, int i, String str, StringBuilder sb) {
        if (price == null) {
            textView.setVisibility(8);
            return;
        }
        Context context = textView.getContext();
        String strValueOf = String.valueOf(i);
        SpannableString displayPrice = DisplayPriceFormatter.formatDisplayPrice(price);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) strValueOf);
        spannableStringBuilder.append((CharSequence) Constants.WHITE_SPACE_STRING);
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.append((CharSequence) Constants.WHITE_SPACE_STRING);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) displayPrice);
        spannableStringBuilder.append((CharSequence) context.getString(R.string.ticket_sales_per_ticket_per_day));
        sb.append(context.getString(R.string.ticket_sales_cd_party_mix_brick, strValueOf, str, displayPrice));
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, strValueOf.length(), 33);
        spannableStringBuilder.setSpan(new StyleSpan(1), length, displayPrice.length() + length, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
    }

    public View createView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ticket_brick_bundle_ticket_count, viewGroup, true);
        BundlePricePerTicketViewHolder bundlePricePerTicketViewHolder = new BundlePricePerTicketViewHolder();
        bundlePricePerTicketViewHolder.ticketAllAgesTextItem = (TextView) viewInflate.findViewById(R.id.ticket_all_ages_text_item);
        viewInflate.setTag(bundlePricePerTicketViewHolder);
        return viewInflate;
    }

    public void populateView(View view, TicketSalesConfigManager ticketSalesConfigManager, StringBuilder sb, SelectedTicketProducts selectedTicketProducts) {
        Context context = view.getContext();
        BundlePricePerTicketViewHolder bundlePricePerTicketViewHolder = (BundlePricePerTicketViewHolder) view.getTag();
        PricePerTicket pricePerTicket = selectedTicketProducts.getPricePerTicket();
        setTextIfPricePresent(bundlePricePerTicketViewHolder.ticketAllAgesTextItem, (Price) pricePerTicket.getAllAgesPricePerTicket().h(), selectedTicketProducts.getNumberOfAllAgesTickets(), context.getResources().getQuantityString(R.plurals.ticket_sales_bundle_ticket_count_text, selectedTicketProducts.getNumberOfAllAgesTickets(), Integer.valueOf(selectedTicketProducts.getNumberOfAllAgesTickets())), sb);
    }
}
