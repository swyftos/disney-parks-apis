package com.disney.wdpro.base_sales_ui_lib.fragments;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.r0;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.ui.BLockOutDatesCTAClickableSpan;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.BrickTitleCreator;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.PricePerTicketViewCreator;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.TicketSalesLayoutProvider;
import com.disney.wdpro.base_sales_ui_lib.utils.DisplayPriceFormatter;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.base_sales_ui_lib.views.NorgieView;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.google.common.base.s;
import com.google.common.base.y;
import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.regex.Matcher;
import y4.j;

/* JADX INFO: loaded from: classes34.dex */
public class SelectedProductsUIHelper implements TicketBrickUiHelper {
    private static final String BLOCK_OUT_DATES_STRING = "blockout dates";
    private TicketSalesAnalyticsHelper analyticsHelper;
    private BlockOutDatesActionListener blockOutDatesActionListener;
    private boolean displaySubCaption;
    private final FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier;
    private final ResidentOfferManager residentOfferManager;
    private final PricePerTicketViewCreator ticketsCountCreator;
    private final BrickTitleCreator titleCreator;

    /* JADX INFO: Access modifiers changed from: private */
    static class ViewHolderItem {
        View backOfBrickContent;
        ImageView backOfCardButton;
        TextView backOfCardDescription;
        LinearLayout belowOfTheBrickContainer;
        FrameLayout blockOutDatesLinkContainer;
        TextView checkoutButton;
        View frontOfBrickContent;
        ImageView frontOfCardButton;
        ViewGroup listItem;
        NorgieView magicMorningNorgieView;
        NorgieView maxPassNorgieView;
        SelectedTicketProducts selectedTicketProducts;
        FrameLayout ticketCountFrame;
        View ticketCountView;
        View ticketDivider;
        TextView ticketPriceTextItem;
        TextView ticketPriceTextItemBack;
        TextView ticketPriceTextLabel;
        TextView ticketPriceTextLabelBack;
        FrameLayout ticketTitleFrameBack;
        FrameLayout ticketTitleFrameFront;
        View ticketTitleViewBack;
        View ticketTitleViewFront;

        private ViewHolderItem() {
        }
    }

    public SelectedProductsUIHelper(FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, BrickTitleCreator brickTitleCreator, PricePerTicketViewCreator pricePerTicketViewCreator, ResidentOfferManager residentOfferManager) {
        this.flippedViewVisibilityNotifier = flippedViewVisibilityNotifier;
        this.analyticsHelper = (TicketSalesAnalyticsHelper) s.t(ticketSalesAnalyticsHelper, "ticketSalesAnalyticsHelper == null");
        this.titleCreator = brickTitleCreator;
        this.ticketsCountCreator = pricePerTicketViewCreator;
        this.residentOfferManager = residentOfferManager;
    }

    private void addBlockoutClickableSpan(SpannableString spannableString, final SelectedTicketProducts selectedTicketProducts, Context context) {
        int iIndexOf = spannableString.toString().toLowerCase().indexOf(BLOCK_OUT_DATES_STRING);
        if (iIndexOf > 0) {
            spannableString.setSpan(new BLockOutDatesCTAClickableSpan(context, new BLockOutDatesCTAClickableSpan.BLockOutDatesCTAClickableSpanListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.e
                @Override // com.disney.wdpro.base_sales_ui_lib.ui.BLockOutDatesCTAClickableSpan.BLockOutDatesCTAClickableSpanListener
                public final void onBlockOutDatesCTAClick(View view) {
                    this.a.lambda$addBlockoutClickableSpan$1(selectedTicketProducts, view);
                }
            }), iIndexOf, iIndexOf + 14, 33);
        }
    }

    private void buildBackOfBrickFormPolicies(boolean z, final ViewHolderItem viewHolderItem, StringBuilder sb, StringBuilder sb2, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, SpannableStringBuilder spannableStringBuilder3, SpannableStringBuilder spannableStringBuilder4, String str, SpannableString spannableString) {
        Context context = viewHolderItem.listItem.getContext();
        Price price = (Price) viewHolderItem.selectedTicketProducts.getCombinedTotal().c();
        SelectedTicketProducts selectedTicketProducts = viewHolderItem.selectedTicketProducts;
        if (!y.b(spannableString.toString())) {
            viewHolderItem.backOfCardDescription.setLinksClickable(true);
            viewHolderItem.backOfCardDescription.setText(spannableString);
            viewHolderItem.backOfCardDescription.setMovementMethod(LinkMovementMethod.getInstance());
        }
        viewHolderItem.ticketPriceTextItemBack.setText(DisplayPriceFormatter.formatDisplayPrice(price));
        if (selectedTicketProducts.getTicketDisplayNames() != null && selectedTicketProducts.getTicketDisplayNames().d()) {
            DisplayNames.TicketTitle ticketTitle = (DisplayNames.TicketTitle) ((DisplayNames) selectedTicketProducts.getTicketDisplayNames().c()).getTicketTitle().c();
            DisplayNameMap.Type type = DisplayNameMap.Type.PLAIN_TEXT;
            sb2.append(ticketTitle.getCaption(type));
            sb2.append(context.getString(R.string.accessibility_label_separator));
            sb2.append(((DisplayNames.TicketTitle) ((DisplayNames) selectedTicketProducts.getTicketDisplayNames().c()).getTicketTitle().c()).getTitle(type));
            sb2.append(context.getString(R.string.accessibility_label_separator));
        }
        sb2.append((CharSequence) spannableStringBuilder);
        sb2.append(context.getString(R.string.ticket_sales_newline));
        if (!y.b(spannableStringBuilder2.toString())) {
            viewHolderItem.magicMorningNorgieView.setDetails1(spannableStringBuilder2.toString());
            sb2.append(viewHolderItem.magicMorningNorgieView.getTitle());
            sb2.append(context.getString(R.string.ticket_sales_newline));
            sb2.append(spannableStringBuilder2.toString());
            sb2.append(context.getString(R.string.ticket_sales_newline));
            viewHolderItem.magicMorningNorgieView.setVisibility(0);
            viewHolderItem.magicMorningNorgieView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.SelectedProductsUIHelper.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (viewHolderItem.magicMorningNorgieView.isDetailsOpen()) {
                        Map<String, String> defaultContext = SelectedProductsUIHelper.this.analyticsHelper.getDefaultContext();
                        defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRODUCT_STRING, TicketSalesAnalyticsUtil.getAnalyticsProductString(viewHolderItem.selectedTicketProducts));
                        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(viewHolderItem.selectedTicketProducts));
                        defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_STORE, TicketSalesAnalyticsConstants.TICKET_SALES_VALUE_STORE);
                        SelectedProductsUIHelper.this.analyticsHelper.trackAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_MAGIC_MORNING, defaultContext);
                    }
                }
            });
        }
        if (!y.b(spannableStringBuilder3.toString()) && !y.b(spannableStringBuilder4.toString())) {
            viewHolderItem.maxPassNorgieView.setTitle(spannableStringBuilder3.toString());
            viewHolderItem.maxPassNorgieView.setDetails1(getSpannableStringWithURL(spannableStringBuilder4, str));
            sb2.append(spannableStringBuilder3.toString());
            sb2.append(context.getString(R.string.ticket_sales_newline));
            sb2.append(spannableStringBuilder4.toString());
            sb2.append(context.getString(R.string.ticket_sales_newline));
            viewHolderItem.maxPassNorgieView.setVisibility(0);
            viewHolderItem.maxPassNorgieView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.SelectedProductsUIHelper.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    viewHolderItem.maxPassNorgieView.isDetailsOpen();
                }
            });
        }
        setTotalPriceLabel((Price) viewHolderItem.selectedTicketProducts.getCombinedTax().h(), viewHolderItem.ticketPriceTextLabelBack);
        sb2.append(context.getString(R.string.ticket_sales_cd_total_price_brick, viewHolderItem.ticketPriceTextLabelBack.getTag(R.string.ticket_sales_cd_accessibility_key), DisplayPriceFormatter.formatDisplayPrice(price)));
        viewHolderItem.backOfCardButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.SelectedProductsUIHelper.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                viewHolderItem.backOfCardButton.setEnabled(false);
                new FlipCardAnimationUtils(SelectedProductsUIHelper.this.flippedViewVisibilityNotifier).flipCard(FlipCardAnimationUtils.FlipDegrees.CARD_POSITION.getDegrees(), FlipCardAnimationUtils.FlipDegrees.MID_FLIP_BACK_OF_CARD_POSITION.getDegrees(), viewHolderItem.listItem);
                viewHolderItem.frontOfCardButton.setEnabled(true);
                Map<String, String> defaultContext = SelectedProductsUIHelper.this.analyticsHelper.getDefaultContext();
                defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRODUCT_STRING, TicketSalesAnalyticsUtil.getAnalyticsProductString(viewHolderItem.selectedTicketProducts));
                defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(viewHolderItem.selectedTicketProducts));
                defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRODVIEW, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT);
                defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_STORE, TicketSalesAnalyticsConstants.TICKET_SALES_VALUE_STORE);
                defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW, "back");
                SelectedProductsUIHelper.this.analyticsHelper.trackAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_DETAIL_CLOSE, defaultContext);
            }
        });
        if (z) {
            viewHolderItem.checkoutButton.setVisibility(0);
            sb2.append(context.getString(R.string.ticket_sales_cd_button_postfix, context.getString(R.string.ticket_sales_express_checkout_button)));
        } else {
            viewHolderItem.checkoutButton.setVisibility(4);
        }
        r0.n0(viewHolderItem.frontOfCardButton, new androidx.core.view.a() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.SelectedProductsUIHelper.5
            public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
                super.onInitializeAccessibilityNodeInfo(view, jVar);
                jVar.q0("");
            }
        });
        viewHolderItem.frontOfBrickContent.setContentDescription(sb);
        viewHolderItem.backOfBrickContent.setContentDescription(sb2.toString().replace(context.getString(R.string.ticket_sales_accessibility_fastpass_name), context.getString(R.string.ticket_sales_accessibility_fastpass_name_divided)));
        ImageView imageView = viewHolderItem.frontOfCardButton;
        com.disney.wdpro.support.util.b.h(imageView, imageView.getContentDescription().toString());
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.m(viewHolderItem.frontOfCardButton.getContentDescription().toString());
        if (selectedTicketProducts.getTicketDisplayNames() != null && selectedTicketProducts.getTicketDisplayNames().d()) {
            dVar.f(String.format(context.getString(R.string.ticket_sales_accessibility_more_information), ((DisplayNames.TicketTitle) ((DisplayNames) selectedTicketProducts.getTicketDisplayNames().c()).getTicketTitle().c()).getTitle(DisplayNameMap.Type.PLAIN_TEXT)));
        }
        viewHolderItem.frontOfCardButton.setContentDescription(dVar.toString());
    }

    private SpannableString getSpannableStringWithURL(SpannableStringBuilder spannableStringBuilder, String str) {
        SpannableString spannableString = new SpannableString(spannableStringBuilder);
        Matcher matcher = Patterns.WEB_URL.matcher(str);
        final String strGroup = null;
        while (matcher.find()) {
            strGroup = matcher.group();
        }
        if (!y.b(strGroup)) {
            String str2 = str.split(">")[1].split("<")[0];
            int iIndexOf = spannableStringBuilder.toString().indexOf(str2);
            spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.SelectedProductsUIHelper.6
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    Context applicationContext = view.getContext().getApplicationContext();
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addFlags(268435456);
                    intent.setData(Uri.parse(strGroup));
                    applicationContext.startActivity(intent);
                }
            }, iIndexOf, str2.length() + iIndexOf, 33);
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addBlockoutClickableSpan$1(SelectedTicketProducts selectedTicketProducts, View view) {
        this.blockOutDatesActionListener.navigateToBlockOutDates(selectedTicketProducts, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$populateSelectedTicketHeader$0(ViewHolderItem viewHolderItem, View view) {
        BlockOutDatesActionListener blockOutDatesActionListener = this.blockOutDatesActionListener;
        if (blockOutDatesActionListener != null) {
            blockOutDatesActionListener.navigateToBlockOutDates(viewHolderItem.selectedTicketProducts, false);
        }
    }

    private void setTotalPriceLabel(Price price, TextView textView) {
        Context context = textView.getContext();
        if (price == null || BigDecimal.ZERO.compareTo(price.getValue()) == 0) {
            textView.setText(R.string.ticket_sales_total_price_without_tax_description);
            textView.setTag(R.string.ticket_sales_cd_accessibility_key, context.getString(R.string.ticket_sales_total_price_without_tax_description));
        } else {
            textView.setText(R.string.ticket_sales_total_price_including_tax_description);
            textView.setTag(R.string.ticket_sales_cd_accessibility_key, context.getString(R.string.ticket_sales_cd_total_price_including_tax));
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketBrickUiHelper
    public View createSelectedProductsView(LayoutInflater layoutInflater, ViewGroup viewGroup, SelectedTicketProducts selectedTicketProducts) {
        View viewInflate = layoutInflater.inflate(new TicketSalesLayoutProvider(selectedTicketProducts.getWebStoreId()).getBrickListItemLayoutID().intValue(), viewGroup, false);
        ViewHolderItem viewHolderItem = new ViewHolderItem();
        viewHolderItem.selectedTicketProducts = selectedTicketProducts;
        viewHolderItem.listItem = (ViewGroup) viewInflate.findViewById(R.id.ticket_brick_container);
        viewHolderItem.blockOutDatesLinkContainer = (FrameLayout) viewInflate.findViewById(R.id.blockout_dates_link_container);
        viewHolderItem.belowOfTheBrickContainer = (LinearLayout) viewInflate.findViewById(R.id.below_the_ticket_container);
        viewHolderItem.ticketDivider = viewInflate.findViewById(R.id.divider_after_list);
        viewHolderItem.ticketTitleFrameFront = (FrameLayout) viewInflate.findViewById(R.id.brick_title_front);
        viewHolderItem.ticketTitleFrameBack = (FrameLayout) viewInflate.findViewById(R.id.brick_title_back);
        viewHolderItem.ticketTitleViewFront = this.titleCreator.createTitleView(layoutInflater, viewHolderItem.ticketTitleFrameFront, BrickTitleCreator.BrickSection.FRONT);
        viewHolderItem.ticketTitleViewBack = this.titleCreator.createTitleView(layoutInflater, viewHolderItem.ticketTitleFrameBack, BrickTitleCreator.BrickSection.BACK);
        viewHolderItem.ticketTitleFrameFront.addView(viewHolderItem.ticketTitleViewFront);
        viewHolderItem.ticketTitleFrameBack.addView(viewHolderItem.ticketTitleViewBack);
        View viewFindViewById = viewInflate.findViewById(R.id.display_ticket_price_front);
        View viewFindViewById2 = viewInflate.findViewById(R.id.display_ticket_price_back);
        viewHolderItem.frontOfBrickContent = viewInflate.findViewById(R.id.price_information_section_front);
        viewHolderItem.backOfBrickContent = viewInflate.findViewById(R.id.price_information_section_back);
        viewHolderItem.ticketPriceTextItem = (TextView) viewFindViewById.findViewById(R.id.ticket_price_text_item);
        viewHolderItem.ticketPriceTextItemBack = (TextView) viewFindViewById2.findViewById(R.id.ticket_price_text_item);
        viewHolderItem.ticketPriceTextLabel = (TextView) viewFindViewById.findViewById(R.id.ticket_price_label);
        viewHolderItem.ticketPriceTextLabelBack = (TextView) viewFindViewById2.findViewById(R.id.ticket_price_label);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.brick_ticket_count_container);
        viewHolderItem.ticketCountFrame = frameLayout;
        viewHolderItem.ticketCountView = this.ticketsCountCreator.createView(layoutInflater, frameLayout);
        viewHolderItem.frontOfCardButton = (ImageView) viewInflate.findViewById(R.id.more_information_icon_front);
        viewHolderItem.backOfCardButton = (ImageView) viewInflate.findViewById(R.id.more_information_icon_back);
        viewHolderItem.backOfCardDescription = (TextView) viewInflate.findViewById(R.id.ticket_description_and_policies);
        viewHolderItem.checkoutButton = (TextView) viewInflate.findViewById(R.id.checkout_button);
        viewHolderItem.magicMorningNorgieView = (NorgieView) viewInflate.findViewById(R.id.magic_morning_learn_more_norgie_view);
        viewHolderItem.maxPassNorgieView = (NorgieView) viewInflate.findViewById(R.id.max_pass_learn_more_norgie_view);
        viewInflate.setTag(viewHolderItem);
        return viewInflate;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0222  */
    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketBrickUiHelper
    public void populateSelectedTicketHeader(TicketSalesConfigManager ticketSalesConfigManager, View view, boolean z, String str, boolean z2) {
        boolean z3;
        final ViewHolderItem viewHolderItem = (ViewHolderItem) view.getTag();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        Context context = view.getContext();
        if (this.residentOfferManager.isResidentOffersEnabled() && this.residentOfferManager.areThereBlockOutDates(viewHolderItem.selectedTicketProducts)) {
            TextView textView = (TextView) LayoutInflater.from(context).inflate(R.layout.link_text_view, (ViewGroup) null);
            textView.setText(R.string.blouck_dates_message);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.lambda$populateSelectedTicketHeader$0(viewHolderItem, view2);
                }
            });
            textView.setContentDescription(context.getString(R.string.block_out_dates_content_description));
            viewHolderItem.blockOutDatesLinkContainer.addView(textView);
            viewHolderItem.blockOutDatesLinkContainer.setVisibility(0);
            viewHolderItem.ticketDivider.setVisibility(0);
        } else {
            viewHolderItem.blockOutDatesLinkContainer.setVisibility(8);
        }
        if (this.residentOfferManager.isResidentOffersEnabled() && z2) {
            viewHolderItem.blockOutDatesLinkContainer.setVisibility(8);
            viewHolderItem.belowOfTheBrickContainer.setVisibility(8);
        }
        if (viewHolderItem.frontOfBrickContent.isSelected()) {
            viewHolderItem.frontOfCardButton.setSelected(false);
            viewHolderItem.frontOfCardButton.setBackground(context.getDrawable(R.drawable.ts_info_icon_selected));
            viewHolderItem.backOfCardButton.setSelected(false);
            viewHolderItem.backOfCardButton.setBackground(context.getDrawable(R.drawable.ts_go_back_arrow_tap));
        }
        if (!y.b(str)) {
            sb.append(str);
            sb2.append(str);
        }
        this.titleCreator.populateTitleView(viewHolderItem.ticketTitleViewBack, sb2, viewHolderItem.selectedTicketProducts, this.displaySubCaption, true);
        StringBuilder sb3 = sb2;
        this.titleCreator.populateTitleView(viewHolderItem.ticketTitleViewFront, sb, viewHolderItem.selectedTicketProducts, this.displaySubCaption, false);
        if (this.residentOfferManager.isResidentOffersEnabled() && !z2) {
            viewHolderItem.belowOfTheBrickContainer.setVisibility(0);
            this.titleCreator.populatePopulateBelowTheBrickContent(viewHolderItem.belowOfTheBrickContainer, sb, viewHolderItem.selectedTicketProducts, false);
        }
        this.ticketsCountCreator.populateView(viewHolderItem.ticketCountView, ticketSalesConfigManager, sb, viewHolderItem.selectedTicketProducts);
        Price price = (Price) viewHolderItem.selectedTicketProducts.getCombinedTotal().c();
        viewHolderItem.ticketPriceTextItem.setText(DisplayPriceFormatter.formatDisplayPrice(price));
        setTotalPriceLabel((Price) viewHolderItem.selectedTicketProducts.getCombinedTax().h(), viewHolderItem.ticketPriceTextLabel);
        sb.append(context.getString(R.string.ticket_sales_cd_total_price_brick, viewHolderItem.ticketPriceTextLabel.getTag(R.string.ticket_sales_cd_accessibility_key), DisplayPriceFormatter.formatDisplayPrice(price)));
        sb.append(context.getString(R.string.accessibility_button_suffix));
        StringBuilder sb4 = sb;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
        LinkedHashSet<Policy> policies = viewHolderItem.selectedTicketProducts.getPolicies();
        if (policies.isEmpty()) {
            viewHolderItem.frontOfCardButton.setVisibility(4);
            return;
        }
        viewHolderItem.frontOfCardButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.SelectedProductsUIHelper.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                viewHolderItem.frontOfCardButton.setEnabled(false);
                new FlipCardAnimationUtils(SelectedProductsUIHelper.this.flippedViewVisibilityNotifier).flipCard(FlipCardAnimationUtils.FlipDegrees.CARD_POSITION.getDegrees(), FlipCardAnimationUtils.FlipDegrees.MID_FLIP_FRONT_OF_CARD_POSITION.getDegrees(), viewHolderItem.listItem);
                viewHolderItem.backOfCardButton.setEnabled(true);
                Map<String, String> defaultContext = SelectedProductsUIHelper.this.analyticsHelper.getDefaultContext();
                defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRODUCT_STRING, TicketSalesAnalyticsUtil.getAnalyticsProductString(viewHolderItem.selectedTicketProducts));
                defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(viewHolderItem.selectedTicketProducts));
                defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRODVIEW, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT);
                defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_STORE, TicketSalesAnalyticsConstants.TICKET_SALES_VALUE_STORE);
                defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_TICKET_DAYS, String.valueOf(viewHolderItem.selectedTicketProducts.getNumberOfSelectedDays()));
                defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW, "front");
                SelectedProductsUIHelper.this.analyticsHelper.trackAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_DETAIL, defaultContext);
            }
        });
        String strSubstring = "";
        String strSubstring2 = strSubstring;
        for (Policy policy : policies) {
            String str2 = (String) policy.getPolicyDescriptionMap().get(PolicyGroup.PolicyDescriptionKey.TERMS_OF_USE_DESCRIPTION);
            StringBuilder sb5 = sb3;
            String str3 = (String) policy.getPolicyDescriptionMap().get(PolicyGroup.PolicyDescriptionKey.TOGGLE_DESCRIPTION);
            String str4 = (String) policy.getPolicyDescriptionMap().get(PolicyGroup.PolicyDescriptionKey.MAX_PASS_TOGGLE_HEADER);
            String str5 = (String) policy.getPolicyDescriptionMap().get(PolicyGroup.PolicyDescriptionKey.MAX_PASS_TOGGLE_BODY);
            StringBuilder sb6 = sb4;
            if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder.append((CharSequence) Html.fromHtml(str2));
                if (str2.contains("<a") && str2.contains("a>")) {
                    String str6 = str2.split("<a")[1];
                    strSubstring = str6.substring(0, str6.indexOf("a>"));
                }
            }
            if (!TextUtils.isEmpty(str3)) {
                spannableStringBuilder2.append((CharSequence) Html.fromHtml(str3));
            }
            if (!TextUtils.isEmpty(str4)) {
                spannableStringBuilder3.append((CharSequence) Html.fromHtml(str4));
            }
            if (TextUtils.isEmpty(str5)) {
                z3 = false;
            } else {
                spannableStringBuilder4.append((CharSequence) Html.fromHtml(str5));
                if (str5.contains("<a") && str5.contains("a>")) {
                    String str7 = str5.split("<a")[1];
                    z3 = false;
                    strSubstring2 = str7.substring(0, str7.indexOf("a>"));
                } else {
                    z3 = false;
                }
            }
            sb3 = sb5;
            sb4 = sb6;
        }
        StringBuilder sb7 = sb3;
        StringBuilder sb8 = sb4;
        SpannableString spannableString = new SpannableString("");
        if (!y.b(spannableStringBuilder.toString())) {
            spannableString = getSpannableStringWithURL(spannableStringBuilder, strSubstring);
            SelectedTicketProducts selectedTicketProducts = viewHolderItem.selectedTicketProducts;
            if (this.residentOfferManager.isResidentOffersEnabled() && this.residentOfferManager.areThereBlockOutDates(selectedTicketProducts)) {
                addBlockoutClickableSpan(spannableString, selectedTicketProducts, context);
            }
        }
        buildBackOfBrickFormPolicies(z, viewHolderItem, sb8, sb7, spannableStringBuilder, spannableStringBuilder2, spannableStringBuilder3, spannableStringBuilder4, strSubstring2, spannableString);
    }

    public SelectedProductsUIHelper(FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, BrickTitleCreator brickTitleCreator, PricePerTicketViewCreator pricePerTicketViewCreator, ResidentOfferManager residentOfferManager, BlockOutDatesActionListener blockOutDatesActionListener, boolean z) {
        this.flippedViewVisibilityNotifier = flippedViewVisibilityNotifier;
        this.analyticsHelper = (TicketSalesAnalyticsHelper) s.t(ticketSalesAnalyticsHelper, "ticketSalesAnalyticsHelper == null");
        this.titleCreator = brickTitleCreator;
        this.ticketsCountCreator = pricePerTicketViewCreator;
        this.residentOfferManager = residentOfferManager;
        this.blockOutDatesActionListener = blockOutDatesActionListener;
        this.displaySubCaption = z;
    }
}
