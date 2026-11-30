package com.disney.wdpro.apcommerce.ui.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.PriceUtils;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes33.dex */
public abstract class BaseAnnualPassCardView extends FrameLayout {
    public TextView admissionDays;
    protected CardView cardView;
    public TextView depositView;
    public TextView discountPercentage;
    protected View discountView;
    protected ViewGroup layout;
    protected LinearLayout monthlyPaymentLayout;
    public TextView name;
    public TextView paymentDescription;
    protected ImageView rotateView;
    protected ImageView specialOfferIcon;
    public TextView subtotalPrice;
    public TextView subtotalPriceMonth;

    /* JADX INFO: renamed from: com.disney.wdpro.apcommerce.ui.views.BaseAnnualPassCardView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType;

        static {
            int[] iArr = new int[ProductCategoryType.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType = iArr;
            try {
                iArr[ProductCategoryType.ANNUAL_PASS_SALES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.ANNUAL_PASS_UPGRADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.ANNUAL_PASS_RENEWALS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public BaseAnnualPassCardView(Context context) {
        this(context, null);
    }

    public void bindCard(AnnualPassItem annualPassItem, BaseCardDelegateAdapter.AnnualPassCardListener annualPassCardListener, PassesResourceManager passesResourceManager) {
        String salesLanding;
        setText(this.name, annualPassItem.getName());
        setText(this.admissionDays, annualPassItem.getAdmissionDays());
        if (annualPassItem.isSoldOut()) {
            setTextVisibility(this.paymentDescription, false);
            setTextVisibility(this.subtotalPriceMonth, false);
            setTextVisibility(this.depositView, false);
            setTextVisibility(this.discountPercentage, false);
            this.specialOfferIcon.setVisibility(8);
            int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[annualPassItem.getProductCategoryType().ordinal()];
            if (i == 1) {
                salesLanding = passesResourceManager.getSalesLanding("soldOutLabel");
            } else if (i != 2) {
                salesLanding = i != 3 ? "" : passesResourceManager.getRenewalsLanding("soldOutLabel");
            } else {
                salesLanding = passesResourceManager.getUpgradesLanding("soldOutLabel");
            }
            setText(this.subtotalPrice, salesLanding);
            this.subtotalPrice.setContentDescription(salesLanding);
            return;
        }
        setTextVisibility(this.paymentDescription, true);
        setTextVisibility(this.discountPercentage, true);
        setText(this.paymentDescription, passesResourceManager.getBrick(PassesResourceConstants.BrickConstants.TOTAL_BEFORE_TAX_LABEL));
        if (!annualPassItem.isMonthlyPaymentElegible() || annualPassItem.hasOutOfState()) {
            setTextVisibility(this.subtotalPriceMonth, false);
            setText(this.paymentDescription, annualPassItem.getFullPaymentDescription());
            PriceUtils.setPriceSpannable(passesResourceManager.getBrick(PassesResourceConstants.BrickConstants.CURRENCY) + annualPassItem.getSubtotalPrice(), this.subtotalPrice);
        } else {
            setTextVisibility(this.subtotalPriceMonth, true);
            PriceUtils.setPriceWithTemplate(passesResourceManager.getBrick(PassesResourceConstants.BrickConstants.PRICE_PER_MONTH), annualPassItem.getPricePerMonth(), this.subtotalPrice, "[price]");
        }
        if (!annualPassItem.isMonthlyPaymentElegible() || y.b(annualPassItem.getDeposit()) || annualPassItem.hasOutOfState()) {
            this.depositView.setVisibility(8);
        } else {
            this.depositView.setVisibility(0);
            PriceUtils.setPriceWithTemplate(passesResourceManager.getBrick(PassesResourceConstants.BrickConstants.AFTER_PRICE_DOWN_PAYMENT), annualPassItem.getDeposit(), this.depositView, "[price]");
        }
        if (!y.b(annualPassItem.getDiscount())) {
            this.specialOfferIcon.setVisibility(0);
            this.discountView.setVisibility(0);
            setText(this.discountPercentage, getContext().getString(R.string.label_include_discount_percentage, annualPassItem.getDiscount()));
        } else {
            if (y.b(annualPassItem.getTicketValue())) {
                return;
            }
            this.specialOfferIcon.setVisibility(8);
            this.discountView.setVisibility(0);
            this.discountPercentage.setText(StringUtils.joinNonEmpty(APCommerceConstants.BLANK_SPACE, annualPassItem.getTicketValue(), passesResourceManager.getBrick("ticketValueApplied")));
        }
    }

    public View getRotateView() {
        return this.rotateView;
    }

    public void setCardBackgroundColor(int i) {
        this.cardView.setCardBackgroundColor(i);
    }

    protected void setContentDescription(TextView textView, String str) {
        if (textView == null || str == null) {
            return;
        }
        textView.setContentDescription(str);
    }

    public void setLayoutColor(int i) {
        this.layout.setBackgroundColor(i);
    }

    public void setRotationViewDrawable(Drawable drawable) {
        this.rotateView.setImageDrawable(drawable);
    }

    protected void setText(TextView textView, String str) {
        if (textView == null || y.b(str)) {
            return;
        }
        textView.setText(str);
    }

    public void setTextColor(int i) {
        this.name.setTextColor(i);
        this.admissionDays.setTextColor(i);
        this.paymentDescription.setTextColor(i);
        this.subtotalPrice.setTextColor(i);
        this.subtotalPriceMonth.setTextColor(i);
        this.discountPercentage.setTextColor(i);
        this.depositView.setTextColor(i);
    }

    protected void setTextVisibility(TextView textView, boolean z) {
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    public BaseAnnualPassCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseAnnualPassCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    protected void setText(TextView textView, Spanned spanned) {
        if (textView == null || spanned == null) {
            return;
        }
        textView.setText(spanned);
    }
}
