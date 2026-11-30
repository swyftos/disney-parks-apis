package com.disney.wdpro.photopass_plus.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.text.Html;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketBrickUiHelper;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.URLSpanNoUnderline;
import com.disney.wdpro.base_sales_ui_lib.views.BaseCreditCardInformation;
import com.disney.wdpro.base_sales_ui_lib.views.CreditCardInformation;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.photopass_plus.R;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceActions;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsUtil;
import com.disney.wdpro.photopass_plus.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.photopass_plus.models.PhotoPassProduct;
import com.disney.wdpro.photopass_plus.utils.ConfirmationMessageHelper;
import com.disney.wdpro.photopass_plus.utils.StringsProvider;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentUsed;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.PurchaseConfirmation;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseConfirmationManagerFragment;
import com.google.common.base.p;
import com.google.common.base.y;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class PhotoPassOrderConfirmationFragment extends BaseConfirmationManagerFragment {
    private static final String ANALYTICS_TICKET_SALES_M_PURCHASE_DEFAULT = "1";
    private static final String ANALYTICS_TICKET_SALES_ORDER_PENDING_DEFAULT = "1";
    private CreditCardInformation ccInfo;
    private TextView deliveryInstructionsBody;
    private TextView deliveryInstructionsHeader;
    private View deliveryInstructionsSeparator;
    private ExperienceActions experienceActions;
    private TextView goToGalleryButton;
    private OrderConfirmationActions orderConfirmationActions;
    private TextView orderConfirmationHeader;
    private TextView orderConfirmationNumber;
    private ViewGroup orderConfirmationNumberContainer;
    private TextView orderDate;
    private TextView orderPlacedHeader;
    private TextView orderPlacedText;
    private PhotoPassPaywallFragment.PayWallActions payWallActions;
    private ViewGroup selectedProductsHeader;
    private View selectedProductsView;
    private StringsProvider stringsProvider;

    public interface OrderConfirmationActions {
        void setPurchaseResult(BookingStatus bookingStatus, PhotoPassProduct photoPassProduct);
    }

    public static PhotoPassOrderConfirmationFragment newInstance(SelectedTicketProducts selectedTicketProducts, Long l) {
        PhotoPassOrderConfirmationFragment photoPassOrderConfirmationFragment = new PhotoPassOrderConfirmationFragment();
        photoPassOrderConfirmationFragment.setArguments(BaseConfirmationFragment.ArgumentBuilder.createInstance().withSelectedTicket(selectedTicketProducts).withTicketOrderForm(l).build());
        return photoPassOrderConfirmationFragment;
    }

    protected TicketBrickUiHelper createTicketBrickUiHelper(FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper) {
        PhotoPassTicketBrickUiHelper photoPassTicketBrickUiHelper = new PhotoPassTicketBrickUiHelper(null, ticketSalesAnalyticsHelper);
        CapturedMediaInfo captureMediaInfo = this.payWallActions.getCaptureMediaInfo();
        if (captureMediaInfo != null) {
            photoPassTicketBrickUiHelper.withCaptureMediaInfo(captureMediaInfo);
        }
        return photoPassTicketBrickUiHelper;
    }

    protected BaseCreditCardInformation getCCInfo() {
        return this.ccInfo;
    }

    protected BaseConfirmationManagerFragment.ConfirmationTitles getConfirmationTitles(PurchaseConfirmation purchaseConfirmation) {
        return new BaseConfirmationManagerFragment.ConfirmationTitles(R.string.ticket_sales_order_confirmation_title, R.string.ticket_sales_order_pending_title);
    }

    protected CharSequence getDeliveryInstructionsBodySpanned(String str, String str2) {
        return URLSpanNoUnderline.replaceURLSpans((Spannable) Html.fromHtml(str));
    }

    protected BaseConfirmationManagerFragment.OrderPlacedUiHelper getOrderPlacedHelper() {
        return new BaseConfirmationManagerFragment.OrderPlacedUiHelper() { // from class: com.disney.wdpro.photopass_plus.fragments.PhotoPassOrderConfirmationFragment.2
            public void updateOrderPlacedUi(PurchaseConfirmation purchaseConfirmation) {
                if (purchaseConfirmation.getOrderStatus() != BookingStatus.BOOKED) {
                    PhotoPassOrderConfirmationFragment.this.orderPlacedHeader.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(PhotoPassOrderConfirmationFragment.this.getString(R.string.ticket_sales_order_confirmation_pending_header)));
                    PhotoPassOrderConfirmationFragment.this.orderPlacedText.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(PhotoPassOrderConfirmationFragment.this.getString(R.string.order_confirmation_pending_text)));
                    return;
                }
                String message = new ConfirmationMessageHelper(PhotoPassOrderConfirmationFragment.this.getContext(), PhotoPassOrderConfirmationFragment.this.stringsProvider).getMessage(PhotoPassProduct.getProduct(PhotoPassOrderConfirmationFragment.this.getSelectedTicketProducts()), PhotoPassOrderConfirmationFragment.this.payWallActions.getCaptureMediaInfo());
                PhotoPassOrderConfirmationFragment.this.orderPlacedText.setText(String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(PhotoPassOrderConfirmationFragment.this.getString(R.string.order_confirmation_message)), message, purchaseConfirmation.getConfirmationEmail()));
                PhotoPassOrderConfirmationFragment.this.orderPlacedHeader.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(PhotoPassOrderConfirmationFragment.this.getString(R.string.ticket_sales_order_confirmation_placed_header)));
            }
        };
    }

    protected View getTicketBrickView() {
        if (this.selectedProductsView == null) {
            View selectedProductView = getSelectedProductView(getLayoutInflater(), this.selectedProductsHeader);
            this.selectedProductsView = selectedProductView;
            this.selectedProductsHeader.addView(selectedProductView);
        }
        return this.selectedProductsView;
    }

    protected CharSequence getTitle() {
        return null;
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.payWallActions = (PhotoPassPaywallFragment.PayWallActions) activity;
            this.orderConfirmationActions = (OrderConfirmationActions) activity;
            this.experienceActions = (ExperienceActions) activity;
            this.stringsProvider = (StringsProvider) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement PayWallActions and ExperienceActions");
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ppp_fragment_order_confirmation, viewGroup, false);
        this.selectedProductsHeader = (ViewGroup) viewInflate.findViewById(R.id.order_confirmation_header);
        this.orderPlacedHeader = (TextView) viewInflate.findViewById(R.id.order_placed_header);
        this.orderPlacedText = (TextView) viewInflate.findViewById(R.id.order_placed_text);
        this.deliveryInstructionsHeader = (TextView) viewInflate.findViewById(R.id.delivery_instructions_header);
        this.deliveryInstructionsBody = (TextView) viewInflate.findViewById(R.id.delivery_instructions_body);
        this.deliveryInstructionsSeparator = viewInflate.findViewById(R.id.delivery_instructions_separator);
        this.orderDate = (TextView) viewInflate.findViewById(R.id.confirmation_date_value);
        this.ccInfo = viewInflate.findViewById(R.id.credit_card_information);
        this.orderConfirmationHeader = (TextView) viewInflate.findViewById(R.id.order_confirmation_code_header);
        this.orderConfirmationNumber = (TextView) viewInflate.findViewById(R.id.order_confirmation_code_text);
        this.orderConfirmationNumberContainer = (ViewGroup) viewInflate.findViewById(R.id.accessibility_confirmation_code_layout);
        TextView textView = (TextView) viewInflate.findViewById(R.id.btn_go_to_gallery);
        this.goToGalleryButton = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopass_plus.fragments.PhotoPassOrderConfirmationFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PhotoPassOrderConfirmationFragment.this.setNextButtonAction();
            }
        });
        return viewInflate;
    }

    protected void renderRemainingUi(PurchaseConfirmation purchaseConfirmation) {
        this.orderConfirmationActions.setPurchaseResult(purchaseConfirmation.getOrderStatus(), PhotoPassProduct.getProduct(getSelectedTicketProducts()));
    }

    protected void sendAnalyticsOrderConfirmationState(PurchaseConfirmation purchaseConfirmation, SelectedTicketProducts selectedTicketProducts) {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PRODUCT_STRING, PhotoPassAnalyticsUtil.getAnalyticsProductString(selectedTicketProducts));
        mapR.put("store", PhotoPassAnalyticsUtil.getAnalyticsStoreName());
        p paymentUsed = purchaseConfirmation.getPaymentUsed();
        mapR.put("paymentmethod", paymentUsed.d() ? y.e(((PaymentUsed) paymentUsed.c()).getCardSubType()) : "");
        if (purchaseConfirmation.getOrderStatus() == BookingStatus.PENDED) {
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ORDER_PENDING, "1");
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_M_PURCHASE_ID, purchaseConfirmation.getOrderId());
        } else {
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_M_PURCHASE_ID, formatConfirmationNumbers(purchaseConfirmation));
        }
        mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_M_PURCHASE, "1");
        CapturedMediaInfo captureMediaInfo = this.payWallActions.getCaptureMediaInfo();
        if (captureMediaInfo != null) {
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PhotoPassAnalyticsUtil.ANALYTICS_DATE_FORMAT, locale);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(PhotoPassAnalyticsUtil.ANALYTICS_TIME_FORMAT, locale);
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_EXPERIENCE_ID, captureMediaInfo.getExperienceId());
            mapR.put("location", captureMediaInfo.getLocation());
            mapR.put("search.window", String.valueOf(captureMediaInfo.getSearchWindow()));
            mapR.put("assetid", captureMediaInfo.getAssetId());
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PHOTO_TYPE, captureMediaInfo.getMediaCategory());
            String str = simpleDateFormat.format(captureMediaInfo.getCaptureDate());
            String str2 = simpleDateFormat2.format(captureMediaInfo.getCaptureDate());
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_SEARCH_DATE, str);
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_SEARCH_TIME, str2);
        }
        ((f) this).analyticsHelper.d(PhotoPassAnalyticsConstants.PHOTO_PASS_STATE_CONFIRMATION, getClass().getSimpleName(), mapR);
        Price price = (Price) selectedTicketProducts.getCombinedTotal().h();
        this.experienceActions.trackOrderConfirmationAction(formatConfirmationNumbers(purchaseConfirmation), (price != null ? price.getValue() : BigDecimal.ZERO).toString(), PhotoPassAnalyticsUtil.getAnalyticsProductString(selectedTicketProducts));
    }

    protected void setConfirmationDate(CharSequence charSequence) {
        this.orderDate.setText(charSequence);
    }

    protected void trackNextAction() {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put("link.category", "PhotoPass");
        ((f) this).analyticsHelper.b(PhotoPassAnalyticsConstants.PHOTO_PASS_ACTION_RETURN_GALLERY, mapR);
    }

    protected void updateConfirmationNumberUi(String str) {
        String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.order_confirmation_number));
        String strA = y.a(str);
        updateHeaderBodyUi(BaseConfirmationManagerFragment.TextViewPair.create(this.orderConfirmationHeader, strAsPhotoPassGlueText), BaseConfirmationManagerFragment.TextViewPair.create(this.orderConfirmationNumber, strA), (View) null);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.e(strAsPhotoPassGlueText, " ");
        if (!y.b(strA)) {
            dVar.o(strA);
        }
        this.orderConfirmationNumberContainer.setContentDescription(dVar.toString());
    }

    protected void updateDeliveryInstructionsUi(CharSequence charSequence, CharSequence charSequence2, String str) {
        updateHeaderBodyUi(BaseConfirmationManagerFragment.TextViewPair.create(this.deliveryInstructionsHeader, charSequence), BaseConfirmationManagerFragment.TextViewPair.create(this.deliveryInstructionsBody, charSequence2), this.deliveryInstructionsSeparator);
    }

    protected void updateNextCallToActionUi(PurchaseConfirmation purchaseConfirmation) {
    }
}
