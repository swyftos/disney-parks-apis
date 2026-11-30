package com.disney.wdpro.base_sales_ui_lib.fragments;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.TicketSalesConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.AnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.ValidationError;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.ValidationErrorHolder;
import com.disney.wdpro.base_sales_ui_lib.checkout.manager.TicketSalesCheckoutManager;
import com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIComponentProvider;
import com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions;
import com.disney.wdpro.base_sales_ui_lib.interfaces.OrderSummaryAccessibilityHelper;
import com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.ui.FocusAwareListeners;
import com.disney.wdpro.base_sales_ui_lib.ui.ViewControls;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.TicketSalesStringProvider;
import com.disney.wdpro.base_sales_ui_lib.utils.AdobeTargetUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.CardPaymentMethodUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.DisplayPriceFormatter;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.PhoneUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.SafeLinkMovementMethod;
import com.disney.wdpro.base_sales_ui_lib.utils.StringNameBuilder;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.base_sales_ui_lib.utils.URLSpanNoUnderline;
import com.disney.wdpro.base_sales_ui_lib.views.ProgressLoader;
import com.disney.wdpro.base_sales_ui_lib.views.ProgressLoaderBlocking;
import com.disney.wdpro.base_sales_ui_lib.views.ProgressLoaderNonBlocking;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.profile_ui.model.Country;
import com.disney.wdpro.profile_ui.utils.CreditCardLogos;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.BillingAddress;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileGuestBody;
import com.disney.wdpro.service.model.UserIdentification;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.disney.wdpro.service.model.payment.PaymentAccount;
import com.disney.wdpro.service.model.payment.PaymentAccountsResult;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.disney.wdpro.support.permissions.r;
import com.disney.wdpro.support.permissions.s;
import com.disney.wdpro.support.permissions.z;
import com.disney.wdpro.ticket_sales_base_lib.FetchFPTicketEvent;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.SettablePersonName;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.utils.DateUtils;
import com.disney.wdpro.ticket_sales_base_lib.utils.StringUtils;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.h1;
import com.google.common.collect.q1;
import com.google.common.collect.y0;
import com.squareup.otto.Subscribe;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes34.dex */
public abstract class BaseOrderSummaryFragment extends SalesBaseFragment implements TicketSalesTermsAndConditionsFragment.OnTermsAndConditionsAcceptedCallback, s {
    private static final float ALPHA_DISABLE = 0.5f;
    private static final float ALPHA_ENABLE = 1.0f;
    private static final String ANIM_ENTRY = "ANIM_ENTRY";
    private static final int CAMERA_PERMISSION_REQUEST_CODE = 1000;
    private static final Set<String> CANADA_COUNTRIES_UPPERCASE_NAMES = h1.B(DineConstants.CANADA_COUNTRY_CODE, "CANADA", "CAN");
    private static final int CREDIT_CARD_LAST_FOUR_DIGITS = 4;
    private static final int CVV_LENGTH_VALIDATION = 3;
    private static final int ENTRY_ANIM_DURATION = 700;
    private static final int ENTRY_ANIM_Y_END_POINT = 0;
    private static final String ERROR_DIALOG = "ERROR_DIALOG";
    protected static final boolean IS_TRANSACTIONAL = true;
    private static final String LINK_CATEGORY_CONTEXT_ENTRY = "LINK_CATEGORY_CONTEXT_ENTRY";
    private static final String ORDER_SUMMARY_ACCESSIBILITY_HELPER = "ORDER_SUMMARY_ACCESSIBILITY_HELPER";
    private static final String RENDER_TICKET_ASSIGN_LIST = "RENDER_TICKET_ASSIGN_LIST";
    protected static final boolean RETRY_ALLOWED = true;
    private static final int RIGHT_ANIMATION_START_POINT = 0;
    private static final String SAVE_ANIM_Y = "SAVE_ANIM_Y";
    private static final int SAVE_ANIM_Y_COMPLETED = Integer.MIN_VALUE;
    private static final String SAVE_CURRENT_SCROLL_POS_Y = "SAVE_CURRENT_SCROLL_POS_Y";
    private static final String SAVE_OPTION = "SAVE_OPTION";
    private static final String SAVE_PROFILE = "SAVE_PROFILE";
    private static final String SAVE_PROGRESS = "SAVE_PROGRESS";
    private static final String SAVE_TICKET_ORDER_FORM = "SAVE_TICKET_ORDER_FORM";
    private static final float SCALE_X_POINT_1 = 1.0f;
    private static final float SCALE_X_POINT_2 = 1.1f;
    private static final float SCALE_Y_POINT_1 = 1.0f;
    private static final float SCALE_Y_POINT_2 = 1.1f;
    private static final String SELLABLE_ON_DATE = "SELLABLE_ON_DATE";
    private static final int SLIDE_ANIM_DURATION = 300;
    private static final String TASK_CREATE_ORDER = "TASK_CREATE_ORDER";
    private static final String TASK_GET_ACCOUNT_INFO = "TASK_GET_ACCOUNT_INFO";
    private static final String TASK_GET_PAYMENT_ACCOUNT = "TASK_GET_PAYMENT_ACCOUNT";
    private static final String TASK_PURCHASE_TICKET_ORDER = "TASK_PURCHASE_TICKET_ORDER";
    private static final String WEB_STORE_ID = "WEB_STORE_ID";
    private BaseOrderSummaryActions actionListener;
    private AdobeTargetUtils adobeTargetUtils;
    private int animY;

    @Inject
    protected com.disney.wdpro.commons.utils.a appVersionUtils;
    private Button btnAddCC;
    private Button btnExistingCC;
    private TextView btnPurchaseTicketOrder;
    private Button btnRemoveCC;
    private View btnScanCC;
    private LinearLayout creditCardCvvLayout;
    private View creditCardLine;
    private EditText editCVV2;
    private boolean hasBrickAccessibilityFocusSet;
    private boolean isFragmentClosing;
    private AtomicBoolean isTrackStateAnalyticsTriggered;
    private String linkCategoryValue;
    private MessageController messageController;
    private OrderSummaryAccessibilityHelper orderSummaryAccessibilityHelper;
    private ViewGroup orderSummaryContainer;
    private View orderSummaryFooter;
    private ScrollView orderSummaryScrollview;
    private PaymentAccountsResult paymentAccountsFromProfile;
    private FrameLayout priceContainer;
    protected View priceOpacityLayer;
    private TextView priceSummaryTitle;
    private Profile profile;
    private ProgressHelper progressHelper;
    private ProgressLoaderBlocking progressLoaderBlocking;
    private ProgressLoaderNonBlocking progressLoaderNonBlocking;

    @Inject
    protected RemoteConfiguration remoteConfiguration;

    @Inject
    protected ResidentOfferManager residentOfferManager;
    private FrameLayout selectedProductsHeader;
    private TicketBrickUiHelper selectedProductsUiHelper;
    private View selectedProductsView;
    protected SelectedTicketProducts selectedTicketProducts;
    protected Calendar sellableOnDate;
    protected HashMap<SupportedPaymentType, Class<?>> supportedPaymentTypeMap;
    private CheckBox termsAndConditionsCheck;
    private LinearLayout termsAndConditionsContainer;
    protected OrderSummaryTermsAndConditionsHelper termsAndConditionsHelper;
    private TextView textViewPaymentMethod;
    private TicketOrderForm ticketOrderForm;
    private Runnable ticketOrderFormRenderer;
    protected ValidationErrorHolder validationErrorHolder;
    private WebStoreId webStoreId;
    private int currentScrollPositionY = 0;
    private List<TicketAssignModel> ticketAssignModelList = q1.i();
    protected TicketSalesStringProvider stringsProvider = new TicketSalesStringProvider();
    private TextWatcher editCVV2TextWatcher = new TextWatcher() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.1
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                BaseOrderSummaryFragment.this.editCVV2.setContentDescription(BaseOrderSummaryFragment.this.getString(R.string.empty_string));
            } else {
                BaseOrderSummaryFragment.this.editCVV2.setContentDescription(BaseOrderSummaryFragment.this.getString(R.string.ticket_sales_cd_form_field_edit_security_code));
            }
            if (BaseOrderSummaryFragment.this.isCVVlengthGood() && BaseOrderSummaryFragment.this.isABHideCheckboxTestEnabled() && !BaseOrderSummaryFragment.this.hasScrollReachedBottom()) {
                BaseOrderSummaryFragment.this.orderSummaryScrollview.fullScroll(130);
            }
            BaseOrderSummaryFragment.this.setUiState();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            BaseOrderSummaryFragment.this.actionListener.setCvv2(BaseOrderSummaryFragment.this.editCVV2.getText().toString());
            BaseOrderSummaryFragment.this.applySelectedCardToOrder();
            BaseOrderSummaryFragment.this.updatePurchaseButtonVisualState();
        }
    };
    private Animator.AnimatorListener entryAnimatorListener = new Animator.AnimatorListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.7
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            BaseOrderSummaryFragment.this.animY = BaseOrderSummaryFragment.SAVE_ANIM_Y_COMPLETED;
            BaseOrderSummaryFragment.this.progressHelper.animationEnded(BaseOrderSummaryFragment.ANIM_ENTRY);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseOrderSummaryFragment.this.animY = BaseOrderSummaryFragment.SAVE_ANIM_Y_COMPLETED;
            BaseOrderSummaryFragment.this.progressHelper.animationEnded(BaseOrderSummaryFragment.ANIM_ENTRY);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    };
    private ViewTreeObserver.OnScrollChangedListener evaluativeScrollViewListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.10
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            if (BaseOrderSummaryFragment.this.hasScrollReachedBottom() && BaseOrderSummaryFragment.this.orderSummaryScrollview.hasWindowFocus()) {
                BaseOrderSummaryFragment.this.onTermsAndConditionsAccepted(true);
            }
        }
    };

    /* JADX INFO: renamed from: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment$11, reason: invalid class name */
    static /* synthetic */ class AnonymousClass11 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$base_sales_ui_lib$fragments$BaseOrderSummaryFragment$FragmentStateOnError;
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$WebStoreId;
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType;

        static {
            int[] iArr = new int[WebStoreId.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$WebStoreId = iArr;
            try {
                iArr[WebStoreId.DLR_MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$WebStoreId[WebStoreId.WDW_MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ProductCategoryType.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType = iArr2;
            try {
                iArr2[ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.MAX_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.MEMORY_MAKER.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[FragmentStateOnError.values().length];
            $SwitchMap$com$disney$wdpro$base_sales_ui_lib$fragments$BaseOrderSummaryFragment$FragmentStateOnError = iArr3;
            try {
                iArr3[FragmentStateOnError.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_sales_ui_lib$fragments$BaseOrderSummaryFragment$FragmentStateOnError[FragmentStateOnError.NAVIGATE_TO_HOME_SCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_sales_ui_lib$fragments$BaseOrderSummaryFragment$FragmentStateOnError[FragmentStateOnError.RESET_FLOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    protected static class ArgumentBuilder<T extends ArgumentBuilder<T>> {
        private String linkCategoryValue;
        private OrderSummaryAccessibilityHelper orderSummaryAccessibilityHelper;
        protected SelectedTicketProducts selectedTicket;
        private Calendar sellableOnDate;
        private HashMap<SupportedPaymentType, Class<?>> supportedPaymentTypeMap;
        private int viewLocation;
        private WebStoreId webStoreId;

        protected ArgumentBuilder() {
        }

        public static ArgumentBuilder createInstance() {
            return new ArgumentBuilder();
        }

        public Bundle build() {
            Bundle bundle = new Bundle();
            bundle.putInt(BaseOrderSummaryFragment.SAVE_ANIM_Y, this.viewLocation);
            bundle.putSerializable(BaseOrderSummaryFragment.SELLABLE_ON_DATE, this.sellableOnDate);
            bundle.putSerializable(BaseOrderSummaryFragment.SAVE_OPTION, this.selectedTicket);
            bundle.putSerializable(TicketSalesConstants.KEY_ARG_SUPPORTED_PAYMENT_TYPES, this.supportedPaymentTypeMap);
            bundle.putSerializable(BaseOrderSummaryFragment.WEB_STORE_ID, this.webStoreId);
            bundle.putString(BaseOrderSummaryFragment.LINK_CATEGORY_CONTEXT_ENTRY, this.linkCategoryValue);
            bundle.putSerializable(BaseOrderSummaryFragment.ORDER_SUMMARY_ACCESSIBILITY_HELPER, this.orderSummaryAccessibilityHelper);
            return bundle;
        }

        public T withAnalyticsConstant(String str) {
            this.linkCategoryValue = str;
            return this;
        }

        public T withSelectedTicket(SelectedTicketProducts selectedTicketProducts) {
            this.selectedTicket = selectedTicketProducts;
            return this;
        }

        public T withSellableOnDate(Calendar calendar) {
            this.sellableOnDate = calendar;
            return this;
        }

        public T withSupportedPaymentTypes(HashMap<SupportedPaymentType, Class<?>> map) {
            this.supportedPaymentTypeMap = map;
            return this;
        }

        public ArgumentBuilder withTermsAndConditionsCheckBoxHelper(OrderSummaryAccessibilityHelper orderSummaryAccessibilityHelper) {
            this.orderSummaryAccessibilityHelper = orderSummaryAccessibilityHelper;
            return this;
        }

        public T withViewLocation(int i) {
            this.viewLocation = i;
            return this;
        }

        public T withWebstoreId(WebStoreId webStoreId) {
            this.webStoreId = webStoreId;
            return this;
        }
    }

    private static final class BaseOrderSummaryAccessibilityHelper implements OrderSummaryAccessibilityHelper {
        @Override // com.disney.wdpro.base_sales_ui_lib.interfaces.OrderSummaryAccessibilityHelper
        public String getEditCreditCardContentDescription(Context context, String str, String str2, String str3, String str4) {
            return context.getString(R.string.ticket_sales_cd_edit_credit_card, str, str2, str3, str4);
        }

        @Override // com.disney.wdpro.base_sales_ui_lib.interfaces.OrderSummaryAccessibilityHelper
        public String getTermsAndConditionsTextContentDescription(Context context) {
            return context.getString(R.string.ap_commerce_terms_and_conditions_accessibility, context.getString(R.string.ticket_sales_terms_of_conditions_ticket_sales));
        }

        @Override // com.disney.wdpro.base_sales_ui_lib.interfaces.OrderSummaryAccessibilityHelper
        public String getTermsConditionsCheckBoxContentDescription(Context context) {
            return context.getString(R.string.ticket_sales_cd_terms_and_conditions_check_box);
        }

        private BaseOrderSummaryAccessibilityHelper() {
        }
    }

    public interface BaseOrderSummaryActions extends BaseSalesActions {
        void closeCheckoutFlow();

        Phone getSelectedBillingPhone();

        CardPaymentMethod getSelectedCardPaymentMethod();

        String getSelectedCvv2();

        Card getSelectedPaymentCard();

        boolean isFetchingProfile();

        boolean isInPurchaseFlow();

        boolean isItSafeToCleanupPaymentData();

        boolean isPaymentAccountsRefreshNeeded();

        boolean isPaymentMethodsUpdated();

        void setCvv2(String str);

        void setIsFetchingProfile(boolean z);

        void setIsInPurchaseFlow(boolean z);

        void setPaymentAccountsRefreshNeeded(boolean z);

        void setPaymentMethodUpdated(boolean z);

        void setSelectedBillingPhone(Phone phone);

        void setSelectedPaymentMethod(Card card, CardPaymentMethod cardPaymentMethod);

        void showAddCreditCardScreen(PaymentAccountsResult paymentAccountsResult, Card card, Phone phone, String str, boolean z);

        void showEditSelectedCreditCardScreen(PaymentAccountsResult paymentAccountsResult, Phone phone, String str);

        void showOrderConfirmationScreen(SelectedTicketProducts selectedTicketProducts, Long l);

        void showTermsAndConditionsScreen(Fragment fragment, boolean z, boolean z2, y0<Policy> y0Var, WebStoreId webStoreId);

        void showingPermission();
    }

    public enum FragmentStateOnError {
        CLOSE,
        KEEP_OPEN,
        NAVIGATE_TO_HOME_SCREEN,
        RESET_FLOW
    }

    protected final class OrderSummaryTermsAndConditionsHelper {
        private Context context;
        private CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        private OrderSummaryAccessibilityHelper orderSummaryAccessibilityHelper;
        private LinearLayout termsAndConditionsContainerView;
        private y0<Policy> termsAndConditionsPolicies;
        private SpannableString termsAndConditionsText;
        private TextView termsTextView;
        private UserDataContainer userDataContainer;

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isBillingFromCanada() {
            return UserDataContainer.isUserFromCanada(this.userDataContainer) || (BaseOrderSummaryFragment.this.actionListener.getSelectedPaymentCard() != null && BaseOrderSummaryFragment.CANADA_COUNTRIES_UPPERCASE_NAMES.contains(BaseOrderSummaryFragment.this.actionListener.getSelectedPaymentCard().getBillingAddress().getCountry()));
        }

        void initialize(final y0<Policy> y0Var, UserDataContainer userDataContainer) {
            this.userDataContainer = userDataContainer;
            this.termsAndConditionsPolicies = y0Var;
            BaseOrderSummaryFragment.this.termsAndConditionsCheck.setContentDescription(this.orderSummaryAccessibilityHelper.getTermsConditionsCheckBoxContentDescription(this.context));
            SpannableString termsAndConditionsString = BaseOrderSummaryFragment.this.getTermsAndConditionsString(new SpannableCallback() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.OrderSummaryTermsAndConditionsHelper.3
                @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.SpannableCallback
                public void onSpanClicked() {
                    if (BaseOrderSummaryFragment.this.termsAndConditionsCheck.isEnabled()) {
                        OrderSummaryTermsAndConditionsHelper.this.showTermsAndConditionsScreen(y0Var);
                        BaseOrderSummaryFragment.this.trackTermsAndConditions();
                    }
                }
            });
            this.termsAndConditionsText = termsAndConditionsString;
            this.termsTextView.setText(termsAndConditionsString);
            com.disney.wdpro.support.util.b.h(this.termsTextView, this.termsAndConditionsText.toString());
            this.termsTextView.setHighlightColor(0);
            this.termsTextView.setMovementMethod(SafeLinkMovementMethod.getInstance());
            this.termsTextView.setContentDescription(this.orderSummaryAccessibilityHelper.getTermsAndConditionsTextContentDescription(this.context));
        }

        public void onExpirationPolicyCheckChange(boolean z) {
            this.onCheckedChangeListener.onCheckedChanged(BaseOrderSummaryFragment.this.termsAndConditionsCheck, BaseOrderSummaryFragment.this.termsAndConditionsCheck.isChecked() && z);
        }

        void setAcceptTermsAndConditions(boolean z) {
            setAcceptTermsAndConditions(z, true);
        }

        public void showTermsAndConditionsScreen(y0<Policy> y0Var) {
            if (y0Var != null) {
                if (BaseOrderSummaryFragment.this.actionListener != null) {
                    BaseOrderSummaryFragment.this.actionListener.showTermsAndConditionsScreen(BaseOrderSummaryFragment.this, isBillingFromCanada(), BaseOrderSummaryFragment.this.hasTermsAndConditionsBeenAccepted(), y0Var, BaseOrderSummaryFragment.this.selectedTicketProducts.getWebStoreId());
                }
                BaseOrderSummaryFragment.this.trackTermsAndConditions();
            } else {
                String stringResolvingGlueText = BaseOrderSummaryFragment.this.getStringResolvingGlueText(R.string.ticket_sales_try_again_title);
                BaseOrderSummaryFragment baseOrderSummaryFragment = BaseOrderSummaryFragment.this;
                String str = baseOrderSummaryFragment.formatters.helpDeskPhoneNumberFormatter.format(baseOrderSummaryFragment.getStringResolvingGlueText(baseOrderSummaryFragment.getCommonErrorMessageResource()));
                BaseOrderSummaryFragment baseOrderSummaryFragment2 = BaseOrderSummaryFragment.this;
                baseOrderSummaryFragment2.displayErrors(stringResolvingGlueText, str, FragmentStateOnError.KEEP_OPEN, false, false, baseOrderSummaryFragment2.getString(R.string.common_ok), null);
            }
        }

        private OrderSummaryTermsAndConditionsHelper(View view, ViewGroup viewGroup, OrderSummaryAccessibilityHelper orderSummaryAccessibilityHelper) {
            this.onCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.OrderSummaryTermsAndConditionsHelper.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (!OrderSummaryTermsAndConditionsHelper.this.isBillingFromCanada() || BaseOrderSummaryFragment.this.hasTermsAndConditionsBeenAccepted()) {
                        BaseOrderSummaryFragment.this.onTermsAndConditionsAccepted(z);
                        return;
                    }
                    OrderSummaryTermsAndConditionsHelper.this.setAcceptTermsAndConditions(false, false);
                    OrderSummaryTermsAndConditionsHelper orderSummaryTermsAndConditionsHelper = OrderSummaryTermsAndConditionsHelper.this;
                    orderSummaryTermsAndConditionsHelper.showTermsAndConditionsScreen(orderSummaryTermsAndConditionsHelper.termsAndConditionsPolicies);
                }
            };
            LayoutInflater layoutInflater = BaseOrderSummaryFragment.this.getActivity().getLayoutInflater();
            this.context = BaseOrderSummaryFragment.this.getActivity().getApplicationContext();
            View viewInflate = layoutInflater.inflate(R.layout.ticket_sales_fragment_terms_and_conditions_check, viewGroup, false);
            this.termsAndConditionsContainerView = (LinearLayout) view.findViewById(R.id.terms_and_conditions_container);
            this.termsTextView = (TextView) viewInflate.findViewById(R.id.terms_and_conditions_link);
            this.termsAndConditionsContainerView.addView(viewInflate);
            this.orderSummaryAccessibilityHelper = orderSummaryAccessibilityHelper;
            BaseOrderSummaryFragment.this.termsAndConditionsCheck = (CheckBox) viewInflate.findViewById(R.id.terms_and_conditions_check_box);
            viewInflate.setOnClickListener(FocusAwareListeners.newViewClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.OrderSummaryTermsAndConditionsHelper.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (UserDataContainer.isUserFromCanada(OrderSummaryTermsAndConditionsHelper.this.userDataContainer)) {
                        OrderSummaryTermsAndConditionsHelper orderSummaryTermsAndConditionsHelper = OrderSummaryTermsAndConditionsHelper.this;
                        orderSummaryTermsAndConditionsHelper.showTermsAndConditionsScreen(orderSummaryTermsAndConditionsHelper.termsAndConditionsPolicies);
                    }
                }
            }));
            if (BaseOrderSummaryFragment.this.isABHideCheckboxTestEnabled()) {
                this.termsTextView.setTextAppearance(R.style.TWDCFont_Light_C2_D);
                BaseOrderSummaryFragment.this.termsAndConditionsCheck.setVisibility(8);
            }
            BaseOrderSummaryFragment.this.termsAndConditionsCheck.setOnCheckedChangeListener(this.onCheckedChangeListener);
            BaseOrderSummaryFragment.this.termsAndConditionsCheck.setOnClickListener(FocusAwareListeners.newViewClickListener());
            if (BaseOrderSummaryFragment.this.isABHideCheckboxTestEnabled()) {
                return;
            }
            BaseOrderSummaryFragment.this.populateExpirationPolicyCheckContainer(this.termsAndConditionsContainerView);
        }

        void setAcceptTermsAndConditions(boolean z, boolean z2) {
            if (!z2) {
                BaseOrderSummaryFragment.this.termsAndConditionsCheck.setOnCheckedChangeListener(null);
            }
            BaseOrderSummaryFragment.this.termsAndConditionsCheck.setChecked(z);
            BaseOrderSummaryFragment.this.termsAndConditionsCheck.setOnCheckedChangeListener(this.onCheckedChangeListener);
        }

        public void showTermsAndConditionsScreen() {
            if (this.termsAndConditionsPolicies == null) {
                String stringResolvingGlueText = BaseOrderSummaryFragment.this.getStringResolvingGlueText(R.string.ticket_sales_try_again_title);
                BaseOrderSummaryFragment baseOrderSummaryFragment = BaseOrderSummaryFragment.this;
                String str = baseOrderSummaryFragment.formatters.helpDeskPhoneNumberFormatter.format(baseOrderSummaryFragment.getStringResolvingGlueText(baseOrderSummaryFragment.getCommonErrorMessageResource()));
                BaseOrderSummaryFragment baseOrderSummaryFragment2 = BaseOrderSummaryFragment.this;
                baseOrderSummaryFragment2.displayErrors(stringResolvingGlueText, str, FragmentStateOnError.KEEP_OPEN, false, false, baseOrderSummaryFragment2.getString(R.string.common_ok), null);
                return;
            }
            if (BaseOrderSummaryFragment.this.actionListener != null) {
                BaseOrderSummaryFragment.this.actionListener.showTermsAndConditionsScreen(BaseOrderSummaryFragment.this, isBillingFromCanada(), BaseOrderSummaryFragment.this.hasTermsAndConditionsBeenAccepted(), this.termsAndConditionsPolicies, BaseOrderSummaryFragment.this.selectedTicketProducts.getWebStoreId());
            }
            BaseOrderSummaryFragment.this.trackTermsAndConditions();
        }
    }

    public interface SpannableCallback {
        void onSpanClicked();
    }

    private static final class TicketOrderFormRenderer implements Runnable {
        private final WeakReference<BaseOrderSummaryFragment> fragmentRef;

        @Override // java.lang.Runnable
        public void run() {
            BaseOrderSummaryFragment baseOrderSummaryFragment = this.fragmentRef.get();
            if (baseOrderSummaryFragment == null || baseOrderSummaryFragment.isFragmentClosing || !baseOrderSummaryFragment.isVisible()) {
                return;
            }
            View view = baseOrderSummaryFragment.getView();
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.order_summary_content);
            if (linearLayout.getVisibility() == 4) {
                linearLayout.setVisibility(0);
            }
            try {
                view.findViewById(R.id.loader).setVisibility(8);
                view.findViewById(R.id.order_summary_container).setVisibility(0);
                baseOrderSummaryFragment.populateOrderSummaryHeader(baseOrderSummaryFragment.getActivity().getLayoutInflater(), view);
                baseOrderSummaryFragment.selectedProductsUiHelper.populateSelectedTicketHeader(baseOrderSummaryFragment.ticketSalesConfigManager, baseOrderSummaryFragment.selectedProductsView, false, null, true);
                baseOrderSummaryFragment.addTermsAndConditionsPolicies();
                baseOrderSummaryFragment.populatePriceView(view);
                baseOrderSummaryFragment.trackOrderSummaryStateInternal();
                baseOrderSummaryFragment.assignTicketToPurchaser(baseOrderSummaryFragment.selectedTicketProducts);
                baseOrderSummaryFragment.populateTicketAssignList(baseOrderSummaryFragment.selectedTicketProducts, baseOrderSummaryFragment.ticketSalesConfigManager);
                baseOrderSummaryFragment.updatePurchaseButtonVisualState();
                baseOrderSummaryFragment.validateForm();
                baseOrderSummaryFragment.orderSummaryFooter.setVisibility(0);
                if (baseOrderSummaryFragment.orderSummaryScrollview != null) {
                    ViewControls.requestScrollToPositionY(baseOrderSummaryFragment.orderSummaryScrollview, baseOrderSummaryFragment.currentScrollPositionY);
                }
            } catch (IllegalArgumentException e) {
                view.findViewById(R.id.order_summary_container).setVisibility(4);
                view.findViewById(R.id.loader).setVisibility(0);
                e.printStackTrace();
            }
        }

        private TicketOrderFormRenderer(BaseOrderSummaryFragment baseOrderSummaryFragment) {
            this.fragmentRef = new WeakReference<>(baseOrderSummaryFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTermsAndConditionsPolicies() {
        HashSet hashSet = new HashSet();
        hashSet.add(PolicyGroup.GUEST_POLICY);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(PolicyGroup.PolicySubGroup.MOBILE_RESTRICTION);
        this.termsAndConditionsHelper.initialize(getTermsAndConditionsPolicies(hashSet, hashSet2), (UserDataContainer) this.ticketOrderForm.getPurchaser().h());
        this.termsAndConditionsHelper.setAcceptTermsAndConditions(this.ticketOrderForm.hasServerTermsAndConditionsBeenAccepted());
    }

    private void clearPaymentsWhenNotInPurchaseFlow() {
        if (this.actionListener.isItSafeToCleanupPaymentData()) {
            TicketOrderForm ticketOrderForm = this.ticketOrderForm;
            if (ticketOrderForm != null) {
                ticketOrderForm.clearPayments();
            }
            this.actionListener.cleanupData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeFragment(FragmentStateOnError fragmentStateOnError) {
        this.actionListener.cleanupData();
        int i = AnonymousClass11.$SwitchMap$com$disney$wdpro$base_sales_ui_lib$fragments$BaseOrderSummaryFragment$FragmentStateOnError[fragmentStateOnError.ordinal()];
        if (i == 1) {
            if (this.purchaseFlowType == PurchaseFlowType.PURCHASE_STANDALONE_FP) {
                this.actionListener.showHomeScreen();
                return;
            } else {
                this.actionListener.navigateOneStepBack();
                return;
            }
        }
        if (i == 2) {
            this.actionListener.showHomeScreen();
        } else if (i == 3) {
            this.actionListener.resetFlow();
        } else {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(String.format("invalid state %s to close the fragment.", fragmentStateOnError));
            ((com.disney.wdpro.commons.f) this).crashHelper.logHandledException(illegalArgumentException);
            throw illegalArgumentException;
        }
    }

    private UserDataContainer createDatedUserDataContainer(Profile profile) {
        return UserDataContainer.newBuilder().setGuestLocalId(String.valueOf(this.ticketAssignModelList.size())).setAddresses(profile.getAddresses()).setAccountCountryCode(profile.getCountryCode()).setAvatar(profile.getAvatar()).setEmail(profile.getEmail()).setPersonName(SettablePersonName.fromPersonName(profile.getName())).setPhones(profile.getPhones()).setSwid(((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid()).setXid(profile.getXid()).build();
    }

    private void createPurchaseButton(View view) {
        TextView textView = (TextView) view.findViewById(R.id.btn_purchase);
        this.btnPurchaseTicketOrder = textView;
        textView.setText(getPurchaseButtonMessageResource(this.supportedPaymentTypeMap.keySet().iterator().next()));
        this.btnPurchaseTicketOrder.setOnClickListener(FocusAwareListeners.newViewClickListener(createPurchaseButtonClickListener()));
    }

    private View.OnClickListener createPurchaseButtonClickListener() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BaseOrderSummaryFragment.this.requestHideSoftKeyboard();
                BaseOrderSummaryFragment.this.applySelectedCardToOrder();
                Phone billingPhone = BaseOrderSummaryFragment.this.getBillingPhone();
                if (billingPhone != null) {
                    BaseOrderSummaryFragment.this.ticketOrderForm.setPaymentBillingPhone(billingPhone);
                    if (BaseOrderSummaryFragment.this.profile.getPhones().isEmpty()) {
                        ArrayList arrayListI = q1.i();
                        arrayListI.add(new Phone((String) null, billingPhone.getNumber(), "NIGHT", Boolean.FALSE));
                        ProfileGuestBody profileGuestBodyBuild = new ProfileGuestBody.ProfileGuestBodyBuilder(BaseOrderSummaryFragment.this.profile).setPhones(arrayListI).build();
                        BaseOrderSummaryFragment baseOrderSummaryFragment = BaseOrderSummaryFragment.this;
                        baseOrderSummaryFragment.profileManager.updateProfile(((com.disney.wdpro.commons.f) baseOrderSummaryFragment).authenticationManager.getUserSwid(), profileGuestBodyBuild);
                    }
                }
                if (BaseOrderSummaryFragment.this.ticketOrderForm.getWebStoreId() == WebStoreId.DLR_MOBILE && (BaseOrderSummaryFragment.this.ticketOrderForm.getPaymentBillingPhone() == null || y.b(BaseOrderSummaryFragment.this.ticketOrderForm.getPaymentBillingPhone().getNumber()))) {
                    BaseOrderSummaryFragment baseOrderSummaryFragment2 = BaseOrderSummaryFragment.this;
                    if (baseOrderSummaryFragment2.purchaseFlowType != PurchaseFlowType.PURCHASE_ANNUAL_PASS_RENEWAL) {
                        baseOrderSummaryFragment2.ticketOrderForm.setPaymentBillingPhone(new Phone("", "818-549-0000", "NIGHT"));
                    }
                }
                Set<TicketOrderForm.ValidationReasons> setValidateForPurchase = BaseOrderSummaryFragment.this.ticketOrderForm.validateForPurchase(BaseOrderSummaryFragment.this.supportedPaymentTypeMap.keySet());
                com.google.common.base.s.t(BaseOrderSummaryFragment.this.ticketOrderForm.getPurchaser(), "ticketOrderForm.getPurchaser() == null");
                if (!setValidateForPurchase.isEmpty()) {
                    BaseOrderSummaryFragment baseOrderSummaryFragment3 = BaseOrderSummaryFragment.this;
                    baseOrderSummaryFragment3.displayValidationError(baseOrderSummaryFragment3.validationErrorHolder.getValidationError(setValidateForPurchase));
                    return;
                }
                if (BaseOrderSummaryFragment.this.isVisible()) {
                    BaseOrderSummaryFragment.this.getActivity().getWindow().addFlags(128);
                }
                if (!BaseOrderSummaryFragment.this.networkUtils.isAnyNetworkAvailable()) {
                    BaseOrderSummaryFragment.this.sendConnectionAnalyticsAndDisplayError();
                    return;
                }
                ProgressHelper.ProgressSpinnerBuilder progressSpinnerBuilderWithProgressDisplayType = ProgressHelper.newProgressSpinnerBuilder(BaseOrderSummaryFragment.TASK_PURCHASE_TICKET_ORDER).withInitialDelayMillis(0L).withProgressDisplayType(ProgressDisplayType.USE_PROGRESS_LOADER_BLOCKING);
                BaseOrderSummaryFragment baseOrderSummaryFragment4 = BaseOrderSummaryFragment.this;
                BaseOrderSummaryFragment.this.progressHelper.taskStarted(BaseOrderSummaryFragment.TASK_PURCHASE_TICKET_ORDER, progressSpinnerBuilderWithProgressDisplayType.withTextResourceIds(baseOrderSummaryFragment4.getPurchaseSpinnerMessageResourceList(baseOrderSummaryFragment4.supportedPaymentTypeMap.keySet().iterator().next())).build());
                BaseOrderSummaryFragment.this.setPurchaseTicketButtonVisibility(4, true);
                BaseOrderSummaryFragment.this.actionListener.setIsInPurchaseFlow(true);
                BaseOrderSummaryFragment baseOrderSummaryFragment5 = BaseOrderSummaryFragment.this;
                baseOrderSummaryFragment5.purchaseTicketOrder(baseOrderSummaryFragment5.supportedPaymentTypeMap);
                BaseOrderSummaryFragment baseOrderSummaryFragment6 = BaseOrderSummaryFragment.this;
                baseOrderSummaryFragment6.trackPurchase(baseOrderSummaryFragment6.selectedTicketProducts);
            }
        };
    }

    private UserDataContainer createUserDataContainer(UserIdentification userIdentification, Profile profile) {
        return UserDataContainer.newBuilder().setGuestLocalId(String.valueOf(this.ticketAssignModelList.size())).setAddresses(profile.getAddresses()).setAccountCountryCode(profile.getCountryCode()).setAvatar(profile.getAvatar()).setEmail(profile.getEmail()).setPersonName(SettablePersonName.fromPersonName(profile.getName())).setPhones(profile.getPhones()).setSwid(userIdentification.getSwid()).setGuid(userIdentification.getGuid()).setXid(userIdentification.getXid()).build();
    }

    private void displayUnderAgeError() {
        displayErrors(null, this.formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getNotAdultErrorMessageResource())), FragmentStateOnError.CLOSE, false, false, getString(R.string.common_ok), null);
    }

    private BillingAddress getBillingAddress() {
        BillingAddress billingAddressFromExistingCardOnProfile;
        TicketOrderForm ticketOrderForm = this.ticketOrderForm;
        if (ticketOrderForm == null || !ticketOrderForm.getPurchaser().d()) {
            billingAddressFromExistingCardOnProfile = null;
        } else {
            billingAddressFromExistingCardOnProfile = getBillingAddressFromExistingCardOnProfile();
            if (billingAddressFromExistingCardOnProfile == null) {
                billingAddressFromExistingCardOnProfile = getBillingAddressFromUserData((UserDataContainer) this.ticketOrderForm.getPurchaser().c());
            }
        }
        return billingAddressFromExistingCardOnProfile == null ? new BillingAddress("", "", "", "", "", "") : billingAddressFromExistingCardOnProfile;
    }

    private BillingAddress getBillingAddressFromExistingCardOnProfile() {
        Card cardFromProfile = getCardFromProfile();
        if (cardFromProfile != null) {
            return cardFromProfile.getBillingAddress();
        }
        return null;
    }

    private BillingAddress getBillingAddressFromUserData(UserDataContainer userDataContainer) {
        for (Address address : userDataContainer.getAddresses()) {
            if (address != null) {
                return new BillingAddress(y.e(address.getCountry()), y.e(address.getLine1()), y.e(address.getLine2()), y.e(address.getCity()), y.e(address.getPostalCode()), y.e(address.getStateOrProvince()));
            }
        }
        return new BillingAddress(y.e(userDataContainer.getAccountCountryCode()), "", "", "", "", "");
    }

    private Card getCardFromProfile() {
        PaymentAccountsResult paymentAccountsResult = this.paymentAccountsFromProfile;
        CardPaymentMethod firstPaymentMethod = paymentAccountsResult != null ? CardPaymentMethodUtils.getFirstPaymentMethod(paymentAccountsResult) : null;
        if (firstPaymentMethod != null) {
            return firstPaymentMethod.getCard();
        }
        return null;
    }

    private String getCardholderName() {
        Card cardFromProfile = getCardFromProfile();
        if (cardFromProfile != null) {
            return cardFromProfile.getCardHolderName();
        }
        p purchaser = this.ticketOrderForm.getPurchaser();
        return y.e(purchaser.d() ? new StringNameBuilder(((UserDataContainer) purchaser.c()).getPersonName()).needFirstName().needMiddleName().needLastName().buildStringName() : null);
    }

    private Phone getFirstPhoneEntryFromProfile() {
        if (!this.ticketOrderForm.getPurchaser().d()) {
            return null;
        }
        p<Phone> firstPhoneEntry = PhoneUtils.getFirstPhoneEntry(((UserDataContainer) this.ticketOrderForm.getPurchaser().c()).getPhones(), PhoneUtils.PhoneType.ANY);
        if (firstPhoneEntry.d()) {
            return firstPhoneEntry.c();
        }
        return null;
    }

    private SpannableString getSpannableString(String str, String str2, final SpannableCallback spannableCallback) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new URLSpanNoUnderline(str) { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.2
            @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
            public void onClick(View view) {
                spannableCallback.onSpanClicked();
            }
        }, str.indexOf(str2), str.indexOf(str2) + str2.length(), 33);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAddCC() {
        launchAddCreditCardScreen(new Card(getCardholderName(), getBillingAddress(), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null), false);
        trackCCAddedManually();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleEditCC() {
        if (this.actionListener.getSelectedPaymentCard() == null) {
            displayErrors(getStringResolvingGlueText(R.string.ticket_sales_try_again_title), this.formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getCommonErrorMessageResource())), FragmentStateOnError.KEEP_OPEN, false, false, getString(R.string.common_ok), null);
            return;
        }
        trackEditCreditCard();
        BaseOrderSummaryActions baseOrderSummaryActions = this.actionListener;
        PaymentAccountsResult paymentAccountsResult = this.paymentAccountsFromProfile;
        Phone billingPhone = getBillingPhone();
        String analyticsLinkCategory = this.linkCategoryValue;
        if (analyticsLinkCategory == null) {
            analyticsLinkCategory = this.selectedTicketProducts.getProductCategoryType().getAnalyticsLinkCategory();
        }
        baseOrderSummaryActions.showEditSelectedCreditCardScreen(paymentAccountsResult, billingPhone, analyticsLinkCategory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleRemoveCC() {
        this.actionListener.setSelectedPaymentMethod(null, null);
        this.ticketOrderForm.clearPayments();
        updateCCButtonVisibilities();
        onPaymentMethodsUpdated();
        trackCCRemove();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasScrollReachedBottom() {
        ScrollView scrollView = this.orderSummaryScrollview;
        return scrollView.getChildAt(scrollView.getChildCount() - 1).getBottom() - (this.orderSummaryScrollview.getHeight() + this.orderSummaryScrollview.getScrollY()) <= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasTermsAndConditionsBeenAccepted() {
        TicketOrderForm ticketOrderForm = this.ticketOrderForm;
        return ticketOrderForm != null && ticketOrderForm.hasServerTermsAndConditionsBeenAccepted();
    }

    private void launchAddCreditCardScreen(Card card, boolean z) {
        BaseOrderSummaryActions baseOrderSummaryActions;
        PaymentAccountsResult paymentAccountsResult = this.paymentAccountsFromProfile;
        if (paymentAccountsResult == null || (baseOrderSummaryActions = this.actionListener) == null) {
            displayErrors(getStringResolvingGlueText(R.string.ticket_sales_try_again_title), this.formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getCommonErrorMessageResource())), FragmentStateOnError.KEEP_OPEN, false, false, getString(R.string.common_ok), null);
            return;
        }
        Phone billingPhone = getBillingPhone();
        String analyticsLinkCategory = this.linkCategoryValue;
        if (analyticsLinkCategory == null) {
            analyticsLinkCategory = this.selectedTicketProducts.getProductCategoryType().getAnalyticsLinkCategory();
        }
        baseOrderSummaryActions.showAddCreditCardScreen(paymentAccountsResult, card, billingPhone, analyticsLinkCategory, z);
    }

    private void populateCreditCardOnUI(Card card) {
        String string;
        String cardNumber = card.getCardNumber();
        String strSubstring = (cardNumber == null || cardNumber.length() <= 4) ? "xxxx" : cardNumber.substring(cardNumber.length() - 4);
        String expirationYear = card.getExpirationYear();
        if (!y.b(expirationYear)) {
            expirationYear = CreditCardUtils.ensureFourDigitYear(expirationYear);
        }
        String str = expirationYear;
        int cardValidExpirationMonth = CardPaymentMethodUtils.getCardValidExpirationMonth(card.getExpirationMonth());
        String monthForInt = DateUtils.getMonthForInt(cardValidExpirationMonth - 1);
        this.btnExistingCC.setText(getString(R.string.ticket_sales_credit_card_description, new Object[]{strSubstring, String.valueOf(cardValidExpirationMonth), str}));
        CreditCardUtils.CreditCardType typeFromCard = CreditCardUtils.CreditCardType.getTypeFromCard(card);
        if (CreditCardLogos.getFromCreditCardType(typeFromCard, this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForDisneyVisaComplianceArtUpdate", String.class), false)).getIconResId() > 0) {
            string = typeFromCard.getName();
            this.btnExistingCC.setCompoundDrawablesWithIntrinsicBounds(CreditCardLogos.getFromCreditCardType(typeFromCard, this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForDisneyVisaComplianceArtUpdate", String.class), false)).getIconResId(), 0, 0, 0);
        } else {
            string = getString(R.string.ticket_sales_cd_credit_card);
            this.btnExistingCC.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        this.btnExistingCC.setContentDescription(this.orderSummaryAccessibilityHelper.getEditCreditCardContentDescription(getContext(), string, StringUtils.separate(strSubstring, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE), monthForInt, str));
        updateCCButtonVisibilities();
    }

    private void processNextSteps() {
        if (this.actionListener.getSelectedPaymentCard() != null && this.ticketOrderForm.getPurchaser().d()) {
            populateCreditCardOnUI(this.actionListener.getSelectedPaymentCard());
            applySelectedCardToOrder();
        }
        if (this.supportedPaymentTypeMap.keySet().iterator().next() != SupportedPaymentType.CREDIT_CARD) {
            if (!this.ticketOrderForm.getPurchaser().d()) {
                this.progressHelper.taskStarted(TASK_GET_ACCOUNT_INFO);
                this.actionListener.setIsFetchingProfile(true);
                loadProfile();
            }
        } else if (this.paymentAccountsFromProfile == null || this.actionListener.isPaymentAccountsRefreshNeeded()) {
            this.progressHelper.taskStarted(TASK_GET_PAYMENT_ACCOUNT);
            this.actionListener.setIsFetchingProfile(true);
            ((ProfileManager) this.profileManager.noCache()).fetchUserIdentificationProfileAndPaymentAccounts(((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid(), null);
        }
        createOrderOnServer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendConnectionAnalyticsAndDisplayError() {
        String stringResolvingGlueText = getStringResolvingGlueText(R.string.ticket_sales_check_connection);
        String stringResolvingGlueText2 = getStringResolvingGlueText(R.string.ticket_sales_no_internet_connection);
        Map<String, String> defaultContext = this.ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put(AnalyticsConstants.ERROR_DIALOG_ALERT_TITLE, stringResolvingGlueText);
        defaultContext.put(AnalyticsConstants.ERROR_DIALOG_ALERT_MESSAGE, stringResolvingGlueText2);
        this.ticketSalesAnalyticsHelper.trackAction(AnalyticsConstants.ACTION_CONNECTION_ERROR, defaultContext);
        displayErrors(stringResolvingGlueText, stringResolvingGlueText2, FragmentStateOnError.KEEP_OPEN, false, false, getString(R.string.common_ok), null);
    }

    private void setProfilePaymentIfAvailableAndDisplay() {
        PaymentAccountsResult paymentAccountsResult = this.paymentAccountsFromProfile;
        if (paymentAccountsResult != null) {
            List paymentAccounts = paymentAccountsResult.getPaymentAccounts();
            if (paymentAccounts != null && !paymentAccounts.isEmpty()) {
                List chargeMethods = ((PaymentAccount) paymentAccounts.get(0)).getChargeMethods();
                if (chargeMethods == null || chargeMethods.isEmpty()) {
                    clearPaymentsWhenNotInPurchaseFlow();
                    updateCCButtonVisibilities();
                } else {
                    CardPaymentMethod cardPaymentMethod = (CardPaymentMethod) chargeMethods.get(0);
                    this.actionListener.setSelectedPaymentMethod(cardPaymentMethod.getCard(), cardPaymentMethod);
                    applySelectedCardToOrder();
                    populateCreditCardOnUI(this.actionListener.getSelectedPaymentCard());
                    updatePurchaseButtonVisualState();
                }
            }
            this.actionListener.setPaymentAccountsRefreshNeeded(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldCloseFragment(FragmentStateOnError fragmentStateOnError) {
        return fragmentStateOnError == FragmentStateOnError.CLOSE || fragmentStateOnError == FragmentStateOnError.NAVIGATE_TO_HOME_SCREEN || fragmentStateOnError == FragmentStateOnError.RESET_FLOW;
    }

    private boolean shouldPurchaseBeActive() {
        TicketOrderForm ticketOrderForm = this.ticketOrderForm;
        if (ticketOrderForm != null) {
            return ticketOrderForm.validateForPurchase(this.supportedPaymentTypeMap.keySet()).isEmpty();
        }
        return false;
    }

    private void startEntryAnim() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.selectedProductsHeader, "y", this.animY, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.selectedProductsHeader, "scaleX", 1.0f, 1.1f, 1.0f);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.selectedProductsHeader, "scaleY", 1.0f, 1.1f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setDuration(700L);
        animatorSet.start();
        animatorSet.addListener(this.entryAnimatorListener);
        this.progressHelper.animationStarted(ANIM_ENTRY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackOrderSummaryStateInternal() {
        if (this.isTrackStateAnalyticsTriggered.get()) {
            return;
        }
        trackOrderSummaryState(this.selectedTicketProducts);
        this.isTrackStateAnalyticsTriggered.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackTermsAndConditions() {
        Map<String, String> defaultContext = this.ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(this.selectedTicketProducts));
        this.ticketSalesAnalyticsHelper.trackAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_TERMS_CONDITIONS, defaultContext);
    }

    protected final void applySelectedCardToOrder() {
        if (this.ticketOrderForm == null) {
            return;
        }
        if (this.actionListener.getSelectedPaymentCard() == null) {
            this.ticketOrderForm.clearPayments();
            return;
        }
        this.ticketOrderForm.setPayment(this.actionListener.getSelectedCardPaymentMethod(), this.editCVV2.getText().toString());
    }

    protected abstract void assignTicketToPurchaser(SelectedTicketProducts selectedTicketProducts);

    protected abstract TicketOrderForm buildNewOrderForm();

    protected abstract TicketOrderForm buildOrder(TicketSalesCheckoutManager ticketSalesCheckoutManager, SelectedTicketProducts selectedTicketProducts);

    protected abstract void cancelOldOrders();

    protected final void clearCVV2FromSelectedPaymentMethod() {
        Card selectedPaymentCard = this.actionListener.getSelectedPaymentCard();
        CardPaymentMethod selectedCardPaymentMethod = this.actionListener.getSelectedCardPaymentMethod();
        if (selectedPaymentCard != null && selectedCardPaymentMethod != null) {
            this.actionListener.setSelectedPaymentMethod(CardPaymentMethodUtils.cardBuilder().withCard(selectedPaymentCard).withCvv("").build(), CardPaymentMethodUtils.cardPaymentMethodBuilder().withCardPaymentMethod(selectedCardPaymentMethod).withCard(CardPaymentMethodUtils.cardBuilder().withCard(selectedCardPaymentMethod.getCard()).withCvv("").build()).build());
        }
        this.editCVV2.setText("");
        this.editCVV2.setImportantForAccessibility(1);
    }

    protected abstract void createOrderOnServer();

    protected abstract TicketBrickUiHelper createTicketBrickUiHelper(FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper);

    public void denied(cn.f fVar) {
    }

    public void deniedPermanently(cn.f fVar) {
    }

    public void disableTotalDueFooter(boolean z) {
        this.priceSummaryTitle.setAlpha(z ? 0.5f : 1.0f);
        this.priceContainer.setAlpha(z ? 0.5f : 1.0f);
        this.termsAndConditionsContainer.setAlpha(z ? 0.5f : 1.0f);
        CheckBox checkBox = this.termsAndConditionsCheck;
        if (checkBox != null) {
            checkBox.setEnabled(!z);
            if (z && this.termsAndConditionsCheck.isChecked()) {
                this.termsAndConditionsCheck.setChecked(false);
            }
        }
    }

    protected final void displayErrors(String str, CharSequence charSequence, final FragmentStateOnError fragmentStateOnError, boolean z, boolean z2, String str2, String str3) {
        sendErrorDialogTrackingAnalytics(str, charSequence.toString());
        if (shouldCloseFragment(fragmentStateOnError)) {
            this.isFragmentClosing = true;
        }
        showAlert(str, charSequence.toString(), z, z2, str2, str3, new MessageController.MessageListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.9
            @Override // com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController.MessageListener
            public void onNegativeButtonClick() {
                if (BaseOrderSummaryFragment.this.shouldCloseFragment(fragmentStateOnError)) {
                    BaseOrderSummaryFragment.this.closeFragment(fragmentStateOnError);
                }
                BaseOrderSummaryFragment.this.progressHelper.dismissedDialog(BaseOrderSummaryFragment.ERROR_DIALOG);
            }

            @Override // com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController.MessageListener
            public void onPositiveButtonClick() {
                if (BaseOrderSummaryFragment.this.shouldCloseFragment(fragmentStateOnError)) {
                    BaseOrderSummaryFragment.this.closeFragment(fragmentStateOnError);
                }
                BaseOrderSummaryFragment.this.progressHelper.dismissedDialog(BaseOrderSummaryFragment.ERROR_DIALOG);
            }
        });
    }

    protected final void displayValidationError(ValidationError validationError) {
        displayErrors(validationError != null ? validationError.getTitleString() : getStringResolvingGlueText(R.string.ticket_sales_try_again_title), validationError != null ? validationError.getMessageString() : this.formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getCommonErrorMessageResource())), FragmentStateOnError.KEEP_OPEN, false, false, getString(R.string.common_ok), null);
    }

    protected final BaseOrderSummaryActions getActionListener() {
        return this.actionListener;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected final Phone getBillingPhone() {
        Phone selectedBillingPhone = this.actionListener.getSelectedBillingPhone();
        if (selectedBillingPhone == null) {
            selectedBillingPhone = getFirstPhoneEntryFromProfile();
        }
        return selectedBillingPhone == null ? PhoneUtils.newEmptyPhone() : selectedBillingPhone;
    }

    protected int getConnectionLostMessageResource() {
        return R.string.ticket_sales_purchase_lost_connection_message;
    }

    public String getCountryDialCode() {
        String[] stringArray = getContext().getResources().getStringArray(R.array.profile_country_codes_names_and_prefixes);
        Country[] countryArr = new Country[stringArray.length];
        for (int i = 0; i < stringArray.length; i++) {
            String[] strArrSplit = stringArray[i].split("\\|");
            Country country = new Country(strArrSplit[1], strArrSplit[0], strArrSplit[2]);
            countryArr[i] = country;
            if (this.profile.getCountryCode().equals(strArrSplit[0])) {
                return "+" + country.getDialCode();
            }
        }
        return null;
    }

    protected int getNotAdultErrorMessageResource() {
        return R.string.ticket_sales_error_not_adult_message;
    }

    protected final ProgressHelper getProgressHelper() {
        return this.progressHelper;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    protected final ProgressLoader getProgressLoaderBlocking() {
        return this.progressLoaderBlocking;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    protected final ProgressLoader getProgressLoaderNonBlocking() {
        return this.progressLoaderNonBlocking;
    }

    protected int getPurchaseButtonMessageResource(SupportedPaymentType supportedPaymentType) {
        return this.stringsProvider.getPurchaseButtonCaptionStringId(supportedPaymentType).intValue();
    }

    protected List<Integer> getPurchaseSpinnerMessageResourceList(SupportedPaymentType supportedPaymentType) {
        return this.stringsProvider.getPurchaseSpinnerMessageResourceList(supportedPaymentType);
    }

    protected y0<Policy> getTermsAndConditionsPolicies(Set<PolicyGroup> set, Set<PolicyGroup.PolicySubGroup> set2) {
        return this.selectedTicketProducts.getMatchingPolicies(set, set2);
    }

    protected SpannableString getTermsAndConditionsString(SpannableCallback spannableCallback) {
        String string = getContext().getString(R.string.ticket_sales_terms_of_conditions_ticket_sales);
        return (isABHideCheckboxTestEnabled() && this.adobeTargetUtils.getTargetCheckBoxResponse().getLegalText().d()) ? getSpannableString(this.adobeTargetUtils.getTargetCheckBoxResponse().getLegalText().c(), string, spannableCallback) : getSpannableString(getContext().getString(R.string.ticket_sales_terms_and_conditions_check, string), string, spannableCallback);
    }

    protected final TicketOrderForm getTicketOrderForm() {
        return this.ticketOrderForm;
    }

    protected final WebStoreId getWebStoreId() {
        return this.webStoreId;
    }

    public void granted(cn.f fVar) {
    }

    public boolean isABHideCheckboxTestEnabled() {
        boolean z = this.adobeTargetUtils.getTargetCheckBoxResponse() != null && this.adobeTargetUtils.getTargetCheckBoxResponse().isHideCheckbox();
        SelectedTicketProducts selectedTicketProducts = this.selectedTicketProducts;
        if (selectedTicketProducts != null) {
            ProductCategoryType productCategoryType = selectedTicketProducts.getProductCategoryType();
            int i = AnonymousClass11.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$WebStoreId[getWebStoreId().ordinal()];
            if (i == 1) {
                int i2 = AnonymousClass11.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[productCategoryType.ordinal()];
                if (i2 != 1 && i2 != 2) {
                    return false;
                }
            } else {
                if (i != 2) {
                    return false;
                }
                int i3 = AnonymousClass11.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[productCategoryType.ordinal()];
                if (i3 != 1 && i3 != 3) {
                    return false;
                }
            }
        }
        return z;
    }

    protected boolean isCVVlengthGood() {
        return this.btnAddCC.getVisibility() == 8 && this.editCVV2.getText().toString().length() >= 3;
    }

    protected final boolean isFragmentClosing() {
        return this.isFragmentClosing;
    }

    protected final boolean isInPurchaseFlow() {
        return this.actionListener.isInPurchaseFlow();
    }

    protected void loadProfile() {
        this.progressHelper.taskEnded(TASK_GET_ACCOUNT_INFO);
        if (this.isFragmentClosing) {
            return;
        }
        this.actionListener.setIsFetchingProfile(false);
        Profile aggregatedProfile = this.originalProfileManager.getAggregatedProfile();
        this.profile = aggregatedProfile;
        if (aggregatedProfile == null) {
            showGenericErrorDialogAndClose();
            return;
        }
        if (!aggregatedProfile.isAdult()) {
            displayUnderAgeError();
            return;
        }
        setProfilePaymentIfAvailableAndDisplay();
        this.ticketOrderForm.setPurchaser(createDatedUserDataContainer(this.profile));
        Phone billingPhone = getBillingPhone();
        if (billingPhone != null) {
            this.actionListener.setSelectedBillingPhone(billingPhone);
        }
        renderTicketOrderForm();
    }

    protected void moveToConfirmationScreen() {
        this.actionListener.showOrderConfirmationScreen(this.selectedTicketProducts, Long.valueOf(this.ticketOrderForm.getFormId()));
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.selectedProductsUiHelper = createTicketBrickUiHelper(null, this.ticketSalesAnalyticsHelper);
        populateOrderSummaryHeader(getLayoutInflater(), getView());
        if (this.selectedTicketProducts != null) {
            this.selectedProductsUiHelper.populateSelectedTicketHeader(this.ticketSalesConfigManager, this.selectedProductsView, false, null, true);
            if (this.animY != SAVE_ANIM_Y_COMPLETED) {
                startEntryAnim();
            }
            updateCCButtonVisibilities();
        }
        if (bundle == null && this.ticketOrderForm == null) {
            cancelOldOrders();
            this.ticketOrderForm = buildNewOrderForm();
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        ((TicketSalesUIComponentProvider) context.getApplicationContext()).getTicketSalesUIComponent().inject(this);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.ticketOrderForm = bundle.getSerializable(SAVE_TICKET_ORDER_FORM);
            ProgressHelper progressHelper = (ProgressHelper) bundle.getParcelable(SAVE_PROGRESS);
            this.progressHelper = progressHelper;
            progressHelper.setFragment(this);
            this.animY = bundle.getInt(SAVE_ANIM_Y);
            this.selectedTicketProducts = bundle.getSerializable(SAVE_OPTION);
            this.currentScrollPositionY = bundle.getInt(SAVE_CURRENT_SCROLL_POS_Y);
            this.orderSummaryAccessibilityHelper = (OrderSummaryAccessibilityHelper) bundle.getSerializable(ORDER_SUMMARY_ACCESSIBILITY_HELPER);
            this.supportedPaymentTypeMap = (HashMap) bundle.getSerializable(TicketSalesConstants.KEY_ARG_SUPPORTED_PAYMENT_TYPES);
            this.profile = bundle.getSerializable(SAVE_PROFILE);
            this.webStoreId = bundle.getSerializable(WEB_STORE_ID);
            this.sellableOnDate = (Calendar) bundle.getSerializable(SELLABLE_ON_DATE);
            this.linkCategoryValue = bundle.getString(LINK_CATEGORY_CONTEXT_ENTRY);
        } else if (arguments != null) {
            this.orderSummaryAccessibilityHelper = (OrderSummaryAccessibilityHelper) arguments.getSerializable(ORDER_SUMMARY_ACCESSIBILITY_HELPER);
            this.progressHelper = new ProgressHelper(this);
            this.animY = arguments.getInt(SAVE_ANIM_Y);
            this.selectedTicketProducts = (SelectedTicketProducts) arguments.get(SAVE_OPTION);
            this.currentScrollPositionY = arguments.getInt(SAVE_CURRENT_SCROLL_POS_Y);
            this.supportedPaymentTypeMap = (HashMap) arguments.getSerializable(TicketSalesConstants.KEY_ARG_SUPPORTED_PAYMENT_TYPES);
            this.webStoreId = arguments.getSerializable(WEB_STORE_ID);
            this.sellableOnDate = (Calendar) arguments.getSerializable(SELLABLE_ON_DATE);
            this.linkCategoryValue = arguments.getString(LINK_CATEGORY_CONTEXT_ENTRY);
        }
        if (this.webStoreId == null) {
            SelectedTicketProducts selectedTicketProducts = this.selectedTicketProducts;
            if (selectedTicketProducts == null) {
                throw new IllegalArgumentException("BaseOrderSummaryFragment launched without arguments. Please use newInstance() method.");
            }
            this.webStoreId = selectedTicketProducts.getWebStoreId();
        }
        if (this.orderSummaryAccessibilityHelper == null) {
            this.orderSummaryAccessibilityHelper = new BaseOrderSummaryAccessibilityHelper();
        }
        this.adobeTargetUtils = this.ticketSalesUIComponent.getAdobeTargetUtils();
        isABHideCheckboxTestEnabled();
        this.validationErrorHolder = new ValidationErrorHolder(getContext(), isABHideCheckboxTestEnabled(), this.adobeTargetUtils.getTargetCheckBoxResponse());
        this.ticketSalesAnalyticsHelper.initHelper(this.webStoreId);
        this.isTrackStateAnalyticsTriggered = new AtomicBoolean(false);
        this.ticketOrderFormRenderer = new TicketOrderFormRenderer();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ticket_sales_fragment_order_summary, viewGroup, false);
        this.priceContainer = (FrameLayout) viewInflate.findViewById(R.id.footer_price_container);
        LayoutInflater.from(getContext()).inflate(R.layout.ticket_sales_fragment_price_footer, (ViewGroup) this.priceContainer, true);
        this.priceSummaryTitle = (TextView) viewInflate.findViewById(R.id.price_summary_title);
        this.termsAndConditionsContainer = (LinearLayout) viewInflate.findViewById(R.id.terms_and_conditions_container);
        this.orderSummaryScrollview = (ScrollView) viewInflate.findViewById(R.id.order_summary_scrollview);
        this.progressLoaderNonBlocking = (ProgressLoaderNonBlocking) viewInflate.findViewById(R.id.progress_loader_non_blocking);
        this.progressLoaderBlocking = (ProgressLoaderBlocking) viewInflate.findViewById(R.id.progress_loader_blocking);
        this.orderSummaryFooter = viewInflate.findViewById(R.id.order_summary_footer);
        this.orderSummaryContainer = (ViewGroup) viewInflate.findViewById(R.id.order_summary_container);
        createPurchaseButton(viewInflate);
        populateOrderSummaryFooter(viewInflate, viewGroup);
        if (isABHideCheckboxTestEnabled()) {
            this.orderSummaryScrollview.getViewTreeObserver().addOnScrollChangedListener(this.evaluativeScrollViewListener);
        }
        return viewInflate;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onDestroy() {
        clearPaymentsWhenNotInPurchaseFlow();
        super.onDestroy();
    }

    @Subscribe
    public void onFetchFPTicketAndOrderForm(FetchFPTicketEvent fetchFPTicketEvent) {
        stopProgressCreateOrder();
        if (!fetchFPTicketEvent.isSuccess()) {
            String stringResolvingGlueText = getStringResolvingGlueText(R.string.ticket_sales_try_again_title);
            String str = this.formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getCommonErrorMessageResource()));
            trackCreateOrderError(stringResolvingGlueText, str, (fetchFPTicketEvent.getThrowable() == null || !(fetchFPTicketEvent.getThrowable() instanceof i0)) ? null : Integer.valueOf(fetchFPTicketEvent.getThrowable().getStatusCode()));
            displayErrors(stringResolvingGlueText, str, FragmentStateOnError.CLOSE, false, false, getString(R.string.common_ok), null);
            fetchFPTicketEvent.getThrowable();
            return;
        }
        long formId = fetchFPTicketEvent.getTicketOrderForm().getFormId();
        if (getTicketOrderForm() == null || getTicketOrderForm().getFormId() == formId) {
            if (showSalesDownScreenIfNeeded()) {
                this.isFragmentClosing = true;
                return;
            }
            this.selectedTicketProducts = fetchFPTicketEvent.getSelectedTicketProducts();
            p purchaser = this.ticketOrderForm.getPurchaser();
            TicketOrderForm ticketOrderForm = fetchFPTicketEvent.getTicketOrderForm();
            this.ticketOrderForm = ticketOrderForm;
            ticketOrderForm.setPurchaser((UserDataContainer) purchaser.h());
            processNextSteps();
            updateCCButtonVisibilities();
        }
    }

    @Subscribe
    public void onFetchUserIdentificationProfileAndPayment(ProfileManager.UserIdProfileAndPaymentEvent userIdProfileAndPaymentEvent) {
        this.progressHelper.taskEnded(TASK_GET_PAYMENT_ACCOUNT);
        if (this.isFragmentClosing) {
            return;
        }
        this.actionListener.setIsFetchingProfile(false);
        if (!userIdProfileAndPaymentEvent.isSuccess()) {
            String stringResolvingGlueText = getStringResolvingGlueText(R.string.ticket_sales_try_again_title);
            String str = this.formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getCommonErrorMessageResource()));
            trackUserProfilePaymentError(stringResolvingGlueText, str, (userIdProfileAndPaymentEvent.getThrowable() == null || !(userIdProfileAndPaymentEvent.getThrowable() instanceof i0)) ? null : Integer.valueOf(userIdProfileAndPaymentEvent.getThrowable().getStatusCode()));
            displayErrors(stringResolvingGlueText, str, FragmentStateOnError.CLOSE, false, false, getString(R.string.common_ok), null);
            return;
        }
        Profile profile = userIdProfileAndPaymentEvent.getProfile();
        this.profile = profile;
        if (!profile.isAdult()) {
            displayUnderAgeError();
            return;
        }
        this.paymentAccountsFromProfile = (PaymentAccountsResult) userIdProfileAndPaymentEvent.getPayload();
        setProfilePaymentIfAvailableAndDisplay();
        this.ticketOrderForm.setPurchaser(createUserDataContainer(userIdProfileAndPaymentEvent.getUserIdentification(), this.profile));
        Phone billingPhone = getBillingPhone();
        if (billingPhone != null) {
            this.actionListener.setSelectedBillingPhone(billingPhone);
        }
        renderTicketOrderForm();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onPause() {
        super.onPause();
        this.editCVV2.removeTextChangedListener(this.editCVV2TextWatcher);
        MessageController.MessageControllerUtil.dismissMessageController(this.messageController, true);
        this.currentScrollPositionY = this.orderSummaryScrollview.getScrollY();
        this.progressHelper.onPause();
    }

    protected void onPaymentMethodsUpdated() {
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == CAMERA_PERMISSION_REQUEST_CODE) {
            r rVar = new r();
            rVar.a(cn.f.CAMERA, new com.disney.wdpro.support.permissions.p((String) null, getString(R.string.permission_denied_camera_message)));
            z.m(this, strArr, iArr, rVar, ((com.disney.wdpro.commons.f) this).analyticsHelper, this);
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onResume() {
        super.onResume();
        this.editCVV2.addTextChangedListener(this.editCVV2TextWatcher);
        this.progressHelper.onResume();
        processNextSteps();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        clearPaymentsWhenNotInPurchaseFlow();
        bundle.putSerializable(SAVE_TICKET_ORDER_FORM, this.ticketOrderForm);
        bundle.putParcelable(SAVE_PROGRESS, this.progressHelper);
        bundle.putInt(SAVE_ANIM_Y, SAVE_ANIM_Y_COMPLETED);
        bundle.putSerializable(SAVE_OPTION, this.selectedTicketProducts);
        bundle.putInt(SAVE_CURRENT_SCROLL_POS_Y, this.currentScrollPositionY);
        bundle.putSerializable(TicketSalesConstants.KEY_ARG_SUPPORTED_PAYMENT_TYPES, this.supportedPaymentTypeMap);
        bundle.putSerializable(SAVE_PROFILE, this.profile);
        bundle.putSerializable(WEB_STORE_ID, this.webStoreId);
        bundle.putSerializable(SELLABLE_ON_DATE, this.sellableOnDate);
        bundle.putSerializable(ORDER_SUMMARY_ACCESSIBILITY_HELPER, this.orderSummaryAccessibilityHelper);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesTermsAndConditionsFragment.OnTermsAndConditionsAcceptedCallback
    public void onTermsAndConditionsAccepted(boolean z) {
        this.ticketOrderForm.acceptServerTermsAndConditions(z);
        updatePurchaseButtonVisualState();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onVisible() {
        if (this.ticketOrderForm != null) {
            renderTicketOrderForm();
        }
        if (this.actionListener.isPaymentMethodsUpdated()) {
            onPaymentMethodsUpdated();
            this.actionListener.setPaymentMethodUpdated(false);
        }
    }

    protected void populateExpirationPolicyCheckContainer(LinearLayout linearLayout) {
    }

    protected void populateOrderSummaryFooter(View view, ViewGroup viewGroup) {
        this.termsAndConditionsHelper = new OrderSummaryTermsAndConditionsHelper(view, viewGroup, this.orderSummaryAccessibilityHelper);
        this.textViewPaymentMethod = (TextView) view.findViewById(R.id.text_payment_method);
        this.creditCardCvvLayout = (LinearLayout) view.findViewById(R.id.credit_card_cvv2_container);
        Button button = (Button) view.findViewById(R.id.btn_existing_cc);
        this.btnExistingCC = button;
        button.setOnClickListener(FocusAwareListeners.newViewClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                BaseOrderSummaryFragment.this.handleEditCC();
            }
        }));
        this.editCVV2 = (EditText) view.findViewById(R.id.payment_form_card_cvv2_code);
        Button button2 = (Button) view.findViewById(R.id.btn_add_credit_card);
        this.btnAddCC = button2;
        button2.setOnClickListener(FocusAwareListeners.newViewClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                BaseOrderSummaryFragment.this.handleAddCC();
            }
        }));
        View viewFindViewById = view.findViewById(R.id.btn_scan_cc);
        this.btnScanCC = viewFindViewById;
        viewFindViewById.setContentDescription(getString(R.string.ticket_sales_cd_button_postfix, new Object[]{getString(R.string.ticket_sales_cc_scan_prompt)}));
        this.btnScanCC.setOnClickListener(null);
        Button button3 = (Button) view.findViewById(R.id.btn_remove_credit_card);
        this.btnRemoveCC = button3;
        button3.setOnClickListener(FocusAwareListeners.newViewClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                BaseOrderSummaryFragment.this.handleRemoveCC();
            }
        }));
        this.creditCardLine = view.findViewById(R.id.credit_card_line);
        View viewFindViewById2 = view.findViewById(R.id.ap_total_price_section_opacity_layer);
        this.priceOpacityLayer = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
    }

    protected void populateOrderSummaryHeader(LayoutInflater layoutInflater, View view) {
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.order_summary_header);
        this.selectedProductsHeader = frameLayout;
        SelectedTicketProducts selectedTicketProducts = this.selectedTicketProducts;
        if (selectedTicketProducts == null) {
            return;
        }
        View viewCreateSelectedProductsView = this.selectedProductsUiHelper.createSelectedProductsView(layoutInflater, frameLayout, selectedTicketProducts);
        this.selectedProductsView = viewCreateSelectedProductsView;
        viewCreateSelectedProductsView.setSelected(true);
        this.selectedProductsHeader.removeAllViews();
        this.selectedProductsHeader.addView(this.selectedProductsView);
    }

    protected void populatePriceView(View view) {
        int i;
        StringBuilder sb = new StringBuilder();
        Price price = (Price) this.selectedTicketProducts.getCombinedSubtotal().h();
        Price price2 = (Price) this.selectedTicketProducts.getCombinedTax().h();
        Price price3 = (Price) this.selectedTicketProducts.getCombinedTotal().c();
        TextView textView = (TextView) view.findViewById(R.id.ticket_sales_subtotal);
        TextView textView2 = (TextView) view.findViewById(R.id.ticket_sales_tax);
        TextView textView3 = (TextView) view.findViewById(R.id.ticket_sales_total_payment_due_price);
        TextView textView4 = (TextView) view.findViewById(R.id.total_payment_subtext_with_currency);
        TextView textView5 = (TextView) view.findViewById(R.id.tickets_not_refundable);
        TextView textView6 = (TextView) view.findViewById(R.id.tax_text);
        TextView textView7 = (TextView) view.findViewById(R.id.total_payment_text);
        TextView textView8 = (TextView) view.findViewById(R.id.subtotal_text);
        boolean z = price2 == null || BigDecimal.ZERO.compareTo(price2.getValue()) == 0;
        if (z || price == null || BigDecimal.ZERO.compareTo(price.getValue()) == 0) {
            i = 8;
            textView.setVisibility(8);
            textView8.setVisibility(8);
        } else {
            textView.setText(DisplayPriceFormatter.formatDisplayPrice(price));
            textView.setVisibility(0);
            textView8.setVisibility(0);
            sb.append(textView8.getText().toString());
            sb.append(getString(R.string.ticket_sales_non_breaking_space));
            sb.append(textView.getText().toString());
            sb.append(getString(R.string.ticket_sales_non_breaking_space));
            i = 8;
        }
        if (z) {
            textView2.setVisibility(i);
            textView6.setVisibility(i);
        } else {
            textView2.setText(DisplayPriceFormatter.formatDisplayPrice(price2));
            textView6.setVisibility(0);
            textView2.setVisibility(0);
            sb.append(textView6.getText().toString());
            sb.append(getString(R.string.ticket_sales_non_breaking_space));
            sb.append(textView2.getText().toString());
            sb.append(getString(R.string.ticket_sales_non_breaking_space));
        }
        textView4.setText(getString(R.string.ticket_sales_prices_are_in_currency, new Object[]{price3.getCurrency().getName()}));
        textView3.setText(DisplayPriceFormatter.formatDisplayPrice(price3));
        textView7.setVisibility(0);
        textView3.setVisibility(0);
        textView4.setVisibility(0);
        sb.append(textView7.getText().toString());
        sb.append(getString(R.string.ticket_sales_non_breaking_space));
        sb.append(textView3.getText().toString());
        view.findViewById(R.id.total_price_layout_helper).setContentDescription(sb);
        view.findViewById(R.id.total_payment_description_text).setContentDescription(getString(R.string.ticket_sales_prices_are_in_currency, new Object[]{StringUtils.separate(price3.getCurrency().getName(), TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE) + getString(R.string.accessibility_label_separator) + textView5.getText().toString().replace(getString(R.string.ticket_sales_accessibility_fastpass_name), getString(R.string.ticket_sales_accessibility_fastpass_name_divided))}));
    }

    protected void populateTicketAssignList(SelectedTicketProducts selectedTicketProducts, TicketSalesConfigManager ticketSalesConfigManager) {
    }

    protected abstract void purchaseTicketOrder(HashMap<SupportedPaymentType, Class<?>> map);

    protected final void renderTicketOrderForm() {
        this.progressHelper.runWhenAnimationAndTasksCompletes(RENDER_TICKET_ASSIGN_LIST, this.ticketOrderFormRenderer);
    }

    protected final void setIsInPurchaseFlow(boolean z) {
        this.actionListener.setIsInPurchaseFlow(z);
    }

    protected final void setPurchaseTicketButtonVisibility(int i, boolean z) {
        this.btnPurchaseTicketOrder.setVisibility(i);
        if (i == 0 || !z) {
            return;
        }
        requestHideSoftKeyboard();
        this.editCVV2.setImportantForAccessibility(2);
    }

    protected void setUiState() {
        if (isCVVlengthGood()) {
            disableTotalDueFooter(false);
        } else {
            disableTotalDueFooter(true);
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    protected final void showGenericErrorDialogAndClose() {
        displayErrors(getStringResolvingGlueText(R.string.ticket_sales_try_again_title), this.formatters.helpDeskPhoneNumberFormatter.format(getStringResolvingGlueText(getCommonErrorMessageResource())), FragmentStateOnError.CLOSE, false, false, getString(R.string.common_ok), null);
    }

    protected final void startProgressCreateOrder() {
        getProgressHelper().taskStarted(TASK_CREATE_ORDER);
    }

    protected final void stopProgressCreateOrder() {
        this.progressHelper.taskEnded(TASK_CREATE_ORDER);
    }

    protected final void stopProgressPurchaseTicketOrder() {
        this.progressHelper.taskEnded(TASK_PURCHASE_TICKET_ORDER);
    }

    protected void trackCCAddedManually() {
        Map<String, String> defaultContext = this.ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(this.selectedTicketProducts));
        if (this.residentOfferManager.isResidentOffersEnabled()) {
            TicketSalesAnalyticsUtil.addResidentOfferAnalyticsContextDataForConfirmationAndPurchaseActions(defaultContext, this.selectedTicketProducts);
        }
        this.ticketSalesAnalyticsHelper.trackAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_ADD_CARD, defaultContext);
    }

    protected void trackCCRemove() {
        Map<String, String> defaultContext = this.ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(this.selectedTicketProducts));
        if (this.residentOfferManager.isResidentOffersEnabled()) {
            TicketSalesAnalyticsUtil.addResidentOfferAnalyticsContextDataForConfirmationAndPurchaseActions(defaultContext, this.selectedTicketProducts);
        }
        this.ticketSalesAnalyticsHelper.trackAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_REPLACE_PAYMENT, defaultContext);
    }

    protected void trackCreateOrderError(String str, String str2, Integer num) {
        trackOrderError(str, str2, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_ERROR_FAILED_SERVICE, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_ERROR_ON_CREATE_ORDER, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_ERROR_STATUS_CODE, num);
    }

    protected void trackEditCreditCard() {
        Map<String, String> defaultContext = this.ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(this.selectedTicketProducts));
        if (this.residentOfferManager.isResidentOffersEnabled()) {
            TicketSalesAnalyticsUtil.addResidentOfferAnalyticsContextDataForConfirmationAndPurchaseActions(defaultContext, this.selectedTicketProducts);
        }
        this.ticketSalesAnalyticsHelper.trackAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_EDIT_PAYMENT_METHOD, defaultContext);
    }

    protected final void trackOrderError(String str, String str2, String str3, String str4, String str5, Integer num) {
        Map<String, String> defaultContext = this.ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put(str3, str4);
        if (num != null) {
            defaultContext.put(str5, String.valueOf(num));
        }
        defaultContext.put(AnalyticsConstants.ERROR_DIALOG_ALERT_TITLE, str);
        defaultContext.put(AnalyticsConstants.ERROR_DIALOG_ALERT_MESSAGE, str2);
        this.ticketSalesAnalyticsHelper.trackAction(AnalyticsConstants.ACTION_SERVICE_ERROR, defaultContext);
    }

    protected abstract void trackOrderSummaryState(SelectedTicketProducts selectedTicketProducts);

    protected abstract void trackPurchase(SelectedTicketProducts selectedTicketProducts);

    protected void trackPurchaseOrderError(String str, String str2, Integer num) {
        trackOrderError(str, str2, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_ERROR_FAILED_SERVICE, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_ERROR_ON_PURCHASE_ORDER, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_ERROR_STATUS_CODE, num);
    }

    protected void trackScanCC() {
        Map<String, String> defaultContext = this.ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(this.selectedTicketProducts));
        if (this.residentOfferManager.isResidentOffersEnabled()) {
            TicketSalesAnalyticsUtil.addResidentOfferAnalyticsContextDataForConfirmationAndPurchaseActions(defaultContext, this.selectedTicketProducts);
        }
        this.ticketSalesAnalyticsHelper.trackAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_SCAN_CARD, defaultContext);
    }

    protected void trackUserProfilePaymentError(String str, String str2, Integer num) {
        trackOrderError(str, str2, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_ERROR_FAILED_SERVICE, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_ERROR_ON_FETCH_PROFILE_AND_PAYMENT, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_ERROR_STATUS_CODE, num);
    }

    protected final void updateCCButtonVisibilities() {
        if (!this.supportedPaymentTypeMap.containsKey(SupportedPaymentType.CREDIT_CARD)) {
            this.textViewPaymentMethod.setVisibility(8);
            this.creditCardCvvLayout.setVisibility(8);
            this.btnExistingCC.setVisibility(8);
            this.btnRemoveCC.setVisibility(8);
            this.btnAddCC.setVisibility(8);
            this.editCVV2.setVisibility(8);
            this.btnScanCC.setVisibility(8);
            this.creditCardLine.setVisibility(8);
            return;
        }
        this.textViewPaymentMethod.setVisibility(0);
        Card selectedPaymentCard = this.actionListener.getSelectedPaymentCard();
        if (selectedPaymentCard != null) {
            this.creditCardCvvLayout.setVisibility(0);
            this.btnExistingCC.setVisibility(0);
            this.btnRemoveCC.setVisibility(0);
            this.btnScanCC.setVisibility(8);
            this.btnAddCC.setVisibility(8);
            String selectedCvv2 = y.b(selectedPaymentCard.getCvv2()) ? this.actionListener.getSelectedCvv2() : selectedPaymentCard.getCvv2();
            if (TextUtils.isEmpty(selectedCvv2)) {
                this.editCVV2.setText("");
                this.editCVV2.setVisibility(0);
            } else {
                this.editCVV2.setText(selectedCvv2);
                this.editCVV2.setVisibility(8);
            }
        } else {
            this.btnExistingCC.setVisibility(8);
            this.btnRemoveCC.setVisibility(8);
            this.btnScanCC.setVisibility(0);
            this.btnAddCC.setVisibility(0);
            this.editCVV2.setVisibility(8);
        }
        setUiState();
    }

    protected final void updatePurchaseButtonVisualState() {
        int i;
        if (isVisible()) {
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
            if (shouldPurchaseBeActive()) {
                i = R.color.green;
                dVar.k(isABHideCheckboxTestEnabled() ? R.string.ticket_sales_ab_test_accessibility_purchase : R.string.ticket_sales_purchase);
                dVar.k(R.string.ticket_sales_cd_button);
                dVar.k(R.string.ticket_sales_cd_enabled);
            } else {
                Set<TicketOrderForm.ValidationReasons> setValidateForPurchase = this.ticketOrderForm.validateForPurchase(this.supportedPaymentTypeMap.keySet());
                int i2 = R.color.green_inactive;
                dVar.f(getString(R.string.ticket_sales_purchase));
                dVar.m(this.validationErrorHolder.getValidationError(setValidateForPurchase).getMessageString());
                dVar.k(R.string.ticket_sales_cd_button);
                dVar.k(R.string.ticket_sales_cd_disabled);
                i = i2;
            }
            this.btnPurchaseTicketOrder.setBackgroundColor(getResources().getColor(i));
            this.btnPurchaseTicketOrder.setContentDescription(dVar.toString());
        }
    }

    protected void validateForm() {
        final Set setValidateForPurchase = this.ticketOrderForm.validateForPurchase(this.supportedPaymentTypeMap.keySet());
        View viewFindViewById = getView().findViewById(R.id.opacity_layer);
        if (!setValidateForPurchase.contains(TicketOrderForm.ValidationReasons.TICKETS_NOT_ASSIGNED) && !setValidateForPurchase.contains(TicketOrderForm.ValidationReasons.GOV_ID_NOT_ASSIGNED)) {
            viewFindViewById.setVisibility(8);
        } else {
            viewFindViewById.setVisibility(0);
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BaseOrderSummaryFragment baseOrderSummaryFragment = BaseOrderSummaryFragment.this;
                    baseOrderSummaryFragment.displayValidationError(baseOrderSummaryFragment.validationErrorHolder.getValidationError(setValidateForPurchase));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.actionListener = (BaseOrderSummaryActions) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement TicketSalesOrderSummaryActions");
        }
    }
}
