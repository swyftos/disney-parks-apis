package com.disney.cruise.disneycruise.adapters.delegates;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.feature.menu.model.MultiplePricing;
import com.disney.cruise.disneycruise.model.MenuElement;
import com.disney.cruise.disneycruise.model.MenuItemImage;
import com.disney.cruise.disneycruise.utils.AntiRelativeSizeSpan;
import com.disney.wdpro.R$dimen;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DiningMenuElementDelegate implements Delegate<ViewHolder, MenuElement> {
    private static final Float PROPORTION = Float.valueOf(0.75f);

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, MenuElement item) {
        holder.bind(item);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView descriptionTextView;
        private LinearLayout linearLayoutWithIcon;
        private LinearLayout pricingLayout;
        public TextView titleTextView;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_dining_menu_element, viewGroup, false));
            this.titleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.title);
            this.descriptionTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.description);
            this.pricingLayout = (LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.pricing_layout);
            this.linearLayoutWithIcon = (LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.menu_legend_with_icon);
        }

        public void bind(MenuElement menuElement) {
            this.linearLayoutWithIcon.removeAllViews();
            String description = menuElement.getDescription();
            List<MenuItemImage> menuItemImages = menuElement.getMenuItemImages();
            this.titleTextView.setText(menuElement.getName());
            if (!TextUtils.isEmpty(description)) {
                this.descriptionTextView.setText(description);
                this.descriptionTextView.setVisibility(0);
            } else {
                this.descriptionTextView.setVisibility(8);
            }
            this.pricingLayout.removeAllViews();
            if (menuElement.getPricing() != null) {
                List<MultiplePricing> multiplePricing = menuElement.getPricing().getMultiplePricing();
                int singlePricing = menuElement.getPricing().getSinglePricing();
                if (multiplePricing != null) {
                    this.pricingLayout.setVisibility(0);
                    for (int i = 0; i < multiplePricing.size(); i++) {
                        View viewInflate = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext()).inflate(R$layout.multiple_pricing_layout, (ViewGroup) this.pricingLayout, false);
                        viewInflate.findViewById(R$id.price_label).setText(((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.dining_menu_price_label, multiplePricing.get(i).getLabel()));
                        AppCompatTextView appCompatTextViewFindViewById = viewInflate.findViewById(R$id.price_value);
                        String string = new BigDecimal(new BigInteger(String.valueOf(multiplePricing.get(i).getPrice())), 2).toString();
                        DiningMenuElementDelegate.this.formatPrice(appCompatTextViewFindViewById, ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.dining_menu_price, string));
                        viewInflate.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.dining_menu_accessibility_price_text, multiplePricing.get(i).getLabel(), ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.dining_menu_price, string)));
                        this.pricingLayout.addView(viewInflate);
                    }
                } else if (singlePricing > 0) {
                    this.pricingLayout.setVisibility(0);
                    View viewInflate2 = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext()).inflate(R$layout.single_pricing, (ViewGroup) this.pricingLayout, false);
                    DiningMenuElementDelegate.this.formatPrice(viewInflate2.findViewById(R$id.single_pricing), ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.dining_menu_price, new BigDecimal(new BigInteger(String.valueOf(singlePricing)), 2).toString()));
                    this.pricingLayout.addView(viewInflate2);
                }
            }
            if (!menuItemImages.isEmpty()) {
                this.linearLayoutWithIcon.setVisibility(0);
                Collections.sort(menuItemImages);
                for (int i2 = 0; i2 < menuItemImages.size(); i2++) {
                    addLegendRow(this.linearLayoutWithIcon, menuItemImages.get(i2), i2);
                }
                return;
            }
            this.linearLayoutWithIcon.setVisibility(8);
        }

        private void addLegendRow(LinearLayout tableLayoutWithIcon, MenuItemImage menuItemImage, int legendPosition) {
            String alt = menuItemImage.getAlt();
            ImageView imageView = new ImageView(((RecyclerView.ViewHolder) this).itemView.getContext());
            imageView.setBackgroundResource(menuItemImage.getMenuIconResource());
            imageView.setContentDescription(alt);
            imageView.setFocusable(true);
            imageView.setVisibility(0);
            tableLayoutWithIcon.addView(imageView);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            marginLayoutParams.setMarginEnd(((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(R$dimen.margin_small));
            imageView.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void formatPrice(AppCompatTextView equation, String text) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        spannableStringBuilder.setSpan(new AntiRelativeSizeSpan(PROPORTION.floatValue()), text.indexOf(46), text.length(), 33);
        equation.setText(spannableStringBuilder);
    }
}
