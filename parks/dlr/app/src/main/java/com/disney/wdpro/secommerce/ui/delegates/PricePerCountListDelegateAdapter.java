package com.disney.wdpro.secommerce.ui.delegates;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.secommerce.ui.model.PricePerCountListItem;
import com.disney.wdpro.secommerce.ui.views.PricePerCountItemView;
import com.disney.wdpro.secommerce.util.price.PriceUtils;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PricePerCountListDelegateAdapter implements com.disney.wdpro.commons.adapter.c<PricePerCountViewHolder, PricePerCountListItem> {
    private Locale locale;
    private SpecialEventCommerceConfiguration specialEventCommerceConfiguration;

    class PricePerCountViewHolder extends RecyclerView.g0 {
        private Context context;
        private PricePerCountItemView pricePerItem;

        PricePerCountViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.se_item_selectect_ticket_price_per_count, viewGroup, false));
            this.context = viewGroup.getContext();
            this.pricePerItem = (PricePerCountItemView) ((RecyclerView.g0) this).itemView.findViewById(R.id.holder_price_per_item);
        }

        @SuppressLint({"StringFormatMatches"})
        String buildPricePerCountText(PricePerCountItem pricePerCountItem, String str) {
            return pricePerCountItem.isDisplayPrice() ? str.replace("[count]", String.valueOf(pricePerCountItem.getCount())).replace("[ageGroup]", pricePerCountItem.getAgeGroupText()).replace("[price]", PriceUtils.formatCurrency(pricePerCountItem.getPrice(), PricePerCountListDelegateAdapter.this.locale)) : this.context.getString(R.string.modifications_change_number_of_days_selected_ticket_age_group, Integer.valueOf(pricePerCountItem.getCount()), pricePerCountItem.getAgeGroupText());
        }

        public Context getContext() {
            return ((RecyclerView.g0) this).itemView.getContext();
        }

        String getSubTotal(PricePerCountItem pricePerCountItem) {
            return this.context.getString(R.string.se_price_format, PriceUtils.formatCurrency(pricePerCountItem.getSubtotal(), PricePerCountListDelegateAdapter.this.locale));
        }
    }

    public PricePerCountListDelegateAdapter(SpecialEventCommerceConfiguration specialEventCommerceConfiguration) {
        this.specialEventCommerceConfiguration = specialEventCommerceConfiguration;
        this.locale = specialEventCommerceConfiguration.getThemePark().getLocale();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private void buildPricePerItem(PricePerCountViewHolder pricePerCountViewHolder, List<PricePerCountItem> list, String str, String str2, String str3, String str4, String str5, String str6, Context context) {
        int i;
        if (pricePerCountViewHolder.pricePerItem == null) {
            return;
        }
        pricePerCountViewHolder.pricePerItem.removeAllViews();
        if (list != null) {
            for (PricePerCountItem pricePerCountItem : list) {
                PricePerCountItemView pricePerCountItemView = new PricePerCountItemView(context);
                String ageGroup = pricePerCountItem.getAgeGroup();
                ageGroup.getClass();
                byte b = -1;
                switch (ageGroup) {
                    case "allAges":
                        b = 0;
                    case "adult":
                        b = 1;
                    case "child":
                        b = 2;
                    default:
                        switch (b) {
                            case 0:
                                str2 = str2;
                                pricePerCountItem.setAgeGroupText(str4);
                                if (pricePerCountItem.getCount() > 0) {
                                    i = 0;
                                } else {
                                    i = 8;
                                }
                                pricePerCountItemView.setPriceVisibility(i);
                                pricePerCountItemView.setPrice(PriceUtils.getSpannableString(pricePerCountViewHolder.buildPricePerCountText(pricePerCountItem, str5)).toString());
                                pricePerCountItemView.setSubTotalVisibility(8);
                                pricePerCountItemView.setPricePerCountTextContentDescription(pricePerCountItem, str2, str3, str6, this.locale);
                                if (!DisneyThemePark.WDW.equals(this.specialEventCommerceConfiguration.getThemePark()) && pricePerCountItem.isDisplayTotal()) {
                                    pricePerCountItemView.setSubTotalVisibility(0);
                                    pricePerCountItemView.setSubTotal(pricePerCountViewHolder.getSubTotal(pricePerCountItem));
                                }
                                pricePerCountViewHolder.pricePerItem.addView(pricePerCountItemView);
                                break;
                            case 1:
                                pricePerCountItem.setAgeGroupText(str);
                                if (pricePerCountItem.getCount() > 0) {
                                    i = 0;
                                } else {
                                    i = 8;
                                }
                                pricePerCountItemView.setPriceVisibility(i);
                                pricePerCountItemView.setPrice(PriceUtils.getSpannableString(pricePerCountViewHolder.buildPricePerCountText(pricePerCountItem, str5)).toString());
                                pricePerCountItemView.setSubTotalVisibility(8);
                                pricePerCountItemView.setPricePerCountTextContentDescription(pricePerCountItem, str2, str3, str6, this.locale);
                                if (!DisneyThemePark.WDW.equals(this.specialEventCommerceConfiguration.getThemePark())) {
                                }
                                pricePerCountViewHolder.pricePerItem.addView(pricePerCountItemView);
                                break;
                            case 2:
                                pricePerCountItem.setAgeGroupText(str2);
                                if (pricePerCountItem.getCount() > 0) {
                                    i = 0;
                                } else {
                                    i = 8;
                                }
                                pricePerCountItemView.setPriceVisibility(i);
                                pricePerCountItemView.setPrice(PriceUtils.getSpannableString(pricePerCountViewHolder.buildPricePerCountText(pricePerCountItem, str5)).toString());
                                pricePerCountItemView.setSubTotalVisibility(8);
                                pricePerCountItemView.setPricePerCountTextContentDescription(pricePerCountItem, str2, str3, str6, this.locale);
                                if (!DisneyThemePark.WDW.equals(this.specialEventCommerceConfiguration.getThemePark())) {
                                }
                                pricePerCountViewHolder.pricePerItem.addView(pricePerCountItemView);
                                break;
                            default:
                                throw new RuntimeException("Cannot determine age group text!");
                        }
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public PricePerCountViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new PricePerCountViewHolder(viewGroup);
    }

    public void onBindViewHolder(PricePerCountViewHolder pricePerCountViewHolder, PricePerCountListItem pricePerCountListItem) {
        buildPricePerItem(pricePerCountViewHolder, pricePerCountListItem.getPricePerCountItemList(), pricePerCountListItem.getAdultLabelString(), pricePerCountListItem.getChildLabelString(), pricePerCountListItem.getChildLabelAccessibilityString(), pricePerCountListItem.getAllAgesLabelString(), pricePerCountListItem.getSelectedTicketAgeGroupLabelString(), pricePerCountListItem.getSelectedTicketAgeGroupLabelAccessibilityString(), pricePerCountViewHolder.getContext());
    }
}
