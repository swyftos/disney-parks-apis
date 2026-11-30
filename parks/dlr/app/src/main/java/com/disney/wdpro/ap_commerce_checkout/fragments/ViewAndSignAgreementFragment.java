package com.disney.wdpro.ap_commerce_checkout.fragments;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.di.APCommerceCheckoutProvider;
import com.disney.wdpro.ap_commerce_checkout.errors.BookingApiErrorMessageProviderAPRenewal;
import com.disney.wdpro.ap_commerce_checkout.factory.contract.Cell;
import com.disney.wdpro.ap_commerce_checkout.factory.contract.CellFactory;
import com.disney.wdpro.ap_commerce_checkout.factory.contract.LinkCell;
import com.disney.wdpro.ap_commerce_checkout.views.SaveAndShareView;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorMessageInterface;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController;
import com.disney.wdpro.base_sales_ui_lib.views.ProgressLoaderNonBlocking;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import com.disney.wdpro.support.permissions.p;
import com.disney.wdpro.support.permissions.r;
import com.disney.wdpro.support.permissions.z;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ContractResponse;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.contract.Contract;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.squareup.otto.Subscribe;
import java.io.UnsupportedEncodingException;
import java.net.SocketTimeoutException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ViewAndSignAgreementFragment extends SalesLegalCopyBaseFragment implements LinkCell.OnSectionKeyPressedCallback {
    private static final int ACCESSIBILITY_FOCUS_DELAY_MILLIS = 300;
    private static final String ANALYTICS_PRODUCT_STRING = "ANALYTICS_PRODUCT_STRING";
    private static final double BOTTOM_BUFFER_FACTOR = 1.7d;
    private static final String CONTRACT_ERROR_BANNER_TITLE = "contract";
    private static final String CONTRACT_JS_TOGGLE = "javascript:toggleSignedContractState(%d)";
    private static final int INITIAL_SCROLL_POSITION = 0;
    private static final boolean IS_NOT_TRANSACTIONAL = false;
    private static final boolean IS_RETRY = true;
    private static final int PADDING_WEB_VIEW = 1000;
    private static final String PDF_NAME = "annual-pass-monthly-payment-contract.pdf";
    private static final String PERSISTED_CONTRACT = "PERSISTED_CONTRACT";
    private static final int SCALE_FACTOR = 8;
    private static final String TICKET_ORDER_FORM = "TICKET_ORDER_FORM";
    private static final double TOP_BUFFER_FACTOR = 0.5d;
    private static final int UNSUCCESS_STATUS = 500;
    private OnAgreementSignedCallback agreementSignedCallback;
    private String analyticsProductString;
    private APCommerceCheckoutManager apCommerceCheckoutManager;
    private BookingApiErrorMessageInterface bookingApiErrorMessageProvider;
    private Button closeButton;
    private ContractActionListener contractActionListener;
    private WebView contractForSave;
    private LinearLayout contractHolder;
    private TextView contractIntro;
    private ContractResponse contractResponse;
    private float contractSaveWebViewScaling;
    private DisneyCheckBox disneyCheckBox;
    private ProgressLoaderNonBlocking progressLoaderNonBlocking;
    private SaveAndShareView saveButton;
    private Button signButton;
    private Button signButtonOverlay;
    private TextView signInstruction;
    private TicketOrderForm ticketOrderForm;
    private final MessageController.MessageListener messageListener = new MessageController.MessageListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment.1
        public void onNegativeButtonClick() {
            ViewAndSignAgreementFragment.this.getActivity().getSupportFragmentManager().h1();
        }

        public void onPositiveButtonClick() {
            ViewAndSignAgreementFragment.this.apCommerceCheckoutManager.fetchContract(ViewAndSignAgreementFragment.this.ticketOrderForm, ((SalesBaseFragment) ViewAndSignAgreementFragment.this).productCategoryDetails);
        }
    };
    private WebViewClient contractForSaveWebViewClient = new WebViewClient() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment.2
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            String str2 = String.format(ViewAndSignAgreementFragment.CONTRACT_JS_TOGGLE, Integer.valueOf(ViewAndSignAgreementFragment.this.ticketOrderForm.isMonthlyContractSigned() ? 1 : 0));
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl(str2);
            ViewAndSignAgreementFragment.this.progressLoaderNonBlocking.setVisibility(8);
            int i = ViewAndSignAgreementFragment.this.ticketOrderForm.isMonthlyContractSigned() ? 8 : 0;
            ViewAndSignAgreementFragment.this.disneyCheckBox.setVisibility(i);
            ViewAndSignAgreementFragment.this.signInstruction.setVisibility(i);
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl("javascript:(function(){document.body.style.paddingBottom = '1000px'})();");
            ViewAndSignAgreementFragment.this.saveButton.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f, float f2) {
            ViewAndSignAgreementFragment.this.contractSaveWebViewScaling = f2;
        }
    };
    private SaveAndShareView.ShareViewStatusListener shareViewStatusListener = new SaveAndShareView.ShareViewStatusListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment.3
        /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment] */
        /* JADX WARN: Type inference failed for: r6v2, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment] */
        /* JADX WARN: Type inference failed for: r6v3, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.disney.wdpro.ap_commerce_checkout.views.SaveAndShareView.ShareViewStatusListener
        public void onResult(int i) {
            ViewAndSignAgreementFragment.this.progressLoaderNonBlocking.setVisibility(8);
            if (i == -1) {
                ?? r10 = ViewAndSignAgreementFragment.this;
                r10.showErrorMessage(r10.getString(R.string.ap_commerce_save_failure_title), String.format(ViewAndSignAgreementFragment.this.getString(R.string.ap_commerce_save_failure_body), ViewAndSignAgreementFragment.CONTRACT_ERROR_BANNER_TITLE), false, null);
            } else if (i != 0) {
                ?? r11 = ViewAndSignAgreementFragment.this;
                r11.showErrorMessage(r11.getString(R.string.ap_commerce_save_success_title), String.format(ViewAndSignAgreementFragment.this.getString(R.string.ap_commerce_save_success_body), ViewAndSignAgreementFragment.CONTRACT_ERROR_BANNER_TITLE), false, null);
            } else {
                ?? r12 = ViewAndSignAgreementFragment.this;
                r12.showErrorMessage(r12.getString(R.string.ap_commerce_save_running_title), ViewAndSignAgreementFragment.this.getString(R.string.ap_commerce_save_contract_running_body), false, null);
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.disney.wdpro.ap_commerce_checkout.views.SaveAndShareView.ShareViewStatusListener
        public void onStart() {
            if (ViewAndSignAgreementFragment.this.externalDocWritePermission()) {
                ViewAndSignAgreementFragment.this.progressLoaderNonBlocking.setMessage(ViewAndSignAgreementFragment.this.getString(R.string.ap_commerce_saving));
                ViewAndSignAgreementFragment.this.progressLoaderNonBlocking.setVisibility(0);
            }
        }
    };

    public interface ContractActionListener {
        void onContractPersisted(ContractResponse contractResponse);

        void onKeySectionClicked(String str, Contract contract);
    }

    public interface OnAgreementSignedCallback {
        void onAgreementSigned(boolean z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initializeContract() {
        try {
            List listAsList = Arrays.asList(this.contractResponse.getContract());
            for (int i = 0; i < listAsList.size(); i++) {
                Contract contract = (Contract) listAsList.get(i);
                LinearLayout linearLayout = new LinearLayout(getActivity());
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                linearLayout.setOrientation(1);
                if (contract.getAttributes().getBorderStyleKey() != null) {
                    int thicknessKey = contract.getAttributes().getBorderStyleKey().getThicknessKey();
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setStroke(thicknessKey, getActivity().getResources().getColor(R.color.black));
                    linearLayout.setBackground(gradientDrawable);
                    int dimension = (int) getContext().getResources().getDimension(R.dimen.ap_commerce_checkout_contract_break_padding);
                    int dimension2 = (int) getContext().getResources().getDimension(R.dimen.ap_commerce_checkout_contract_padding);
                    if (thicknessKey == 0) {
                        linearLayout.setPadding(0, dimension, 0, dimension);
                    } else {
                        linearLayout.setPadding(dimension2, dimension, dimension2, dimension);
                    }
                }
                Cell cell = new CellFactory().getCell(contract.getCellType());
                cell.setMonthlyContractSigned(this.ticketOrderForm.isMonthlyContractSigned());
                cell.create(this, contract, linearLayout);
                this.contractHolder.addView(linearLayout);
            }
            String contractForWeb = this.contractResponse.getContractForWeb();
            try {
                contractForWeb = URLDecoder.decode(contractForWeb, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.getMessage();
            }
            this.contractForSave.loadData(contractForWeb, "text/html", "UTF-8");
            this.contractForSave.setWebViewClient(this.contractForSaveWebViewClient);
        } catch (Exception e2) {
            this.progressLoaderNonBlocking.setVisibility(8);
            showServiceFailureAlert();
            e2.getMessage();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment] */
    public static ViewAndSignAgreementFragment newInstance(TicketOrderForm ticketOrderForm, ContractResponse contractResponse, String str) {
        ?? viewAndSignAgreementFragment = new ViewAndSignAgreementFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(TICKET_ORDER_FORM, ticketOrderForm);
        bundle.putSerializable(PERSISTED_CONTRACT, contractResponse);
        bundle.putString(ANALYTICS_PRODUCT_STRING, str);
        viewAndSignAgreementFragment.setArguments(bundle);
        return viewAndSignAgreementFragment;
    }

    private void populateContract() {
        if (this.contractResponse == null) {
            this.apCommerceCheckoutManager.fetchContract(this.ticketOrderForm, ((SalesBaseFragment) this).productCategoryDetails);
            return;
        }
        this.progressLoaderNonBlocking.setVisibility(8);
        this.saveButton.setVisibility(0);
        initializeContract();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showErrorMessage(String str, String str2, boolean z) {
        showAlert(str, str2, z, false, getString(R.string.retry_button), (String) null, this.messageListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showFetchContractTimeOutAlert() {
        showErrorMessage(getString(R.string.ticket_sales_try_again_title), getString(R.string.ap_commerce_contract_fetch_error), IS_RETRY);
    }

    private void showNonRetriableAlertMessage(BookingApiErrorMessageInterface.ErrorMessage errorMessage) {
        showErrorMessage(errorMessage.title, errorMessage.body, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showServiceFailureAlert() {
        String string = getString(R.string.ticket_sales_try_again_title);
        String string2 = getString(R.string.wdw_ap_renewal_help_desk_phone_number_locale);
        if (!WebStoreId.isWDW(this.ticketOrderForm.getWebStoreId())) {
            string2 = getString(R.string.dlr_ap_renewal_help_desk_phone_number_locale);
        }
        showErrorMessage(string, String.format(getString(R.string.ap_commerce_contract_service_failure_connection), string2), IS_RETRY);
    }

    private void trackState() {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put(f.KEY_PRODUCTS, this.analyticsProductString);
        defaultContext.put("party.size", String.valueOf(this.ticketOrderForm.getTicketCount()));
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackStateWithSTEM(getAnalyticsPageName(), getClass().getSimpleName(), defaultContext);
    }

    public String getAnalyticsPageName() {
        return ((SalesBaseFragment) this).analyticsManager.getViewAndSignAgreementState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected CharSequence getTitle() {
        return getString(R.string.view_and_sign_agreement_title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.bookingApiErrorMessageProvider = new BookingApiErrorMessageProviderAPRenewal(getContext(), ((SalesBaseFragment) this).formatters);
        this.agreementSignedCallback = (OnAgreementSignedCallback) getTargetFragment();
        populateContract();
        trackState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.SalesLegalCopyBaseFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.contractActionListener = (ContractActionListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement ContractActionListener");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.apCommerceCheckoutManager = ((APCommerceCheckoutProvider) getActivity().getApplication()).getAPCommerceCheckoutComponent().getAPCommerceCheckoutManager();
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.ticketOrderForm = bundle.getSerializable(TICKET_ORDER_FORM);
            this.contractResponse = bundle.getSerializable(PERSISTED_CONTRACT);
            this.analyticsProductString = bundle.getString(ANALYTICS_PRODUCT_STRING);
        } else if (arguments != null) {
            TicketOrderForm serializable = arguments.getSerializable(TICKET_ORDER_FORM);
            this.ticketOrderForm = serializable;
            this.contractResponse = serializable.isMonthlyContractSigned() ? (ContractResponse) arguments.getSerializable(PERSISTED_CONTRACT) : null;
            this.analyticsProductString = arguments.getString(ANALYTICS_PRODUCT_STRING);
        }
        TicketOrderForm ticketOrderForm = this.ticketOrderForm;
        if (ticketOrderForm != null && this.analyticsProductString != null) {
            ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.initHelper(ticketOrderForm.getWebStoreId());
            return;
        }
        String simpleName = ViewAndSignAgreementFragment.class.getSimpleName();
        throw new IllegalArgumentException(simpleName + " launched without arguments. Please use " + simpleName + ".newInstance() method.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ap_commerce_fragment_view_and_sign_layout, viewGroup, false);
        this.progressLoaderNonBlocking = viewInflate.findViewById(R.id.progress_spinner);
        this.disneyCheckBox = viewInflate.findViewById(R.id.checkbox_select);
        this.signInstruction = (TextView) viewInflate.findViewById(R.id.sign_instruction);
        this.signButton = (Button) viewInflate.findViewById(R.id.button_sign);
        Button button = (Button) viewInflate.findViewById(R.id.button_sign_overlay);
        this.signButtonOverlay = button;
        button.setVisibility(0);
        this.contractIntro = (TextView) viewInflate.findViewById(R.id.contract_intro);
        this.contractHolder = (LinearLayout) viewInflate.findViewById(R.id.contract_holder);
        this.contractForSave = (WebView) viewInflate.findViewById(R.id.contract_for_save);
        WebView.enableSlowWholeDocumentDraw();
        this.contractForSave.getSettings().setJavaScriptEnabled(IS_RETRY);
        this.contractForSave.setSaveEnabled(IS_RETRY);
        this.contractForSave.getSettings().setBuiltInZoomControls(IS_RETRY);
        Display defaultDisplay = getActivity().getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        this.contractForSave.setInitialScale((int) (point.x / 8.0f));
        this.closeButton = (Button) viewInflate.findViewById(R.id.button_close);
        SaveAndShareView saveAndShareView = (SaveAndShareView) viewInflate.findViewById(R.id.save_and_share_view_contract);
        this.saveButton = saveAndShareView;
        saveAndShareView.setShareViewStatusListener(this.shareViewStatusListener);
        if (this.ticketOrderForm.isMonthlyContractSigned()) {
            this.signButton.setVisibility(8);
            this.signButtonOverlay.setVisibility(8);
            this.closeButton.setVisibility(0);
        } else {
            this.closeButton.setVisibility(8);
        }
        this.disneyCheckBox.setText(getString(R.string.ap_commerce_18_years_of_age));
        this.disneyCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment.4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (ViewAndSignAgreementFragment.this.progressLoaderNonBlocking.getVisibility() == 0) {
                    ViewAndSignAgreementFragment.this.signButtonOverlay.setEnabled(ViewAndSignAgreementFragment.IS_RETRY);
                    ViewAndSignAgreementFragment.this.signButton.setEnabled(false);
                } else {
                    ViewAndSignAgreementFragment.this.signButtonOverlay.setVisibility(z ? 8 : 0);
                    ViewAndSignAgreementFragment.this.signButton.setEnabled(z);
                }
            }
        });
        this.signButtonOverlay.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment.5
            /* JADX WARN: Type inference failed for: r3v1, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ?? r3 = ViewAndSignAgreementFragment.this;
                r3.showErrorMessage("", r3.getString(R.string.ap_commerce_agree_and_sign_legal_validation_message), false, null);
            }
        });
        this.signButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!ViewAndSignAgreementFragment.this.ticketOrderForm.isMonthlyContractSigned()) {
                    ViewAndSignAgreementFragment.this.contractActionListener.onContractPersisted(ViewAndSignAgreementFragment.this.contractResponse);
                }
                ViewAndSignAgreementFragment.this.agreementSignedCallback.onAgreementSigned(ViewAndSignAgreementFragment.IS_RETRY);
                Map defaultContext = ((SalesBaseFragment) ViewAndSignAgreementFragment.this).ticketSalesAnalyticsHelper.getDefaultContext();
                defaultContext.put("link.category", ViewAndSignAgreementFragment.this.ticketOrderForm.getProductCategoryType().getAnalyticsLinkCategory());
                ((SalesBaseFragment) ViewAndSignAgreementFragment.this).ticketSalesAnalyticsHelper.trackAction("SignAgreement", defaultContext);
            }
        });
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewAndSignAgreementFragment.this.getActivity().getSupportFragmentManager().h1();
            }
        });
        this.saveButton.setSaveAndShareViewClient(new SaveAndShareView.SaveAndShareViewClient<WebView>() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment.8
            @Override // com.disney.wdpro.ap_commerce_checkout.views.SaveAndShareView.SaveAndShareViewClient
            public SaveAndShareView.MetaData getMetaData() {
                return new SaveAndShareView.MetaData.MetaDataBuilder().withOutputFileName(ViewAndSignAgreementFragment.PDF_NAME).withOutputFileType(SaveAndShareView.MetaData.OutputFileType.PDF).addExtra(SaveAndShareView.MetaData.Extra.VERTICAL_PADDING, 1000).addExtra(SaveAndShareView.MetaData.Extra.VERTICAL_SCALING, Float.valueOf(ViewAndSignAgreementFragment.this.contractSaveWebViewScaling)).build();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.ap_commerce_checkout.views.SaveAndShareView.SaveAndShareViewClient
            public WebView getDataToShare() {
                Map defaultContext = ((SalesBaseFragment) ViewAndSignAgreementFragment.this).ticketSalesAnalyticsHelper.getDefaultContext();
                defaultContext.put("link.category", ViewAndSignAgreementFragment.this.ticketOrderForm.getProductCategoryType().getAnalyticsLinkCategory());
                ((SalesBaseFragment) ViewAndSignAgreementFragment.this).ticketSalesAnalyticsHelper.trackAction("SaveAsPDF", defaultContext);
                return ViewAndSignAgreementFragment.this.contractForSave;
            }
        });
        return viewInflate;
    }

    @Subscribe
    public void onFetchContract(APCommerceCheckoutManager.ContractEvent contractEvent) {
        ((com.disney.wdpro.commons.f) this).crashHelper.trackTimedActionEnd("LoadTimeCommerce", "ViewAndSignAgreementContactPreview");
        if (contractEvent.isSuccess()) {
            ContractResponse contractResponse = (ContractResponse) contractEvent.getPayload();
            this.contractResponse = contractResponse;
            if (contractResponse != null) {
                initializeContract();
                return;
            }
            return;
        }
        j0 throwable = contractEvent.getThrowable();
        if (!(throwable instanceof j0)) {
            if (!(throwable instanceof SocketTimeoutException)) {
                showServiceFailureAlert();
                contractEvent.getThrowable();
                return;
            } else {
                showFetchContractTimeOutAlert();
                contractEvent.getThrowable();
                ((SocketTimeoutException) throwable).getMessage();
                return;
            }
        }
        j0 j0Var = throwable;
        try {
            if (j0Var.getStatusCode() == 500) {
                showServiceFailureAlert();
                contractEvent.getThrowable();
                j0Var.getStatusMessage();
            } else {
                i0.a aVar = (i0.a) ((i0) j0Var.getServiceError()).getErrors().get(0);
                if (aVar.getSystemErrorCode() == null || !aVar.getSystemErrorCode().equals("074443")) {
                    showNonRetriableAlertMessage(this.bookingApiErrorMessageProvider.getMessage(aVar));
                } else {
                    showNonRetriableAlertMessage(this.bookingApiErrorMessageProvider.getMessage(aVar), IS_RETRY);
                }
            }
        } catch (Exception unused) {
            showServiceFailureAlert();
            contractEvent.getThrowable();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 808) {
            r rVar = new r();
            rVar.a(jm.f.STORAGE, new p((String) null, getString(R.string.permission_denied_storage_message)));
            z.m(this, strArr, iArr, rVar, ((com.disney.wdpro.commons.f) this).analyticsHelper, this);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(TICKET_ORDER_FORM, this.ticketOrderForm);
        bundle.putSerializable(PERSISTED_CONTRACT, this.contractResponse);
        bundle.putString(ANALYTICS_PRODUCT_STRING, this.analyticsProductString);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ap_commerce_checkout.factory.contract.LinkCell.OnSectionKeyPressedCallback
    public void onSectionKeyPressed(String str, Contract contract) {
        String str2 = com.google.common.base.d.LOWER_HYPHEN.to(com.google.common.base.d.UPPER_CAMEL, str.replace(getString(R.string.ap_commerce_whitespace_regex), getString(R.string.ticket_sales_cd_hyphen)));
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", this.ticketOrderForm.getProductCategoryType().getAnalyticsLinkCategory());
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction(str2, defaultContext);
        this.contractActionListener.onKeySectionClicked(str, contract);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showErrorMessage(String str, String str2, boolean z, boolean z2) {
        showAlert(str, str2, z, z2, getString(R.string.retry_button), (String) null, this.messageListener);
    }

    private void showNonRetriableAlertMessage(BookingApiErrorMessageInterface.ErrorMessage errorMessage, boolean z) {
        showErrorMessage(errorMessage.title, errorMessage.body, false, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showErrorMessage(String str, String str2, boolean z, MessageController.MessageListener messageListener) {
        showAlert(str, str2, z, false, getString(R.string.retry_button), (String) null, messageListener);
    }
}
