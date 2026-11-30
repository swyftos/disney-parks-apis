package com.disney.wdpro.ap_commerce_checkout.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.TicketOrder;
import com.disney.wdpro.ap_commerce_checkout.TicketOrderItem;
import com.disney.wdpro.base_sales_ui_lib.utils.DisplayPriceFormatter;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.Pricing;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.google.common.base.p;
import com.google.common.collect.d3;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class APTicketBrickCopyHelper extends APFlowUIHelper {
    private final TicketOrder ticketOrder;

    public APTicketBrickCopyHelper(Context context, SelectedTicketProducts selectedTicketProducts, TicketOrder ticketOrder) {
        super(context, selectedTicketProducts, Boolean.valueOf(ticketOrder.isGuestOnMonthlyPaymentPlan()));
        this.ticketOrder = ticketOrder;
    }

    public String getDisplayNameContentDescription(String str) {
        switch (this.type) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return str.replace(this.context.getString(R.string.ticket_sales_cd_hyphen), this.context.getString(R.string.ticket_sales_cd_through)).replace(this.context.getString(R.string.ap_commerce_florida_res), this.context.getString(R.string.ap_commerce_florida_res_accessibility));
            default:
                return str;
        }
    }

    public String getHeader() {
        switch (this.type) {
            case 1:
            case 2:
            case 3:
            case 4:
                return this.context.getString(R.string.ap_commerce_passes_to_purchase_header_wdw);
            case 5:
            case 6:
                return this.context.getString(R.string.ap_commerce_passes_to_renew_header_wdw);
            case 7:
            case 8:
            case 9:
            case 10:
                return this.context.getString(R.string.ap_commerce_passes_to_purchase_header_dlr);
            case 11:
            case 12:
                return this.context.getString(R.string.ap_commerce_passes_to_renew_header_dlr);
            default:
                return this.emptyString;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0017  */
    /* JADX WARN: Code duplicated, block: B:17:0x001f  */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    public SpannableStringBuilder getMonthPayment() {
        int i = this.type;
        if (i == 1 || i == 3) {
            if (this.ticketOrder.getTotalDepositDue() != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) this.context.getString(R.string.ap_commerce_interest_payment_description));
                spannableStringBuilder.append((CharSequence) this.context.getString(R.string.ap_commerce_new_line));
                spannableStringBuilder.append((CharSequence) DisplayPriceFormatter.formatDisplayPrice(this.ticketOrder.getTotalDepositDue().getTotal()));
                spannableStringBuilder.append((CharSequence) this.context.getString(R.string.ap_commerce_price_down_payment));
                return spannableStringBuilder;
            }
            if (this.ticketOrder.getTotalDepositDue() != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) this.context.getString(R.string.ap_commerce_interest_payment_description));
                return spannableStringBuilder2;
            }
        } else if (i != 5) {
            if (i == 7 || i == 9) {
                if (this.ticketOrder.getTotalDepositDue() != null) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    spannableStringBuilder3.append((CharSequence) this.context.getString(R.string.ap_commerce_interest_payment_description));
                    spannableStringBuilder3.append((CharSequence) this.context.getString(R.string.ap_commerce_new_line));
                    spannableStringBuilder3.append((CharSequence) DisplayPriceFormatter.formatDisplayPrice(this.ticketOrder.getTotalDepositDue().getTotal()));
                    spannableStringBuilder3.append((CharSequence) this.context.getString(R.string.ap_commerce_price_down_payment));
                    return spannableStringBuilder3;
                }
            } else if (i == 11) {
            }
            if (this.ticketOrder.getTotalDepositDue() != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) this.context.getString(R.string.ap_commerce_interest_payment_description));
                return spannableStringBuilder4;
            }
        } else if (this.ticketOrder.getTotalDepositDue() != null) {
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
            spannableStringBuilder5.append((CharSequence) this.context.getString(R.string.ap_commerce_interest_payment_description));
            return spannableStringBuilder5;
        }
        return SpannableStringBuilder.valueOf(this.emptyString);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0017  */
    /* JADX WARN: Code duplicated, block: B:17:0x001f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    public String getMonthPaymentContentDescription() {
        int i = this.type;
        if (i == 1 || i == 3) {
            if (this.ticketOrder.getTotalDepositDue() != null) {
                return new d(this.context).a(R.string.ap_commerce_interest_payment_description_accessibility).f(this.ticketOrder.getTotalDepositDue().getTotal().getDisplayPrice()).f(this.context.getString(R.string.ap_commerce_price_down_payment)).toString();
            }
            if (this.ticketOrder.getTotalDepositDue() != null) {
                return new d(this.context).a(R.string.ap_commerce_interest_payment_description_accessibility).toString();
            }
        } else if (i != 5) {
            if (i == 7 || i == 9) {
                if (this.ticketOrder.getTotalDepositDue() != null) {
                    return new d(this.context).a(R.string.ap_commerce_interest_payment_description_accessibility).f(this.ticketOrder.getTotalDepositDue().getTotal().getDisplayPrice()).f(this.context.getString(R.string.ap_commerce_price_down_payment)).toString();
                }
            } else if (i == 11) {
            }
            if (this.ticketOrder.getTotalDepositDue() != null) {
                return new d(this.context).a(R.string.ap_commerce_interest_payment_description_accessibility).toString();
            }
        } else if (this.ticketOrder.getTotalDepositDue() != null) {
            return new d(this.context).a(R.string.ap_commerce_interest_payment_description_accessibility).toString();
        }
        return this.emptyString;
    }

    public CharSequence getProductPriceInfo(TicketOrderItem ticketOrderItem) {
        switch (this.type) {
            case 1:
            case 3:
            case 7:
            case 9:
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                d3 d3VarJ = ticketOrderItem.getPriceDetailList().j();
                while (d3VarJ.hasNext()) {
                    TicketOrderItem.PriceDetail priceDetail = (TicketOrderItem.PriceDetail) d3VarJ.next();
                    spannableStringBuilder.append((CharSequence) String.valueOf(priceDetail.getQuantity()));
                    spannableStringBuilder.append((CharSequence) this.context.getString(R.string.ap_commerce_x_character));
                    Price pricePerMonth = priceDetail.getPricePerMonth();
                    spannableStringBuilder.append(pricePerMonth != null ? DisplayPriceFormatter.formatDisplayPrice(pricePerMonth) : this.emptyString);
                    spannableStringBuilder.append((CharSequence) this.context.getString(R.string.ap_commerce_per_month));
                    spannableStringBuilder.append((CharSequence) this.context.getString(R.string.ticket_sales_comma));
                    spannableStringBuilder.append((CharSequence) this.context.getString(R.string.ticket_sales_non_breaking_space));
                    Price deposit = priceDetail.getDeposit();
                    spannableStringBuilder.append(deposit != null ? DisplayPriceFormatter.formatDisplayPrice(deposit) : this.emptyString);
                    spannableStringBuilder.append((CharSequence) this.context.getString(R.string.ap_commerce_price_down_payment));
                    spannableStringBuilder.append((CharSequence) this.context.getString(R.string.ap_commerce_new_line));
                }
                return spannableStringBuilder;
            case 2:
            case 4:
            case 6:
            case 8:
            case 10:
            case 12:
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                d3 d3VarJ2 = ticketOrderItem.getPriceDetailList().j();
                while (d3VarJ2.hasNext()) {
                    TicketOrderItem.PriceDetail priceDetail2 = (TicketOrderItem.PriceDetail) d3VarJ2.next();
                    Pricing unitPrice = priceDetail2.getUnitPrice();
                    p subtotal = unitPrice.getSubtotal();
                    Price total = subtotal.d() ? (Price) subtotal.c() : unitPrice.getTotal();
                    spannableStringBuilder2.append((CharSequence) String.valueOf(priceDetail2.getQuantity()));
                    spannableStringBuilder2.append((CharSequence) this.context.getString(R.string.ap_commerce_x_character));
                    spannableStringBuilder2.append((CharSequence) DisplayPriceFormatter.formatDisplayPrice(total));
                    spannableStringBuilder2.append((CharSequence) this.context.getString(R.string.ap_commerce_pass));
                    spannableStringBuilder2.append((CharSequence) this.context.getString(R.string.ap_commerce_new_line));
                }
                return spannableStringBuilder2;
            case 5:
            case 11:
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                d3 d3VarJ3 = ticketOrderItem.getPriceDetailList().j();
                while (d3VarJ3.hasNext()) {
                    TicketOrderItem.PriceDetail priceDetail3 = (TicketOrderItem.PriceDetail) d3VarJ3.next();
                    spannableStringBuilder3.append((CharSequence) String.valueOf(priceDetail3.getQuantity()));
                    spannableStringBuilder3.append((CharSequence) this.context.getString(R.string.ap_commerce_x_character));
                    Price pricePerMonth2 = priceDetail3.getPricePerMonth();
                    spannableStringBuilder3.append(pricePerMonth2 != null ? DisplayPriceFormatter.formatDisplayPrice(pricePerMonth2) : this.emptyString);
                    spannableStringBuilder3.append((CharSequence) this.context.getString(R.string.ap_commerce_per_month));
                    spannableStringBuilder3.append((CharSequence) this.context.getString(R.string.ap_commerce_new_line));
                }
                return spannableStringBuilder3;
            default:
                return this.emptyString;
        }
    }

    public CharSequence getProductPriceInfoAccessibility(TicketOrderItem ticketOrderItem) {
        switch (this.type) {
            case 1:
            case 3:
            case 7:
            case 9:
                StringBuilder sb = new StringBuilder();
                d3 d3VarJ = ticketOrderItem.getPriceDetailList().j();
                while (d3VarJ.hasNext()) {
                    TicketOrderItem.PriceDetail priceDetail = (TicketOrderItem.PriceDetail) d3VarJ.next();
                    int quantity = priceDetail.getQuantity();
                    Price pricePerMonth = priceDetail.getPricePerMonth();
                    Price deposit = priceDetail.getDeposit();
                    if (deposit == null) {
                        sb.append(this.context.getResources().getString(R.string.ap_commerce_cd_passes_price_info_per_month, Integer.valueOf(quantity), this.context.getResources().getQuantityString(R.plurals.passes_accessibility, quantity), pricePerMonth));
                    } else {
                        sb.append(this.context.getResources().getString(R.string.ap_commerce_pass_price_info_with_payment_plan_and_down_payment, Integer.valueOf(quantity), pricePerMonth, deposit));
                    }
                    sb.append(this.context.getResources().getString(R.string.ap_commerce_new_line));
                }
                return sb;
            case 2:
            case 4:
            case 6:
            case 8:
            case 10:
            case 12:
                StringBuilder sb2 = new StringBuilder();
                d3 d3VarJ2 = ticketOrderItem.getPriceDetailList().j();
                while (d3VarJ2.hasNext()) {
                    TicketOrderItem.PriceDetail priceDetail2 = (TicketOrderItem.PriceDetail) d3VarJ2.next();
                    Pricing unitPrice = priceDetail2.getUnitPrice();
                    p subtotal = unitPrice.getSubtotal();
                    Price total = subtotal.d() ? (Price) subtotal.c() : unitPrice.getTotal();
                    int quantity2 = priceDetail2.getQuantity();
                    sb2.append(this.context.getString(R.string.ap_commerce_cd_passes_price_info_per_pass, Integer.valueOf(quantity2), this.context.getResources().getQuantityString(R.plurals.passes_accessibility, quantity2), total));
                    sb2.append(this.context.getResources().getString(R.string.ap_commerce_new_line));
                }
                return sb2;
            case 5:
            case 11:
                StringBuilder sb3 = new StringBuilder();
                d3 d3VarJ3 = ticketOrderItem.getPriceDetailList().j();
                while (d3VarJ3.hasNext()) {
                    TicketOrderItem.PriceDetail priceDetail3 = (TicketOrderItem.PriceDetail) d3VarJ3.next();
                    int quantity3 = priceDetail3.getQuantity();
                    sb3.append(this.context.getResources().getString(R.string.ap_commerce_cd_passes_price_info_per_month, Integer.valueOf(quantity3), this.context.getResources().getQuantityString(R.plurals.passes_accessibility, quantity3), priceDetail3.getPricePerMonth()));
                    sb3.append(this.context.getResources().getString(R.string.ap_commerce_new_line));
                }
                return sb3;
            default:
                return this.emptyString;
        }
    }

    public CharSequence getTotalBeforeTax() {
        switch (this.type) {
            case 2:
            case 4:
            case 6:
            case 8:
            case 10:
            case 12:
                p subtotal = this.ticketOrder.getPricing().getSubtotal();
                if (this.ticketOrder.getPricing() != null && subtotal.d()) {
                    return DisplayPriceFormatter.formatDisplayPrice((Price) subtotal.c());
                }
            case 1:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
                if (this.ticketOrder.getMonthlyPaymentAmount() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) DisplayPriceFormatter.formatDisplayPrice(this.ticketOrder.getMonthlyPaymentAmount().getPrice()));
                    spannableStringBuilder.append((CharSequence) this.context.getString(R.string.ap_commerce_per_month));
                    return spannableStringBuilder;
                }
            default:
                return SpannableString.valueOf(this.emptyString);
        }
    }

    public String getTotalTaxHeader() {
        switch (this.type) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                return this.context.getString(R.string.ap_commerce_total_label);
            case 2:
            case 4:
            case 6:
                return this.context.getString(R.string.ap_commerce_total_before_tax);
            default:
                return this.emptyString;
        }
    }
}
